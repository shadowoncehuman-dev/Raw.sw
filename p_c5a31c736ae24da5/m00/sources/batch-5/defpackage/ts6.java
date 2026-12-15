package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ts6 implements Comparable {
    public float B;
    public int I;
    public boolean x;
    public int y = -1;
    public int z = -1;
    public int A = 0;
    public boolean C = false;
    public final float[] D = new float[9];
    public final float[] E = new float[9];
    public sk[] F = new sk[16];
    public int G = 0;
    public int H = 0;

    public ts6(int i) {
        this.I = i;
    }

    public final void a(sk skVar) {
        int i = 0;
        while (true) {
            int i2 = this.G;
            sk[] skVarArr = this.F;
            if (i >= i2) {
                if (i2 >= skVarArr.length) {
                    this.F = (sk[]) Arrays.copyOf(skVarArr, skVarArr.length * 2);
                }
                sk[] skVarArr2 = this.F;
                int i3 = this.G;
                skVarArr2[i3] = skVar;
                this.G = i3 + 1;
                return;
            }
            if (skVarArr[i] == skVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(sk skVar) {
        int i = this.G;
        int i2 = 0;
        while (i2 < i) {
            if (this.F[i2] == skVar) {
                while (i2 < i - 1) {
                    sk[] skVarArr = this.F;
                    int i3 = i2 + 1;
                    skVarArr[i2] = skVarArr[i3];
                    i2 = i3;
                }
                this.G--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.I = 5;
        this.A = 0;
        this.y = -1;
        this.z = -1;
        this.B = 0.0f;
        this.C = false;
        int i = this.G;
        for (int i2 = 0; i2 < i; i2++) {
            this.F[i2] = null;
        }
        this.G = 0;
        this.H = 0;
        this.x = false;
        Arrays.fill(this.E, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.y - ((ts6) obj).y;
    }

    public final void d(as3 as3Var, float f) {
        this.B = f;
        this.C = true;
        int i = this.G;
        this.z = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.F[i2].h(as3Var, this, false);
        }
        this.G = 0;
    }

    public final void e(as3 as3Var, sk skVar) {
        int i = this.G;
        for (int i2 = 0; i2 < i; i2++) {
            this.F[i2].i(as3Var, skVar, false);
        }
        this.G = 0;
    }

    public final String toString() {
        return "" + this.y;
    }
}
