package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class px2 {
    public static final /* synthetic */ px2[] x = {new px2("SHORT", 0), new px2("NARROW", 1), new px2("LONG", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    px2 EF5;

    public static px2 valueOf(String str) {
        return (px2) Enum.valueOf(px2.class, str);
    }

    public static px2[] values() {
        return (px2[]) x.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "short";
        }
        if (iOrdinal == 1) {
            return "narrow";
        }
        if (iOrdinal == 2) {
            return "long";
        }
        a66.i();
        return null;
    }
}
