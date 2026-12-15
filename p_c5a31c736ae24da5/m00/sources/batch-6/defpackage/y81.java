package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y81 {
    public static final int[] c = {8, 13, 11, 2, 0, 1, 7};
    public v60 a;
    public boolean b;

    public static void a(int i, ArrayList arrayList) {
        if (ml6.z(c, i, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    public ue2 b(ue2 ue2Var) {
        if (!this.b || !this.a.e(ue2Var)) {
            return ue2Var;
        }
        te2 te2VarA = ue2Var.a();
        String str = ue2Var.k;
        te2VarA.m = je4.p("application/x-media3-cues");
        te2VarA.K = this.a.o(ue2Var);
        StringBuilder sb = new StringBuilder();
        sb.append(ue2Var.n);
        sb.append(str != null ? " ".concat(str) : "");
        te2VarA.j = sb.toString();
        te2VarA.r = Long.MAX_VALUE;
        return new ue2(te2VarA);
    }
}
