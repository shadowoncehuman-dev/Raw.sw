package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q51 {
    public static final /* synthetic */ q51[] A;
    public static final q51 x;
    public static final q51 y;
    public static final q51 z;

    static {
        q51 q51Var = new q51("PREFER_ARGB_8888", 0);
        x = q51Var;
        q51 q51Var2 = new q51("PREFER_RGB_565", 1);
        y = q51Var2;
        A = new q51[]{q51Var, q51Var2};
        z = q51Var;
    }

    public static q51 valueOf(String str) {
        return (q51) Enum.valueOf(q51.class, str);
    }

    public static q51[] values() {
        return (q51[]) A.clone();
    }
}
