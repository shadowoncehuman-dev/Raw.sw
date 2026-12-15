package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gv4 {
    public static final /* synthetic */ gv4[] A;
    public static final gv4 x;
    public static final gv4 y;
    public static final gv4 z;

    static {
        gv4 gv4Var = new gv4("NO_OP", 0);
        x = gv4Var;
        gv4 gv4Var2 = new gv4("ADD", 1);
        y = gv4Var2;
        gv4 gv4Var3 = new gv4("REMOVE", 2);
        z = gv4Var3;
        A = new gv4[]{gv4Var, gv4Var2, gv4Var3};
    }

    public static gv4 valueOf(String str) {
        return (gv4) Enum.valueOf(gv4.class, str);
    }

    public static gv4[] values() {
        return (gv4[]) A.clone();
    }
}
