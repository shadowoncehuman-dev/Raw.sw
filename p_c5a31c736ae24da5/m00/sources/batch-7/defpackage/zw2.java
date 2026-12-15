package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zw2 {
    public static final /* synthetic */ zw2[] x = {new zw2("BESTFIT", 0), new zw2("BASIC", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    zw2 EF5;

    public static zw2 valueOf(String str) {
        return (zw2) Enum.valueOf(zw2.class, str);
    }

    public static zw2[] values() {
        return (zw2[]) x.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "best fit";
        }
        if (iOrdinal == 1) {
            return "basic";
        }
        a66.i();
        return null;
    }
}
