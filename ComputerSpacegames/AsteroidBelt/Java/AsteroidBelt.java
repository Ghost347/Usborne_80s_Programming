public class AsteroidBelt
{
    public static void main(String[] args)
    {
        System.out.println("ASTEROID BELT");
        int S = 0;
        int Q = 0;
        for (int G = 1; G <= 10; G++)
        {
            // line 40
            System.out.print("\033[H\033[2J");
            // line 50
            int A = ((int)(Math.random() * ((18) - (1) + 1)) + (1));
            // line 60
            int D = ((int)(Math.random() * ((12) - (1) + 1)) + (1));
            // line 70
            int N = ((int)(Math.random() * ((9) - (1) + 1)) + (1));
            // line 80
            for (int I = 1; I <= D; I++)
            {
                // line 90
                System.out.println();
                // line 100
            }
            // line 110
            for (int I = 1; I <= N; I++)
            {
                // line 120
                if (!(I != 1 && I != 4 && I != 7))
                {
                    // line 130
                    System.out.println();
                    // line 140
                    System.out.print(" ".repeat(Math.max(0, (int)(A - 1))));
                }
                // line 150
                System.out.print("*");
                // line 160
            }
            // line 170
            System.out.println();
            // line 180
            boolean exit_to_240 = false;
            while (true)
            {
                boolean exit_to_180 = false;
                exit_to_240 = false;
                for (int I = 1; I <= 10; I++)
                {
                    // line 185
                    char I_str = readKey();
                    // line 186
                    if (I_str == '\0')
                    {
                        exit_to_180 = true;
                        break;
                    }
                    // line 190
                    Q = (int)(I_str) - 48;
                    // line 200
                    if (Q != 0)
                    {
                        exit_to_240 = true;
                        break;
                    }
                    // line 210
                }
                if (!exit_to_180)
                {
                    break;
                }
            }
            if (!exit_to_240)
            {
                // line 220
                System.out.println("CRASHED INTO AN ASTEROID");
                // line 230
            }
            else
            {
                if (!(Q != N))
                {
                    // line 250
                    System.out.println("YOU DESTROYED IT");
                    // line 260
                    S = S + 1;
                }
                // line 270
                if (Q < N)
                {
                    System.out.println("NOT STRONG ENOUGH");
                }
                // line 280
                if (Q > N)
                {
                    System.out.println("TOO STRONG");
                }
            }
            // line 290
            try
            {
                Thread.sleep((long)(1000));
            }
            catch (InterruptedException ignored)
            {
            }
            // line 310
        }
        System.out.printf("%s%s%s\n", "YOU HIT ", S, " OUT OF 10");
        System.exit(0);
    }
    // The keys pressed and not yet read, filled by a helper that reads the console one key at a time.
    private static java.util.concurrent.ConcurrentLinkedQueue<Character> pressedKeys;

    // When the next read with no key waiting is due, in nanoseconds; such reads are held to one a millisecond.
    private static long nextIdleRead;

    // Gives the next key pressed, without waiting for one and without Enter; '\0' when no key is waiting.
    // With no key waiting it takes 1 ms on average (a sleep can overrun, so later reads make up for it), so a loop that polls 3000 times gives about 3 seconds to press one.
    // System.in cannot do this: on Windows it only reports typed characters once Enter is pressed.
    private static char readKey() {
        if (pressedKeys == null) {
            pressedKeys = new java.util.concurrent.ConcurrentLinkedQueue<>();
            try {
                boolean windows = System.getProperty("os.name").startsWith("Windows");
                String pid = java.lang.management.ManagementFactory.getRuntimeMXBean().getName().split("@")[0];
                String script = windows
                    ? "$p = Get-Process -Id " + pid + "; while (-not $p.HasExited) { if ([Console]::KeyAvailable) { [Console]::Out.Write([Console]::ReadKey($true).KeyChar); [Console]::Out.Flush() } else { Start-Sleep -Milliseconds 5 } }"
                    : "stty -icanon -echo < /dev/tty; trap 'stty icanon echo < /dev/tty' EXIT; while kill -0 " + pid + " 2>/dev/null; do k=$(dd bs=1 count=1 2>/dev/null < /dev/tty); printf '%s' \"$k\"; done";
                ProcessBuilder builder = windows
                    ? new ProcessBuilder("powershell", "-NoProfile", "-Command", script)
                    : new ProcessBuilder("sh", "-c", script);
                builder.redirectInput(ProcessBuilder.Redirect.INHERIT);
                builder.redirectError(ProcessBuilder.Redirect.INHERIT);
                final Process helper = builder.start();
                Runtime.getRuntime().addShutdownHook(new Thread(helper::destroy));
                Thread reader = new Thread(() -> {
                    try {
                        int key;
                        while ((key = helper.getInputStream().read()) >= 0) {
                            if (key != 0) {
                                pressedKeys.add((char) key);
                            }
                        }
                    } catch (java.io.IOException e) {
                        // The helper ended; no more keys arrive.
                    }
                });
                reader.setDaemon(true);
                reader.start();
            } catch (Exception e) {
                // No helper could be started; no key is ever reported.
            }
        }
        Character key = pressedKeys.poll();
        if (key == null) {
            long now = System.nanoTime();
            nextIdleRead = Math.max(nextIdleRead, now - 20000000L) + 1000000L;
            long wait = (nextIdleRead - now) / 1000000L;
            try {
                if (wait > 0) {
                    Thread.sleep(wait);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return '\0';
        }
        return key;
    }
}
