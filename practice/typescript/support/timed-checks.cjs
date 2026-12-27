const { writeFileSync } = require("node:fs");
const { before, after } = require("node:test");

let start;
before(() => { start = process.hrtime.bigint(); });
after(() => {
  const elapsed = process.hrtime.bigint() - start;
  writeFileSync(process.env.OSR_CHECK_TIMING_FILE, elapsed.toString());
});

require("./checks.cjs");
