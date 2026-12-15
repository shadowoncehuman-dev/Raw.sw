package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dh7 {
    public static final /* synthetic */ dh7[] A;
    public static final dh7 x;
    public static final dh7 y;
    public static final dh7 z;

    static {
        dh7 dh7Var = new dh7("FLEXIBLE_LOWER", 0);
        x = dh7Var;
        dh7 dh7Var2 = new dh7("FLEXIBLE_UPPER", 1);
        y = dh7Var2;
        dh7 dh7Var3 = new dh7("INFLEXIBLE", 2);
        z = dh7Var3;
        A = new dh7[]{dh7Var, dh7Var2, dh7Var3};
    }

    public static dh7 valueOf(String str) {
        return (dh7) Enum.valueOf(dh7.class, str);
    }

    public static dh7[] values() {
        return (dh7[]) A.clone();
    }
}
