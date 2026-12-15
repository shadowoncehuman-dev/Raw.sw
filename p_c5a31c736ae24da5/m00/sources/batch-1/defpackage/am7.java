package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class am7 {
    public abstract bm7 a(Object obj);

    public final boolean b(int i, tk0 tk0Var, Object obj) throws k83 {
        int i2 = tk0Var.b;
        sk0 sk0Var = tk0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            tk0Var.w(0);
            ((bm7) obj).c(i3 << 3, Long.valueOf(sk0Var.n()));
            return true;
        }
        if (i4 == 1) {
            tk0Var.w(1);
            ((bm7) obj).c((i3 << 3) | 1, Long.valueOf(sk0Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((bm7) obj).c((i3 << 3) | 2, tk0Var.e());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw k83.b();
            }
            tk0Var.w(5);
            ((bm7) obj).c(5 | (i3 << 3), Integer.valueOf(sk0Var.j()));
            return true;
        }
        bm7 bm7Var = new bm7(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new k83("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (tk0Var.a() != Integer.MAX_VALUE && b(i7, tk0Var, bm7Var)) {
        }
        if (i6 != tk0Var.b) {
            throw new k83("Protocol message end-group tag did not match expected tag.");
        }
        if (bm7Var.e) {
            bm7Var.e = false;
        }
        ((bm7) obj).c(i5 | 3, bm7Var);
        return true;
    }
}
