package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r61 implements r9 {
    public int A;
    public int z;
    public final boolean x = true;
    public final int y = 65536;
    public int B = 0;
    public q9[] C = new q9[100];

    public final synchronized void a(x40 x40Var) {
        while (x40Var != null) {
            try {
                q9[] q9VarArr = this.C;
                int i = this.B;
                this.B = i + 1;
                q9 q9Var = (q9) x40Var.z;
                q9Var.getClass();
                q9VarArr[i] = q9Var;
                this.A--;
                x40Var = (x40) x40Var.A;
                if (x40Var == null || ((q9) x40Var.z) == null) {
                    x40Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    public final synchronized void b(int i) {
        boolean z = i < this.z;
        this.z = i;
        if (z) {
            k();
        }
    }

    public final synchronized void g(q9 q9Var) {
        q9[] q9VarArr = this.C;
        int i = this.B;
        this.B = i + 1;
        q9VarArr[i] = q9Var;
        this.A--;
        notifyAll();
    }

    public final synchronized q9 h() {
        q9 q9Var;
        try {
            int i = this.A + 1;
            this.A = i;
            int i2 = this.B;
            if (i2 > 0) {
                q9[] q9VarArr = this.C;
                int i3 = i2 - 1;
                this.B = i3;
                q9Var = q9VarArr[i3];
                q9Var.getClass();
                this.C[this.B] = null;
            } else {
                q9 q9Var2 = new q9(new byte[this.y], 0);
                q9[] q9VarArr2 = this.C;
                if (i > q9VarArr2.length) {
                    this.C = (q9[]) Arrays.copyOf(q9VarArr2, q9VarArr2.length * 2);
                }
                q9Var = q9Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return q9Var;
    }

    public final synchronized void k() {
        int iMax = Math.max(0, sq7.g(this.z, this.y) - this.A);
        int i = this.B;
        if (iMax >= i) {
            return;
        }
        Arrays.fill(this.C, iMax, i, (Object) null);
        this.B = iMax;
    }

    public final int p() {
        return this.y;
    }
}
