package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nr8 extends jb8 {
    public final HashMap A;
    public final bo2 z;

    public nr8(bo2 bo2Var) {
        super("require");
        this.A = new HashMap();
        this.z = bo2Var;
    }

    public final vb8 e(fk6 fk6Var, List list) {
        vb8 vb8Var;
        oc8.G("require", 1, list);
        String strJ = ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(0)).j();
        HashMap map = this.A;
        if (map.containsKey(strJ)) {
            return (vb8) map.get(strJ);
        }
        HashMap map2 = this.z.a;
        if (map2.containsKey(strJ)) {
            try {
                vb8Var = (vb8) ((Callable) map2.get(strJ)).call();
            } catch (Exception unused) {
                a66.m("Failed to create API implementation: ".concat(String.valueOf(strJ)));
                return null;
            }
        } else {
            vb8Var = vb8.p;
        }
        if (vb8Var instanceof jb8) {
            map.put(strJ, (jb8) vb8Var);
        }
        return vb8Var;
    }
}
