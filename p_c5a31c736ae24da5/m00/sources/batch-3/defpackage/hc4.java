package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hc4 implements ny0 {
    public static final ro0 b = new ro0(new s70(new g84(26), hl4.y), new s70(new g84(27), hl4.z));
    public final ArrayList a = new ArrayList();

    @Override // defpackage.ny0
    public final long a(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((oy0) arrayList.get(i)).b;
            long j3 = ((oy0) arrayList.get(i)).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
            i++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.ny0
    public final boolean b(oy0 oy0Var, long j) {
        long j2 = oy0Var.b;
        t78.g(j2 != -9223372036854775807L);
        t78.g(oy0Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < oy0Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((oy0) arrayList.get(size)).b) {
                arrayList.add(size + 1, oy0Var);
                return z;
            }
        }
        arrayList.add(0, oy0Var);
        return z;
    }

    @Override // defpackage.ny0
    public final e33 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((oy0) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    oy0 oy0Var = (oy0) arrayList.get(i);
                    if (j >= oy0Var.b && j < oy0Var.d) {
                        arrayList2.add(oy0Var);
                    }
                    if (j < oy0Var.b) {
                        break;
                    }
                }
                g06 g06VarT = e33.t(b, arrayList2);
                b33 b33VarJ = e33.j();
                for (int i2 = 0; i2 < g06VarT.A; i2++) {
                    b33VarJ.e(((oy0) g06VarT.get(i2)).a);
                }
                return b33VarJ.g();
            }
        }
        c33 c33Var = e33.y;
        return g06.B;
    }

    @Override // defpackage.ny0
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.ny0
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((oy0) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((oy0) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((oy0) arrayList.get(i)).b;
            long j3 = ((oy0) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.ny0
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((oy0) arrayList.get(i)).b;
            if (j > j2 && j > ((oy0) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
