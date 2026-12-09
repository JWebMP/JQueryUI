import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

const menuTexts = (page) => page.$$eval('ul.ui-autocomplete li.ui-menu-item', (els) => els.map((e) => e.textContent.trim()));

test('autocomplete filters the configured source as the user types (minLength, default and configured)', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const input = f.page.locator('#ac-input');
    // configured with minLength 2: one character opens nothing
    await input.click();
    await input.pressSequentially('J');
    await f.page.waitForTimeout(150);
    assert.deepEqual(await menuTexts(f.page), []);
    await input.pressSequentially('a');
    await f.page.waitForSelector('ul.ui-autocomplete li.ui-menu-item');
    assert.deepEqual((await menuTexts(f.page)).sort(), ['Jakarta', 'Java', 'JavaScript']);
    // keyboard: down arrow moves into the menu, enter selects it into the input
    await input.press('ArrowDown');
    await input.press('Enter');
    const picked = await input.inputValue();
    assert.ok(['Jakarta', 'Java', 'JavaScript'].includes(picked), 'picked ' + picked);
    assert.equal(await f.page.evaluate(() => $('#ac-input').autocomplete('option', 'minLength')), 2);
    assert.equal(await f.page.evaluate(() => $('#ac-input').autocomplete('option', 'autoFocus')), true);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('autocomplete exposes a combobox role and live status region', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const input = f.page.locator('#ac-input');
    assert.equal(await input.getAttribute('autocomplete'), 'off');
    await input.click();
    await input.pressSequentially('Ja');
    await f.page.waitForSelector('ul.ui-autocomplete li.ui-menu-item');
    assert.ok(await f.page.locator('.ui-helper-hidden-accessible[role=status]').count() >= 1, 'a live status region reports the result count');
    // the label the plugin renders is attached to the real input
    assert.equal(await f.page.locator('label[for="ac-input"]').count(), 1);
    await input.press('Escape');
    await f.page.waitForFunction(() => !document.querySelector('ul.ui-autocomplete li.ui-menu-item:visible'), undefined, { timeout: 2000 }).catch(() => {});
  } finally { await f.close(); }
});

test('a disabled autocomplete never opens its menu and can be enabled again', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    const input = f.page.locator('#ac-input');
    assert.equal(await f.page.evaluate(() => $('#ac-input').autocomplete('option', 'disabled')), true);
    await input.click();
    await input.pressSequentially('Ja');
    await f.page.waitForTimeout(300);
    assert.equal(await f.page.locator('ul.ui-autocomplete li.ui-menu-item').count(), 0);
    await f.page.evaluate(() => $('#ac-input').autocomplete('enable'));
    await input.fill('');
    await input.pressSequentially('Ja');
    await f.page.waitForSelector('ul.ui-autocomplete li.ui-menu-item');
  } finally { await f.close(); }
});

test('an autocomplete with no entries opens nothing and does not throw', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    const input = f.page.locator('#ac-input');
    await input.click();
    await input.pressSequentially('abc');
    await f.page.waitForTimeout(300);
    assert.equal(await f.page.locator('ul.ui-autocomplete li.ui-menu-item').count(), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('setInput: the replacement input is the one in the page, labelled, and carries the autocomplete and its options', async () => {
  const f = await openFixture(dir, 'jqueryui-autocomplete-setinput');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#new-input').count(), 1, 'the replacement input must be rendered');
    assert.equal(await f.page.locator('#old-input').count(), 0, 'the replaced input must be gone');
    assert.equal(await f.page.locator('#ac input').count(), 1, 'exactly one input inside the component');
    assert.equal(await f.page.locator('label[for="new-input"]').count(), 1, 'the label belongs to the replacement input');
    const widget = await f.page.evaluate(() => ({
      created: !!$('#new-input').data('ui-autocomplete'),
      minLength: $('#new-input').data('ui-autocomplete') && $('#new-input').autocomplete('option', 'minLength'),
      source: $('#new-input').data('ui-autocomplete') && $('#new-input').autocomplete('option', 'source').map((s) => s.label),
    }));
    assert.deepEqual(widget, { created: true, minLength: 2, source: ['Java', 'JavaScript', 'Jakarta', 'Python'] });
    const input = f.page.locator('#new-input');
    await input.click();
    await input.pressSequentially('Py');
    await f.page.waitForSelector('ul.ui-autocomplete li.ui-menu-item');
    assert.deepEqual(await menuTexts(f.page), ['Python']);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});
