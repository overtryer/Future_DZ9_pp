public class Promise<T> {
    private T value;
    private boolean completed = false;

    public synchronized void complete(T value) {
        this.value = value;
        this.completed = true;
        notifyAll();
    }

    public synchronized T get() {
        while (!completed) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }

        return value;
    }

    public Future<T> toFuture() {
        return new Future<>(this);
    }

    public synchronized boolean isComplete() {
        return completed;
    }
}