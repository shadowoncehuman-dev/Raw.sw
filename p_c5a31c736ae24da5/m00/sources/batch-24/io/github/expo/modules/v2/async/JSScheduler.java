package io.github.expo.modules.v2.async;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lio/github/expo/modules/v2/async/JSScheduler;", "", "isOnJSThread", "", "()Z", "post", "", "job", "Ljava/lang/Runnable;", "postOrExecuteIfOnJsThread", "drainPending", "", "awaitJob", "timeoutNanos", "", "close", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public interface JSScheduler {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = BinaryTag.LONG, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean awaitJob(JSScheduler jSScheduler, long j) {
            return JSScheduler.super.awaitJob(j);
        }

        @Deprecated
        public static void close(JSScheduler jSScheduler) {
            JSScheduler.super.close();
        }

        @Deprecated
        public static int drainPending(JSScheduler jSScheduler) {
            return JSScheduler.super.drainPending();
        }

        @Deprecated
        public static void postOrExecuteIfOnJsThread(JSScheduler jSScheduler, Runnable runnable) {
            runnable.getClass();
            JSScheduler.super.postOrExecuteIfOnJsThread(runnable);
        }
    }

    default boolean awaitJob(long timeoutNanos) {
        return false;
    }

    default int drainPending() {
        return 0;
    }

    boolean isOnJSThread();

    void post(Runnable job);

    default void postOrExecuteIfOnJsThread(Runnable job) {
        job.getClass();
        if (isOnJSThread()) {
            job.run();
        } else {
            post(job);
        }
    }

    default void close() {
    }
}
