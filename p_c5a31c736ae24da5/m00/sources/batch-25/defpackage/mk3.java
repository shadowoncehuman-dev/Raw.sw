package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mk3 {
    public static final /* synthetic */ mk3[] A;
    public static final mk3 x;
    public static final mk3 y;
    public static final mk3 z;

    static {
        mk3 mk3Var = new mk3("INVARIANT", 0);
        x = mk3Var;
        mk3 mk3Var2 = new mk3("IN", 1);
        y = mk3Var2;
        mk3 mk3Var3 = new mk3("OUT", 2);
        z = mk3Var3;
        A = new mk3[]{mk3Var, mk3Var2, mk3Var3};
    }

    public static mk3 valueOf(String str) {
        return (mk3) Enum.valueOf(mk3.class, str);
    }

    public static mk3[] values() {
        return (mk3[]) A.clone();
    }
}
