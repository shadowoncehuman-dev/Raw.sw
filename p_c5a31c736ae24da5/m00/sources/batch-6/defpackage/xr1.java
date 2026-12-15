package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xr1 implements ny0 {
    public final ArrayList a;

    public xr1(int i) {
        switch (i) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((oy0) arrayList.get(0)).b) {
            return ((oy0) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            oy0 oy0Var = (oy0) arrayList.get(i);
            long j2 = oy0Var.b;
            long j3 = oy0Var.b;
            if (j < j2) {
                long j4 = ((oy0) arrayList.get(i - 1)).d;
                return (j4 == -9223372036854775807L || j4 <= j || j4 >= j3) ? j3 : j4;
            }
        }
        long j5 = ((oy0) sn2.m(arrayList)).d;
        if (j5 == -9223372036854775807L || j >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 */
    public boolean b(oy0 oy0Var, long j) {
        boolean z;
        long j2 = oy0Var.b;
        t78.g(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = oy0Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((oy0) arrayList.get(size)).b) {
                arrayList.add(size + 1, oy0Var);
                return z;
            }
            if (((oy0) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, oy0Var);
        return z;
    }

    public e33 c(long j) {
        int iF = f(j);
        if (iF == 0) {
            c33 c33Var = e33.y;
            return g06.B;
        }
        oy0 oy0Var = (oy0) this.a.get(iF - 1);
        long j2 = oy0Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return oy0Var.a;
        }
        c33 c33Var2 = e33.y;
        return g06.B;
    }

    public void clear() {
        this.a.clear();
    }

    public long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((oy0) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((oy0) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                oy0 oy0Var = (oy0) arrayList.get(i - 1);
                long j3 = oy0Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? oy0Var.b : j3;
            }
        }
        oy0 oy0Var2 = (oy0) sn2.m(arrayList);
        long j4 = oy0Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? oy0Var2.b : j4;
    }

    public void e(long j) {
        int iF = f(j);
        if (iF == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((oy0) arrayList.get(iF - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iF--;
        }
        arrayList.subList(0, iF).clear();
    }

    public int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((oy0) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }
}
