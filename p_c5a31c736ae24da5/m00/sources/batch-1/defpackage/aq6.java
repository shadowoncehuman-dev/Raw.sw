package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq6 implements Future {
    public final CountDownLatch x = new CountDownLatch(1);
    public Bitmap y;
    public ExecutionException z;

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (!this.x.await(j, timeUnit)) {
            throw new TimeoutException("Timed out waiting for result");
        }
        ExecutionException executionException = this.z;
        if (executionException == null) {
            return this.y;
        }
        throw new ExecutionException(executionException);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.x.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        this.x.await();
        ExecutionException executionException = this.z;
        if (executionException == null) {
            return this.y;
        }
        throw new ExecutionException(executionException);
    }
}
