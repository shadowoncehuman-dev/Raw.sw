package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface nb8 {
    static vb8 c(nb8 nb8Var, ac8 ac8Var, fk6 fk6Var, ArrayList arrayList) {
        String str = ac8Var.x;
        if (nb8Var.i(str)) {
            vb8 vb8VarA = nb8Var.a(str);
            if (vb8VarA instanceof jb8) {
                return ((jb8) vb8VarA).e(fk6Var, arrayList);
            }
            p70.s(dr0.t(str, " is not a function"));
            return null;
        }
        if ("hasOwnProperty".equals(str)) {
            oc8.G("hasOwnProperty", 1, arrayList);
            return nb8Var.i(((ca7) fk6Var.y).e(fk6Var, (vb8) arrayList.get(0)).j()) ? vb8.u : vb8.v;
        }
        p70.s(dr0.i("Object has no function ", str));
        return null;
    }

    vb8 a(String str);

    void f(String str, vb8 vb8Var);

    boolean i(String str);
}
