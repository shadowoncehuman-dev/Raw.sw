package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kv1 implements tc6 {
    public boolean A;
    public lv1 B;
    public boolean C;
    public int D;
    public final ue2 x;
    public long[] z;
    public final be1 y = new be1(13);
    public long E = -9223372036854775807L;

    public kv1(lv1 lv1Var, ue2 ue2Var, boolean z) {
        this.x = ue2Var;
        this.B = lv1Var;
        this.z = lv1Var.b;
        a(lv1Var, z);
    }

    public final void a(lv1 lv1Var, boolean z) {
        int i = this.D;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.z[i - 1];
        this.A = z;
        this.B = lv1Var;
        long[] jArr = lv1Var.b;
        this.z = jArr;
        long j3 = this.E;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.D = sq7.b(jArr, j2, false);
            }
        } else {
            int iB = sq7.b(jArr, j3, true);
            this.D = iB;
            if (this.A && iB == this.z.length) {
                j = j3;
            }
            this.E = j;
        }
    }

    public final boolean h() {
        return true;
    }

    public final int l(long j) {
        int iMax = Math.max(this.D, sq7.b(this.z, j, true));
        int i = iMax - this.D;
        this.D = iMax;
        return i;
    }

    public final int o(d68 d68Var, i61 i61Var, int i) {
        int i2 = this.D;
        boolean z = i2 == this.z.length;
        if (z && !this.A) {
            ((w50) i61Var).y = 4;
            return -4;
        }
        if ((i & 2) != 0 || !this.C) {
            d68Var.z = this.x;
            this.C = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.D = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrI = this.y.i(this.B.a[i2]);
            i61Var.z(bArrI.length);
            i61Var.B.put(bArrI);
        }
        i61Var.D = this.z[i2];
        ((w50) i61Var).y = 1;
        return -4;
    }

    public final void b() {
    }
}
