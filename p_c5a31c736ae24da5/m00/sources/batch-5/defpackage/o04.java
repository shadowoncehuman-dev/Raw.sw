package defpackage;

import expo.modules.kotlin.jni.MainJSHeapAccessExecutor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o04 implements Runnable {
    public final /* synthetic */ MainJSHeapAccessExecutor A;
    public final Runnable x;
    public final Runnable y;
    public final AtomicReference z = new AtomicReference(p04.x);

    public o04(MainJSHeapAccessExecutor mainJSHeapAccessExecutor, Runnable runnable, Runnable runnable2) {
        this.A = mainJSHeapAccessExecutor;
        this.x = runnable;
        this.y = runnable2;
    }

    public final boolean a() {
        AtomicReference atomicReference;
        p04 p04Var;
        do {
            atomicReference = this.z;
            p04Var = p04.x;
            if (atomicReference.compareAndSet(p04Var, p04.z)) {
                this.A.d.remove(this);
                this.y.run();
                return true;
            }
        } while (atomicReference.get() == p04Var);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        p04 p04Var;
        p04 p04Var2 = p04.A;
        ConcurrentHashMap.KeySetView keySetView = this.A.d;
        do {
            atomicReference = this.z;
            p04Var = p04.x;
            if (atomicReference.compareAndSet(p04Var, p04.y)) {
                try {
                    this.x.run();
                    return;
                } finally {
                    atomicReference.set(p04Var2);
                    keySetView.remove(this);
                }
            }
        } while (atomicReference.get() == p04Var);
    }
}
