#![allow(non_snake_case, unused_mut, unused_variables, unused_assignments, unused_parens)]

fn main()
{
    print!("\x1B[2J\x1B[1;1H");
    println!("ALIEN SNIPERS");
    println!();
    println!("DIFFICULTY (1-10)");
    let mut D: i32 = 0;
    loop
    {
        {
            D = read_number();
        }
        if !(D < 1 || D > 10)
        {
            break;
        }
    }
    let mut S: i32 = 0;
    let mut I_str: String = String::new();
    for G in 1..=10
    {
        let mut RANGES: i32 = 26 - D;
        let mut L_str: String = ((b'A' + random_int(0, (RANGES) - 1) as u8) as char).to_string();
        let mut N: i32 = random_int(1, D);
        let mut ANSWER_str: String = (((L_str).as_bytes()[0] as i32 + (N)) as u8 as char).to_string();
        print!("\x1B[2J\x1B[1;1H");
        println!();
        println!("{}{}", L_str, N);
        let mut exit_to_190: bool = false;
        for I in 1..=10000 + D * 5
        {
            I_str = read_key();
            if I_str != ""
            {
                exit_to_190 = true;
                break;
            }
        }
        if exit_to_190
        {
            if I_str == ANSWER_str
            {
                S = S + 1;
            }
        }
    }
    println!("YOU HIT {}/10", S);
    std::process::exit(0);
}

// Reads a line that is typed in, without the Enter that ends it.
fn read_line() -> String {
    use std::io::Write;
    // What was printed without ending its line is shown before the program waits.
    let _ = std::io::stdout().flush();
    let mut line = String::new();
    let _ = std::io::stdin().read_line(&mut line);
    line.trim_end_matches(['\r', '\n']).to_string()
}

// Reads a line that is typed in and gives the whole number on it; 0 when it is not a number.
fn read_number() -> i32 {
    read_line().trim().parse::<i32>().unwrap_or(0)
}

// Gives a random number from 0 up to, but not including, 1.
// Rust's standard library has no random numbers, so this takes one from the random keys it gives each new hasher.
fn random_unit() -> f64 {
    use std::hash::{BuildHasher, Hasher};
    let bits = std::collections::hash_map::RandomState::new().build_hasher().finish();
    (bits >> 11) as f64 / (1u64 << 53) as f64
}

// Gives a random whole number from low to high, both included.
fn random_int(low: i32, high: i32) -> i32 {
    if high <= low {
        return low;
    }
    low + (random_unit() * (high - low + 1) as f64) as i32
}

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average, so a loop that polls 3000 times gives about 3 seconds to press one.
#[cfg(windows)]
fn read_key() -> String {
    // The C runtime's console functions: whether a key is waiting, and the next key without showing it.
    unsafe extern "C" {
        fn _kbhit() -> i32;
        fn _getwch() -> u16;
    }
    use std::io::Write;
    let _ = std::io::stdout().flush();
    if unsafe { _kbhit() } != 0 {
        let key = unsafe { _getwch() };
        if key == 0 || key == 0xE0 {
            // An arrow or function key comes as two codes; it is not a character, so it is dropped.
            unsafe { _getwch() };
            return String::new();
        }
        return char::from_u32(key as u32).map(String::from).unwrap_or_default();
    }
    wait_before_next_idle_read();
    String::new()
}

// Gives the next key pressed, without waiting for one and without Enter; "" when no key is waiting.
// With no key waiting it takes 1 ms on average, so a loop that polls 3000 times gives about 3 seconds to press one.
#[cfg(not(windows))]
fn read_key() -> String {
    use std::io::{Read, Write};
    use std::sync::mpsc::{channel, Receiver};
    use std::sync::{Mutex, OnceLock};
    // The keys pressed and not yet read, filled by a helper that reads the terminal one key at a time.
    static KEYS: OnceLock<Mutex<Receiver<u8>>> = OnceLock::new();
    let _ = std::io::stdout().flush();
    let keys = KEYS.get_or_init(|| {
        let (sender, receiver) = channel();
        let script = format!(
            "stty -icanon -echo < /dev/tty; trap 'stty icanon echo < /dev/tty' EXIT; while kill -0 {} 2>/dev/null; do k=$(dd bs=1 count=1 2>/dev/null < /dev/tty); printf '%s' \"$k\"; done",
            std::process::id()
        );
        let helper = std::process::Command::new("sh")
            .arg("-c")
            .arg(script)
            .stdout(std::process::Stdio::piped())
            .spawn();
        // When no helper could be started, no key is ever reported.
        if let Ok(mut helper) = helper {
            if let Some(mut output) = helper.stdout.take() {
                std::thread::spawn(move || {
                    let mut key = [0u8; 1];
                    while let Ok(1) = output.read(&mut key) {
                        if key[0] != 0 && sender.send(key[0]).is_err() {
                            break;
                        }
                    }
                    let _ = helper.wait();
                });
            }
        }
        Mutex::new(receiver)
    });
    let key = keys.lock().ok().and_then(|waiting| waiting.try_recv().ok());
    match key {
        Some(key) => (key as char).to_string(),
        None => {
            wait_before_next_idle_read();
            String::new()
        }
    }
}

// Holds reads with no key waiting to one a millisecond. A sleep can overrun, so later reads make up for it.
fn wait_before_next_idle_read() {
    use std::cell::Cell;
    use std::time::{Duration, Instant};
    thread_local! {
        // When the next read with no key waiting is due.
        static NEXT_IDLE_READ: Cell<Option<Instant>> = Cell::new(None);
    }
    let now = Instant::now();
    let earliest = now.checked_sub(Duration::from_millis(20)).unwrap_or(now);
    let due = NEXT_IDLE_READ.with(|next| {
        let due = next.get().map_or(earliest, |due| due.max(earliest)) + Duration::from_millis(1);
        next.set(Some(due));
        due
    });
    if due > now {
        std::thread::sleep(due - now);
    }
}
