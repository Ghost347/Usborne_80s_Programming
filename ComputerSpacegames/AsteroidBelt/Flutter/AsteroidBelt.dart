import 'dart:ffi';
import 'dart:io';
import 'dart:math';
void main()
{
    print("ASTEROID BELT");
    int S = 0;
    int Q = 0;
    for (int G = 1; G <= 10; G++)
    {
        print("\x1B[2J\x1B[0;0H");
        int A = (Random().nextInt(18) + 1);
        int D = (Random().nextInt(12) + 1);
        int N = (Random().nextInt(9) + 1);
        for (int I = 1; I <= D; I++)
        {
            print("");
        }
        for (int I = 1; I <= N; I++)
        {
            if (!(I != 1 && I != 4 && I != 7))
            {
                print("");
                stdout.write((" " * (A - 1).toInt()));
            }
            stdout.write("*");
        }
        print("");
        bool exit_to_240 = false;
        while (true)
        {
            bool exit_to_180 = false;
            exit_to_240 = false;
            for (int I = 1; I <= 10; I++)
            {
                String I_str = readKey();
                if (I_str == "")
                {
                    exit_to_180 = true;
                    break;
                }
                Q = (I_str).codeUnitAt(0) - 48;
                if (Q != 0)
                {
                    exit_to_240 = true;
                    break;
                }
            }
            if (!exit_to_180)
            {
                break;
            }
        }
        if (!exit_to_240)
        {
            print("CRASHED INTO AN ASTEROID");
        }
        else
        {
            if (!(Q != N))
            {
                print("YOU DESTROYED IT");
                S = S + 1;
            }
            if (Q < N)
            {
                print("NOT STRONG ENOUGH");
            }
            if (Q > N)
            {
                print("TOO STRONG");
            }
        }
        sleep(Duration(milliseconds: (1000).toInt()));
    }
    print("YOU HIT ${S} OUT OF 10");
    exit(0);
}

// Whether a key press is waiting, and the read that takes it without showing it: the Windows console's own functions.
final int Function() _keyWaiting = DynamicLibrary.open('msvcrt.dll').lookupFunction<Int32 Function(), int Function()>('_kbhit');
final int Function() _takeKey = DynamicLibrary.open('msvcrt.dll').lookupFunction<Uint16 Function(), int Function()>('_getwch');

// Elsewhere poll() says whether a key press is waiting on the terminal.
final int Function(Pointer<Void>, int, int) _poll = DynamicLibrary.process().lookupFunction<Int32 Function(Pointer<Void>, UnsignedLong, Int32), int Function(Pointer<Void>, int, int)>('poll');
final Pointer<Void> _pollInput = _terminalInput();

// Times the reads that find no key waiting; such reads are held to one a millisecond.
final Stopwatch _keyClock = Stopwatch()..start();
int _nextIdleRead = 0;

// Sets the terminal to give each key as it is pressed, without Enter and without showing it, and gives what poll() reads: standard input, asked whether it has data.
Pointer<Void> _terminalInput() {
    stdin.echoMode = false;
    stdin.lineMode = false;
    Pointer<Void> input = DynamicLibrary.process().lookupFunction<Pointer<Void> Function(IntPtr), Pointer<Void> Function(int)>('malloc')(8);
    input.cast<Int32>().value = 0;
    input.cast<Int16>()[2] = 1;
    input.cast<Int16>()[3] = 0;
    return input;
}

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average (a sleep can overrun, so later reads make up for it), so a loop that polls 3000 times gives about 3 seconds to press one.
String readKey() {
    if (Platform.isWindows ? _keyWaiting() != 0 : _poll(_pollInput, 1, 0) > 0) {
        return String.fromCharCode(Platform.isWindows ? _takeKey() : stdin.readByteSync());
    }
    int now = _keyClock.elapsedMicroseconds;
    _nextIdleRead = (_nextIdleRead > now - 20000 ? _nextIdleRead : now - 20000) + 1000;
    if (_nextIdleRead - now >= 1000) {
        sleep(Duration(milliseconds: (_nextIdleRead - now) ~/ 1000));
    }
    return "";
}
