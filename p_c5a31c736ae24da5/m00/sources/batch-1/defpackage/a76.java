package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a76 extends un2 {
    @Override // defpackage.un2
    public final void r(qz3 qz3Var, float f, float f2) {
        float f3 = f2 * f;
        qz3Var.d(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        om6 om6Var = new om6(0.0f, 0.0f, f4, f4);
        om6Var.f = 180.0f;
        om6Var.g = 90.0f;
        ((ArrayList) qz3Var.f).add(om6Var);
        mm6 mm6Var = new mm6(om6Var);
        qz3Var.a(180.0f);
        ((ArrayList) qz3Var.g).add(mm6Var);
        qz3Var.d = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        qz3Var.b = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        qz3Var.c = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
