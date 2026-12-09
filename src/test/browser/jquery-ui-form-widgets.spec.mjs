import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

// --- selectmenu

test('selectmenu default: combobox button shows the selected option, mouse and keyboard choose, change fires once, the select follows', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const button = f.page.locator('#sm-button');
    assert.equal(await button.getAttribute('role'), 'combobox');
    assert.equal((await button.textContent()).trim(), 'One');
    await f.page.evaluate(() => { window.__ev = []; $('#sm').on('selectmenuopen selectmenuchange selectmenuclose select', (e) => window.__ev.push(e.type)); });
    await button.click();
    await f.page.waitForSelector('#sm-menu li.ui-menu-item');
    assert.equal(await button.getAttribute('aria-expanded'), 'true');
    assert.equal(await f.page.locator('#sm-menu').getAttribute('role'), 'listbox');
    assert.deepEqual(await f.page.$$eval('#sm-menu li', (els) => els.map((e) => e.textContent.trim())), ['One', 'Two', 'Three']);
    await f.page.keyboard.press('ArrowDown');
    await f.page.keyboard.press('Enter');
    await f.page.waitForFunction(() => $('#sm').val() === 'two');
    assert.equal((await button.textContent()).trim(), 'Two');
    assert.deepEqual((await f.page.evaluate(() => window.__ev)).filter((t) => t === 'selectmenuchange'), ['selectmenuchange']);
    assert.equal(await button.getAttribute('aria-expanded'), 'false');
    // keyboard on the closed button changes the selection directly
    await button.focus();
    await f.page.keyboard.press('ArrowDown');
    await f.page.waitForFunction(() => $('#sm').val() === 'three');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a disabled selectmenu does not open; an empty one is created without an error', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#sm').selectmenu('option', 'disabled')), true);
    assert.equal(await f.page.locator('#sm-button').getAttribute('aria-disabled'), 'true');
    await f.page.locator('#sm-button').click({ force: true });
    await f.page.waitForTimeout(150);
    assert.equal(await f.page.locator('#sm-button').getAttribute('aria-expanded'), 'false');
    await f.page.evaluate(() => $('#sm').selectmenu('enable'));
    await f.page.locator('#sm-button').click();
    await f.page.waitForFunction(() => $('#sm-button').attr('aria-expanded') === 'true');
  } finally { await f.close(); }
  const e = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(e);
    assert.ok(await e.page.evaluate(() => !!$('#sm').selectmenu('instance')));
    assert.equal(await e.page.locator('#sm-button').count(), 1);
    assert.deepEqual(e.pageErrors, []);
  } finally { await e.close(); }
});

// --- menu

test('menu default: menu and menuitem roles, arrow keys, Home and End move focus, Enter selects and the select event fires', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#mn').getAttribute('role'), 'menu');
    assert.equal(await f.page.locator('#mn > li > div[role=menuitem]').count(), 3, 'every item is wrapped in a menuitem');
    await f.page.evaluate(() => { window.__ev = []; $('#mn').on('menufocus menuselect', (e, ui) => window.__ev.push([e.type, ui.item.text().trim()])); });
    await f.page.locator('#mn').focus();
    assert.equal(await f.page.evaluate(() => document.activeElement.id === 'mn' && $('#mn .ui-state-active').text().trim()), 'Alpha', 'focusing the menu activates the first item');
    await f.page.keyboard.press('ArrowDown');
    assert.equal(await f.page.evaluate(() => $('#mn .ui-state-active').text().trim()), 'Beta');
    await f.page.keyboard.press('End');
    assert.equal(await f.page.evaluate(() => $('#mn .ui-state-active').text().trim()), 'Gamma');
    await f.page.keyboard.press('Home');
    assert.equal(await f.page.evaluate(() => $('#mn .ui-state-active').text().trim()), 'Alpha');
    await f.page.keyboard.press('ArrowDown');
    await f.page.keyboard.press('Enter');
    const ev = await f.page.evaluate(() => window.__ev);
    assert.deepEqual(ev[ev.length - 1], ['menuselect', 'Beta']);
    assert.ok(ev.filter((e) => e[0] === 'menufocus').length >= 4);
    assert.equal(await f.page.evaluate(() => $('#mn').attr('aria-activedescendant') !== undefined), true, 'the focused item is announced through aria-activedescendant');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a disabled menu carries the disabled state; an empty menu is created without an error; destroy restores the list', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#mn').menu('option', 'disabled')), true);
    assert.equal(await f.page.locator('#mn.ui-state-disabled').count() + await f.page.locator('#mn[aria-disabled=true]').count() >= 1, true);
    await f.page.evaluate(() => $('#mn').menu('destroy'));
    assert.deepEqual(await f.page.evaluate(() => ({ roles: $('#mn [role]').length, cls: $('#mn').attr('class') || '', items: $('#mn > li').length })), { roles: 0, cls: '', items: 3 });
  } finally { await f.close(); }
  const e = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(e);
    assert.ok(await e.page.evaluate(() => !!$('#mn').menu('instance')));
  } finally { await e.close(); }
});

// --- button and checkboxradio

test('button: options set in Java reach the widget, Enter and Space activate it, disabling stops clicks, destroy removes the classes', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const o = await f.page.evaluate(() => ({ label: $('#btn').button('option', 'label'), disabled: $('#btn').button('option', 'disabled') }));
    assert.deepEqual(o, { label: 'Relabelled', disabled: false });
    assert.equal((await f.page.locator('#btn').textContent()).trim(), 'Relabelled');
    assert.equal(await f.page.locator('#btn.ui-button.ui-widget').count(), 1);
    await f.page.evaluate(() => { window.__clicks = 0; $('#btn').on('click', () => window.__clicks++); });
    await f.page.locator('#btn').focus();
    await f.page.keyboard.press('Enter');
    await f.page.keyboard.press('Space');
    assert.equal(await f.page.evaluate(() => window.__clicks), 2);
    await f.page.evaluate(() => $('#btn').button('disable'));
    assert.equal(await f.page.locator('#btn').isDisabled(), true);
    await f.page.locator('#btn').click({ force: true });
    assert.equal(await f.page.evaluate(() => window.__clicks), 2);
    await f.page.evaluate(() => $('#btn').button('destroy'));
    assert.equal(await f.page.evaluate(() => ({ cls: $('#btn').attr('class') || '' }).cls), '');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a button created disabled is a disabled button', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#btn').isDisabled(), true);
    assert.equal(await f.page.locator('#btn.ui-state-disabled').count(), 1);
    assert.equal(await f.page.evaluate(() => $('#btn').button('option', 'disabled')), true);
  } finally { await f.close(); }
});

test('checkboxradio: the rendered label is wired to the input, clicking the label and pressing Space toggle it and the widget state follows', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('label[for="chk"].ui-checkboxradio-label').count(), 1);
    assert.equal(await f.page.locator('#chk.ui-checkboxradio').count(), 1);
    await f.page.locator('label[for="chk"]').click();
    assert.equal(await f.page.locator('#chk').isChecked(), true);
    assert.equal(await f.page.locator('label[for="chk"].ui-checkboxradio-checked').count(), 1);
    await f.page.locator('#chk').focus();
    await f.page.keyboard.press('Space');
    assert.equal(await f.page.locator('#chk').isChecked(), false);
    assert.equal(await f.page.locator('label[for="chk"].ui-checkboxradio-checked').count(), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('checkboxradio icon option set in Java reaches the widget; disabling and destroy work', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#chk').checkboxradio('option', 'icon')), 'ui-icon-check');
    await f.page.evaluate(() => $('#chk').checkboxradio('option', 'disabled', true));
    assert.equal(await f.page.locator('#chk').isDisabled(), true);
    await f.page.evaluate(() => $('#chk').checkboxradio('destroy'));
    assert.equal(await f.page.locator('#chk.ui-checkboxradio, label.ui-checkboxradio-label').count(), 0);
  } finally { await f.close(); }
});

// --- tooltip

test('tooltip: hover shows the title text in a role=tooltip, hides the native title meanwhile and restores it on leave', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const tip = f.page.locator('#tip');
    await tip.scrollIntoViewIfNeeded();
    assert.equal(await tip.getAttribute('title'), 'the tooltip text');
    await tip.hover();
    await f.page.waitForSelector('.ui-tooltip');
    assert.equal(await f.page.locator('.ui-tooltip').getAttribute('role'), 'tooltip');
    assert.equal((await f.page.locator('.ui-tooltip-content').textContent()).trim(), 'the tooltip text');
    assert.ok(await tip.getAttribute('aria-describedby'), 'the element is described by the tooltip');
    assert.ok(!(await tip.getAttribute('title')), 'the native title would show a second tooltip');
    await f.page.mouse.move(0, 0);
    await f.page.waitForFunction(() => !document.querySelector('.ui-tooltip'));
    assert.equal(await tip.getAttribute('title'), 'the tooltip text', 'restored on close');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('tooltip with the class option set in Java puts the class on the tooltip, and destroy puts the title back', async () => {
  const f = await openFixture(dir, 'jqueryui-tooltip');
  try {
    assertCleanLoad(f);
    assert.deepEqual(await f.page.evaluate(() => ({ classes: $('#tip2').tooltip('option', 'classes')['ui-tooltip'], track: $('#tip2').tooltip('option', 'track') })), { classes: 'fixture-tip', track: true });
    await f.page.locator('#tip2').hover();
    await f.page.waitForSelector('.ui-tooltip.fixture-tip');
    await f.page.evaluate(() => $('#tip2').tooltip('destroy'));
    assert.equal(await f.page.locator('.ui-tooltip').count(), 0);
    assert.equal(await f.page.locator('#tip2').getAttribute('title'), 'classy tip');
  } finally { await f.close(); }
});

// --- draggable, droppable, resizable, selectable

test('draggable moves with the mouse and fires start, drag and stop; disabling freezes it; destroy removes the handlers', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    await f.page.locator('#drag').scrollIntoViewIfNeeded();
    await f.page.evaluate(() => { window.__ev = []; $('#drag').on('dragstart drag dragstop', (e) => window.__ev.push(e.type)); });
    const move = async (dx, dy) => {
      const b = await f.page.locator('#drag').boundingBox();
      await f.page.mouse.move(b.x + 5, b.y + 5);
      await f.page.mouse.down();
      await f.page.mouse.move(b.x + 5 + dx, b.y + 5 + dy, { steps: 6 });
      await f.page.mouse.up();
    };
    const pos = () => f.page.evaluate(() => $('#drag').position());
    const p0 = await pos();
    await move(60, 20);
    const p1 = await pos();
    assert.ok(Math.abs(p1.left - p0.left - 60) <= 2 && Math.abs(p1.top - p0.top - 20) <= 2, JSON.stringify([p0, p1]));
    const ev = await f.page.evaluate(() => window.__ev);
    assert.equal(ev[0], 'dragstart');
    assert.equal(ev[ev.length - 1], 'dragstop');
    assert.ok(ev.includes('drag'));
    await f.page.evaluate(() => $('#drag').draggable('disable'));
    await move(50, 50);
    assert.deepEqual(await pos(), p1);
    await f.page.evaluate(() => $('#drag').draggable('destroy'));
    assert.equal(await f.page.locator('#drag.ui-draggable').count(), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('resizable grows with the se handle and fires start and stop; destroy removes the handles', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    await f.page.locator('#rsz').evaluate((e) => e.scrollIntoView({ block: 'center' }));
    assert.equal(await f.page.locator('#rsz .ui-resizable-handle').count(), 3, 'default handles are e, s and se');
    await f.page.evaluate(() => { window.__ev = []; $('#rsz').on('resizestart resize resizestop', (e) => window.__ev.push(e.type)); });
    const before = await f.page.evaluate(() => [$('#rsz').width(), $('#rsz').height()]);
    const h = await f.page.locator('#rsz .ui-resizable-se').boundingBox();
    // many small steps: the first move must still be inside the se handle, otherwise the pointer enters the e or s handle first and jQuery UI resizes that axis only
    await f.page.mouse.move(h.x + 3, h.y + 3);
    await f.page.mouse.down();
    await f.page.mouse.move(h.x + 3 + 40, h.y + 3 + 25, { steps: 40 });
    await f.page.mouse.up();
    const after = await f.page.evaluate(() => [$('#rsz').width(), $('#rsz').height()]);
    assert.ok(after[0] >= before[0] + 38 && after[1] >= before[1] + 23, JSON.stringify({ before, after }));
    assert.deepEqual((await f.page.evaluate(() => window.__ev)).filter((v, i, a) => a.indexOf(v) === i), ['resizestart', 'resize', 'resizestop']);
    await f.page.evaluate(() => $('#rsz').resizable('destroy'));
    assert.equal(await f.page.locator('#rsz .ui-resizable-handle').count(), 0);
  } finally { await f.close(); }
});

test('selectable: click selects, ctrl+click extends, a click elsewhere clears; selecting and unselecting events fire', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    await f.page.locator('#sel').scrollIntoViewIfNeeded();
    await f.page.evaluate(() => { window.__ev = []; $('#sel').on('selectableselected selectableunselected selectablestop', (e) => window.__ev.push(e.type)); });
    const items = f.page.locator('#sel li');
    await items.nth(0).click();
    assert.deepEqual(await f.page.$$eval('#sel .ui-selected', (els) => els.map((e) => e.textContent)), ['a']);
    await items.nth(2).click({ modifiers: ['Control'] });
    assert.deepEqual(await f.page.$$eval('#sel .ui-selected', (els) => els.map((e) => e.textContent)), ['a', 'c']);
    await items.nth(1).click();
    assert.deepEqual(await f.page.$$eval('#sel .ui-selected', (els) => els.map((e) => e.textContent)), ['b']);
    const ev = await f.page.evaluate(() => window.__ev);
    assert.ok(ev.includes('selectableselected') && ev.includes('selectableunselected') && ev.includes('selectablestop'), JSON.stringify(ev));
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('droppable accepts a dragged element: active and hover classes while over it, a drop event, and the class change after', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    await f.page.locator('#drop').scrollIntoViewIfNeeded();
    await f.page.evaluate(() => { window.__ev = []; $('#drop').on('dropactivate dropover dropout drop dropdeactivate', (e) => window.__ev.push(e.type)); });
    const drag = await f.page.locator('#drag').boundingBox();
    const drop = await f.page.locator('#drop').boundingBox();
    await f.page.mouse.move(drag.x + 5, drag.y + 5);
    await f.page.mouse.down();
    await f.page.mouse.move(drag.x + 20, drag.y + 20, { steps: 3 });
    assert.equal(await f.page.locator('#drop.ui-droppable-active').count(), 1, 'the target is marked active when a draggable starts');
    await f.page.mouse.move(drop.x + drop.width / 2, drop.y + drop.height / 2, { steps: 8 });
    await f.page.waitForSelector('#drop.ui-droppable-hover');
    await f.page.mouse.up();
    const ev = await f.page.evaluate(() => window.__ev);
    assert.deepEqual(ev.filter((v, i, a) => a.indexOf(v) === i), ['dropactivate', 'dropover', 'drop', 'dropdeactivate']);
    assert.equal(await f.page.locator('#drop.ui-droppable-active, #drop.ui-droppable-hover').count(), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});
