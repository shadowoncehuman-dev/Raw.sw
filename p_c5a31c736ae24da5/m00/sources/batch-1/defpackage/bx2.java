package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bx2 {
    public static final bx2 A;
    public static final bx2 B;
    public static final /* synthetic */ bx2[] C;
    public static final bx2 x;
    public static final bx2 y;
    public static final bx2 z;

    static {
        bx2 bx2Var = new bx2("H11", 0);
        x = bx2Var;
        bx2 bx2Var2 = new bx2("H12", 1);
        y = bx2Var2;
        bx2 bx2Var3 = new bx2("H23", 2);
        z = bx2Var3;
        bx2 bx2Var4 = new bx2("H24", 3);
        A = bx2Var4;
        bx2 bx2Var5 = new bx2("UNDEFINED", 4);
        B = bx2Var5;
        C = new bx2[]{bx2Var, bx2Var2, bx2Var3, bx2Var4, bx2Var5};
    }

    public static bx2 valueOf(String str) {
        return (bx2) Enum.valueOf(bx2.class, str);
    }

    public static bx2[] values() {
        return (bx2[]) C.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "h11";
        }
        if (iOrdinal == 1) {
            return "h12";
        }
        if (iOrdinal == 2) {
            return "h23";
        }
        if (iOrdinal == 3) {
            return "h24";
        }
        if (iOrdinal == 4) {
            return "";
        }
        a66.i();
        return null;
    }
}
