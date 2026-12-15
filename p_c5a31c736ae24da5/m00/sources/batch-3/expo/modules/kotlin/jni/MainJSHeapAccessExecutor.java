package expo.modules.kotlin.jni;

import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.gl0;
import expo.modules.notifications.service.NotificationsService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor;", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "Ljava/lang/Runnable;", "runnable", "onCancellation", "", "runOnQueue", "(Ljava/lang/Runnable;Ljava/lang/Runnable;)Z", "", "runOnQueueSync", "(Ljava/lang/Runnable;)V", "o04", "p04", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class MainJSHeapAccessExecutor implements JSHeapAccessExecutor {
    public final ReactApplicationContext a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final Object c = new Object();
    public final ConcurrentHashMap.KeySetView d = ConcurrentHashMap.newKeySet();

    public MainJSHeapAccessExecutor(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final o04 a(Runnable runnable, Runnable runnable2) {
        boolean z;
        o04 o04Var = new o04(this, runnable, runnable2);
        synchronized (this.c) {
            if (this.b.get()) {
                this.d.add(o04Var);
                z = this.b.get();
            } else {
                z = false;
            }
        }
        if (!z) {
            runnable2.run();
            return null;
        }
        if (!this.b.get()) {
            o04Var.a();
            return null;
        }
        if (this.a.runOnJSQueueThread(o04Var)) {
            return o04Var;
        }
        o04Var.a();
        return null;
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public final void invalidate() throws Throwable {
        List listB1;
        synchronized (this.c) {
            this.b.set(false);
            ConcurrentHashMap.KeySetView keySetView = this.d;
            keySetView.getClass();
            listB1 = gl0.b1(keySetView);
        }
        Iterator it = listB1.iterator();
        Throwable th = null;
        while (it.hasNext()) {
            try {
                ((o04) it.next()).a();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public boolean runOnQueue(Runnable runnable, Runnable onCancellation) {
        runnable.getClass();
        onCancellation.getClass();
        return a(runnable, onCancellation) != null;
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public void runOnQueueSync(Runnable runnable) throws Throwable {
        runnable.getClass();
        if (this.a.isOnJSQueueThread()) {
            runnable.run();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        o04 o04VarA = a(new cs(runnable, atomicReference, countDownLatch, 12), new j03(atomicReference, 2, countDownLatch));
        if (o04VarA == null) {
            a66.m("Cannot schedule synchronous JavaScript task.");
            return;
        }
        try {
            if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                if (o04VarA.a()) {
                    throw new IllegalStateException("Timed out waiting to run synchronous JavaScript task. The JS thread may be blocked or shutting down.");
                }
                countDownLatch.await();
            }
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }
}
