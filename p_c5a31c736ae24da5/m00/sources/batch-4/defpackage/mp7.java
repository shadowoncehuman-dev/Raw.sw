package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v4 mp7[], still in use, count: 1, list:
  (r0v4 mp7[]) from 0x00af: CONSTRUCTOR (r0v4 mp7[]) A[MD:(java.lang.Enum[]):void (s), WRAPPED] (LINE:176) call: ts1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at Oo00oo0OoO0o00.O0oooooOOOo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
	at Oo00oo0OoO0o00.OOoOo000o000o.ooOOOOOOOO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
	at Oo00oo0OoO0o00.OOoOo000o000o.OOoOo000o000o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
	at Oo00oo0OoO0o00.OOoOo000o000o.OOOOOo0o000oO00(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at Oo00oo0OoO0o00.OOoOo000o000o.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at Oo00oo0OoO0o00.oOO00Oo0ooo0Oo.accept(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
	at java.util.ArrayList.forEach(ArrayList.java:1621)
	at Oo00oo0OoO0o00.OOoOo000o000o.oOO00Oo0ooo0Oo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:16)
	at Oo00oo0OoO0o00.OOoOo000o000o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:275)
	at jadx.core.dex.visitors.EnumVisitor.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mp7 {
    /* JADX INFO: Fake field, exist only in values array */
    StartStartup("startStartup"),
    /* JADX INFO: Fake field, exist only in values array */
    EndStartup("endStartup"),
    /* JADX INFO: Fake field, exist only in values array */
    Check("check"),
    /* JADX INFO: Fake field, exist only in values array */
    CheckCompleteAvailable("checkCompleteAvailable"),
    /* JADX INFO: Fake field, exist only in values array */
    CheckCompleteUnavailable("checkCompleteUnavailable"),
    /* JADX INFO: Fake field, exist only in values array */
    CheckCompleteWithUpdate("checkCompleteWithUpdate"),
    /* JADX INFO: Fake field, exist only in values array */
    CheckCompleteWithRollback("checkCompleteWithRollback"),
    /* JADX INFO: Fake field, exist only in values array */
    CheckError("checkError"),
    /* JADX INFO: Fake field, exist only in values array */
    Download("download"),
    /* JADX INFO: Fake field, exist only in values array */
    DownloadCompleteUnavailable("downloadCompleteUnavailable"),
    DownloadCompleteWithUpdate("downloadCompleteWithUpdate"),
    /* JADX INFO: Fake field, exist only in values array */
    DownloadCompleteWithRollback("downloadCompleteWithRollback"),
    /* JADX INFO: Fake field, exist only in values array */
    DownloadError("downloadError"),
    /* JADX INFO: Fake field, exist only in values array */
    DownloadProgress("downloadProgress"),
    /* JADX INFO: Fake field, exist only in values array */
    Restart("restart");

    public static final /* synthetic */ ts1 A;
    public final String x;

    static {
        A = new ts1(mp7VarArr);
    }

    public mp7(String str) {
        super(str, i);
        this.x = str;
    }

    public static mp7 valueOf(String str) {
        return (mp7) Enum.valueOf(mp7.class, str);
    }

    public static mp7[] values() {
        return (mp7[]) z.clone();
    }
}
