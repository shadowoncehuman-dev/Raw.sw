package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y37 {
    public static final y37 A;
    public static final y37 B;
    public static final /* synthetic */ y37[] C;
    public static final y37 x;
    public static final y37 y;
    public static final y37 z;

    static {
        y37 y37Var = new y37("END", 0);
        x = y37Var;
        y37 y37Var2 = new y37("ROLLBACK", 1);
        y = y37Var2;
        y37 y37Var3 = new y37("BEGIN_EXCLUSIVE", 2);
        z = y37Var3;
        y37 y37Var4 = new y37("BEGIN_IMMEDIATE", 3);
        A = y37Var4;
        y37 y37Var5 = new y37("BEGIN_DEFERRED", 4);
        B = y37Var5;
        C = new y37[]{y37Var, y37Var2, y37Var3, y37Var4, y37Var5};
    }

    public static y37 valueOf(String str) {
        return (y37) Enum.valueOf(y37.class, str);
    }

    public static y37[] values() {
        return (y37[]) C.clone();
    }
}
