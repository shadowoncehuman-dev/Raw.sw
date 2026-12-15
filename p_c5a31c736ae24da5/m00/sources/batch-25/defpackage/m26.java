package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m26 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final jv2 b;
    public String c;
    public iv2 d;
    public final nc1 e = new nc1(5);
    public final rr5 f;
    public t94 g;
    public final boolean h;
    public final xh4 i;
    public final vd2 j;
    public k26 k;

    public m26(String str, jv2 jv2Var, String str2, fr2 fr2Var, t94 t94Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = jv2Var;
        this.c = str2;
        this.g = t94Var;
        this.h = z;
        if (fr2Var != null) {
            this.f = fr2Var.c();
        } else {
            this.f = new rr5(18);
        }
        if (z2) {
            this.j = new vd2(0);
        } else if (z3) {
            xh4 xh4Var = new xh4();
            this.i = xh4Var;
            xh4Var.c(zh4.f);
        }
    }

    public final void a(String str, String str2, boolean z) {
        vd2 vd2Var = this.j;
        if (z) {
            vd2Var.getClass();
            str.getClass();
            vd2Var.a.add(wo4.i(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            vd2Var.b.add(wo4.i(str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            return;
        }
        vd2Var.getClass();
        str.getClass();
        vd2Var.a.add(wo4.i(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
        vd2Var.b.add(wo4.i(str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
    }

    public final void b(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = t94.d;
                this.g = ej2.m(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(dr0.i("Malformed content type: ", str2), e);
            }
        }
        rr5 rr5Var = this.f;
        if (z) {
            rr5Var.J(str, str2);
        } else {
            rr5Var.G(str, str2);
        }
    }

    public final void c(String str, String str2, boolean z) {
        iv2 iv2Var;
        String str3 = this.c;
        if (str3 != null) {
            jv2 jv2Var = this.b;
            jv2Var.getClass();
            try {
                iv2Var = new iv2(0);
                iv2Var.g(jv2Var, str3);
            } catch (IllegalArgumentException unused) {
                iv2Var = null;
            }
            this.d = iv2Var;
            if (iv2Var == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(jv2Var);
                String str4 = this.c;
                sb.append(", Relative: ");
                sb.append(str4);
                throw new IllegalArgumentException(sb.toString());
            }
            this.c = null;
        }
        iv2 iv2Var2 = this.d;
        if (z) {
            iv2Var2.getClass();
            str.getClass();
            if (((ArrayList) iv2Var2.i) == null) {
                iv2Var2.i = new ArrayList();
            }
            ArrayList arrayList = (ArrayList) iv2Var2.i;
            arrayList.getClass();
            arrayList.add(wo4.i(str, 0, 0, " \"'<>#&=", 211));
            ArrayList arrayList2 = (ArrayList) iv2Var2.i;
            arrayList2.getClass();
            arrayList2.add(str2 != null ? wo4.i(str2, 0, 0, " \"'<>#&=", 211) : null);
            return;
        }
        iv2Var2.getClass();
        str.getClass();
        if (((ArrayList) iv2Var2.i) == null) {
            iv2Var2.i = new ArrayList();
        }
        ArrayList arrayList3 = (ArrayList) iv2Var2.i;
        arrayList3.getClass();
        arrayList3.add(wo4.i(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
        ArrayList arrayList4 = (ArrayList) iv2Var2.i;
        arrayList4.getClass();
        arrayList4.add(str2 != null ? wo4.i(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
    }
}
