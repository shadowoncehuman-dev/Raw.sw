package defpackage;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j05 extends un2 {
    public final /* synthetic */ int f;
    public final Method g;
    public final int h;
    public final boolean i;

    public /* synthetic */ j05(int i, int i2, Method method, boolean z) {
        this.f = i2;
        this.g = method;
        this.h = i;
        this.i = z;
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.f;
        boolean z = this.i;
        Method method = this.g;
        int i2 = this.h;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                if (map == null) {
                    throw vl8.G(method, i2, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vl8.G(method, i2, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vl8.G(method, i2, dr0.j("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw vl8.G(method, i2, "Field map value '" + value + "' converted to null by " + v60.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    m26Var.a(str, string, z);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                if (map2 == null) {
                    throw vl8.G(method, i2, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw vl8.G(method, i2, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw vl8.G(method, i2, dr0.j("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    m26Var.b(str2, value2.toString(), z);
                }
                return;
            default:
                Map map3 = (Map) obj;
                if (map3 == null) {
                    throw vl8.G(method, i2, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw vl8.G(method, i2, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw vl8.G(method, i2, dr0.j("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw vl8.G(method, i2, "Query map value '" + value3 + "' converted to null by " + v60.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    m26Var.c(str3, string2, z);
                }
                return;
        }
    }
}
