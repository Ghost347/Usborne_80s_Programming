public class AlienSnipersJava {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J");
        System.out.println("ALIEN SNIPERS");
        System.out.println();
        System.out.println("DIFFICULTY (1-10)");
        int D = 0;
        while (true) {
            {
                D = new java.util.Scanner(System.in).nextInt();
            }
            // line 60
            if (!(D < 1 || D > 10)) {
                break;
            }
        }
        int S = 0;
        char I_str = 0;
        for (int G = 1; G <= 10; G++) {
            // line 81
            int RANGES = 26 - D;
            // line 90
            char L_str = (char) ('A' + (int) (Math.random() * (RANGES)));
            // line 100
            int N = ((int) (Math.random() * ((D) - (1) + 1)) + (1));
            // line 105
            char ANSWER_str = (char) (L_str + (int) (N));
            // line 110
            System.out.print("\033[H\033[2J");
            // line 120
            System.out.println();
            // line 130
            System.out.printf("%s%s\n", L_str, N);
            // line 140
            boolean exit_to_190 = false;
            for (int I = 1; I <= 2000000 + D * 5; I++) {
                // line 150
                I_str = readKey();
                // line 160
                if (I_str != '\0') {
                    exit_to_190 = true;
                    break;
                }
                // line 170
            }
            // line 180
            if (exit_to_190) {
                if (I_str == ANSWER_str) {
                    S = S + 1;
                }
            }
            // line 200
        }
        System.out.printf("%s%s%s\n", "YOU HIT ", S, "/10");
        System.exit(0);
    }

    // The keys pressed and not yet read, filled by a helper that reads the console
    // one key at a time.
    private static java.util.concurrent.ConcurrentLinkedQueue<Character> pressedKeys;

    // When the next read with no key waiting is due, in nanoseconds; such reads are
    // held to one a millisecond.
    private static long nextIdleRead;

    // Gives the next key pressed, without waiting for one and without Enter; '\0'
    // when no key is waiting.
    // With no key waiting it takes 1 ms on average (a sleep can overrun, so later
    // reads make up for it), so a loop that polls 3000 times gives about 3 seconds
    // to press one.
    // System.in cannot do this: on Windows it only reports typed characters once
    // Enter is pressed.
    private static char readKey() {
        if (pressedKeys == null) {
            pressedKeys = new java.util.concurrent.ConcurrentLinkedQueue<>();
            try {
                boolean windows = System.getProperty("os.name").startsWith("Windows");
                String pid = java.lang.management.ManagementFactory.getRuntimeMXBean().getName().split("@")[0];
                String script = windows
                        ? "$p = Get-Process -Id " + pid
                                + "; while (-not $p.HasExited) { if ([Console]::KeyAvailable) { [Console]::Out.Write([Console]::ReadKey($true).KeyChar); [Console]::Out.Flush() } else { Start-Sleep -Milliseconds 5 } }"
                        : "stty -icanon -echo < /dev/tty; trap 'stty icanon echo < /dev/tty' EXIT; while kill -0 " + pid
                                + " 2>/dev/null; do k=$(dd bs=1 count=1 2>/dev/null < /dev/tty); printf '%s' \"$k\"; done";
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
