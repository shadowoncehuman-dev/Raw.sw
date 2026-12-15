package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dc6 implements rt0, pv0 {
    public static final AtomicReferenceFieldUpdater y = AtomicReferenceFieldUpdater.newUpdater(dc6.class, Object.class, "result");
    private volatile Object result;
    public final rt0 x;

    public dc6(rt0 rt0Var) {
        ov0 ov0Var = ov0.y;
        this.x = rt0Var;
        this.result = ov0Var;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        ov0 ov0Var = ov0.y;
        if (obj == ov0Var) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y;
            ov0 ov0Var2 = ov0.x;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, ov0Var, ov0Var2)) {
                    return ov0.x;
                }
            } while (atomicReferenceFieldUpdater.get(this) == ov0Var);
            obj = this.result;
        }
        if (obj == ov0.z) {
            return ov0.x;
        }
        if (obj instanceof z46) {
            throw ((z46) obj).x;
        }
        return obj;
    }

    @Override // defpackage.pv0
    public final pv0 getCallerFrame() {
        rt0 rt0Var = this.x;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    @Override // defpackage.rt0
    public final fv0 getContext() {
        return this.x.getContext();
    }

    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            ov0 ov0Var = ov0.y;
            if (obj2 == ov0Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, ov0Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != ov0Var) {
                    }
                }
                return;
            }
            ov0 ov0Var2 = ov0.x;
            if (obj2 != ov0Var2) {
                a66.m("Already resumed");
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = y;
            ov0 ov0Var3 = ov0.z;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, ov0Var2, ov0Var3)) {
                    this.x.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == ov0Var2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.x;
    }
}
