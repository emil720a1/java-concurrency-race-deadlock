# Java Concurrency: Race Conditions and Deadlocks

A small Java 21 Maven project demonstrating two common concurrency problems and their standard fixes:

1. **Lost updates in a shared payment counter** - twelve threads each add 40,000 payments. The unsynchronized mode can lose increments; the synchronized mode protects the read-modify-write operation.
2. **Deadlock during opposite account transfers** - two threads acquire account monitors in opposite orders. The safe mode imposes a global lock order by account ID.

## Requirements

- JDK 21 or newer
- Apache Maven 3.8+

The project compiles against the Java 21 API (`maven.compiler.release=21`).

## Build

```bash
mvn clean package
```

## Experiment 1: shared counter

Run the unsafe counter three times:

```bash
for i in 1 2 3; do java -cp target/classes counter.PaymentCounterDemo unsafe; done
```

Run the synchronized counter three times:

```bash
for i in 1 2 3; do java -cp target/classes counter.PaymentCounterDemo safe; done
```

The expected total is `12 * 40,000 = 480,000`. Unsafe results vary because `count++` is a read, an addition, and a write; synchronized results should equal 480,000 after all worker threads have been joined.

## Experiment 2: deadlock and prevention

Start the intentionally deadlocking version:

```bash
java -cp target/classes deadlock.AccountDeadlockDemo
```

It is expected to remain blocked. In IntelliJ IDEA, use the Run tool window's **Get Thread Dump** action. Alternatively, locate the process with `jps -l`, then save a dump:

```bash
jstack -l <PID> > evidence/deadlock-thread-dump.txt
```

Stop the intentionally blocked process with the Stop button or `Ctrl+C` after capturing the dump.

Run the fixed version:

```bash
java -cp target/classes deadlock.AccountDeadlockDemo safe
```

Both transfers should finish. `transferToSafely` always acquires the lower-ID account monitor first, then the higher-ID monitor, regardless of transfer direction. This removes the circular wait.

## Evidence

- `evidence/counter-results.txt` - three fresh runs per counter mode.
- `evidence/deadlock-thread-dump.txt` - excerpt from the captured JVM thread dump showing the two-thread monitor cycle.
- `evidence/counter-synchronized-run-1.png` - screenshot of a successful synchronized counter run.
- `output/pdf/PZ9_Bondarenko_Report.pdf` - practical work report.

## Project layout

```text
src/main/java/counter/   Counter implementation and demo
src/main/java/deadlock/  Account transfer implementation and demo
evidence/                Captured experiment output
output/pdf/              Final report
```
