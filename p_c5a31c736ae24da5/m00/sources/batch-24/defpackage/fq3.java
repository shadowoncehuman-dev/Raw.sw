package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fq3 {
    public static final /* synthetic */ fq3[] A;
    public static final fq3 x;
    public static final fq3 y;
    public static final fq3 z;

    static {
        fq3 fq3Var = new fq3("SYNCHRONIZED", 0);
        x = fq3Var;
        fq3 fq3Var2 = new fq3("PUBLICATION", 1);
        y = fq3Var2;
        fq3 fq3Var3 = new fq3("NONE", 2);
        z = fq3Var3;
        A = new fq3[]{fq3Var, fq3Var2, fq3Var3};
    }

    public static fq3 valueOf(String str) {
        return (fq3) Enum.valueOf(fq3.class, str);
    }

    public static fq3[] values() {
        return (fq3[]) A.clone();
    }
}
