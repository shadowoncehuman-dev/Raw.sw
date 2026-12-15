package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class md5 {
    public static final md5 x;
    public static final md5 y;
    public static final /* synthetic */ md5[] z;

    /* JADX INFO: Fake field, exist only in values array */
    md5 EF0;

    static {
        md5 md5Var = new md5("PRETTY", 0);
        md5 md5Var2 = new md5("DEBUG", 1);
        x = md5Var2;
        md5 md5Var3 = new md5("NONE", 2);
        y = md5Var3;
        z = new md5[]{md5Var, md5Var2, md5Var3};
    }

    public static md5 valueOf(String str) {
        return (md5) Enum.valueOf(md5.class, str);
    }

    public static md5[] values() {
        return (md5[]) z.clone();
    }
}
