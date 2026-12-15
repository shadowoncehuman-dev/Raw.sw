package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vn7 {
    public static final vn7 A;
    public static final /* synthetic */ vn7[] B;
    public static final vn7 x;
    public static final vn7 y;
    public static final vn7 z;

    static {
        vn7 vn7Var = new vn7("READY", 0);
        x = vn7Var;
        vn7 vn7Var2 = new vn7("PENDING", 1);
        y = vn7Var2;
        vn7 vn7Var3 = new vn7("EMBEDDED", 2);
        z = vn7Var3;
        vn7 vn7Var4 = new vn7("DEVELOPMENT", 3);
        A = vn7Var4;
        B = new vn7[]{vn7Var, vn7Var2, vn7Var3, vn7Var4};
    }

    public static vn7 valueOf(String str) {
        return (vn7) Enum.valueOf(vn7.class, str);
    }

    public static vn7[] values() {
        return (vn7[]) B.clone();
    }
}
