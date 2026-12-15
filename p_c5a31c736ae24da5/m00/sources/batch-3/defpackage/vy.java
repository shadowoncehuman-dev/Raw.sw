package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vy implements jy1 {
    public final md7 a;
    public final int b;
    public final int[] c;
    public final ue2[] d;
    public final long[] e;
    public int f;

    public vy(md7 md7Var, int[] iArr) {
        ue2[] ue2VarArr;
        int i = 0;
        t78.s(iArr.length > 0);
        md7Var.getClass();
        this.a = md7Var;
        int length = iArr.length;
        this.b = length;
        this.d = new ue2[length];
        int i2 = 0;
        while (true) {
            int length2 = iArr.length;
            ue2VarArr = this.d;
            if (i2 >= length2) {
                break;
            }
            ue2VarArr[i2] = md7Var.d[iArr[i2]];
            i2++;
        }
        Arrays.sort(ue2VarArr, new uy(0));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                this.e = new long[i3];
                return;
            } else {
                this.c[i] = md7Var.a(this.d[i]);
                i++;
            }
        }
    }

    @Override // defpackage.jy1
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // defpackage.jy1
    public final md7 c() {
        return this.a;
    }

    @Override // defpackage.jy1
    public final int e(ue2 ue2Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == ue2Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vy vyVar = (vy) obj;
            if (this.a.equals(vyVar.a) && Arrays.equals(this.c, vyVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jy1
    public final ue2 h(int i) {
        return this.d[i];
    }

    public final int hashCode() {
        if (this.f == 0) {
            this.f = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.f;
    }

    @Override // defpackage.jy1
    public final int i(int i) {
        return this.c[i];
    }

    @Override // defpackage.jy1
    public int j(long j, List list) {
        return list.size();
    }

    @Override // defpackage.jy1
    public final int k() {
        return this.c[d()];
    }

    @Override // defpackage.jy1
    public final ue2 l() {
        return this.d[d()];
    }

    @Override // defpackage.jy1
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.jy1
    public final boolean n(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !zA) {
            zA = (i2 == i || a(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], sq7.a(jElapsedRealtime, j));
        return true;
    }

    @Override // defpackage.jy1
    public final int s(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.jy1
    public void disable() {
    }

    @Override // defpackage.jy1
    public void enable() {
    }

    @Override // defpackage.jy1
    public final void g(boolean z) {
    }

    @Override // defpackage.jy1
    public void o(float f) {
    }
}
