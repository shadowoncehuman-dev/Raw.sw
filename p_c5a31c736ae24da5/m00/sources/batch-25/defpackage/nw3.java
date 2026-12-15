package defpackage;

import io.sentry.util.b;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nw3 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(nw3.class, Object.class, "_next$volatile");
    public static final /* synthetic */ long h = b.a.objectFieldOffset(nw3.class.getDeclaredField("_next$volatile"));
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(nw3.class, "_state$volatile");
    public static final ic3 g = new ic3("REMOVE_FROZEN", 1);

    public nw3(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            a66.m("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        a66.m("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                nw3 nw3Var = this;
                if (f.compareAndSet(nw3Var, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    nw3 nw3VarD = nw3Var;
                    while ((atomicLongFieldUpdater.get(nw3VarD) & 1152921504606846976L) != 0) {
                        nw3VarD = nw3VarD.d();
                        AtomicReferenceArray atomicReferenceArray2 = nw3VarD.d;
                        int i4 = nw3VarD.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof mw3) && ((mw3) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            nw3VarD = null;
                        }
                        if (nw3VarD == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = nw3Var;
            } else {
                int i5 = this.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final nw3 b(long j) {
        nw3 nw3Var;
        while (true) {
            e.getClass();
            Unsafe unsafe = b.a;
            long j2 = h;
            nw3 nw3Var2 = (nw3) unsafe.getObjectVolatile(this, j2);
            if (nw3Var2 != null) {
                return nw3Var2;
            }
            nw3 nw3Var3 = new nw3(this.a * 2, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object mw3Var = this.d.get(i4);
                if (mw3Var == null) {
                    mw3Var = new mw3(i);
                }
                nw3Var3.d.set(nw3Var3.c & i, mw3Var);
                i++;
            }
            f.set(nw3Var3, (-1152921504606846977L) & j);
            while (true) {
                Unsafe unsafe2 = b.a;
                nw3Var = this;
                if (unsafe2.compareAndSwapObject(nw3Var, h, (Object) null, nw3Var3) || unsafe2.getObjectVolatile(nw3Var, j2) != null) {
                    break;
                }
                this = nw3Var;
            }
            this = nw3Var;
        }
    }

    public final boolean c() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            nw3 nw3Var = this;
            if (atomicLongFieldUpdater.compareAndSet(nw3Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = nw3Var;
        }
    }

    public final nw3 d() {
        long j;
        nw3 nw3Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                nw3Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            nw3Var = this;
            if (atomicLongFieldUpdater.compareAndSet(nw3Var, j, j2)) {
                j = j2;
                break;
            }
            this = nw3Var;
        }
        return nw3Var.b(j);
    }

    public final Object e() {
        nw3 nw3VarD = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(nw3VarD);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = nw3VarD.c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) != i3) {
                AtomicReferenceArray atomicReferenceArray = nw3VarD.d;
                Object obj = atomicReferenceArray.get(i3);
                boolean z = nw3VarD.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof mw3)) {
                    long j2 = (i + 1) & 1073741823;
                    if (f.compareAndSet(nw3VarD, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i3, null);
                        return obj;
                    }
                    nw3VarD = this;
                    if (z) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(nw3VarD);
                            int i4 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                nw3VarD = nw3VarD.d();
                            } else {
                                nw3 nw3Var = nw3VarD;
                                if (f.compareAndSet(nw3Var, j3, (j3 & (-1073741824)) | j2)) {
                                    nw3Var.d.set(i4 & nw3Var.c, null);
                                    nw3VarD = null;
                                } else {
                                    nw3VarD = nw3Var;
                                }
                            }
                            if (nw3VarD == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
