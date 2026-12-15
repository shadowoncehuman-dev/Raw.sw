package defpackage;

import java.io.Serializable;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xl2 extends s3 implements Serializable {
    public static wl2 g(s3 s3Var, s3 s3Var2, int i, a58 a58Var, Class cls) {
        return new wl2(s3Var, Collections.EMPTY_LIST, s3Var2, new vl2(i, a58Var, true), cls);
    }

    public static wl2 h(s3 s3Var, Object obj, s3 s3Var2, int i, a58 a58Var, Class cls) {
        return new wl2(s3Var, obj, s3Var2, new vl2(i, a58Var, false), cls);
    }
}
