package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ix0 {
    public static final ix0 x;
    public static final ix0 y;
    public static final /* synthetic */ ix0[] z;

    static {
        ix0 ix0Var = new ix0("CAMERA", 0);
        x = ix0Var;
        ix0 ix0Var2 = new ix0("GALLERY", 1);
        y = ix0Var2;
        z = new ix0[]{ix0Var, ix0Var2};
    }

    public static ix0 valueOf(String str) {
        return (ix0) Enum.valueOf(ix0.class, str);
    }

    public static ix0[] values() {
        return (ix0[]) z.clone();
    }
}
