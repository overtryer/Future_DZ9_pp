public class Future<T> {
    private final Promise<T> promise;

    public Future(Promise<T> promise) {
        this.promise = promise;
    }

    public T await() {
        return promise.get();
    }

    public boolean isComplete() {
        return promise.isComplete();
    }

    public static <T> Future<T> apply(
            java.util.function.Supplier<T> eval,
            java.util.concurrent.Executor ex) {

        Promise<T> promise = new Promise<>();

        ex.execute(() -> {
            T result = eval.get();
            promise.complete(result);
        });

        return promise.toFuture();
    }
}