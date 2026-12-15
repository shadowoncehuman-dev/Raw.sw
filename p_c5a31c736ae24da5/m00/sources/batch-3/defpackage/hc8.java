package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hc8 implements Comparator {
    public final /* synthetic */ jb8 x;
    public final /* synthetic */ fk6 y;

    public hc8(jb8 jb8Var, fk6 fk6Var) {
        this.x = jb8Var;
        this.y = fk6Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        vb8 vb8Var = (vb8) obj;
        vb8 vb8Var2 = (vb8) obj2;
        if (vb8Var instanceof bc8) {
            return !(vb8Var2 instanceof bc8) ? 1 : 0;
        }
        if (vb8Var2 instanceof bc8) {
            return -1;
        }
        jb8 jb8Var = this.x;
        return jb8Var == null ? vb8Var.j().compareTo(vb8Var2.j()) : (int) oc8.N(jb8Var.e(this.y, Arrays.asList(vb8Var, vb8Var2)).g().doubleValue());
    }
}
