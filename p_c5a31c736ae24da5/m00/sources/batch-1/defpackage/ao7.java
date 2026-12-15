package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ao7 {
    public static final yn7 x;
    public static final wn7 y;
    public static final /* synthetic */ ao7[] z;

    static {
        yn7 yn7Var = new yn7();
        x = yn7Var;
        xn7 xn7Var = new xn7();
        zn7 zn7Var = new zn7();
        wn7 wn7Var = new wn7();
        y = wn7Var;
        z = new ao7[]{yn7Var, xn7Var, zn7Var, wn7Var};
    }

    public static ao7 valueOf(String str) {
        return (ao7) Enum.valueOf(ao7.class, str);
    }

    public static ao7[] values() {
        return (ao7[]) z.clone();
    }

    public abstract String a();
}
