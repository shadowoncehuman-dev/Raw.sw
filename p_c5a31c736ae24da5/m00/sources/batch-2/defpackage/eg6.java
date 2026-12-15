package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eg6 {
    public static final eg6 A;
    public static final eg6 B;
    public static final eg6 C;
    public static final /* synthetic */ eg6[] D;
    public static final ck4 x;
    public static final eg6 y;
    public static final eg6 z;

    static {
        eg6 eg6Var = new eg6("BEGIN_DRAG", 0);
        y = eg6Var;
        eg6 eg6Var2 = new eg6("END_DRAG", 1);
        z = eg6Var2;
        eg6 eg6Var3 = new eg6("SCROLL", 2);
        A = eg6Var3;
        eg6 eg6Var4 = new eg6("MOMENTUM_BEGIN", 3);
        B = eg6Var4;
        eg6 eg6Var5 = new eg6("MOMENTUM_END", 4);
        C = eg6Var5;
        D = new eg6[]{eg6Var, eg6Var2, eg6Var3, eg6Var4, eg6Var5};
        x = new ck4(6);
    }

    public static eg6 valueOf(String str) {
        return (eg6) Enum.valueOf(eg6.class, str);
    }

    public static eg6[] values() {
        return (eg6[]) D.clone();
    }
}
