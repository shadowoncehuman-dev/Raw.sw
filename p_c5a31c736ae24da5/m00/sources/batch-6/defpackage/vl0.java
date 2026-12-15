package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vl0 {
    public static final /* synthetic */ vl0[] A;
    public static final vl0 x;
    public static final vl0 y;
    public static final vl0 z;

    static {
        vl0 vl0Var = new vl0("INHERIT", 0);
        x = vl0Var;
        vl0 vl0Var2 = new vl0("LIGHT", 1);
        y = vl0Var2;
        vl0 vl0Var3 = new vl0("DARK", 2);
        z = vl0Var3;
        A = new vl0[]{vl0Var, vl0Var2, vl0Var3};
    }

    public static vl0 valueOf(String str) {
        return (vl0) Enum.valueOf(vl0.class, str);
    }

    public static vl0[] values() {
        return (vl0[]) A.clone();
    }
}
