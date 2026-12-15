package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ g1 y;

    public /* synthetic */ f1(g1 g1Var, int i) {
        this.x = i;
        this.y = g1Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        g1 g1Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                ja4 ja4VarD0 = g1Var.d0();
                c1 c1Var = new c1(1, this);
                xt1 xt1Var = oi7.a;
                if (au1.f(g1Var)) {
                    return au1.c(zt1.H, g1Var.toString());
                }
                eh7 eh7VarO = g1Var.o();
                if (eh7VarO == null) {
                    oi7.a(12);
                    throw null;
                }
                if (ja4VarD0 == null) {
                    oi7.a(13);
                    throw null;
                }
                List listD = oi7.d(eh7VarO.getParameters());
                zg7.y.getClass();
                return l70.I(zg7.z, eh7VarO, listD, false, ja4VarD0, c1Var);
            case 1:
                return new b53(g1Var.d0());
            default:
                return new so3(g1Var);
        }
    }
}
