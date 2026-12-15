package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wh0 {
    public static final wh0 A;
    public static final wh0 B;
    public static final wh0 C;
    public static final /* synthetic */ wh0[] D;
    public static final wh0 x;
    public static final wh0 y;
    public static final wh0 z;

    static {
        wh0 wh0Var = new wh0("CLASS", 0);
        x = wh0Var;
        wh0 wh0Var2 = new wh0("INTERFACE", 1);
        y = wh0Var2;
        wh0 wh0Var3 = new wh0("ENUM_CLASS", 2);
        z = wh0Var3;
        wh0 wh0Var4 = new wh0("ENUM_ENTRY", 3);
        A = wh0Var4;
        wh0 wh0Var5 = new wh0("ANNOTATION_CLASS", 4);
        B = wh0Var5;
        wh0 wh0Var6 = new wh0("OBJECT", 5);
        C = wh0Var6;
        D = new wh0[]{wh0Var, wh0Var2, wh0Var3, wh0Var4, wh0Var5, wh0Var6};
    }

    public static wh0 valueOf(String str) {
        return (wh0) Enum.valueOf(wh0.class, str);
    }

    public static wh0[] values() {
        return (wh0[]) D.clone();
    }

    public final boolean a() {
        return this == C || this == A;
    }
}
