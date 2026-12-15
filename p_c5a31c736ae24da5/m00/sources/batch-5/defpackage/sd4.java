package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sd4 {
    public final SparseArray a;
    public dj7 b;

    public sd4(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(dj7 dj7Var, int i, int i2) {
        int iA = dj7Var.a(i);
        SparseArray sparseArray = this.a;
        sd4 sd4Var = sparseArray == null ? null : (sd4) sparseArray.get(iA);
        if (sd4Var == null) {
            sd4Var = new sd4(1);
            sparseArray.put(dj7Var.a(i), sd4Var);
        }
        if (i2 > i) {
            sd4Var.a(dj7Var, i + 1, i2);
        } else {
            sd4Var.b = dj7Var;
        }
    }
}
