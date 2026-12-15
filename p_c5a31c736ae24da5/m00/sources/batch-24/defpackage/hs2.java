package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hs2 {
    public static final hs2 d;
    public final boolean a;
    public final fs2 b;
    public final gs2 c;

    static {
        fs2 fs2Var = fs2.d;
        gs2 gs2Var = gs2.b;
        d = new hs2(false, fs2Var, gs2Var);
        new hs2(true, fs2Var, gs2Var);
    }

    public hs2(boolean z, fs2 fs2Var, gs2 gs2Var) {
        fs2Var.getClass();
        gs2Var.getClass();
        this.a = z;
        this.b = fs2Var;
        this.c = gs2Var;
    }

    public final String toString() {
        StringBuilder sbM = bv0.m("HexFormat(\n    upperCase = ");
        sbM.append(this.a);
        sbM.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sbM, "        ");
        sbM.append('\n');
        sbM.append("    ),");
        sbM.append('\n');
        sbM.append("    number = NumberHexFormat(");
        sbM.append('\n');
        this.c.a(sbM, "        ");
        sbM.append('\n');
        sbM.append("    )");
        sbM.append('\n');
        sbM.append(")");
        return sbM.toString();
    }
}
