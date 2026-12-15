package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f67 {
    public static final f67 x;
    public static final f67 y;
    public static final /* synthetic */ f67[] z;

    static {
        f67 f67Var = new f67("USER", 0);
        x = f67Var;
        f67 f67Var2 = new f67("PROGRAMMATIC_JS", 1);
        y = f67Var2;
        z = new f67[]{f67Var, f67Var2, new f67("PROGRAMMATIC_NATIVE", 2)};
    }

    public static f67 valueOf(String str) {
        return (f67) Enum.valueOf(f67.class, str);
    }

    public static f67[] values() {
        return (f67[]) z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "user";
        }
        if (iOrdinal == 1) {
            return "programmatic-js";
        }
        if (iOrdinal == 2) {
            return "programmatic-native";
        }
        c82.b();
        return null;
    }
}
