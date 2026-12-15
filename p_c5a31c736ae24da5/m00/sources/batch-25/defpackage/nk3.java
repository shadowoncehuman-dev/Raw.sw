package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nk3 {
    public static final nk3 A;
    public static final /* synthetic */ nk3[] B;
    public static final nk3 x;
    public static final nk3 y;
    public static final nk3 z;

    static {
        nk3 nk3Var = new nk3("PUBLIC", 0);
        x = nk3Var;
        nk3 nk3Var2 = new nk3("PROTECTED", 1);
        y = nk3Var2;
        nk3 nk3Var3 = new nk3("INTERNAL", 2);
        z = nk3Var3;
        nk3 nk3Var4 = new nk3("PRIVATE", 3);
        A = nk3Var4;
        B = new nk3[]{nk3Var, nk3Var2, nk3Var3, nk3Var4};
    }

    public static nk3 valueOf(String str) {
        return (nk3) Enum.valueOf(nk3.class, str);
    }

    public static nk3[] values() {
        return (nk3[]) B.clone();
    }
}
