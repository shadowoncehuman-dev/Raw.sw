package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r30 {
    public static final r30 A;
    public static final r30 B;
    public static final r30 C;
    public static final r30 D;
    public static final r30 E;
    public static final r30 F;
    public static final r30 G;
    public static final r30 H;
    public static final r30 I;
    public static final r30 J;
    public static final /* synthetic */ r30[] K;
    public static final /* synthetic */ ts1 L;
    public static final r30 x;
    public static final r30 y;
    public static final r30 z;

    static {
        r30 r30Var = new r30("BORDER_RADIUS", 0);
        x = r30Var;
        r30 r30Var2 = new r30("BORDER_TOP_LEFT_RADIUS", 1);
        y = r30Var2;
        r30 r30Var3 = new r30("BORDER_TOP_RIGHT_RADIUS", 2);
        z = r30Var3;
        r30 r30Var4 = new r30("BORDER_BOTTOM_RIGHT_RADIUS", 3);
        A = r30Var4;
        r30 r30Var5 = new r30("BORDER_BOTTOM_LEFT_RADIUS", 4);
        B = r30Var5;
        r30 r30Var6 = new r30("BORDER_TOP_START_RADIUS", 5);
        C = r30Var6;
        r30 r30Var7 = new r30("BORDER_TOP_END_RADIUS", 6);
        D = r30Var7;
        r30 r30Var8 = new r30("BORDER_BOTTOM_START_RADIUS", 7);
        E = r30Var8;
        r30 r30Var9 = new r30("BORDER_BOTTOM_END_RADIUS", 8);
        F = r30Var9;
        r30 r30Var10 = new r30("BORDER_END_END_RADIUS", 9);
        G = r30Var10;
        r30 r30Var11 = new r30("BORDER_END_START_RADIUS", 10);
        H = r30Var11;
        r30 r30Var12 = new r30("BORDER_START_END_RADIUS", 11);
        I = r30Var12;
        r30 r30Var13 = new r30("BORDER_START_START_RADIUS", 12);
        J = r30Var13;
        r30[] r30VarArr = {r30Var, r30Var2, r30Var3, r30Var4, r30Var5, r30Var6, r30Var7, r30Var8, r30Var9, r30Var10, r30Var11, r30Var12, r30Var13};
        K = r30VarArr;
        L = new ts1(r30VarArr);
    }

    public static r30 valueOf(String str) {
        return (r30) Enum.valueOf(r30.class, str);
    }

    public static r30[] values() {
        return (r30[]) K.clone();
    }
}
