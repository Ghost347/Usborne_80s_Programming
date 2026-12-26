fun main()
{
    print("\u001b[H\u001b[2J")
    println("ALIEN SNIPERS")
    println("")
    println("DIFFICULTY (1-10)")
    var D: Int
    while (true)
    {
        run {
            D = readln().toInt()
        }
        if (!(D < 1 || D > 10))
        {
            break
        }
    }
    var S: Int = 0
    var I_str: String = ""
    for (G in 1..10)
    {
        var RANGES: Int = 26 - D
        var L_str: String = ('A' + (0 until (RANGES)).random()).toString()
        var N: Int = ((1)..(D)).random()
        var ANSWER_str: String = ((L_str)[0] + (N)).toString()
        print("\u001b[H\u001b[2J")
        println("")
        println("${L_str}${N}")
        var exit_to_190: Boolean = false
        for (I in 1..10000 + D * 5)
        {
            I_str = readKey()
            if (I_str != "")
            {
                exit_to_190 = true
                break
            }
        }
        if (exit_to_190)
        {
            if (I_str == ANSWER_str)
            {
                S = S + 1
            }
        }
    }
    println("YOU HIT ${S}/10")
    kotlin.system.exitProcess(0)
}

// The keys pressed and not yet read, filled by a helper that reads the console one key at a time.
private var pressedKeys: java.util.concurrent.ConcurrentLinkedQueue<Char>? = null

// When the next read with no key waiting is due, in nanoseconds; such reads are held to one a millisecond.
private var nextIdleRead: Long = 0L

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average (a sleep can overrun, so later reads make up for it), so a loop that polls 3000 times gives about 3 seconds to press one.
// System.in cannot do this: on Windows it only reports typed characters once Enter is pressed.
fun readKey(): String {
    var keys = pressedKeys
    if (keys == null) {
        val filled = java.util.concurrent.ConcurrentLinkedQueue<Char>()
        keys = filled
        pressedKeys = filled
        try {
            val windows = System.getProperty("os.name").startsWith("Windows")
            val pid = java.lang.management.ManagementFactory.getRuntimeMXBean().name.split("@")[0]
            val script = if (windows)
                "\$p = Get-Process -Id " + pid + "; while (-not \$p.HasExited) { if ([Console]::KeyAvailable) { [Console]::Out.Write([Console]::ReadKey(\$true).KeyChar); [Console]::Out.Flush() } else { Start-Sleep -Milliseconds 5 } }"
            else
                "stty -icanon -echo < /dev/tty; trap 'stty icanon echo < /dev/tty' EXIT; while kill -0 " + pid + " 2>/dev/null; do k=\$(dd bs=1 count=1 2>/dev/null < /dev/tty); printf '%s' \"\$k\"; done"
            val builder = if (windows)
                ProcessBuilder("powershell", "-NoProfile", "-Command", script)
            else
                ProcessBuilder("sh", "-c", script)
            builder.redirectInput(ProcessBuilder.Redirect.INHERIT)
            builder.redirectError(ProcessBuilder.Redirect.INHERIT)
            val helper = builder.start()
            Runtime.getRuntime().addShutdownHook(Thread { helper.destroy() })
            val reader = Thread {
                try {
                    while (true) {
                        val key = helper.inputStream.read()
                        if (key < 0) {
                            break
                        }
                        if (key != 0) {
                            filled.add(key.toChar())
                        }
                    }
                } catch (e: java.io.IOException) {
                    // The helper ended; no more keys arrive.
                }
            }
            reader.isDaemon = true
            reader.start()
        } catch (e: Exception) {
            // No helper could be started; no key is ever reported.
        }
    }
    val key = keys.poll()
    if (key == null) {
        val now = System.nanoTime()
        nextIdleRead = maxOf(nextIdleRead, now - 20000000L) + 1000000L
        val wait = (nextIdleRead - now) / 1000000L
        try {
            if (wait > 0) {
                Thread.sleep(wait)
            }
        } catch (e: InterruptedException) {
            Thread.currentThread().interrupt()
        }
        return ""
    }
    return key.toString()
}
