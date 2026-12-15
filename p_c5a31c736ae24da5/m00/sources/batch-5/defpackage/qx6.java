package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qx6 {
    public static final qx6 A;
    public static final qx6 B;
    public static final /* synthetic */ qx6[] C;
    public static final qx6 x;
    public static final qx6 y;
    public static final qx6 z;

    static {
        qx6 qx6Var = new qx6("ALWAYS", 0);
        x = qx6Var;
        qx6 qx6Var2 = new qx6("ALWAYS_WITH_TEXT", 1);
        y = qx6Var2;
        qx6 qx6Var3 = new qx6("IF_ROOM", 2);
        z = qx6Var3;
        qx6 qx6Var4 = new qx6("IF_ROOM_WITH_TEXT", 3);
        A = qx6Var4;
        qx6 qx6Var5 = new qx6("NEVER", 4);
        B = qx6Var5;
        C = new qx6[]{qx6Var, qx6Var2, qx6Var3, qx6Var4, qx6Var5};
    }

    public static qx6 valueOf(String str) {
        return (qx6) Enum.valueOf(qx6.class, str);
    }

    public static qx6[] values() {
        return (qx6[]) C.clone();
    }
}
