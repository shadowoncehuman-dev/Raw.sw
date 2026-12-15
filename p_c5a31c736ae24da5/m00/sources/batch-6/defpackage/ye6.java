package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ye6 {
    public static final ye6 A;
    public static final /* synthetic */ ye6[] B;
    public static final ye6 x;
    public static final ye6 y;
    public static final ye6 z;

    static {
        ye6 ye6Var = new ye6("DID_APPEAR", 0);
        x = ye6Var;
        ye6 ye6Var2 = new ye6("WILL_APPEAR", 1);
        y = ye6Var2;
        ye6 ye6Var3 = new ye6("DID_DISAPPEAR", 2);
        z = ye6Var3;
        ye6 ye6Var4 = new ye6("WILL_DISAPPEAR", 3);
        A = ye6Var4;
        B = new ye6[]{ye6Var, ye6Var2, ye6Var3, ye6Var4};
    }

    public static ye6 valueOf(String str) {
        return (ye6) Enum.valueOf(ye6.class, str);
    }

    public static ye6[] values() {
        return (ye6[]) B.clone();
    }
}
