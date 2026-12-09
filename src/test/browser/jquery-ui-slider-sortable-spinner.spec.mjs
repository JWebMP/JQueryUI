import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

// --- slider

test('slider default: 0..100, one focusable handle, arrow, page and home/end keys move it by the right amounts', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const o = await f.page.evaluate(() => ({ min: $('#sld').slider('option', 'min'), max: $('#sld').slider('option', 'max'), step: $('#sld').slider('option', 'step'), value: $('#sld').slider('value'), orientation: $('#sld').slider('option', 'orientation') }));
    assert.deepEqual(o, { min: 0, max: 100, step: 1, value: 0, orientation: 'horizontal' });
    const handle = f.page.locator('#sld .ui-slider-handle');
    assert.equal(await handle.count(), 1);
    assert.equal(await handle.getAttribute('tabindex'), '0', 'the handle is keyboard reachable');
    await handle.focus();
    await f.page.keyboard.press('ArrowRight');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 1);
    await f.page.keyboard.press('PageUp');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 21, 'a page is a fifth of the range');
    await f.page.keyboard.press('End');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 100);
    await f.page.keyboard.press('ArrowRight');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 100, 'cannot pass max');
    await f.page.keyboard.press('Home');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 0);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('slider options set in Java reach the widget; start, slide, change and stop events carry the values', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const o = await f.page.evaluate(() => ({ min: $('#sld').slider('option', 'min'), max: $('#sld').slider('option', 'max'), step: $('#sld').slider('option', 'step'), value: $('#sld').slider('value'), range: $('#sld').slider('option', 'range') }));
    assert.deepEqual(o, { min: 10, max: 50, step: 5, value: 25, range: 'min' });
    assert.equal(await f.page.locator('#sld .ui-slider-range-min').count(), 1, 'a min range fills from the left');
    await f.page.evaluate(() => { window.__ev = []; $('#sld').on('slidestart slide slidechange slidestop', (e, ui) => window.__ev.push([e.type, ui.value])); });
    await f.page.locator('#sld .ui-slider-handle').focus();
    await f.page.keyboard.press('ArrowRight');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 30, 'one step of 5');
    // start reports the value the handle left, the others the value it reached
    assert.deepEqual((await f.page.evaluate(() => window.__ev)).sort((a, b) => a[0].localeCompare(b[0])), [['slide', 30], ['slidechange', 30], ['slidestart', 25], ['slidestop', 30]]);
    await f.page.keyboard.press('Home');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 10);
    // dragging with the mouse snaps to the step
    const box = await f.page.locator('#sld').boundingBox();
    await f.page.mouse.click(box.x + box.width * 0.5, box.y + box.height / 2);
    const clicked = await f.page.evaluate(() => $('#sld').slider('value'));
    assert.equal(clicked % 5, 0, 'a click lands on a step: ' + clicked);
    assert.ok(clicked >= 25 && clicked <= 35, 'the middle of 10..50 is about 30: ' + clicked);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a range slider is created with two handles, a filled range between them and the configured values', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const info = await f.page.evaluate(() => ({ range: $('#sld-range').slider('option', 'range'), values: $('#sld-range').slider('values'), handles: $('#sld-range .ui-slider-handle').length,
      rangeEls: $('#sld-range .ui-slider-range').length, left: $('#sld-range .ui-slider-range')[0].style.left, width: $('#sld-range .ui-slider-range')[0].style.width }));
    assert.deepEqual(info, { range: true, values: [20, 70], handles: 2, rangeEls: 1, left: '20%', width: '50%' });
    await f.page.locator('#sld-range .ui-slider-handle').nth(0).focus();
    await f.page.keyboard.press('End'); // the first handle cannot cross the second
    assert.deepEqual(await f.page.evaluate(() => $('#sld-range').slider('values')), [70, 70]);
  } finally { await f.close(); }
});

test('vertical orientation: arrow up raises the value and the class is applied', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#sld-vertical.ui-slider-vertical').count(), 1);
    await f.page.locator('#sld-vertical .ui-slider-handle').focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await f.page.evaluate(() => $('#sld-vertical').slider('value')), 31);
  } finally { await f.close(); }
});

test('a disabled slider ignores the keyboard and the mouse; enabling and destroy work', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#sld.ui-slider-disabled.ui-state-disabled').count(), 1);
    await f.page.locator('#sld .ui-slider-handle').focus();
    await f.page.keyboard.press('ArrowRight');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 10);
    await f.page.evaluate(() => $('#sld').slider('enable'));
    await f.page.keyboard.press('ArrowRight');
    assert.equal(await f.page.evaluate(() => $('#sld').slider('value')), 11);
    await f.page.evaluate(() => $('#sld').slider('destroy'));
    assert.deepEqual(await f.page.evaluate(() => ({ handles: $('#sld .ui-slider-handle').length, cls: $('#sld').attr('class') || '' })), { handles: 0, cls: '' });
  } finally { await f.close(); }
});

test('a slider whose min is above its max and whose value is out of range is created without an error and holds a finite value', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    const v = await f.page.evaluate(() => $('#sld').slider('value'));
    assert.ok(Number.isFinite(v), 'value ' + v);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

// --- progressbar

test('progressbar: role and aria values, width follows value/max, change and complete events, clamping', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    const bar = f.page.locator('#pb');
    assert.equal(await bar.getAttribute('role'), 'progressbar');
    assert.deepEqual(await bar.evaluate((e) => [e.getAttribute('aria-valuemin'), e.getAttribute('aria-valuemax'), e.getAttribute('aria-valuenow')]), ['0', '200', '50']);
    assert.equal(await f.page.evaluate(() => $('#pb .ui-progressbar-value')[0].style.width), '25%');
    await f.page.evaluate(() => { window.__ev = []; $('#pb').on('progressbarchange progressbarcomplete', (e) => window.__ev.push(e.type)); $('#pb').progressbar('value', 500); });
    assert.equal(await f.page.evaluate(() => $('#pb').progressbar('value')), 200, 'clamped to max');
    assert.deepEqual(await f.page.evaluate(() => window.__ev), ['progressbarchange', 'progressbarcomplete']);
    assert.equal(await f.page.locator('#pb .ui-progressbar-complete').count(), 1);
    await f.page.evaluate(() => $('#pb').progressbar('value', -20));
    assert.equal(await f.page.evaluate(() => $('#pb').progressbar('value')), 0, 'clamped to 0');
    // an indeterminate bar has no value
    await f.page.evaluate(() => $('#pb').progressbar('value', false));
    assert.equal(await f.page.locator('#pb.ui-progressbar-indeterminate').count(), 1);
    assert.equal(await f.page.locator('#pb').getAttribute('aria-valuenow'), null);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('progressbar given a value beyond its max starts complete; a disabled one carries the disabled classes', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => $('#pb').progressbar('value')), 100);
    assert.equal(await f.page.locator('#pb .ui-progressbar-complete').count(), 1);
  } finally { await f.close(); }
  const d = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(d);
    assert.equal(await d.page.evaluate(() => $('#pb').progressbar('option', 'disabled')), true);
    assert.equal(await d.page.locator('#pb.ui-state-disabled').count(), 1);
  } finally { await d.close(); }
});

// --- sortable

const dragItem = async (page, from, to) => {
  await page.locator('#srt').scrollIntoViewIfNeeded();
  const a = await page.locator('#srt li').nth(from).boundingBox();
  const b = await page.locator('#srt li').nth(to).boundingBox();
  await page.mouse.move(a.x + a.width / 2, a.y + a.height / 2);
  await page.mouse.down();
  const targetY = to > from ? b.y + b.height - 2 : b.y + 2;
  for (let i = 1; i <= 8; i++) await page.mouse.move(a.x + a.width / 2, a.y + a.height / 2 + (targetY - (a.y + a.height / 2)) * i / 8);
  await page.mouse.up();
};
const order = (page) => page.$$eval('#srt li', (els) => els.map((e) => e.textContent.trim()));

test('sortable default: dragging an item reorders the list and the update, sort and stop events fire', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    assert.deepEqual(await order(f.page), ['A', 'B', 'C']);
    await f.page.evaluate(() => { window.__ev = []; $('#srt').on('sortstart sortupdate sortstop sortchange', (e) => window.__ev.push(e.type)); });
    await dragItem(f.page, 0, 2);
    await f.page.waitForFunction(() => window.__ev.includes('sortstop'));
    assert.deepEqual(await order(f.page), ['B', 'C', 'A']);
    const ev = await f.page.evaluate(() => window.__ev);
    assert.equal(ev[0], 'sortstart');
    assert.ok(ev.includes('sortupdate') && ev.indexOf('sortupdate') < ev.indexOf('sortstop'), JSON.stringify(ev));
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('sortable options set in Java reach the widget (delay, distance, opacity, placeholder) and the placeholder appears while dragging', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.deepEqual(await f.page.evaluate(() => ['delay', 'distance', 'opacity', 'placeholder'].map((k) => $('#srt').sortable('option', k))), [0, 1, 0.5, 'ui-state-highlight']);
    await f.page.locator('#srt').scrollIntoViewIfNeeded();
    const a = await f.page.locator('#srt li').nth(0).boundingBox();
    await f.page.mouse.move(a.x + 10, a.y + 5);
    await f.page.mouse.down();
    await f.page.mouse.move(a.x + 10, a.y + 40, { steps: 5 });
    assert.equal(await f.page.locator('#srt .ui-state-highlight').count(), 1, 'placeholder class while dragging');
    assert.equal(await f.page.evaluate(() => $('#srt .ui-sortable-helper').css('opacity')), '0.5');
    await f.page.mouse.up();
    assert.equal(await f.page.locator('#srt .ui-state-highlight').count(), 0);
  } finally { await f.close(); }
});

test('a disabled sortable does not reorder; enabling it brings the drag back; destroy removes the classes', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    await dragItem(f.page, 0, 2);
    assert.deepEqual(await order(f.page), ['A', 'B', 'C']);
    await f.page.evaluate(() => $('#srt').sortable('enable'));
    await dragItem(f.page, 0, 2);
    assert.deepEqual(await order(f.page), ['B', 'C', 'A']);
    await f.page.evaluate(() => $('#srt').sortable('destroy'));
    assert.equal(await f.page.locator('#srt.ui-sortable, #srt .ui-sortable-handle').count(), 0);
    await dragItem(f.page, 0, 2);
    assert.deepEqual(await order(f.page), ['B', 'C', 'A'], 'a destroyed sortable does not move items');
  } finally { await f.close(); }
});

test('an empty sortable is created without an error and sorts items added later after a refresh', async () => {
  const f = await openFixture(dir, 'jqueryui-empty');
  try {
    assertCleanLoad(f);
    assert.ok(await f.page.evaluate(() => !!$('#srt').sortable('instance')));
    await f.page.evaluate(() => { $('#srt').append('<li>X</li><li>Y</li>').sortable('refresh'); });
    await dragItem(f.page, 0, 1);
    assert.deepEqual(await order(f.page), ['Y', 'X']);
  } finally { await f.close(); }
});

// --- spinner

test('spinner default: ARIA spinbutton, arrow keys and page keys step the value, label points at the real input', async () => {
  const f = await openFixture(dir, 'jqueryui-defaults');
  try {
    assertCleanLoad(f);
    const input = f.page.locator('#spn');
    assert.equal(await input.getAttribute('role'), 'spinbutton');
    assert.equal(await f.page.locator('label[for="spn"]').count(), 1, 'the label rendered with the spinner belongs to its input, whatever id the input got later');
    await input.focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await input.inputValue(), '1');
    await f.page.keyboard.press('ArrowUp');
    await f.page.keyboard.press('ArrowDown');
    assert.equal(await input.inputValue(), '1');
    await f.page.keyboard.press('PageUp');
    assert.equal(await input.inputValue(), '11', 'a page is ten steps');
    assert.equal(await input.getAttribute('aria-valuenow'), '11');
    // text that is not a number is kept as typed, reports no value and no aria value
    await input.fill('abc');
    await input.press('Tab');
    assert.equal(await f.page.evaluate(() => $('#spn').spinner('value')), null);
    assert.equal(await input.getAttribute('aria-valuenow'), null);
    // stepping from it starts again from zero
    await input.focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await input.inputValue(), '1');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('spinner options set in Java: min, max and step clamp the value, a decimal step keeps its decimals, events fire', async () => {
  const f = await openFixture(dir, 'jqueryui-configured');
  try {
    assertCleanLoad(f);
    assert.deepEqual(await f.page.evaluate(() => ['min', 'max', 'step'].map((k) => $('#spn').spinner('option', k))), [0, 20, 2]);
    assert.equal(await f.page.evaluate(() => $('#spn-dec').spinner('option', 'step')), 0.5);
    await f.page.evaluate(() => { window.__ev = []; $('#spn').on('spinstart spin spinchange spinstop', (e, ui) => window.__ev.push([e.type, ui.value])); });
    const input = f.page.locator('#spn');
    await input.focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await input.inputValue(), '2');
    const spun = (await f.page.evaluate(() => window.__ev)).map((e) => e[0]);
    assert.deepEqual(spun.filter((t) => t !== 'spinchange'), ['spinstart', 'spin', 'spinstop'], JSON.stringify(spun));
    await input.fill('99');
    await input.press('Tab');
    assert.equal(await f.page.evaluate(() => $('#spn').spinner('isValid')), false, 'a typed value above max is reported invalid');
    await input.focus();
    await f.page.keyboard.press('ArrowDown');
    assert.equal(await input.inputValue(), '20', 'stepping from it lands inside the bounds (max)');
    await input.fill('-5');
    await input.press('Tab');
    await input.focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await input.inputValue(), '0', 'and min');
    const dec = f.page.locator('#spn-dec');
    await dec.focus();
    await f.page.keyboard.press('ArrowUp');
    await f.page.keyboard.press('ArrowUp');
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await dec.inputValue(), '1.5');
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('a disabled spinner ignores the keyboard and is read only; enabling brings it back', async () => {
  const f = await openFixture(dir, 'jqueryui-disabled');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#spn').isDisabled(), true);
    assert.equal(await f.page.evaluate(() => $('#spn').spinner('option', 'disabled')), true);
    await f.page.evaluate(() => $('#spn').spinner('enable'));
    assert.equal(await f.page.locator('#spn').isDisabled(), false);
    await f.page.locator('#spn').focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await f.page.locator('#spn').inputValue(), '1');
  } finally { await f.close(); }
});

test('setInput on a spinner moves the widget and its options to the replacement input and keeps one label for it', async () => {
  const f = await openFixture(dir, 'jqueryui-spinner-setinput');
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.locator('#old-spinner').count(), 0);
    assert.equal(await f.page.locator('#new-spinner').count(), 1);
    assert.equal(await f.page.locator('label[for="new-spinner"]').count(), 1);
    assert.deepEqual(await f.page.evaluate(() => ({ max: $('#new-spinner').spinner('option', 'max'), step: $('#new-spinner').spinner('option', 'step') })), { max: 9, step: 3 });
    await f.page.locator('#new-spinner').focus();
    await f.page.keyboard.press('ArrowUp');
    assert.equal(await f.page.locator('#new-spinner').inputValue(), '3');
  } finally { await f.close(); }
});
