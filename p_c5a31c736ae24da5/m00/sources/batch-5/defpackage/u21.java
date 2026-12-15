package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u21 {
    public static final u21 A;
    public static final u21 B;
    public static final /* synthetic */ u21[] C;
    public static final u21 x;
    public static final u21 y;
    public static final u21 z;

    static {
        u21 u21Var = new u21("LOCAL", 0);
        x = u21Var;
        u21 u21Var2 = new u21("REMOTE", 1);
        y = u21Var2;
        u21 u21Var3 = new u21("DATA_DISK_CACHE", 2);
        z = u21Var3;
        u21 u21Var4 = new u21("RESOURCE_DISK_CACHE", 3);
        A = u21Var4;
        u21 u21Var5 = new u21("MEMORY_CACHE", 4);
        B = u21Var5;
        C = new u21[]{u21Var, u21Var2, u21Var3, u21Var4, u21Var5};
    }

    public static u21 valueOf(String str) {
        return (u21) Enum.valueOf(u21.class, str);
    }

    public static u21[] values() {
        return (u21[]) C.clone();
    }
}
