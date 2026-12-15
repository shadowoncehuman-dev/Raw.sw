package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class pi6 {
    public static final hi6 a = new hi6(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(hi6 hi6Var) {
        hi6Var.getClass();
        if (hi6Var.f != null || hi6Var.g != null) {
            p70.s("Failed requirement.");
            return;
        }
        if (hi6Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        hi6 hi6Var2 = a;
        hi6 hi6Var3 = (hi6) atomicReference.getAndSet(hi6Var2);
        if (hi6Var3 == hi6Var2) {
            return;
        }
        int i = hi6Var3 != null ? hi6Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(hi6Var3);
            return;
        }
        hi6Var.f = hi6Var3;
        hi6Var.b = 0;
        hi6Var.c = i + 8192;
        atomicReference.set(hi6Var);
    }

    public static final hi6 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        hi6 hi6Var = a;
        hi6 hi6Var2 = (hi6) atomicReference.getAndSet(hi6Var);
        if (hi6Var2 == hi6Var) {
            return new hi6();
        }
        if (hi6Var2 == null) {
            atomicReference.set(null);
            return new hi6();
        }
        atomicReference.set(hi6Var2.f);
        hi6Var2.f = null;
        hi6Var2.c = 0;
        return hi6Var2;
    }
}
