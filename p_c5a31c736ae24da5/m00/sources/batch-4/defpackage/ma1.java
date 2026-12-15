package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma1 {
    public final String a;
    public int b;
    public long c;
    public final z84 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ na1 g;

    public ma1(na1 na1Var, String str, int i, z84 z84Var) {
        this.g = na1Var;
        this.a = str;
        this.b = i;
        this.c = z84Var == null ? -1L : z84Var.d;
        if (z84Var == null || !z84Var.b()) {
            return;
        }
        this.d = z84Var;
    }

    public final boolean a(y9 y9Var) {
        z84 z84Var = y9Var.d;
        kb7 kb7Var = y9Var.b;
        if (z84Var == null) {
            return this.b != y9Var.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (z84Var.d > j) {
            return true;
        }
        z84 z84Var2 = this.d;
        if (z84Var2 == null) {
            return false;
        }
        int i = z84Var2.b;
        int iB = kb7Var.b(z84Var.a);
        int iB2 = kb7Var.b(z84Var2.a);
        if (z84Var.d < z84Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!z84Var.b()) {
            int i2 = z84Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = z84Var.b;
        int i4 = z84Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > z84Var2.c;
        }
        return true;
    }

    public final boolean b(kb7 kb7Var, kb7 kb7Var2) {
        z84 z84Var;
        int i = this.b;
        if (i < kb7Var.o()) {
            na1 na1Var = this.g;
            jb7 jb7Var = na1Var.a;
            kb7Var.n(i, jb7Var);
            int i2 = jb7Var.m;
            while (true) {
                if (i2 > jb7Var.n) {
                    i = -1;
                    break;
                }
                int iB = kb7Var2.b(kb7Var.l(i2));
                if (iB != -1) {
                    i = kb7Var2.f(iB, na1Var.b, false).c;
                    break;
                }
                i2++;
            }
        } else if (i >= kb7Var2.o()) {
            i = -1;
            break;
        }
        this.b = i;
        return i != -1 && ((z84Var = this.d) == null || kb7Var2.b(z84Var.a) != -1);
    }
}
