package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h05 extends un2 {
    public final Method f;
    public final int g;
    public final zt0 h;

    public h05(Method method, int i, zt0 zt0Var) {
        this.f = method;
        this.g = i;
        this.h = zt0Var;
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.g;
        Method method = this.f;
        if (obj == null) {
            throw vl8.G(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            m26Var.k = (k26) this.h.i(obj);
        } catch (IOException e) {
            throw vl8.H(method, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
