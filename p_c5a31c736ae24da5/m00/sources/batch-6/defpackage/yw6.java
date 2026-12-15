package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yw6 {
    public static final yw6 x;
    public static final yw6 y;
    public static final /* synthetic */ yw6[] z;

    static {
        yw6 yw6Var = new yw6("OFF", 0);
        x = yw6Var;
        yw6 yw6Var2 = new yw6("PARALLAX", 1);
        y = yw6Var2;
        z = new yw6[]{yw6Var, yw6Var2};
    }

    public static yw6 valueOf(String str) {
        return (yw6) Enum.valueOf(yw6.class, str);
    }

    public static yw6[] values() {
        return (yw6[]) z.clone();
    }
}
