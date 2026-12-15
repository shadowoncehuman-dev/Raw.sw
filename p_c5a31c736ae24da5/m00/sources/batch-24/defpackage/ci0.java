package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ci0 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public ci0(String str) {
        this.a = str;
    }

    public static void a(ci0 ci0Var, String str, rd3 rd3Var) {
        ci0Var.getClass();
        if (!ci0Var.c.add(str)) {
            StringBuilder sbN = bv0.n("Element with name '", str, "' is already registered in ");
            sbN.append(ci0Var.a);
            throw new IllegalArgumentException(sbN.toString().toString());
        }
        ci0Var.b.add(str);
        ci0Var.d.add(rd3Var);
        ci0Var.e.add(dr1.x);
        ci0Var.f.add(false);
    }
}
