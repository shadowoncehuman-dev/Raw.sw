package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ax6 {
    public static final ax6 A;
    public static final /* synthetic */ ax6[] B;
    public static final ax6 x;
    public static final ax6 y;
    public static final ax6 z;

    static {
        ax6 ax6Var = new ax6("BACKGROUND", 0);
        x = ax6Var;
        ax6 ax6Var2 = new ax6("LEADING", 1);
        y = ax6Var2;
        ax6 ax6Var3 = new ax6("CENTER", 2);
        z = ax6Var3;
        ax6 ax6Var4 = new ax6("TRAILING", 3);
        A = ax6Var4;
        B = new ax6[]{ax6Var, ax6Var2, ax6Var3, ax6Var4};
    }

    public static ax6 valueOf(String str) {
        return (ax6) Enum.valueOf(ax6.class, str);
    }

    public static ax6[] values() {
        return (ax6[]) B.clone();
    }
}
