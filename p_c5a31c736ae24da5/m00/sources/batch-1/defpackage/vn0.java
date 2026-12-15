package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface vn0 {
    default Object a(Class cls) {
        return n(nh5.a(cls));
    }

    default Set b(nh5 nh5Var) {
        return (Set) l(nh5Var).get();
    }

    default wg5 e(Class cls) {
        return m(nh5.a(cls));
    }

    wg5 l(nh5 nh5Var);

    wg5 m(nh5 nh5Var);

    default Object n(nh5 nh5Var) {
        wg5 wg5VarM = m(nh5Var);
        if (wg5VarM == null) {
            return null;
        }
        return wg5VarM.get();
    }
}
