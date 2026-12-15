package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f50 {
    public static final f50 A;
    public static final /* synthetic */ f50[] B;
    public static final f50 x;
    public static final f50 y;
    public static final f50 z;

    static {
        f50 f50Var = new f50("Init", 0);
        x = f50Var;
        f50 f50Var2 = new f50("Creating", 1);
        y = f50Var2;
        f50 f50Var3 = new f50("Success", 2);
        z = f50Var3;
        f50 f50Var4 = new f50("Failure", 3);
        A = f50Var4;
        B = new f50[]{f50Var, f50Var2, f50Var3, f50Var4};
    }

    public static f50 valueOf(String str) {
        return (f50) Enum.valueOf(f50.class, str);
    }

    public static f50[] values() {
        return (f50[]) B.clone();
    }
}
