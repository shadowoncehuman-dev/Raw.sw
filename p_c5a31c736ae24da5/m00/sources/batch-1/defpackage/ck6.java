package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ck6 {
    public static final ck6 A;
    public static final ck6 B;
    public static final /* synthetic */ ck6[] C;
    public static final ck6 x;
    public static final ck6 y;
    public static final ck6 z;

    static {
        ck6 ck6Var = new ck6("UNBOUND", 0);
        x = ck6Var;
        ck6 ck6Var2 = new ck6("BINDING", 1);
        y = ck6Var2;
        ck6 ck6Var3 = new ck6("BOUND", 2);
        z = ck6Var3;
        ck6 ck6Var4 = new ck6("UNBINDING", 3);
        A = ck6Var4;
        ck6 ck6Var5 = new ck6("FAILED", 4);
        B = ck6Var5;
        C = new ck6[]{ck6Var, ck6Var2, ck6Var3, ck6Var4, ck6Var5};
    }

    public static ck6 valueOf(String str) {
        return (ck6) Enum.valueOf(ck6.class, str);
    }

    public static ck6[] values() {
        return (ck6[]) C.clone();
    }
}
