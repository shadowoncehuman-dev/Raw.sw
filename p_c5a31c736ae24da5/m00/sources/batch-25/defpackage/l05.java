package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l05 extends un2 {
    public final /* synthetic */ int f = 0;
    public final Method g;
    public final int h;
    public final zt0 i;
    public final Object j;

    public l05(Method method, int i, zt0 zt0Var, String str) {
        this.g = method;
        this.h = i;
        this.i = zt0Var;
        this.j = str;
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.f;
        zt0 zt0Var = this.i;
        Object obj2 = this.j;
        Method method = this.g;
        int i2 = this.h;
        switch (i) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    m26Var.i.a((fr2) obj2, (k26) zt0Var.i(obj));
                    return;
                } catch (IOException e) {
                    throw vl8.G(method, i2, "Unable to convert " + obj + " to RequestBody", new Object[]{e});
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw vl8.G(method, i2, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vl8.G(method, i2, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vl8.G(method, i2, dr0.j("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    m26Var.i.a(un2.J(new String[]{"Content-Disposition", dr0.j("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2}), (k26) zt0Var.i(value));
                }
                return;
        }
    }

    public l05(Method method, int i, fr2 fr2Var, zt0 zt0Var) {
        this.g = method;
        this.h = i;
        this.j = fr2Var;
        this.i = zt0Var;
    }
}
