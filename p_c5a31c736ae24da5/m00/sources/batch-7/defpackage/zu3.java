package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum zu3 {
    NO_UPDATE_AVAILABLE_ON_SERVER("noUpdateAvailableOnServer"),
    UPDATE_REJECTED_BY_SELECTION_POLICY("updateRejectedBySelectionPolicy"),
    UPDATE_PREVIOUSLY_FAILED("updatePreviouslyFailed"),
    ROLLBACK_REJECTED_BY_SELECTION_POLICY("rollbackRejectedBySelectionPolicy"),
    ROLLBACK_NO_EMBEDDED("rollbackNoEmbeddedConfiguration");

    public final String x;

    zu3(String str) {
        this.x = str;
    }
}
