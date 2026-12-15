package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qv0 {
    public static final qv0 A;
    public static final /* synthetic */ qv0[] B;
    public static final qv0 x;
    public static final qv0 y;
    public static final qv0 z;

    static {
        qv0 qv0Var = new qv0("DEFAULT", 0);
        x = qv0Var;
        qv0 qv0Var2 = new qv0("LAZY", 1);
        y = qv0Var2;
        qv0 qv0Var3 = new qv0("ATOMIC", 2);
        z = qv0Var3;
        qv0 qv0Var4 = new qv0("UNDISPATCHED", 3);
        A = qv0Var4;
        B = new qv0[]{qv0Var, qv0Var2, qv0Var3, qv0Var4};
    }

    public static qv0 valueOf(String str) {
        return (qv0) Enum.valueOf(qv0.class, str);
    }

    public static qv0[] values() {
        return (qv0[]) B.clone();
    }
}
