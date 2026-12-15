package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xx0 {
    public static final /* synthetic */ xx0[] A;
    public static final /* synthetic */ ts1 B;
    public static final xx0 x;
    public static final xx0 y;
    public static final xx0 z;

    static {
        xx0 xx0Var = new xx0("FIT_CENTER", 0);
        x = xx0Var;
        xx0 xx0Var2 = new xx0("CENTER", 1);
        xx0 xx0Var3 = new xx0("CENTER_CROP", 2);
        y = xx0Var3;
        xx0 xx0Var4 = new xx0("CENTER_INSIDE", 3);
        z = xx0Var4;
        xx0[] xx0VarArr = {xx0Var, xx0Var2, xx0Var3, xx0Var4};
        A = xx0VarArr;
        B = new ts1(xx0VarArr);
    }

    public static xx0 valueOf(String str) {
        return (xx0) Enum.valueOf(xx0.class, str);
    }

    public static xx0[] values() {
        return (xx0[]) A.clone();
    }
}
