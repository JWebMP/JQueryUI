import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

const WIDGETS = {
  '#acc': 'accordion', '#tabs': 'tabs', '#dp': 'datepicker', '#sld': 'slider', '#srt': 'sortable', '#ac-input': 'autocomplete',
  '#spn': 'spinner', '#sm': 'selectmenu', '#mn': 'menu', '#btn': 'button', '#chk': 'checkboxradio', '#pb': 'progressbar',
  '#tip': 'tooltip', '#drag': 'draggable', '#drop': 'droppable', '#rsz': 'resizable', '#sel': 'selectable',
};

test('the default page creates every widget the plugin renders, with a clean console', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const missing = await f.page.evaluate((widgets) => Object.entries(widgets).filter(([sel, name]) => { try { return name === 'datepicker' ? !$(sel).hasClass('hasDatepicker') : !$(sel)[name]('instance'); } catch (e) { return true; } }).map(([sel, name]) => name + ' on ' + sel), WIDGETS);
    assert.deepEqual(missing, [], 'widgets that were not created');
    // the framework script's own LocalStorage notice and the browser's favicon probe are not the plugin's
    assert.deepEqual(f.failedRequests.filter((r) => !r.includes('favicon')), []);
    assert.deepEqual(f.consoleMessages.filter((m) => /^(warning|error)/i.test(m) && !/LocalStorage|Failed to load resource/.test(m)), [], 'console must stay clean');
  } finally { await f.close(); }
});

test('withholding jquery-ui.js fails loudly and creates no widget (regression guard)', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults', {
    extraRoutes: { '/node_modules/jquery-ui/dist/jquery-ui.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    assert.ok(f.pageErrors.length > 0, 'the page script calls widgets that do not exist');
    assert.equal(await f.page.locator('.ui-accordion-header, .ui-tabs-tab, .ui-slider-handle').count(), 0);
  } finally { await f.close(); }
});

test('without jquery.easing the configured easing name falls back instead of throwing (regression guard for the dependency)', async () => {
  const f = await openFixture(dir, 'jqueryui-configured', {
    extraRoutes: { '/node_modules/jquery.easing/jquery.easing.min.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    // accordion animate easing is easeOutBounce; jquery-ui itself ships easing functions of the same name only when it loads its effects
    const easing = await f.page.evaluate(() => $('#acc').accordion('option', 'animate'));
    assert.equal(easing.easing, 'easeOutBounce');
    assert.equal(await f.page.evaluate(() => typeof $.easing.easeOutBounce), 'function', 'jquery-ui effects define easeOutBounce too');
  } finally { await f.close(); }
});

// --- accordion

test('accordion default: first panel open, ARIA tabs and panels, only one panel open, the open header does not collapse', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const info = await f.page.evaluate(() => ({
      active: $('#acc').accordion('option', 'active'),
      collapsible: $('#acc').accordion('option', 'collapsible'),
      headers: $('#acc .ui-accordion-header').map((i, e) => ({ role: e.getAttribute('role'), expanded: e.getAttribute('aria-expanded'), selected: e.getAttribute('aria-selected'), tab: e.tabIndex })).get(),
      panels: $('#acc .ui-accordion-content').map((i, e) => ({ role: e.getAttribute('role'), hidden: e.getAttribute('aria-hidden'), labelled: !!e.getAttribute('aria-labelledby') })).get(),
    }));
    assert.equal(info.active, 0);
    assert.equal(info.collapsible, false);
    assert.equal(info.headers.length, 3, 'one H3 header per tab: the default header option must not drop them');
    assert.deepEqual(info.headers.map((h) => h.role), ['tab', 'tab', 'tab']);
    assert.deepEqual(info.headers.map((h) => h.expanded), ['true', 'false', 'false']);
    assert.deepEqual(info.panels.map((p) => p.role), ['tabpanel', 'tabpanel', 'tabpanel']);
    assert.deepEqual(info.panels.map((p) => p.hidden), ['false', 'true', 'true']);
    assert.ok(info.panels.every((p) => p.labelled), 'every panel is labelled by its header');
    // the single focusable header is the active one (roving tabindex)
    assert.deepEqual(info.headers.map((h) => h.tab), [0, -1, -1]);
    // clicking the open header keeps it open because collapsible is false
    await f.page.locator('#acc .ui-accordion-header').nth(0).click();
    assert.equal(await f.page.evaluate(() => $('#acc').accordion('option', 'active')), 0);
    // clicking another header opens it and closes the first
    await f.page.locator('#acc .ui-accordion-header').nth(2).click();
    await f.page.waitForFunction(() => $('#acc .ui-accordion-content:visible').length === 1 && $('#acc').accordion('option', 'active') === 2);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('accordion options set in Java reach the widget; collapsing, events and destroy work', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const options = await f.page.evaluate(() => ({
      active: $('#acc').accordion('option', 'active'), collapsible: $('#acc').accordion('option', 'collapsible'),
      heightStyle: $('#acc').accordion('option', 'heightStyle'), animate: $('#acc').accordion('option', 'animate'),
    }));
    assert.deepEqual(options, { active: 1, collapsible: true, heightStyle: 'content', animate: { duration: 123, easing: 'easeOutBounce' } });
    assert.equal(await f.page.locator('#acc-p2').isVisible(), true, 'the configured active panel is open');
    // events are emitted by the widget: record before and after activation
    await f.page.evaluate(() => {
      window.__events = [];
      for (const name of ['accordionbeforeactivate', 'accordionactivate']) $('#acc').on(name, (e, ui) => window.__events.push([e.type, ui.newHeader.length, ui.oldHeader.length]));
    });
    await f.page.locator('#acc .ui-accordion-header').nth(1).click(); // collapsible: closes the open one
    await f.page.waitForFunction(() => window.__events.length === 2);
    assert.deepEqual(await f.page.evaluate(() => window.__events), [['accordionbeforeactivate', 0, 1], ['accordionactivate', 0, 1]]);
    assert.equal(await f.page.evaluate(() => $('#acc').accordion('option', 'active')), false, 'collapsed');
    // keyboard on a collapsed accordion: End goes to the last header, Enter opens it
    await f.page.locator('#acc .ui-accordion-header').first().focus();
    await f.page.keyboard.press('End');
    assert.equal(await f.page.evaluate(() => document.activeElement.textContent.trim()), 'Third');
    await f.page.keyboard.press('Enter');
    await f.page.waitForFunction(() => $('#acc').accordion('option', 'active') === 2);
    // destroy removes every class, role and the generated structure; the content stays in the page
    await f.page.evaluate(() => $('#acc').accordion('destroy'));
    const after = await f.page.evaluate(() => ({ cls: $('#acc').attr('class') || '', roles: $('#acc [role]').length, ui: $('#acc [class*=ui-accordion]').length, texts: $('#acc p').length, instance: !!$('#acc').accordion('instance') }));
    assert.deepEqual(after, { cls: '', roles: 0, ui: 0, texts: 3, instance: false });
    // initialising again works (repeated init) and honours the new option
    await f.page.evaluate(() => $('#acc').accordion({ active: 0 }));
    assert.equal(await f.page.evaluate(() => $('#acc').accordion('option', 'active')), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a disabled accordion ignores clicks and keys and exposes aria-disabled; enabling restores it', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#acc').accordion('option', 'disabled')), true);
    assert.ok(await f.page.locator('#acc.ui-state-disabled, #acc.ui-accordion-disabled').count() === 1 || await f.page.locator('#acc[aria-disabled=true]').count() === 1);
    await f.page.locator('#acc .ui-accordion-header').nth(1).click({ force: true });
    await f.page.waitForTimeout(150);
    assert.equal(await f.page.evaluate(() => $('#acc').accordion('option', 'active')), 0);
    await f.page.evaluate(() => $('#acc').accordion('enable'));
    await f.page.locator('#acc .ui-accordion-header').nth(1).click();
    await f.page.waitForFunction(() => $('#acc').accordion('option', 'active') === 1);
  } finally { await f.close(); }
});

test('an accordion without tabs is created without an error and takes tabs added later through refresh', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    assert.ok(await f.page.evaluate(() => !!$('#acc').accordion('instance')));
    assert.equal(await f.page.locator('#acc .ui-accordion-header').count(), 0);
    await f.page.evaluate(() => { $('#acc').append('<h3>Late</h3><div>late body</div>').accordion('refresh'); });
    assert.equal(await f.page.locator('#acc .ui-accordion-header').count(), 1);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

// --- tabs

test('tabs default: first tab selected, tablist semantics, links resolve to panels, click and arrow keys switch', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const info = await f.page.evaluate(() => ({
      active: $('#tabs').tabs('option', 'active'),
      list: $('#tabs > ul').attr('role'),
      tabs: $('#tabs .ui-tabs-tab').map((i, e) => ({ role: e.getAttribute('role'), sel: e.getAttribute('aria-selected'), controls: e.getAttribute('aria-controls'), tab: e.tabIndex })).get(),
      panels: $('#tabs .ui-tabs-panel').map((i, e) => ({ id: e.id, role: e.getAttribute('role'), hidden: e.getAttribute('aria-hidden') })).get(),
    }));
    assert.equal(info.active, 0);
    assert.equal(info.list, 'tablist');
    assert.deepEqual(info.tabs.map((t) => t.sel), ['true', 'false', 'false']);
    assert.deepEqual(info.tabs.map((t) => t.controls), ['tabs-t1', 'tabs-t2', 'tabs-t3'], 'the generated hrefs target the real panel ids');
    assert.deepEqual(info.panels.map((p) => p.id), ['tabs-t1', 'tabs-t2', 'tabs-t3']);
    assert.deepEqual(info.panels.map((p) => p.hidden), ['false', 'true', 'true']);
    await f.page.locator('#tabs .ui-tabs-anchor').nth(1).click();
    await f.page.waitForFunction(() => $('#tabs').tabs('option', 'active') === 1);
    assert.equal(await f.page.locator('#tabs-t2').isVisible(), true);
    assert.equal(await f.page.locator('#tabs-t1').isVisible(), false);
    // Home and End move to the ends of the tab list
    await f.page.keyboard.press('End');
    await f.page.waitForFunction(() => $('#tabs').tabs('option', 'active') === 2);
    await f.page.keyboard.press('Home');
    await f.page.waitForFunction(() => $('#tabs').tabs('option', 'active') === 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('tabs options set in Java reach the widget; collapsible, events and destroy', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.deepEqual(await f.page.evaluate(() => ({ active: $('#tabs').tabs('option', 'active'), collapsible: $('#tabs').tabs('option', 'collapsible'), heightStyle: $('#tabs').tabs('option', 'heightStyle') })),
      { active: 2, collapsible: true, heightStyle: 'auto' });
    assert.equal(await f.page.locator('#tabs-t3').isVisible(), true);
    await f.page.evaluate(() => { window.__ev = []; $('#tabs').on('tabsbeforeactivate tabsactivate', (e, ui) => window.__ev.push([e.type, ui.newTab.length, ui.oldTab.length])); });
    await f.page.locator('#tabs .ui-tabs-anchor').nth(2).click(); // collapse the selected tab
    await f.page.waitForFunction(() => window.__ev.length === 2);
    assert.deepEqual(await f.page.evaluate(() => window.__ev), [['tabsbeforeactivate', 0, 1], ['tabsactivate', 0, 1]]);
    assert.equal(await f.page.evaluate(() => $('#tabs').tabs('option', 'active')), false);
    assert.equal(await f.page.locator('#tabs .ui-tabs-panel:visible').count(), 0);
    await f.page.evaluate(() => $('#tabs').tabs('destroy'));
    const after = await f.page.evaluate(() => ({ cls: $('#tabs').attr('class') || '', roles: $('#tabs [role]').length, hidden: $('#tabs-t1').css('display') }));
    assert.deepEqual(after, { cls: '', roles: 0, hidden: 'block' });
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('disabled tabs: whole widget disabled ignores clicks; one disabled tab is skipped by the keyboard', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#tabs').tabs('option', 'disabled')), true);
    await f.page.locator('#tabs .ui-tabs-anchor').nth(1).click({ force: true });
    await f.page.waitForTimeout(150);
    assert.equal(await f.page.evaluate(() => $('#tabs').tabs('option', 'active')), 0);
    // enable and disable just the middle tab: arrow right skips it
    await f.page.evaluate(() => $('#tabs').tabs('option', 'disabled', [1]));
    assert.equal(await f.page.locator('#tabs .ui-tabs-tab').nth(1).getAttribute('aria-disabled'), 'true');
    await f.page.locator('#tabs .ui-tabs-anchor').nth(0).focus();
    await f.page.keyboard.press('ArrowRight');
    await f.page.waitForFunction(() => $('#tabs').tabs('option', 'active') === 2);
  } finally { await f.close(); }
});

test('tabs without any tab are created without an error', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    assert.ok(await f.page.evaluate(() => !!$('#tabs').tabs('instance')));
    assert.equal(await f.page.locator('#tabs .ui-tabs-tab').count(), 0);
  } finally { await f.close(); }
});
