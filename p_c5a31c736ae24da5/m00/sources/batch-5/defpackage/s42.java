package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s42 {
    public static final s42 x;
    public static final s42 y;
    public static final /* synthetic */ s42[] z;

    static {
        s42 s42Var = new s42("READ", 0);
        x = s42Var;
        s42 s42Var2 = new s42("WRITE", 1);
        y = s42Var2;
        z = new s42[]{s42Var, s42Var2};
    }

    public static s42 valueOf(String str) {
        return (s42) Enum.valueOf(s42.class, str);
    }

    public static s42[] values() {
        return (s42[]) z.clone();
    }
}
