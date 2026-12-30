fun main()
{
    println("ASTEROID BELT")
    var S: Int = 0
    var Q: Int = 0
    for (G in 1..10)
    {
        print("\u001b[H\u001b[2J")
        var A: Int = ((1)..(18)).random()
        var D: Int = ((1)..(12)).random()
        var N: Int = ((1)..(9)).random()
        for (I in 1..D)
        {
            println("")
        }
        for (I in 1..N)
        {
            if (!(I != 1 && I != 4 && I != 7))
            {
                println("")
                print(" ".repeat(maxOf(0, (A - 1).toInt())))
            }
            print("*")
        }
        println("")
        var exit_to_240: Boolean = false
        while (true)
        {
            var exit_to_180: Boolean = false
            exit_to_240 = false
            for (I in 1..10)
            {
                var I_str: String = readKey()
                if (I_str == "")
                {
                    exit_to_180 = true
                    break
                }
                Q = (I_str)[0].code - 48
                if (Q != 0)
                {
                    exit_to_240 = true
                    break
                }
            }
            if (!exit_to_180)
            {
                break
            }
        }
        if (!exit_to_240)
        {
            println("CRASHED INTO AN ASTEROID")
        }
        else
        {
            if (!(Q != N))
            {
                println("YOU DESTROYED IT")
                S = S + 1
            }
            if (Q < N)
            {
                println("NOT STRONG ENOUGH")
            }
            if (Q > N)
            {
                println("TOO STRONG")
            }
        }
        Thread.sleep((1000).toLong())
    }
    println("YOU HIT ${S} OUT OF 10")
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
