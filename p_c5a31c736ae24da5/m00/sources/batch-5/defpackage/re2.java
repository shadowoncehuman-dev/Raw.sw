package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class re2 {
    public static final re2 A;
    public static final /* synthetic */ re2[] B;
    public static final re2 x;
    public static final re2 y;
    public static final re2 z;

    static {
        re2 re2Var = new re2("DISMISSED", 0);
        x = re2Var;
        re2 re2Var2 = new re2("DISMISSING", 1);
        y = re2Var2;
        re2 re2Var3 = new re2("PRESENTED", 2);
        z = re2Var3;
        re2 re2Var4 = new re2("PRESENTING", 3);
        A = re2Var4;
        B = new re2[]{re2Var, re2Var2, re2Var3, re2Var4};
    }

    public static re2 valueOf(String str) {
        return (re2) Enum.valueOf(re2.class, str);
    }

    public static re2[] values() {
        return (re2[]) B.clone();
    }
}
