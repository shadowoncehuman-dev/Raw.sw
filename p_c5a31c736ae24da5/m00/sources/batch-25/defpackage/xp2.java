package defpackage;

import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xp2 implements zt0 {
    public static final t94 z;
    public final vp2 x;
    public final rg7 y;

    static {
        Pattern pattern = t94.d;
        z = ej2.m("application/json; charset=UTF-8");
    }

    public xp2(vp2 vp2Var, rg7 rg7Var) {
        this.x = vp2Var;
        this.y = rg7Var;
    }

    @Override // defpackage.zt0
    public final Object i(Object obj) {
        v50 v50Var = new v50();
        df3 df3Var = new df3(new OutputStreamWriter(new u50(v50Var, 0), StandardCharsets.UTF_8));
        df3Var.C = this.x.f;
        df3Var.B = false;
        df3Var.E = false;
        this.y.b(df3Var, obj);
        df3Var.close();
        return k26.create(z, v50Var.t(v50Var.y));
    }
}
