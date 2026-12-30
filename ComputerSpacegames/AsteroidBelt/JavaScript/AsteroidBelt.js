let Q = 0;
async function main() {
  console.log("ASTEROID BELT");
  let S = 0;
  for (let G = 1; G <= 10; G++) {
    // line 40
    console.clear();
    // line 50
    let A = Math.floor(Math.random() * 18) + 1;
    // line 60
    let D = Math.floor(Math.random() * 12) + 1;
    // line 70
    let N = Math.floor(Math.random() * 9) + 1;
    // line 80
    for (let I = 1; I <= D; I++) {
      // line 90
      console.log();
      // line 100
    }
    // line 110
    for (let I = 1; I <= N; I++) {
      // line 120
      if (!(I !== 1 && I !== 4 && I !== 7)) {
        // line 130
        console.log();
        // line 140
        process.stdout.write(String(" ".repeat(Math.max(0, A - 1))));
      }
      // line 150
      process.stdout.write("*");
      // line 160
    }
    // line 170
    console.log();
    // line 180
    var exit_to_240 = false;
    while (true) {
      var exit_to_180 = false;
      exit_to_240 = false;
      for (let I = 1; I <= 10; I++) {
        // line 185
        let I$ = await readKey();
        // line 186
        if (I$ === "") {
          exit_to_180 = true;
          break;
        }
        // line 190
        Q = I$.charCodeAt(0) - 48;
        // line 200
        if (Q !== 0) {
          exit_to_240 = true;
          break;
        }
        // line 210
      }
      if (!exit_to_180) {
        break;
      }
    }
    if (!exit_to_240) {
      // line 220
      console.log("CRASHED INTO AN ASTEROID");
      // line 230
    } else {
      if (!(Q !== N)) {
        // line 250
        console.log("YOU DESTROYED IT");
        // line 260
        S = S + 1;
      }
      // line 270
      if (Q < N) {
        console.log("NOT STRONG ENOUGH");
      }
      // line 280
      if (Q > N) {
        console.log("TOO STRONG");
      }
    }
    // line 290
    await new Promise(resolve => setTimeout(resolve, 1000));
    // line 310
  }
  console.log(["YOU HIT ", S, " OUT OF 10"].join(""));
  process.exit();
}

// Characters typed and not yet read by the program.
let _typed = "";
let _listening = false;
let _inputEnded = false;
let _lineWaiting = null;
let _nextIdleRead = 0;

// Starts listening to the keyboard, and sets how it gives what is typed: each key as it is pressed, not shown (for readKey), or a whole line at Enter (for readLine).
function _listen(eachKey) {
  if (!_listening) {
    _listening = true;
    process.stdin.setEncoding("utf8");
    process.stdin.on("data", function (text) {
      // Ctrl+C ends the program; Node no longer does that itself while each key is given as it is pressed.
      if (process.stdin.isRaw && text.indexOf("\u0003") >= 0) {
        process.exit();
      }
      _typed += text;
      _giveLine();
    });
    process.stdin.on("end", function () {
      _inputEnded = true;
      _giveLine();
    });
  }
  if (process.stdin.isTTY && process.stdin.isRaw !== eachKey) {
    process.stdin.setRawMode(eachKey);
    // Keys pressed while the other way was set are not part of what is read now.
    _typed = "";
  }
}

// Gives a waiting readLine its line once a whole one is typed, or the input has ended.
function _giveLine() {
  const end = _typed.indexOf("\n");
  if (_lineWaiting === null || (end < 0 && !_inputEnded)) {
    return;
  }
  const line = end < 0 ? _typed : _typed.slice(0, end);
  _typed = end < 0 ? "" : _typed.slice(end + 1);
  const give = _lineWaiting;
  _lineWaiting = null;
  give(line.replace(/\r$/, ""));
}

// Gives the next line typed, without its line end; "" when the input has ended. Text given is shown first.
function readLine(text) {
  if (text !== undefined) {
    process.stdout.write(String(text));
  }
  _listen(false);
  return new Promise(function (resolve) {
    _lineWaiting = resolve;
    _giveLine();
  });
}

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average (a timer can overrun, so later reads make up for it), so a loop that polls 3000 times gives about 3 seconds to press one.
function readKey() {
  _listen(true);
  return new Promise(function (resolve) {
    const give = function () {
      const key = _typed.slice(0, 1);
      _typed = _typed.slice(1);
      resolve(key);
    };
    if (_typed.length > 0) {
      give();
      return;
    }
    const now = Date.now();
    _nextIdleRead = Math.max(_nextIdleRead, now - 20) + 1;
    if (_nextIdleRead - now >= 1) {
      setTimeout(give, _nextIdleRead - now);
    } else {
      setImmediate(give);
    }
  });
}

// Runs the program, then stops listening to the keyboard so that Node can end.
main().finally(function () {
  if (_listening) {
    process.stdin.pause();
  }
});