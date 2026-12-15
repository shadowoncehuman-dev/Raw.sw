package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fz2 {
    public static final fz2 A;
    public static final /* synthetic */ fz2[] B;
    public static final fz2 x;
    public static final fz2 y;
    public static final fz2 z;

    static {
        fz2 fz2Var = new fz2("DEFAULT", 0);
        x = fz2Var;
        fz2 fz2Var2 = new fz2("RELOAD", 1);
        y = fz2Var2;
        fz2 fz2Var3 = new fz2("FORCE_CACHE", 2);
        z = fz2Var3;
        fz2 fz2Var4 = new fz2("ONLY_IF_CACHED", 3);
        A = fz2Var4;
        B = new fz2[]{fz2Var, fz2Var2, fz2Var3, fz2Var4};
    }

    public static fz2 valueOf(String str) {
        return (fz2) Enum.valueOf(fz2.class, str);
    }

    public static fz2[] values() {
        return (fz2[]) B.clone();
    }
}
