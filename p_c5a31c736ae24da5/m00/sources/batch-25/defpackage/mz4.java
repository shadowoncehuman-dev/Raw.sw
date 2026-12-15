package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mz4 {
    public static final mz4 x;
    public static final mz4 y;
    public static final /* synthetic */ mz4[] z;

    static {
        mz4 mz4Var = new mz4("PUBLIC", 0);
        x = mz4Var;
        mz4 mz4Var2 = new mz4("PRIVATE", 1);
        y = mz4Var2;
        z = new mz4[]{mz4Var, mz4Var2, new mz4("PROTECTED", 2), new mz4("INTERNAL", 3)};
    }

    public static mz4 valueOf(String str) {
        return (mz4) Enum.valueOf(mz4.class, str);
    }

    public static mz4[] values() {
        return (mz4[]) z.clone();
    }
}
