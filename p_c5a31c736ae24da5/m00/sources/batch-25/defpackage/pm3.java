package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pm3 {
    public static final /* synthetic */ pm3[] A;
    public static final pm3 x;
    public static final pm3 y;
    public static final pm3 z;

    static {
        pm3 pm3Var = new pm3("RETURNS_CONSTANT", 0);
        x = pm3Var;
        pm3 pm3Var2 = new pm3("CALLS", 1);
        y = pm3Var2;
        pm3 pm3Var3 = new pm3("RETURNS_NOT_NULL", 2);
        z = pm3Var3;
        A = new pm3[]{pm3Var, pm3Var2, pm3Var3};
    }

    public static pm3 valueOf(String str) {
        return (pm3) Enum.valueOf(pm3.class, str);
    }

    public static pm3[] values() {
        return (pm3[]) A.clone();
    }
}
