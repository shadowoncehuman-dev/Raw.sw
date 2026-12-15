package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tw2 {
    public static final /* synthetic */ tw2[] x = {new tw2("UPPER", 0), new tw2("LOWER", 1), new tw2("FALSE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    tw2 EF5;

    public static tw2 valueOf(String str) {
        return (tw2) Enum.valueOf(tw2.class, str);
    }

    public static tw2[] values() {
        return (tw2[]) x.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "upper";
        }
        if (iOrdinal == 1) {
            return "lower";
        }
        if (iOrdinal == 2) {
            return "false";
        }
        a66.i();
        return null;
    }
}
