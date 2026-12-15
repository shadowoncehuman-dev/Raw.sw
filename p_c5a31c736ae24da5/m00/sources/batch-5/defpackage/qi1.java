package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qi1 {
    public static final qi1 b = new qi1(0);
    public static final qi1 c = new qi1(1);
    public static final qi1 d = new qi1(2);
    public final /* synthetic */ int a;

    public /* synthetic */ qi1(int i) {
        this.a = i;
    }

    public final boolean a(u21 u21Var) {
        switch (this.a) {
            case 0:
                return false;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return (u21Var == u21.z || u21Var == u21.B) ? false : true;
            default:
                return u21Var == u21.y;
        }
    }
}
