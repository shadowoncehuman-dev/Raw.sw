package defpackage;

import android.util.Pair;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kb7 {
    public static final gb7 a = new gb7();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = sq7.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
        d = Integer.toString(2, 36);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, hb7 hb7Var, jb7 jb7Var, int i2, boolean z) {
        int i3 = f(i, hb7Var, false).c;
        if (m(i3, jb7Var, 0L).n != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, jb7Var, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        a2.f();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof kb7) {
                kb7 kb7Var = (kb7) obj;
                if (kb7Var.o() == o() && kb7Var.h() == h()) {
                    jb7 jb7Var = new jb7();
                    hb7 hb7Var = new hb7();
                    jb7 jb7Var2 = new jb7();
                    hb7 hb7Var2 = new hb7();
                    for (int i = 0; i < o(); i++) {
                        if (m(i, jb7Var, 0L).equals(kb7Var.m(i, jb7Var2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < h(); i2++) {
                        if (f(i2, hb7Var, true).equals(kb7Var.f(i2, hb7Var2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == kb7Var.a(true) && (iC = c(true)) == kb7Var.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == kb7Var.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract hb7 f(int i, hb7 hb7Var, boolean z);

    public hb7 g(Object obj, hb7 hb7Var) {
        return f(b(obj), hb7Var, true);
    }

    public abstract int h();

    public int hashCode() {
        jb7 jb7Var = new jb7();
        hb7 hb7Var = new hb7();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, jb7Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, hb7Var, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(jb7 jb7Var, hb7 hb7Var, int i, long j) {
        Pair pairJ = j(jb7Var, hb7Var, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(jb7 jb7Var, hb7 hb7Var, int i, long j, long j2) {
        t78.l(i, o());
        m(i, jb7Var, j2);
        if (j == -9223372036854775807L) {
            j = jb7Var.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = jb7Var.m;
        f(i2, hb7Var, false);
        while (i2 < jb7Var.n && hb7Var.e != j) {
            int i3 = i2 + 1;
            if (f(i3, hb7Var, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, hb7Var, true);
        long jMin = j - hb7Var.e;
        long j3 = hb7Var.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = hb7Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        a2.f();
        return 0;
    }

    public abstract Object l(int i);

    public abstract jb7 m(int i, jb7 jb7Var, long j);

    public final void n(int i, jb7 jb7Var) {
        m(i, jb7Var, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
