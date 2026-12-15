package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum qh1 {
    /* JADX INFO: Fake field, exist only in values array */
    MD5("MD5"),
    /* JADX INFO: Fake field, exist only in values array */
    SHA1("SHA-1"),
    /* JADX INFO: Fake field, exist only in values array */
    SHA256("SHA-256"),
    /* JADX INFO: Fake field, exist only in values array */
    SHA384("SHA-384"),
    /* JADX INFO: Fake field, exist only in values array */
    SHA512("SHA-512");

    private final String x;

    qh1(String str) {
        this.x = str;
    }

    public final String a() {
        return this.x;
    }
}
