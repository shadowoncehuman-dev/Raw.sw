package defpackage;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx5 {
    public SparseArray a;
    public int b;
    public Set c;

    public final gx5 a(int i) {
        SparseArray sparseArray = this.a;
        gx5 gx5Var = (gx5) sparseArray.get(i);
        if (gx5Var != null) {
            return gx5Var;
        }
        gx5 gx5Var2 = new gx5();
        sparseArray.put(i, gx5Var2);
        return gx5Var2;
    }
}
