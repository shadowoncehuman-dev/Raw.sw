package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum qp7 {
    StartStartup("startStartup"),
    EndStartup("endStartup"),
    Check("check"),
    CheckCompleteUnavailable("checkCompleteUnavailable"),
    CheckCompleteAvailable("checkCompleteAvailable"),
    CheckError("checkError"),
    Download("download"),
    DownloadProgress("downloadProgress"),
    DownloadCompleteUnavailable("downloadCompleteUnavailable"),
    DownloadCompleteWithUpdate("downloadCompleteWithUpdate"),
    DownloadCompleteWithRollback("downloadCompleteWithRollback"),
    DownloadError("downloadError"),
    Restart("restart");

    public final String x;

    qp7(String str) {
        this.x = str;
    }
}
