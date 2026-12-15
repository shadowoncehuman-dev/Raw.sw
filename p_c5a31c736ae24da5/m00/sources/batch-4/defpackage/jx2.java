package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jx2 {
    public static final jx2 x;
    public static final /* synthetic */ jx2[] y;

    static {
        jx2 jx2Var = new jx2("SHORT", 0);
        x = jx2Var;
        y = new jx2[]{jx2Var, new jx2("LONG", 1)};
    }

    public static jx2 valueOf(String str) {
        return (jx2) Enum.valueOf(jx2.class, str);
    }

    public static jx2[] values() {
        return (jx2[]) y.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "short";
        }
        if (iOrdinal == 1) {
            return "long";
        }
        a66.i();
        return null;
    }
}
