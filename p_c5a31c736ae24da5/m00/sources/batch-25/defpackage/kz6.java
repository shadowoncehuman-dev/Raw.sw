package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kz6 {
    public static final /* synthetic */ kz6[] A;
    public static final kz6 x;
    public static final kz6 y;
    public static final kz6 z;

    static {
        kz6 kz6Var = new kz6("BEGINNING", 0);
        x = kz6Var;
        kz6 kz6Var2 = new kz6("MIDDLE", 1);
        y = kz6Var2;
        kz6 kz6Var3 = new kz6("AFTER_DOT", 2);
        z = kz6Var3;
        A = new kz6[]{kz6Var, kz6Var2, kz6Var3};
    }

    public static kz6 valueOf(String str) {
        return (kz6) Enum.valueOf(kz6.class, str);
    }

    public static kz6[] values() {
        return (kz6[]) A.clone();
    }
}
