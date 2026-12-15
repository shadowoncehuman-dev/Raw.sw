package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qx0 {
    public static final /* synthetic */ ts1 A;
    public static final qx0 x;
    public static final qx0 y;
    public static final /* synthetic */ qx0[] z;

    /* JADX INFO: Fake field, exist only in values array */
    qx0 EF0;

    static {
        qx0 qx0Var = new qx0("OFF", 0);
        qx0 qx0Var2 = new qx0("ON_TOUCH", 1);
        x = qx0Var2;
        qx0 qx0Var3 = new qx0("ON", 2);
        y = qx0Var3;
        qx0[] qx0VarArr = {qx0Var, qx0Var2, qx0Var3};
        z = qx0VarArr;
        A = new ts1(qx0VarArr);
    }

    public static qx0 valueOf(String str) {
        return (qx0) Enum.valueOf(qx0.class, str);
    }

    public static qx0[] values() {
        return (qx0[]) z.clone();
    }
}
