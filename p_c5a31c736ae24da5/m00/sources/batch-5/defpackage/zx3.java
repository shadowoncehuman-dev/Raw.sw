package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zx3 {
    public static final vx3 A;
    public static final xx3 B;
    public static final rx3 C;
    public static final wx3 D;
    public static final sx3 E;
    public static final tx3 F;
    public static final yx3 G;
    public static final qx3 H;
    public static final px3 I;
    public static final ox3 J;
    public static final /* synthetic */ zx3[] K;
    public static final /* synthetic */ ts1 L;
    public static final lp1 x;
    public static final nx3 y;
    public static final ux3 z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [px3] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ox3] */
    /* JADX WARN: Type inference failed for: r4v0, types: [rx3] */
    /* JADX WARN: Type inference failed for: r6v0, types: [sx3] */
    /* JADX WARN: Type inference failed for: r7v0, types: [tx3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [qx3] */
    static {
        nx3 nx3Var = new nx3();
        y = nx3Var;
        ux3 ux3Var = new ux3();
        z = ux3Var;
        vx3 vx3Var = new vx3();
        A = vx3Var;
        xx3 xx3Var = new xx3();
        B = xx3Var;
        ?? r4 = new zx3() { // from class: rx3
            @Override // defpackage.zx3
            public final int a() {
                return 3;
            }
        };
        C = r4;
        wx3 wx3Var = new wx3();
        D = wx3Var;
        ?? r6 = new zx3() { // from class: sx3
            @Override // defpackage.zx3
            public final int a() {
                return 5;
            }
        };
        E = r6;
        ?? r7 = new zx3() { // from class: tx3
            @Override // defpackage.zx3
            public final int a() {
                return 6;
            }
        };
        F = r7;
        yx3 yx3Var = new yx3();
        G = yx3Var;
        ?? r9 = new zx3() { // from class: qx3
            @Override // defpackage.zx3
            public final int a() {
                return 11;
            }
        };
        H = r9;
        ?? r10 = new zx3() { // from class: px3
            @Override // defpackage.zx3
            public final int a() {
                return 10;
            }
        };
        I = r10;
        ?? r11 = new zx3() { // from class: ox3
            @Override // defpackage.zx3
            public final int a() {
                return 9;
            }
        };
        J = r11;
        zx3[] zx3VarArr = {nx3Var, ux3Var, vx3Var, xx3Var, r4, wx3Var, r6, r7, yx3Var, r9, r10, r11};
        K = zx3VarArr;
        L = new ts1(zx3VarArr);
        x = new lp1(29);
    }

    public static zx3 valueOf(String str) {
        return (zx3) Enum.valueOf(zx3.class, str);
    }

    public static zx3[] values() {
        return (zx3[]) K.clone();
    }

    public abstract int a();
}
