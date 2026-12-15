package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c60 {
    public static final /* synthetic */ c60[] A;
    public static final c60 x;
    public static final c60 y;
    public static final c60 z;

    static {
        c60 c60Var = new c60("SUSPEND", 0);
        x = c60Var;
        c60 c60Var2 = new c60("DROP_OLDEST", 1);
        y = c60Var2;
        c60 c60Var3 = new c60("DROP_LATEST", 2);
        z = c60Var3;
        A = new c60[]{c60Var, c60Var2, c60Var3};
    }

    public static c60 valueOf(String str) {
        return (c60) Enum.valueOf(c60.class, str);
    }

    public static c60[] values() {
        return (c60[]) A.clone();
    }
}
