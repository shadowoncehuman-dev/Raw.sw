package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k16 {
    public static final /* synthetic */ k16[] A;
    public static final k16 x;
    public static final k16 y;
    public static final k16 z;

    static {
        k16 k16Var = new k16("AUTOMATIC", 0);
        x = k16Var;
        k16 k16Var2 = new k16("HARDWARE", 1);
        y = k16Var2;
        k16 k16Var3 = new k16("SOFTWARE", 2);
        z = k16Var3;
        A = new k16[]{k16Var, k16Var2, k16Var3};
    }

    public static k16 valueOf(String str) {
        return (k16) Enum.valueOf(k16.class, str);
    }

    public static k16[] values() {
        return (k16[]) A.clone();
    }
}
