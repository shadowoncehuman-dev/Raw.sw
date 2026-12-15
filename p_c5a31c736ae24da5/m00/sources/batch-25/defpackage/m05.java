package defpackage;

import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m05 extends un2 {
    public final Method f;
    public final int g;
    public final String h;
    public final v60 i;
    public final boolean j;

    public m05(Method method, int i, String str, boolean z) {
        v60 v60Var = v60.y;
        this.f = method;
        this.g = i;
        Objects.requireNonNull(str, "name == null");
        this.h = str;
        this.i = v60Var;
        this.j = z;
    }

    public final void c(m26 m26Var, Object obj) {
        String strU0;
        String str = this.h;
        if (obj == null) {
            throw vl8.G(this.f, this.g, dr0.j("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        this.i.getClass();
        String string = obj.toString();
        if (m26Var.c == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strU0 = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z = this.j;
            int i = 47;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                v50 v50Var = new v50();
                v50Var.K0(0, iCharCount, string);
                v50 v50Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (v50Var2 == null) {
                                v50Var2 = new v50();
                            }
                            v50Var2.M0(iCodePointAt2);
                            while (!v50Var2.F()) {
                                byte b = v50Var2.readByte();
                                v50Var.F0(37);
                                char[] cArr = m26.l;
                                v50Var.F0(cArr[((b & 255) >> 4) & 15]);
                                v50Var.F0(cArr[b & 15]);
                            }
                        } else {
                            v50Var.M0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                }
                strU0 = v50Var.u0();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = m26Var.c.replace("{" + str + "}", strU0);
        if (m26.m.matcher(strReplace).matches()) {
            p70.s("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        } else {
            m26Var.c = strReplace;
        }
    }
}
