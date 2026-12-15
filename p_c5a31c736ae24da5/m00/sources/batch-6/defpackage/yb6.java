package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yb6 {
    public static final yb6 x;
    public static final yb6 y;
    public static final /* synthetic */ yb6[] z;

    static {
        yb6 yb6Var = new yb6("PADDING", 0);
        x = yb6Var;
        yb6 yb6Var2 = new yb6("MARGIN", 1);
        y = yb6Var2;
        z = new yb6[]{yb6Var, yb6Var2};
    }

    public static yb6 valueOf(String str) {
        return (yb6) Enum.valueOf(yb6.class, str);
    }

    public static yb6[] values() {
        return (yb6[]) z.clone();
    }
}
