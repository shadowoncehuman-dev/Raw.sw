package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum ho7 {
    None("None"),
    NoUpdatesAvailable("NoUpdatesAvailable"),
    /* JADX INFO: Fake field, exist only in values array */
    UpdateAssetsNotAvailable("UpdateAssetsNotAvailable"),
    /* JADX INFO: Fake field, exist only in values array */
    UpdateServerUnreachable("UpdateServerUnreachable"),
    /* JADX INFO: Fake field, exist only in values array */
    UpdateHasInvalidSignature("UpdateHasInvalidSignature"),
    UpdateCodeSigningError("UpdateCodeSigningError"),
    UpdateFailedToLoad("UpdateFailedToLoad"),
    AssetsFailedToLoad("AssetsFailedToLoad"),
    JSRuntimeError("JSRuntimeError"),
    InitializationError("InitializationError"),
    Unknown("Unknown");

    public final String x;

    ho7(String str) {
        this.x = str;
    }
}
