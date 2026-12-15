package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class oz5 {
    public static final se1 a = se1.c;

    public static void a(fb0 fb0Var, StringBuilder sb) {
        so3 so3VarG = uq7.g(fb0Var);
        so3 so3VarU = fb0Var.U();
        se1 se1Var = a;
        if (so3VarG != null) {
            sb.append(se1Var.W(so3VarG.getType()));
            sb.append(".");
        }
        boolean z = (so3VarG == null || so3VarU == null) ? false : true;
        if (z) {
            sb.append("(");
        }
        if (so3VarU != null) {
            sb.append(se1Var.W(so3VarU.getType()));
            sb.append(".");
        }
        if (z) {
            sb.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(tk2 tk2Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        a(tk2Var, sb);
        vi4 name = ((g51) tk2Var).getName();
        name.getClass();
        se1 se1Var = a;
        sb.append(se1Var.O(name, true));
        List listK = tk2Var.K();
        listK.getClass();
        gl0.G0(listK, sb, ", ", "(", ")", di3.Q, 48);
        sb.append(": ");
        vn3 returnType = tk2Var.getReturnType();
        returnType.getClass();
        sb.append(se1Var.W(returnType));
        return sb.toString();
    }

    public static String c(rd5 rd5Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(rd5Var.T() ? "var " : "val ");
        a(rd5Var, sb);
        vi4 name = rd5Var.getName();
        name.getClass();
        se1 se1Var = a;
        sb.append(se1Var.O(name, true));
        sb.append(": ");
        vn3 type = rd5Var.getType();
        type.getClass();
        sb.append(se1Var.W(type));
        return sb.toString();
    }
}
