package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s67 {
    public static final s67 x;
    public static final s67 y;
    public static final /* synthetic */ s67[] z;

    static {
        s67 s67Var = new s67("STALE", 0);
        x = s67Var;
        s67 s67Var2 = new s67("REPEATED", 1);
        y = s67Var2;
        z = new s67[]{s67Var, s67Var2};
    }

    public static s67 valueOf(String str) {
        return (s67) Enum.valueOf(s67.class, str);
    }

    public static s67[] values() {
        return (s67[]) z.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "stale";
        }
        if (iOrdinal == 1) {
            return "repeated";
        }
        c82.b();
        return null;
    }
}
