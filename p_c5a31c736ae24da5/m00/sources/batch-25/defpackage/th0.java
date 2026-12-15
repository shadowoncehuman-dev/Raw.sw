package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class th0 {
    public static final th0 x;
    public static final th0 y;
    public static final /* synthetic */ th0[] z;

    static {
        th0 th0Var = new th0("NONE", 0);
        x = th0Var;
        th0 th0Var2 = new th0("ALL_JSON_OBJECTS", 1);
        th0 th0Var3 = new th0("POLYMORPHIC", 2);
        y = th0Var3;
        z = new th0[]{th0Var, th0Var2, th0Var3};
    }

    public static th0 valueOf(String str) {
        return (th0) Enum.valueOf(th0.class, str);
    }

    public static th0[] values() {
        return (th0[]) z.clone();
    }
}
