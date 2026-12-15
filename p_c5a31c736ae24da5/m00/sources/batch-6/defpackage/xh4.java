package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xh4 {
    public final x80 a;
    public t94 b;
    public final ArrayList c;

    public xh4() {
        String strE = dr0.e();
        x80 x80Var = x80.A;
        this.a = pr2.j(strE);
        this.b = zh4.e;
        this.c = new ArrayList();
    }

    public final void a(fr2 fr2Var, k26 k26Var) {
        k26Var.getClass();
        if (fr2Var.a("Content-Type") != null) {
            p70.s("Unexpected header: Content-Type");
        } else if (fr2Var.a("Content-Length") != null) {
            p70.s("Unexpected header: Content-Length");
        } else {
            this.c.add(new yh4(fr2Var, k26Var));
        }
    }

    public final zh4 b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            a66.m("Multipart body must have at least one part.");
            return null;
        }
        return new zh4(this.a, this.b, rq7.w(arrayList));
    }

    public final void c(t94 t94Var) {
        t94Var.getClass();
        if (t94Var.b.equals("multipart")) {
            this.b = t94Var;
        } else {
            jf4.o(t94Var, "multipart != ");
        }
    }
}
