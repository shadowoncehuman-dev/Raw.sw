package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t30 {
    public static final t30 A;
    public static final /* synthetic */ t30[] B;
    public static final pr2 x;
    public static final t30 y;
    public static final t30 z;

    static {
        t30 t30Var = new t30("SOLID", 0);
        y = t30Var;
        t30 t30Var2 = new t30("DASHED", 1);
        z = t30Var2;
        t30 t30Var3 = new t30("DOTTED", 2);
        A = t30Var3;
        B = new t30[]{t30Var, t30Var2, t30Var3};
        x = new pr2(15);
    }

    public static t30 valueOf(String str) {
        return (t30) Enum.valueOf(t30.class, str);
    }

    public static t30[] values() {
        return (t30[]) B.clone();
    }
}
