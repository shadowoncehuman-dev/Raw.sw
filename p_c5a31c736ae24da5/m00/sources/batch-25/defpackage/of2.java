package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class of2 {
    public static final vi4 e = vi4.g("<root>");
    public final String a;
    public transient nf2 b;
    public transient of2 c;
    public transient vi4 d;

    static {
        Pattern.compile("\\.").getClass();
    }

    public of2(nf2 nf2Var, String str) {
        str.getClass();
        this.a = str;
        this.b = nf2Var;
    }

    public static final List e(of2 of2Var) {
        if (of2Var.c()) {
            return new ArrayList();
        }
        of2 of2Var2 = of2Var.c;
        if (of2Var2 == null) {
            if (of2Var.c()) {
                a66.m("root");
                return null;
            }
            of2Var.b();
            of2Var2 = of2Var.c;
            of2Var2.getClass();
        }
        List listE = e(of2Var2);
        listE.add(of2Var.f());
        return listE;
    }

    public final of2 a(vi4 vi4Var) {
        String strB;
        vi4Var.getClass();
        if (c()) {
            strB = vi4Var.b();
        } else {
            strB = this.a + '.' + vi4Var.b();
        }
        strB.getClass();
        return new of2(strB, this, vi4Var);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z) {
                break;
            }
            if (cCharAt == '`') {
                z = !z;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length >= 0) {
            this.d = vi4.d(str.substring(length + 1));
            this.c = new of2(str.substring(0, length));
        } else {
            this.d = vi4.d(str);
            this.c = nf2.c.a;
        }
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || m17.p0(this.a, '<', 0, 6) < 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof of2) {
            return t73.d(this.a, ((of2) obj).a);
        }
        return false;
    }

    public final vi4 f() {
        vi4 vi4Var = this.d;
        if (vi4Var != null) {
            return vi4Var;
        }
        if (c()) {
            a66.m("root");
            return null;
        }
        b();
        vi4 vi4Var2 = this.d;
        vi4Var2.getClass();
        return vi4Var2;
    }

    public final nf2 g() {
        nf2 nf2Var = this.b;
        if (nf2Var != null) {
            return nf2Var;
        }
        nf2 nf2Var2 = new nf2(this);
        this.b = nf2Var2;
        return nf2Var2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String strB = e.b();
        strB.getClass();
        return strB;
    }

    public of2(String str) {
        this.a = str;
    }

    public of2(String str, of2 of2Var, vi4 vi4Var) {
        this.a = str;
        this.c = of2Var;
        this.d = vi4Var;
    }
}
