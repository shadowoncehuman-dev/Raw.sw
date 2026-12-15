package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i73 {
    public static final /* synthetic */ i73[] A;
    public static final i73 x;
    public static final i73 y;
    public static final i73 z;

    static {
        i73 i73Var = new i73("Number", 0);
        x = i73Var;
        i73 i73Var2 = new i73("Color", 1);
        y = i73Var2;
        i73 i73Var3 = new i73("String", 2);
        z = i73Var3;
        A = new i73[]{i73Var, i73Var2, i73Var3};
    }

    public static i73 valueOf(String str) {
        return (i73) Enum.valueOf(i73.class, str);
    }

    public static i73[] values() {
        return (i73[]) A.clone();
    }
}
