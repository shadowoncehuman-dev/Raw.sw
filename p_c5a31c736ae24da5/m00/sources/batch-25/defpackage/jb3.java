package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jb3 {
    public static final /* synthetic */ jb3[] A;
    public static final jb3 x;
    public static final jb3 y;
    public static final jb3 z;

    static {
        jb3 jb3Var = new jb3("INFLEXIBLE", 0);
        x = jb3Var;
        jb3 jb3Var2 = new jb3("FLEXIBLE_UPPER_BOUND", 1);
        y = jb3Var2;
        jb3 jb3Var3 = new jb3("FLEXIBLE_LOWER_BOUND", 2);
        z = jb3Var3;
        A = new jb3[]{jb3Var, jb3Var2, jb3Var3};
    }

    public static jb3 valueOf(String str) {
        return (jb3) Enum.valueOf(jb3.class, str);
    }

    public static jb3[] values() {
        return (jb3[]) A.clone();
    }
}
