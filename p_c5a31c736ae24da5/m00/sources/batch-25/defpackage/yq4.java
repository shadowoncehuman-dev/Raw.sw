package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yq4 {
    public static final /* synthetic */ yq4[] A;
    public static final yq4 x;
    public static final yq4 y;
    public static final yq4 z;

    static {
        yq4 yq4Var = new yq4("FORCE_FLEXIBILITY", 0);
        x = yq4Var;
        yq4 yq4Var2 = new yq4("NULLABLE", 1);
        y = yq4Var2;
        yq4 yq4Var3 = new yq4("NOT_NULL", 2);
        z = yq4Var3;
        A = new yq4[]{yq4Var, yq4Var2, yq4Var3};
    }

    public static yq4 valueOf(String str) {
        return (yq4) Enum.valueOf(yq4.class, str);
    }

    public static yq4[] values() {
        return (yq4[]) A.clone();
    }
}
