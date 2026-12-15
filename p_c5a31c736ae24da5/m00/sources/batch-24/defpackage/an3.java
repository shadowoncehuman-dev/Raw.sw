package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class an3 {
    public static final /* synthetic */ an3[] A;
    public static final an3 x;
    public static final an3 y;
    public static final an3 z;

    static {
        an3 an3Var = new an3("INVARIANT", 0);
        x = an3Var;
        an3 an3Var2 = new an3("IN", 1);
        y = an3Var2;
        an3 an3Var3 = new an3("OUT", 2);
        z = an3Var3;
        A = new an3[]{an3Var, an3Var2, an3Var3};
    }

    public static an3 valueOf(String str) {
        return (an3) Enum.valueOf(an3.class, str);
    }

    public static an3[] values() {
        return (an3[]) A.clone();
    }
}
