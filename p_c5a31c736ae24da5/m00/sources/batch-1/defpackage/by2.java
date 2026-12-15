package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class by2 {
    public static final /* synthetic */ by2[] x = {new by2("SUCCESS", 0), new by2("FAILURE", 1), new by2("ROLL_BACK_TO_EMBEDDED", 2), new by2("ERROR", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    by2 EF5;

    public static by2 valueOf(String str) {
        return (by2) Enum.valueOf(by2.class, str);
    }

    public static by2[] values() {
        return (by2[]) x.clone();
    }
}
