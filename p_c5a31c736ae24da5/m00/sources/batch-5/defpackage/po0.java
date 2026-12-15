package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class po0 implements gj6 {
    public final g06 x;
    public long y;

    public po0(List list, List list2) {
        b33 b33VarJ = e33.j();
        t78.g(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            b33VarJ.c(new oo0((gj6) list.get(i), (List) list2.get(i)));
        }
        this.x = b33VarJ.g();
        this.y = -9223372036854775807L;
    }

    public final boolean d() {
        int i = 0;
        while (true) {
            g06 g06Var = this.x;
            if (i >= g06Var.A) {
                return false;
            }
            if (((oo0) g06Var.get(i)).x.d()) {
                return true;
            }
            i++;
        }
    }

    public final long g() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            g06 g06Var = this.x;
            if (i >= g06Var.A) {
                break;
            }
            long jG = ((oo0) g06Var.get(i)).x.g();
            if (jG != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jG);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    public final boolean r(hv3 hv3Var) {
        boolean zR;
        boolean z = false;
        do {
            long jG = g();
            if (jG == Long.MIN_VALUE) {
                return z;
            }
            int i = 0;
            zR = false;
            while (true) {
                g06 g06Var = this.x;
                if (i >= g06Var.A) {
                    break;
                }
                long jG2 = ((oo0) g06Var.get(i)).x.g();
                boolean z2 = jG2 != Long.MIN_VALUE && jG2 <= hv3Var.a;
                if (jG2 == jG || z2) {
                    zR |= ((oo0) g06Var.get(i)).x.r(hv3Var);
                }
                i++;
            }
            z |= zR;
        } while (zR);
        return z;
    }

    public final long s() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            g06 g06Var = this.x;
            if (i >= g06Var.A) {
                break;
            }
            oo0 oo0Var = (oo0) g06Var.get(i);
            long jS = oo0Var.x.s();
            e33 e33Var = oo0Var.y;
            if ((e33Var.contains(1) || e33Var.contains(2) || e33Var.contains(4)) && jS != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jS);
            }
            if (jS != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jS);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.y = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.y;
        return j != -9223372036854775807L ? j : jMin2;
    }

    public final void x(long j) {
        int i = 0;
        while (true) {
            g06 g06Var = this.x;
            if (i >= g06Var.A) {
                return;
            }
            ((oo0) g06Var.get(i)).x(j);
            i++;
        }
    }
}
