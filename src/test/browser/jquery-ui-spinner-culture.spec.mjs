import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;

test.after(closeBrowser);

/*
 * JQUISpinnerOptions.setNumberFormat / setCulture (and JQUISpinner.addGlobalization with a GlobalizeCultures value) render the options that jQuery UI's
 * spinner hands to the Globalize 0.x API (Globalize.format / Globalize.parseFloat). The globalize plugin registers Globalize 1.x (runtime only), which has
 * neither: the options reach the widget but the first parse or format throws. That needs a design decision (ship a 0.x compatible adapter, or drop the
 * options), so this spec pins the observable behaviour instead of hiding it.
 */
test('known limitation: a spinner with numberFormat/culture reaches the widget, but Globalize 1.x has no format()/parseFloat() so using it throws', async () => {
  const f = await openFixture(dir, 'jqueryui-spinner-culture');
  try {
    assertCleanLoad(f);
    const r = await f.page.evaluate(() => {
      const out = {
        numberFormat: $('#spn-culture').spinner('option', 'numberFormat'),
        culture: $('#spn-culture').spinner('option', 'culture'),
        globalize: typeof Globalize,
        format: typeof Globalize.format,
        parseFloat: typeof Globalize.parseFloat,
      };
      try { $('#spn-culture').spinner('value', 1234.5); out.value = $('#spn-culture').val(); } catch (e) { out.error = e.message; }
      return out;
    });
    assert.deepEqual(r, {
      numberFormat: 'n', culture: 'fr', globalize: 'function', format: 'undefined', parseFloat: 'undefined',
      error: 'Globalize.format is not a function',
    });
  } finally { await f.close(); }
});
