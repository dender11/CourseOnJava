# Java Course Homework

## Concurrency

This homework demonstrates several multithreading scenarios in Java:

- Deadlock
- Livelock
- Alternating output from two threads

### Deadlock

Two threads acquire two shared locks in different order.

Thread 1 locks the first resource and waits for the second one, while Thread 2 locks the second resource and waits for the first one.

As a result, both threads wait indefinitely.

### Livelock

Two threads remain active and continuously pass a shared resource to each other.

The threads are not blocked, but neither of them can complete useful work.

### Alternating Output

Two threads infinitely print `1` and `2` in strict alternating order.

The output always starts with `1`:

```text
121212121212121212...