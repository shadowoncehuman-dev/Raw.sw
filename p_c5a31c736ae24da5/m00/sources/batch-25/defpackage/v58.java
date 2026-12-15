package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v58 {
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(v58.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ long f = b.a.objectFieldOffset(v58.class.getDeclaredField("lastScheduledTask$volatile"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(v58.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(v58.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(v58.class, "blockingTasksInBuffer$volatile");

    public final q77 a(q77 q77Var, boolean z) {
        if (z) {
            return b(q77Var);
        }
        b.getClass();
        q77 q77Var2 = (q77) b.a.getAndSetObject(this, f, q77Var);
        if (q77Var2 == null) {
            return null;
        }
        return b(q77Var2);
    }

    public final q77 b(q77 q77Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return q77Var;
        }
        if (q77Var.y) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, q77Var);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int c() {
        b.getClass();
        Object objectVolatile = b.a.getObjectVolatile(this, f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    public final void d(po2 po2Var) {
        b.getClass();
        q77 q77Var = (q77) b.a.getAndSetObject(this, f, (Object) null);
        if (q77Var != null) {
            po2Var.a(q77Var);
        }
        while (true) {
            q77 q77VarF = f();
            if (q77VarF == null) {
                return;
            } else {
                po2Var.a(q77VarF);
            }
        }
    }

    public final q77 e() {
        b.getClass();
        q77 q77Var = (q77) b.a.getAndSetObject(this, f, (Object) null);
        return q77Var == null ? f() : q77Var;
    }

    public final q77 f() {
        q77 q77Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (q77Var = (q77) this.a.getAndSet(i2, null)) != null) {
                if (q77Var.y) {
                    e.decrementAndGet(this);
                }
                return q77Var;
            }
        }
    }

    public final q77 g() {
        v58 v58Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = b.a;
            long j = f;
            q77 q77Var = (q77) unsafe.getObjectVolatile(this, j);
            if (q77Var == null || !q77Var.y) {
                break;
            }
            while (true) {
                Unsafe unsafe2 = b.a;
                v58Var = this;
                if (unsafe2.compareAndSwapObject(v58Var, f, q77Var, (Object) null)) {
                    return q77Var;
                }
                if (unsafe2.getObjectVolatile(v58Var, j) != q77Var) {
                    break;
                }
                this = v58Var;
            }
            this = v58Var;
        }
        v58 v58Var2 = this;
        int i = d.get(v58Var2);
        int i2 = c.get(v58Var2);
        while (i != i2 && e.get(v58Var2) != 0) {
            i2--;
            q77 q77VarH = v58Var2.h(i2, true);
            if (q77VarH != null) {
                return q77VarH;
            }
        }
        return null;
    }

    public final q77 h(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        q77 q77Var = (q77) atomicReferenceArray.get(i2);
        if (q77Var != null && q77Var.y == z) {
            while (!atomicReferenceArray.compareAndSet(i2, q77Var, null)) {
                if (atomicReferenceArray.get(i2) != q77Var) {
                }
            }
            if (z) {
                e.decrementAndGet(this);
            }
            return q77Var;
        }
        return null;
    }

    public final long i(int i, yx5 yx5Var) {
        v58 v58Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = b.a;
            long j = f;
            q77 q77Var = (q77) unsafe.getObjectVolatile(this, j);
            if (q77Var == null) {
                return -2L;
            }
            if (((q77Var.y ? 1 : 2) & i) == 0) {
                return -2L;
            }
            g87.f.getClass();
            long jNanoTime = System.nanoTime() - q77Var.x;
            long j2 = g87.b;
            if (jNanoTime < j2) {
                return j2 - jNanoTime;
            }
            while (true) {
                Unsafe unsafe2 = b.a;
                v58Var = this;
                if (unsafe2.compareAndSwapObject(v58Var, f, q77Var, (Object) null)) {
                    yx5Var.x = q77Var;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(v58Var, j) != q77Var) {
                    break;
                }
                this = v58Var;
            }
            this = v58Var;
        }
    }
}
