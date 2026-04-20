package retrofit2.adapter.rxjava2;

import javax.annotation.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class Result<T> {
    public final Response a;
    public final Throwable b;

    private Result(@Nullable Response<T> response, @Nullable Throwable th) {
        this.a = response;
        this.b = th;
    }

    public static <T> Result<T> error(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> Result<T> response(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        throw new NullPointerException("response == null");
    }

    public boolean isError() {
        return this.b != null;
    }

    @Nullable
    public Throwable error() {
        return this.b;
    }

    @Nullable
    public Response<T> response() {
        return this.a;
    }
}
