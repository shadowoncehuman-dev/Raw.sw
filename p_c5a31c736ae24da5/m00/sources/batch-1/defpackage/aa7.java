package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aa7 {
    public static final aa7 A;
    public static final aa7 B;
    public static final /* synthetic */ aa7[] C;
    public static final aa7 x;
    public static final aa7 y;
    public static final aa7 z;

    static {
        aa7 aa7Var = new aa7("NOMINAL", 0);
        x = aa7Var;
        aa7 aa7Var2 = new aa7("FAIR", 1);
        y = aa7Var2;
        aa7 aa7Var3 = new aa7("SERIOUS", 2);
        z = aa7Var3;
        aa7 aa7Var4 = new aa7("CRITICAL", 3);
        A = aa7Var4;
        aa7 aa7Var5 = new aa7("UNKNOWN", 4);
        B = aa7Var5;
        C = new aa7[]{aa7Var, aa7Var2, aa7Var3, aa7Var4, aa7Var5};
    }

    public static aa7 valueOf(String str) {
        return (aa7) Enum.valueOf(aa7.class, str);
    }

    public static aa7[] values() {
        return (aa7[]) C.clone();
    }
}
