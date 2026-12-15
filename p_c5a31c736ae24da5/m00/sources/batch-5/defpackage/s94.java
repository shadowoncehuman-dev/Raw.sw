package defpackage;

import android.content.Context;
import android.net.Uri;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s94 implements df4 {
    public final /* synthetic */ int a;
    public final Context b;

    public s94(Context context, int i) {
        this.a = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.b = context.getApplicationContext();
                break;
            case 2:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context;
                break;
        }
    }

    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return bj2.l((Uri) obj);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Uri uri = (Uri) obj;
                return bj2.l(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return bj2.l(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        Long l;
        int i3 = this.a;
        Context context = this.b;
        switch (i3) {
            case 0:
                Uri uri = (Uri) obj;
                return new cf4(new vu4(uri), new r94(context, 0, uri));
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new cf4(new vu4(uri2), m42.a(context, uri2, new z98(1, context.getContentResolver())));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) hy4Var.c(st7.d)) == null || l.longValue() != -1) {
                    return null;
                }
                return new cf4(new vu4(uri3), m42.a(context, uri3, new k66(context.getContentResolver())));
        }
    }
}
