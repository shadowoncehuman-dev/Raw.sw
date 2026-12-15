package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nf3 {
    public static final nf3 A;
    public static final nf3 B;
    public static final /* synthetic */ nf3[] C;
    public static final nf3 x;
    public static final nf3 y;
    public static final nf3 z;

    static {
        nf3 nf3Var = new nf3("HIDDEN", 0);
        x = nf3Var;
        nf3 nf3Var2 = new nf3("VISIBLE", 1);
        y = nf3Var2;
        nf3 nf3Var3 = new nf3("DEPRECATED_LIST_METHODS", 2);
        z = nf3Var3;
        nf3 nf3Var4 = new nf3("NOT_CONSIDERED", 3);
        A = nf3Var4;
        nf3 nf3Var5 = new nf3("DROP", 4);
        B = nf3Var5;
        C = new nf3[]{nf3Var, nf3Var2, nf3Var3, nf3Var4, nf3Var5};
    }

    public static nf3 valueOf(String str) {
        return (nf3) Enum.valueOf(nf3.class, str);
    }

    public static nf3[] values() {
        return (nf3[]) C.clone();
    }
}
