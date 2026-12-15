package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e1 {
    public static final /* synthetic */ e1[] A;
    public static final e1 x;
    public static final e1 y;
    public static final e1 z;

    static {
        e1 e1Var = new e1("PROPERTY", 0);
        x = e1Var;
        e1 e1Var2 = new e1("BACKING_FIELD", 1);
        y = e1Var2;
        e1 e1Var3 = new e1("DELEGATE_FIELD", 2);
        z = e1Var3;
        A = new e1[]{e1Var, e1Var2, e1Var3};
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) A.clone();
    }
}
