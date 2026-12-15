package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class bh6 {
    public static final xg6 A;
    public static final /* synthetic */ bh6[] B;
    public static final ah6 x;
    public static final zg6 y;
    public static final yg6 z;

    static {
        ah6 ah6Var = new ah6();
        x = ah6Var;
        zg6 zg6Var = new zg6();
        y = zg6Var;
        yg6 yg6Var = new yg6();
        z = yg6Var;
        xg6 xg6Var = new xg6();
        A = xg6Var;
        B = new bh6[]{ah6Var, zg6Var, yg6Var, xg6Var};
    }

    public static bh6 valueOf(String str) {
        return (bh6) Enum.valueOf(bh6.class, str);
    }

    public static bh6[] values() {
        return (bh6[]) B.clone();
    }

    public abstract int a(wg6 wg6Var);
}
