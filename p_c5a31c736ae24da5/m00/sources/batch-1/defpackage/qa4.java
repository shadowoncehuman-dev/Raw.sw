package defpackage;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qa4 extends iy {
    public final int[] G;

    public qa4(cb4 cb4Var, m85 m85Var, n85 n85Var) {
        super(cb4Var, m85Var, n85Var);
        SparseIntArray sparseIntArray = m85Var.a;
        sparseIntArray.getClass();
        this.G = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.G;
            if (i >= iArr.length) {
                this.y.getClass();
                this.F.getClass();
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // defpackage.iy
    public final void b(Object obj) {
        pa4 pa4Var = (pa4) obj;
        pa4Var.getClass();
        pa4Var.close();
    }

    @Override // defpackage.iy
    public final int e(int i) {
        if (i <= 0) {
            throw new hy(Integer.valueOf(i));
        }
        for (int i2 : this.G) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // defpackage.iy
    public final int f(Object obj) {
        pa4 pa4Var = (pa4) obj;
        pa4Var.getClass();
        return pa4Var.e();
    }

    @Override // defpackage.iy
    public final boolean i(Object obj) {
        pa4 pa4Var = (pa4) obj;
        pa4Var.getClass();
        return !pa4Var.isClosed();
    }

    @Override // defpackage.iy
    public final int g(int i) {
        return i;
    }
}
