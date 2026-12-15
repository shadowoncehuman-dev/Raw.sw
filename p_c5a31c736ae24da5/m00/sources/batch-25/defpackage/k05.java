package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k05 extends un2 {
    public final /* synthetic */ int f;
    public final Method g;
    public final int h;

    public /* synthetic */ k05(Method method, int i, int i2) {
        this.f = i2;
        this.g = method;
        this.h = i;
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.f;
        int i2 = this.h;
        Method method = this.g;
        switch (i) {
            case 0:
                fr2 fr2Var = (fr2) obj;
                if (fr2Var == null) {
                    throw vl8.G(method, i2, "Headers parameter must not be null.", new Object[0]);
                }
                rr5 rr5Var = m26Var.f;
                rr5Var.getClass();
                int size = fr2Var.size();
                for (int i3 = 0; i3 < size; i3++) {
                    rr5Var.I(fr2Var.b(i3), fr2Var.f(i3));
                }
                return;
            default:
                if (obj == null) {
                    throw vl8.G(method, i2, "@Url parameter is null.", new Object[0]);
                }
                m26Var.c = obj.toString();
                return;
        }
    }
}
