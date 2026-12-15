package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class jz5 {
    public nh3 b(Class cls) {
        return new ai0(cls);
    }

    public ci3 c(Class cls) {
        return new uz4(cls);
    }

    public String h(mk2 mk2Var) {
        String string = mk2Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String i(go3 go3Var) {
        return h(go3Var);
    }

    public fk3 j(nh3 nh3Var, List list, boolean z) {
        return new fi7(nh3Var, list, z);
    }

    public ki3 a(xk2 xk2Var) {
        return xk2Var;
    }

    public si3 d(ji4 ji4Var) {
        return ji4Var;
    }

    public kj3 e(jw3 jw3Var) {
        return jw3Var;
    }

    public oj3 f(vd5 vd5Var) {
        return vd5Var;
    }

    public sj3 g(wd5 wd5Var) {
        return wd5Var;
    }
}
