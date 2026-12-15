package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kr7 {
    public static final /* synthetic */ kr7[] A;
    public static final kr7 x;
    public static final kr7 y;
    public static final kr7 z;

    static {
        kr7 kr7Var = new kr7("VALID", 0);
        x = kr7Var;
        kr7 kr7Var2 = new kr7("INVALID", 1);
        y = kr7Var2;
        kr7 kr7Var3 = new kr7("SKIPPED", 2);
        z = kr7Var3;
        A = new kr7[]{kr7Var, kr7Var2, kr7Var3};
    }

    public static kr7 valueOf(String str) {
        return (kr7) Enum.valueOf(kr7.class, str);
    }

    public static kr7[] values() {
        return (kr7[]) A.clone();
    }
}
