async function main()
{
    console.clear();
    console.log("ALIEN SNIPERS");
    console.log();
    console.log("DIFFICULTY (1-10)");
    let D: number = 0;
    while (true)
    {
        {
            D = Number(await readLine());
        }
        if (!(D < 1 || D > 10))
        {
            break;
        }
    }
    let S: number = 0;
    let I_str: string = "";
    for (let G = 1; G <= 10; G++)
    {
        let RANGES: number = 26 - D;
        let L_str: string = String.fromCharCode(65 + Math.floor(Math.random() * (RANGES)));
        let N: number = (Math.floor(Math.random() * ((D) - (1) + 1)) + (1));
        let ANSWER_str: string = String.fromCharCode((L_str).charCodeAt(0) + (N));
        console.clear();
        console.log();
        console.log(L_str, N);
        let exit_to_190: boolean = false;
        for (let I = 1; I <= 10000 + D * 5; I++)
        {
            I_str = await readKey();
            if (I_str !== "")
            {
                exit_to_190 = true;
                break;
            }
        }
        if (exit_to_190)
        {
            if (I_str === ANSWER_str)
            {
                S = S + 1;
            }
        }
    }
    console.log("YOU HIT ", S, "/10");
    process.exit();
}

declare const process: any;

// Characters typed and not yet read by the program.
let _typed: string = "";
let _listening: boolean = false;
let _inputEnded: boolean = false;
let _lineWaiting: ((value: string) => void) | null = null;
let _nextIdleRead: number = 0;

// Starts listening to the keyboard, and sets how it gives what is typed: each key as it is pressed, not shown (for readKey), or a whole line at Enter (for readLine).
function _listen(eachKey: boolean): void
{
    if (!_listening)
    {
        _listening = true;
        process.stdin.setEncoding("utf8");
        process.stdin.on("data", function (text: string)
        {
            // Ctrl+C ends the program; Node no longer does that itself while each key is given as it is pressed.
            if (process.stdin.isRaw && text.indexOf("\u0003") >= 0)
            {
                process.exit();
            }
            _typed += text;
            _giveLine();
        });
        process.stdin.on("end", function ()
        {
            _inputEnded = true;
            _giveLine();
        });
    }
    if (process.stdin.isTTY && process.stdin.isRaw !== eachKey)
    {
        process.stdin.setRawMode(eachKey);
        // Keys pressed while the other way was set are not part of what is read now.
        _typed = "";
    }
}

// Gives a waiting readLine its line once a whole one is typed, or the input has ended.
function _giveLine(): void
{
    const end: number = _typed.indexOf("\n");
    if (_lineWaiting === null || (end < 0 && !_inputEnded))
    {
        return;
    }
    const line: string = end < 0 ? _typed : _typed.slice(0, end);
    _typed = end < 0 ? "" : _typed.slice(end + 1);
    const give: (value: string) => void = _lineWaiting;
    _lineWaiting = null;
    give(line.replace(/\r$/, ""));
}

// Gives the next line typed, without its line end; "" when the input has ended. Text given is shown first.
function readLine(text?: unknown): Promise<string>
{
    if (text !== undefined)
    {
        process.stdout.write(String(text));
    }
    _listen(false);
    return new Promise<string>(function (resolve)
    {
        _lineWaiting = resolve;
        _giveLine();
    });
}

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average (a timer can overrun, so later reads make up for it), so a loop that polls 3000 times gives about 3 seconds to press one.
function readKey(): Promise<string>
{
    _listen(true);
    return new Promise<string>(function (resolve)
    {
        const give = function (): void
        {
            const key: string = _typed.slice(0, 1);
            _typed = _typed.slice(1);
            resolve(key);
        };
        if (_typed.length > 0)
        {
            give();
            return;
        }
        const now: number = Date.now();
        _nextIdleRead = Math.max(_nextIdleRead, now - 20) + 1;
        if (_nextIdleRead - now >= 1)
        {
            setTimeout(give, _nextIdleRead - now);
        }
        else
        {
            setImmediate(give);
        }
    });
}

// Runs the program, then stops listening to the keyboard so that Node can end.
main().finally(function (): void
{
    if (_listening)
    {
        process.stdin.pause();
    }
});
