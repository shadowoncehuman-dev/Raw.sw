package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class px0 {
    public static final /* synthetic */ ts1 A;
    public static final px0 x;
    public static final px0 y;
    public static final /* synthetic */ px0[] z;

    static {
        px0 px0Var = new px0("RECTANGLE", 0);
        x = px0Var;
        px0 px0Var2 = new px0("OVAL", 1);
        y = px0Var2;
        px0[] px0VarArr = {px0Var, px0Var2, new px0("RECTANGLE_VERTICAL_ONLY", 2), new px0("RECTANGLE_HORIZONTAL_ONLY", 3)};
        z = px0VarArr;
        A = new ts1(px0VarArr);
    }

    public static px0 valueOf(String str) {
        return (px0) Enum.valueOf(px0.class, str);
    }

    public static px0[] values() {
        return (px0[]) z.clone();
    }
}
