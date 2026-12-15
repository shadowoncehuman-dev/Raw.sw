package io.github.expo.modules.v2.react;

import com.facebook.react.bridge.ReactContext;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.async.JSScheduler;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/github/expo/modules/v2/react/ReactJSScheduler;", "Lio/github/expo/modules/v2/async/JSScheduler;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "Ljava/lang/Runnable;", "job", "", "post", "(Ljava/lang/Runnable;)V", "close", "()V", "Lcom/facebook/react/bridge/ReactContext;", "Lkotlin/Function0;", "drainMicrotasks", "Lpj2;", "getDrainMicrotasks$react_release", "()Lpj2;", "setDrainMicrotasks$react_release", "(Lpj2;)V", "", "closed", "Z", "isOnJSThread", "()Z", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ReactJSScheduler implements JSScheduler {
    private volatile boolean closed;
    private volatile pj2 drainMicrotasks;
    private final ReactContext reactContext;

    public ReactJSScheduler(ReactContext reactContext) {
        reactContext.getClass();
        this.reactContext = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void post$lambda$0(Runnable runnable, ReactJSScheduler reactJSScheduler) {
        runnable.run();
        pj2 pj2Var = reactJSScheduler.drainMicrotasks;
        if (pj2Var != null) {
            pj2Var.invoke();
        }
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public boolean awaitJob(long j) {
        return super.awaitJob(j);
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public void close() {
        this.closed = true;
        this.drainMicrotasks = null;
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public int drainPending() {
        return super.drainPending();
    }

    /* JADX INFO: renamed from: getDrainMicrotasks$react_release, reason: from getter */
    public final pj2 getDrainMicrotasks() {
        return this.drainMicrotasks;
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public boolean isOnJSThread() {
        return this.reactContext.isOnJSQueueThread();
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public void post(Runnable job) {
        job.getClass();
        if (this.closed) {
            return;
        }
        this.reactContext.runOnJSQueueThread(new wp5(job, 1, this));
    }

    @Override // io.github.expo.modules.v2.async.JSScheduler
    public void postOrExecuteIfOnJsThread(Runnable runnable) {
        super.postOrExecuteIfOnJsThread(runnable);
    }

    public final void setDrainMicrotasks$react_release(pj2 pj2Var) {
        this.drainMicrotasks = pj2Var;
    }
}
