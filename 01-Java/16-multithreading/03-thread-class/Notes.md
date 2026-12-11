# Java `Thread` Class

The `Thread` class creates and controls threads in Java. It belongs to the `java.lang` package.

## 1. Thread Overview

- A **thread** is a lightweight subprocess that performs a task.
- A thread is created in the `NEW` state.
- `start()` schedules the thread for execution.
- The JVM calls `run()` to execute the thread's task.
- Calling `run()` directly does not create a new thread.

## 2. Constructors

| Constructor | Description |
| --- | --- |
| `Thread()` | Creates a new thread with a default name. |
| `Thread(Runnable target)` | Executes the `run()` method of the given `Runnable` object. |
| `Thread(Runnable target, String name)` | Creates a named thread that executes the given `Runnable`. |
| `Thread(String name)` | Creates a thread with the specified name. |
| `Thread(ThreadGroup group, Runnable target)` | Creates a thread in the specified thread group that executes the given `Runnable`. |

```java
Thread thread = new Thread();
Thread namedThread = new Thread("Worker");
Thread runnableThread = new Thread(() -> System.out.println("Running"));
```

## 3. Getter Methods

| Method | Return Type | Description |
| --- | --- | --- |
| `getName()` | `String` | Returns the thread's name. |
| `getId()` | `long` | Returns the unique identifier assigned by the JVM. |
| `getPriority()` | `int` | Returns the thread's priority. |
| `getState()` | `Thread.State` | Returns the thread's current state. |
| `isAlive()` | `boolean` | Returns `true` if the thread has started and has not terminated. |
| `isDaemon()` | `boolean` | Returns `true` if the thread is a daemon thread. |

## 4. Setter Methods

| Method | Description |
| --- | --- |
| `void setName(String name)` | Sets the thread's name. |
| `void setPriority(int newPriority)` | Sets the thread priority. Use `MIN_PRIORITY` (1), `NORM_PRIORITY` (5), or `MAX_PRIORITY` (10). |
| `void setDaemon(boolean on)` | Marks the thread as daemon or user. It must be called before `start()`. |

### Daemon Threads

- Daemon threads run in the background.
- Garbage collection is a common daemon-thread example.
- The JVM terminates daemon threads once all user threads finish.
- `setDaemon(true)` must be called before starting the thread.

```java
Thread task = new Thread(() -> System.out.println("Background task"));
task.setDaemon(true);
task.start();
```

## 5. Enquiry Methods

| Method | Description |
| --- | --- |
| `isAlive()` | Checks whether the thread has started and has not terminated. |
| `isDaemon()` | Checks whether the thread is a daemon thread. |
| `isInterrupted()` | Checks whether the thread has been interrupted. This method does not clear the interrupt status. |

> `isActive()` is not a standard instance method of the Java `Thread` class.

## 6. Instance Methods

| Method | Description |
| --- | --- |
| `void interrupt()` | Requests interruption of the thread. A blocked thread may throw `InterruptedException`. |
| `void join()` | Waits indefinitely for the thread to terminate. |
| `void join(long millis)` | Waits up to the specified number of milliseconds for the thread to terminate. |
| `void join(long millis, int nanos)` | Waits for the specified milliseconds and nanoseconds. |
| `void run()` | Contains the code executed by the thread. Override it or supply a `Runnable`. |
| `void start()` | Starts the thread and schedules it for execution. The JVM calls `run()` on the new thread. |

### `start()` vs `run()`

- `start()` creates a new execution flow and invokes `run()` in that flow.
- Calling `run()` directly executes the method in the calling thread.
- A `Thread` cannot be started more than once.

```java
Thread thread = new Thread(() -> System.out.println("Task executed"));
thread.start();
thread.join();
```

## 7. Static Methods

| Method | Description |
| --- | --- |
| `static int activeCount()` | Returns an estimate of active threads in the current thread's thread group. |
| `static Thread currentThread()` | Returns the currently executing thread. |
| `static void yield()` | Suggests that the scheduler allow other runnable threads to execute. It is only a hint. |
| `static void sleep(long millis)` | Pauses the current thread for at least the specified milliseconds. It throws `InterruptedException`. |
| `static void sleep(long millis, int nanos)` | Pauses the current thread for the specified time. |
| `static void dumpStack()` | Prints the current thread's stack trace to standard error. |
| `static boolean interrupted()` | Returns and clears the interrupt status of the current thread. |

> The correct method name is `yield()`. `yeild()` is not a valid Java method name.

```java
Thread.sleep(1000); // Pause for 1000 milliseconds
Thread.yield();
Thread.dumpStack();
```

## 8. Thread States

| State | Meaning |
| --- | --- |
| `NEW` | The thread object is created but not started. |
| `RUNNABLE` | The thread is executing or eligible to execute. |
| `BLOCKED` | The thread is waiting to enter or re-enter a synchronized block or method. |
| `WAITING` | The thread is waiting indefinitely for another thread. |
| `TIMED_WAITING` | The thread is waiting for a specified period. |
| `TERMINATED` | The thread has finished execution or stopped due to an error. |

## 9. Thread Priority

- `MIN_PRIORITY` = 1
- `NORM_PRIORITY` = 5
- `MAX_PRIORITY` = 10

Priority is a scheduling hint. It does not guarantee execution order.

## 10. Interrupt Handling

```java
try {
    Thread.sleep(2000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt(); // Restore the interrupt status
}
```

## 11. Common Thread Patterns

### Extending `Thread`

```java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread running: " + getName());
    }
}

MyThread thread = new MyThread();
thread.start();
```

### Implementing `Runnable`

```java
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable running");
    }
}

Thread thread = new Thread(new MyTask());
thread.start();
```

### Using a Lambda Expression

```java
Thread thread = new Thread(() -> {
    for (int i = 1; i <= 5; i++) {
        System.out.println(i);
    }
});
thread.start();
```