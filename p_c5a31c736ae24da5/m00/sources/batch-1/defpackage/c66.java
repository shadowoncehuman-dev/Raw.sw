package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c66 {
    public static final /* synthetic */ c66[] A;
    public static final c66 x;
    public static final c66 y;
    public static final c66 z;

    static {
        c66 c66Var = new c66("AUTOMATIC", 0);
        x = c66Var;
        c66 c66Var2 = new c66("TRUNCATE", 1);
        y = c66Var2;
        c66 c66Var3 = new c66("WRITE_AHEAD_LOGGING", 2);
        z = c66Var3;
        A = new c66[]{c66Var, c66Var2, c66Var3};
    }

    public static c66 valueOf(String str) {
        return (c66) Enum.valueOf(c66.class, str);
    }

    public static c66[] values() {
        return (c66[]) A.clone();
    }
}
