package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class zt6 {
    public static final zt6 A;
    public static final yt6 B;
    public static final /* synthetic */ zt6[] C;
    public static final zt6 y;
    public static final zt6 z;
    public final Object x;

    static {
        zt6 zt6Var = new zt6(null, "NULL", 0);
        y = zt6Var;
        zt6 zt6Var2 = new zt6(-1, "INDEX", 1);
        z = zt6Var2;
        zt6 zt6Var3 = new zt6(Boolean.FALSE, "FALSE", 2);
        A = zt6Var3;
        yt6 yt6Var = new yt6(null, "MAP_GET_OR_DEFAULT", 3);
        B = yt6Var;
        C = new zt6[]{zt6Var, zt6Var2, zt6Var3, yt6Var};
    }

    public zt6(Object obj, String str, int i) {
        super(str, i);
        this.x = obj;
    }

    public static zt6 valueOf(String str) {
        return (zt6) Enum.valueOf(zt6.class, str);
    }

    public static zt6[] values() {
        return (zt6[]) C.clone();
    }
}
