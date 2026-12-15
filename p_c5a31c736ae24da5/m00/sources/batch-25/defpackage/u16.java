package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class u16 {
    public static final t16 x;
    public static final s16 y;
    public static final /* synthetic */ u16[] z;

    static {
        t16 t16Var = new t16();
        x = t16Var;
        s16 s16Var = new s16();
        y = s16Var;
        z = new u16[]{t16Var, s16Var};
    }

    public static u16 valueOf(String str) {
        return (u16) Enum.valueOf(u16.class, str);
    }

    public static u16[] values() {
        return (u16[]) z.clone();
    }

    public abstract String a(String str);
}
