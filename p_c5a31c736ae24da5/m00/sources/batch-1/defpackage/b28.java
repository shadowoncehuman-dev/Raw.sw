package defpackage;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b28 extends be {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b28(String str, int i, String str2) {
        super(str, 2, str2);
        this.e = i;
    }

    @Override // defpackage.ce
    public final boolean b() {
        switch (this.e) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (!super.b() || !j93.z("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = z18.a;
                if (c28.b.b()) {
                    return e28.a.getStatics().isMultiProcessEnabled();
                }
                c82.r("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (j93.z("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
