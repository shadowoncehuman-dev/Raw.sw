package defpackage;

import android.graphics.Bitmap;
import android.util.Base64;
import java.nio.ByteBuffer;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qw implements i21 {
    public final /* synthetic */ int x;
    public final String y;

    public qw(String str, int i) {
        this.x = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.y = str;
                break;
            default:
                str.getClass();
                this.y = str;
                break;
        }
    }

    public final Class b() {
        switch (this.x) {
            case 0:
                return ByteBuffer.class;
            default:
                return Bitmap.class;
        }
    }

    public final void c() {
        int i = this.x;
    }

    public final void cancel() {
        int i = this.x;
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        int i = this.x;
        String str = this.y;
        ib5Var.getClass();
        switch (i) {
            case 0:
                h21Var.s(ByteBuffer.wrap(Base64.decode(str.substring(m17.p0(str, ',', 0, 6) + 1), 0)));
                break;
            default:
                try {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    bArrDecode.getClass();
                    h21Var.s(hm5.i0(bArrDecode));
                } catch (Exception e) {
                    h21Var.e(new pa7("Cannot decode provided thumbhash '" + str + "' " + e, null));
                    return;
                }
                break;
        }
    }

    public final u21 f() {
        int i = this.x;
        return u21.x;
    }

    private final void a() {
    }

    private final void e() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
