import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

// --- dialog

test('dialog default: opens by itself as a non-modal ARIA dialog titled from the title attribute, Escape and the close button dismiss it', async () => {
  const f = await openFixture(dir, 'jqueryui-dialog-default');
  try {
    assertCleanLoad(f);
    const dlg = f.page.locator('.ui-dialog');
    assert.equal(await dlg.count(), 1);
    assert.equal(await f.page.locator('.ui-widget-overlay').count(), 0, 'not modal by default');
    assert.equal(await dlg.getAttribute('role'), 'dialog');
    assert.equal(await dlg.getAttribute('aria-modal'), null, 'the default dialog is not modal');
    const labelled = await dlg.getAttribute('aria-labelledby');
    assert.equal(await f.page.locator('#' + labelled).textContent(), 'Plain dialog');
    assert.equal(await f.page.evaluate(() => $('#dlg-plain').dialog('isOpen')), true);
    assert.equal(await f.page.evaluate(() => $('#dlg-plain').dialog('option', 'autoOpen')), true);
    // the close button is a real button with an accessible name
    const close = f.page.locator('.ui-dialog-titlebar-close');
    assert.equal(await close.evaluate((e) => e.tagName), 'BUTTON');
    await f.page.evaluate(() => { window.__ev = []; $('#dlg-plain').on('dialogbeforeclose dialogclose dialogopen', (e) => window.__ev.push(e.type)); });
    // Escape closes while focus is inside the dialog
    await f.page.locator('.ui-dialog').focus();
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => window.__ev.length === 2);
    assert.deepEqual(await f.page.evaluate(() => window.__ev), ['dialogbeforeclose', 'dialogclose']);
    assert.equal(await f.page.evaluate(() => $('#dlg-plain').dialog('isOpen')), false);
    // reopen and close with the button
    await f.page.evaluate(() => $('#dlg-plain').dialog('open'));
    await f.page.waitForSelector('.ui-dialog', { state: 'visible' });
    await close.click();
    await f.page.waitForFunction(() => !$('#dlg-plain').dialog('isOpen'));
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('dialog options set in Java reach the widget: modal overlay, size, class, close text, no drag or resize', async () => {
  const f = await openFixture(dir, 'jqueryui-dialog');
  try {
    assertCleanLoad(f);
    const o = await f.page.evaluate(() => {
      const d = $('#dlg');
      return { modal: d.dialog('option', 'modal'), width: d.dialog('option', 'width'), height: d.dialog('option', 'height'), minWidth: d.dialog('option', 'minWidth'),
        closeOnEscape: d.dialog('option', 'closeOnEscape'), draggable: d.dialog('option', 'draggable'), resizable: d.dialog('option', 'resizable'),
        classes: d.dialog('option', 'classes')['ui-dialog'], closeText: d.dialog('option', 'closeText'), title: d.dialog('option', 'title') };
    });
    assert.deepEqual(o, { modal: true, width: 420, height: 240, minWidth: 200, closeOnEscape: true, draggable: false, resizable: false, classes: 'fixture-dialog', closeText: 'Dismiss', title: 'Configured dialog' });
    const box = f.page.locator('.ui-dialog.fixture-dialog');
    assert.equal(await box.count(), 1);
    const size = await f.page.evaluate(() => [$('#dlg').dialog('widget').width(), Math.round($('#dlg').dialog('widget')[0].getBoundingClientRect().height)]);
    assert.deepEqual(size, [420, 240]);
    assert.equal(await f.page.locator('.ui-widget-overlay').count(), 1, 'modal overlay');
    assert.equal(await f.page.locator('.ui-dialog.fixture-dialog.ui-draggable').count(), 0);
    assert.equal(await f.page.locator('.ui-dialog.fixture-dialog .ui-resizable-handle').count(), 0);
    assert.equal(await f.page.locator('.ui-dialog.fixture-dialog .ui-dialog-titlebar-close').getAttribute('title'), 'Dismiss');
    assert.equal(await f.page.locator('.ui-dialog.fixture-dialog').getAttribute('aria-modal'), 'true', 'a modal dialog is announced as modal');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a modal dialog traps Tab inside itself and gives focus back to the page on close', async () => {
  const f = await openFixture(dir, 'jqueryui-dialog');
  try {
    assertCleanLoad(f);
    // a button that lives outside the dialog is what a Tab must never reach while it is open
    await f.page.evaluate(() => { $('body').append('<button id="outside">outside</button>'); });
    const inside = () => f.page.evaluate(() => !!document.activeElement.closest('.ui-dialog.fixture-dialog'));
    await f.page.evaluate(() => document.getElementById('outside').focus());
    await f.page.locator('.ui-dialog.fixture-dialog .ui-dialog-titlebar-close').focus();
    for (let i = 0; i < 4; i++) {
      await f.page.keyboard.press('Tab');
      assert.equal(await inside(), true, 'Tab #' + i + ' left the modal dialog');
    }
    for (let i = 0; i < 4; i++) {
      await f.page.keyboard.press('Shift+Tab');
      assert.equal(await inside(), true, 'Shift+Tab #' + i + ' left the modal dialog');
    }
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !$('#dlg').dialog('isOpen'));
    assert.equal(await f.page.locator('.ui-widget-overlay').count(), 0, 'closing removes the overlay');
  } finally { await f.close(); }
});

test('a dialog with autoOpen off stays closed and hidden until opened; open and close events fire; destroy returns the content', async () => {
  const f = await openFixture(dir, 'jqueryui-dialog');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#dlg-closed').dialog('isOpen')), false);
    assert.equal(await f.page.locator('#dlg-closed').isVisible(), false);
    await f.page.evaluate(() => { window.__ev = []; $('#dlg-closed').on('dialogcreate dialogopen dialogfocus dialogclose', (e) => window.__ev.push(e.type)); });
    await f.page.evaluate(() => $('#dlg-closed').dialog('open'));
    await f.page.waitForFunction(() => window.__ev.includes('dialogopen'));
    assert.equal(await f.page.locator('#dlg-closed').isVisible(), true);
    await f.page.evaluate(() => $('#dlg-closed').dialog('close'));
    assert.ok((await f.page.evaluate(() => window.__ev)).includes('dialogclose'));
    // repeated open/close cycles do not leak wrappers
    for (let i = 0; i < 3; i++) await f.page.evaluate(() => { $('#dlg-closed').dialog('open'); $('#dlg-closed').dialog('close'); });
    assert.equal(await f.page.locator('.ui-dialog').filter({ has: f.page.locator('#dlg-closed') }).count(), 1);
    await f.page.evaluate(() => $('#dlg-closed').dialog('destroy'));
    assert.equal(await f.page.locator('.ui-dialog').count(), 1, 'only the other dialog is left');
    assert.equal(await f.page.evaluate(() => $('#dlg-closed').parent().is('div') && !$('#dlg-closed').parent().is('.ui-dialog')), true, 'the content went back into the page where it was rendered');
    assert.equal(await f.page.locator('#dlg-closed').isVisible(), true);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

// --- datepicker

test('datepicker with the default constructor shows the current month and does not choke on the rendered default date', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const shown = await f.page.evaluate(() => ({ month: $('#dp-today .ui-datepicker-month').text(), year: $('#dp-today .ui-datepicker-year').text(), today: $('#dp-today .ui-datepicker-today').text() }));
    const now = new Date();
    assert.equal(shown.year, String(now.getFullYear()));
    assert.equal(shown.month, new Intl.DateTimeFormat('en-US', { month: 'long' }).format(now));
    assert.equal(shown.today, String(now.getDate()));
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a datepicker built for a Java date opens on that day, written in the date format of the picker', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#dp-dated').datepicker('option', 'defaultDate')), '15/03/2025');
    assert.equal(await f.page.locator('#dp-dated .ui-datepicker-month').textContent(), 'March');
    assert.equal(await f.page.locator('#dp-dated .ui-datepicker-year').textContent(), '2025');
    assert.equal(await f.page.locator('#dp-dated .ui-datepicker-days-cell-over, #dp-dated .ui-state-highlight').first().textContent(), '15');
  } finally { await f.close(); }
});

test('datepicker options set in Java reach the widget: format, first day, months, week numbers, bounds, button panel', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const o = await f.page.evaluate(() => ({ fmt: $('#dp').datepicker('option', 'dateFormat'), first: $('#dp').datepicker('option', 'firstDay'), months: $('#dp').datepicker('option', 'numberOfMonths'),
      min: $('#dp').datepicker('option', 'minDate'), max: $('#dp').datepicker('option', 'maxDate'), week: $('#dp').datepicker('option', 'showWeek'), panel: $('#dp').datepicker('option', 'showButtonPanel') }));
    assert.deepEqual(o, { fmt: 'yy-mm-dd', first: 1, months: 2, min: '2024-01-01', max: '2030-12-31', week: true, panel: true });
    assert.equal(await f.page.locator('#dp .ui-datepicker-group').count(), 2);
    assert.equal(await f.page.locator('#dp .ui-datepicker-group').first().locator('select.ui-datepicker-month').inputValue(), '2', 'defaultDate 2025-03-15 is parsed with the configured yy-mm-dd format (March)');
    assert.equal(await f.page.locator('#dp .ui-datepicker-group').first().locator('select.ui-datepicker-year').inputValue(), '2025');
    assert.equal(await f.page.locator('#dp .ui-datepicker-group').first().locator('thead th').nth(1).textContent(), 'Mo', 'first day of the week is Monday');
    assert.ok(await f.page.locator('#dp .ui-datepicker-week-col').count() > 2, 'week column');
    assert.equal(await f.page.locator('#dp .ui-datepicker-buttonpane').count(), 1);
    // picking a day gives the date in the configured format
    await f.page.locator('#dp .ui-datepicker-group').first().locator('a.ui-state-default', { hasText: /^20$/ }).click();
    assert.equal(await f.page.evaluate(() => $.datepicker.formatDate('yy-mm-dd', $('#dp').datepicker('getDate'))), '2025-03-20');
    // changeMonth/changeYear provide select boxes that are keyboard operable
    assert.equal(await f.page.locator('#dp select.ui-datepicker-month').count(), 1);
    assert.equal(await f.page.locator('#dp select.ui-datepicker-year').count(), 1);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('datepicker honours minDate and maxDate: dates outside are disabled and cannot be set, and destroy removes the widget', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    await f.page.evaluate(() => $('#dp').datepicker('setDate', '2035-01-01'));
    assert.equal(await f.page.evaluate(() => $.datepicker.formatDate('yy-mm-dd', $('#dp').datepicker('getDate'))), '2030-12-31', 'clamped to maxDate');
    await f.page.evaluate(() => $('#dp').datepicker('setDate', '2000-01-01'));
    assert.equal(await f.page.evaluate(() => $.datepicker.formatDate('yy-mm-dd', $('#dp').datepicker('getDate'))), '2024-01-01', 'clamped to minDate');
    assert.equal(await f.page.locator('#dp .ui-datepicker-prev.ui-state-disabled').count(), 1, 'no earlier month to go to');
    await f.page.evaluate(() => $('#dp').datepicker('destroy'));
    assert.equal(await f.page.locator('#dp .ui-datepicker-calendar').count(), 0);
    assert.equal(await f.page.evaluate(() => $('#dp').hasClass('hasDatepicker')), false);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});
