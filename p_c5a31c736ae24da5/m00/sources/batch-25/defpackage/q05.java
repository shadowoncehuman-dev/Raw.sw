package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q05 {
    public static final /* synthetic */ q05[] A;
    public static final q05 x;
    public static final q05 y;
    public static final q05 z;

    static {
        q05 q05Var = new q05("ALL", 0);
        x = q05Var;
        q05 q05Var2 = new q05("ONLY_NON_SYNTHESIZED", 1);
        y = q05Var2;
        q05 q05Var3 = new q05("NONE", 2);
        z = q05Var3;
        A = new q05[]{q05Var, q05Var2, q05Var3};
    }

    public static q05 valueOf(String str) {
        return (q05) Enum.valueOf(q05.class, str);
    }

    public static q05[] values() {
        return (q05[]) A.clone();
    }
}
