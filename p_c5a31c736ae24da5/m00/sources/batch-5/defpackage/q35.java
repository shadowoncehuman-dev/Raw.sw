package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q35 {
    public static final q35 x;
    public static final q35 y;
    public static final /* synthetic */ q35[] z;

    static {
        q35 q35Var = new q35("FILE", 0);
        x = q35Var;
        q35 q35Var2 = new q35("DIRECTORY", 1);
        y = q35Var2;
        z = new q35[]{q35Var, q35Var2};
    }

    public static q35 valueOf(String str) {
        return (q35) Enum.valueOf(q35.class, str);
    }

    public static q35[] values() {
        return (q35[]) z.clone();
    }
}
