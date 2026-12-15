package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nx0 {
    public static final /* synthetic */ ts1 A;
    public static final nx0 x;
    public static final nx0 y;
    public static final /* synthetic */ nx0[] z;

    static {
        nx0 nx0Var = new nx0("RECTANGLE", 0);
        x = nx0Var;
        nx0 nx0Var2 = new nx0("OVAL", 1);
        y = nx0Var2;
        nx0[] nx0VarArr = {nx0Var, nx0Var2};
        z = nx0VarArr;
        A = new ts1(nx0VarArr);
    }

    public static nx0 valueOf(String str) {
        return (nx0) Enum.valueOf(nx0.class, str);
    }

    public static nx0[] values() {
        return (nx0[]) z.clone();
    }
}
