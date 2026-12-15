package defpackage;

import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ri6 {
    public final /* synthetic */ int a;
    public final List b;
    public final pd7[] c;
    public final k8 d;

    public ri6(int i, List list) {
        this.a = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.b = list;
                this.c = new pd7[list.size()];
                k8 k8Var = new k8(new k84(20, this));
                this.d = k8Var;
                k8Var.v(3);
                break;
            default:
                this.b = list;
                this.c = new pd7[list.size()];
                this.d = new k8(new k84(10, this));
                break;
        }
    }

    public void a(long j, y05 y05Var) {
        if (y05Var.a() < 9) {
            return;
        }
        int iM = y05Var.m();
        int iM2 = y05Var.m();
        int iA = y05Var.A();
        if (iM == 434 && iM2 == 1195456820 && iA == 3) {
            this.d.a(j, y05Var);
        }
    }

    public final void b(c12 c12Var, yt5 yt5Var) {
        int i = this.a;
        List list = this.b;
        pd7[] pd7VarArr = this.c;
        switch (i) {
            case 0:
                for (int i2 = 0; i2 < pd7VarArr.length; i2++) {
                    yt5Var.a();
                    yt5Var.b();
                    pd7 pd7VarU = c12Var.u(yt5Var.e, 3);
                    ue2 ue2Var = (ue2) list.get(i2);
                    String str = ue2Var.n;
                    t78.j("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ue2Var.a;
                    if (str2 == null) {
                        yt5Var.b();
                        str2 = (String) yt5Var.b;
                    }
                    te2 te2Var = new te2();
                    te2Var.a = str2;
                    te2Var.l = je4.p("video/mp2t");
                    te2Var.m = je4.p(str);
                    te2Var.e = ue2Var.e;
                    te2Var.d = ue2Var.d;
                    te2Var.J = ue2Var.K;
                    te2Var.p = ue2Var.q;
                    d37.m(te2Var, pd7VarU);
                    pd7VarArr[i2] = pd7VarU;
                }
                break;
            default:
                for (int i3 = 0; i3 < pd7VarArr.length; i3++) {
                    yt5Var.a();
                    yt5Var.b();
                    pd7 pd7VarU2 = c12Var.u(yt5Var.e, 3);
                    ue2 ue2Var2 = (ue2) list.get(i3);
                    String str3 = ue2Var2.n;
                    t78.j("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    te2 te2Var2 = new te2();
                    yt5Var.b();
                    te2Var2.a = (String) yt5Var.b;
                    te2Var2.l = je4.p("video/mp2t");
                    te2Var2.m = je4.p(str3);
                    te2Var2.e = ue2Var2.e;
                    te2Var2.d = ue2Var2.d;
                    te2Var2.J = ue2Var2.K;
                    te2Var2.p = ue2Var2.q;
                    d37.m(te2Var2, pd7VarU2);
                    pd7VarArr[i3] = pd7VarU2;
                }
                break;
        }
    }
}
