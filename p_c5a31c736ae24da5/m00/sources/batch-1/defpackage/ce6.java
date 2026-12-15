package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ce6 {
    public static final ce6 A;
    public static final ce6 B;
    public static final ce6 C;
    public static final ce6 D;
    public static final ce6 E;
    public static final ce6 F;
    public static final /* synthetic */ ce6[] G;
    public static final ce6 x;
    public static final ce6 y;
    public static final ce6 z;

    static {
        ce6 ce6Var = new ce6("DEFAULT", 0);
        x = ce6Var;
        ce6 ce6Var2 = new ce6("NONE", 1);
        y = ce6Var2;
        ce6 ce6Var3 = new ce6("FADE", 2);
        z = ce6Var3;
        ce6 ce6Var4 = new ce6("SLIDE_FROM_BOTTOM", 3);
        A = ce6Var4;
        ce6 ce6Var5 = new ce6("SLIDE_FROM_RIGHT", 4);
        B = ce6Var5;
        ce6 ce6Var6 = new ce6("SLIDE_FROM_LEFT", 5);
        C = ce6Var6;
        ce6 ce6Var7 = new ce6("FADE_FROM_BOTTOM", 6);
        D = ce6Var7;
        ce6 ce6Var8 = new ce6("IOS_FROM_RIGHT", 7);
        E = ce6Var8;
        ce6 ce6Var9 = new ce6("IOS_FROM_LEFT", 8);
        F = ce6Var9;
        G = new ce6[]{ce6Var, ce6Var2, ce6Var3, ce6Var4, ce6Var5, ce6Var6, ce6Var7, ce6Var8, ce6Var9};
    }

    public static ce6 valueOf(String str) {
        return (ce6) Enum.valueOf(ce6.class, str);
    }

    public static ce6[] values() {
        return (ce6[]) G.clone();
    }
}
