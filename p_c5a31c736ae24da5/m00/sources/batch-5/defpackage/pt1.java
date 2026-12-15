package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pt1 {
    public static final pt1 A;
    public static final /* synthetic */ pt1[] B;
    public static final pt1 x;
    public static final pt1 y;
    public static final pt1 z;

    static {
        pt1 pt1Var = new pt1("WAIT_FOR_REMOTE_UPDATE", 0);
        x = pt1Var;
        pt1 pt1Var2 = new pt1("LAUNCH_NEW_UPDATE", 1);
        y = pt1Var2;
        pt1 pt1Var3 = new pt1("LAUNCH_CACHED_UPDATE", 2);
        z = pt1Var3;
        pt1 pt1Var4 = new pt1("CRASH", 3);
        A = pt1Var4;
        B = new pt1[]{pt1Var, pt1Var2, pt1Var3, pt1Var4};
    }

    public static pt1 valueOf(String str) {
        return (pt1) Enum.valueOf(pt1.class, str);
    }

    public static pt1[] values() {
        return (pt1[]) B.clone();
    }
}
