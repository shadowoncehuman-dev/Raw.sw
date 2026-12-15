package defpackage;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class cm2 extends iy {
    public final int[] G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm2(cb4 cb4Var, m85 m85Var, wo4 wo4Var) {
        super(cb4Var, m85Var, wo4Var);
        cb4Var.getClass();
        m85Var.getClass();
        wo4Var.getClass();
        SparseIntArray sparseIntArray = m85Var.a;
        if (sparseIntArray != null) {
            this.G = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i = 0; i < size; i++) {
                this.G[i] = sparseIntArray.keyAt(i);
            }
        } else {
            this.G = new int[0];
        }
        this.y.getClass();
        this.F.getClass();
    }

    @Override // defpackage.iy
    public final Object a(int i) {
        return new byte[i];
    }

    @Override // defpackage.iy
    public final void b(Object obj) {
        ((byte[]) obj).getClass();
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
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.iy
    public final int g(int i) {
        return i;
    }
}
