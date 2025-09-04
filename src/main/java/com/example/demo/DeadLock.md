
> What is Thread?
- Thread is the smallest unit of processes which executes independently within the program, JVM(Java Virtual Machine) allows an application multiple threads of execution concurrently.

> What is wait(), notify(), and join() methods and how they work?
- wait(): The wait() method causes the current thread to pause until another thread calls notify() or notifyAll() on the same object. it must be called from within a synchronized block or method to acquire the monitor lock.
- notify(): The notify() method wakes up a single thread that is waiting on the object's monitor, while notifyAll() wakes up all waiting threads.
- join(): The join() method is used to make one thread wait for the completion of another thread. When a thread calls join() on another thread object, it pauses until the target thread has terminated.

> What is Deadlock?
- A deadlock is a situation in multithreading where two or more threads are blocked forever, waiting for each other to release a resource.
- For example, let's consider two individuals, A and B. A has a pen, while B has a piece of paper. A is waiting for B to provide paper before starting to write. Meanwhile, B is waiting for a pen, thinking that when A gives it, they can begin. Essentially, both are waiting forever to take action.
There are four key concepts include mutual exclusion, resource holding, circular wait, and no preemption.