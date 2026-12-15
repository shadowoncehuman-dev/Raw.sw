package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class na5 {
    public static final na5 x;
    public static final /* synthetic */ na5[] y;

    /* JADX INFO: Fake field, exist only in values array */
    na5 EF0;

    static {
        na5 na5Var = new na5("SRGB", 0);
        na5 na5Var2 = new na5("DISPLAY_P3", 1);
        x = na5Var2;
        y = new na5[]{na5Var, na5Var2};
    }

    public static na5 valueOf(String str) {
        return (na5) Enum.valueOf(na5.class, str);
    }

    public static na5[] values() {
        return (na5[]) y.clone();
    }
}
