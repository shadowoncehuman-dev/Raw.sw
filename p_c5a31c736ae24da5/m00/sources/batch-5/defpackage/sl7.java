package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sl7 implements ef4 {
    public static final sl7 b = new sl7(0);
    public final /* synthetic */ int a;

    public /* synthetic */ sl7(int i) {
        this.a = i;
    }

    public final df4 a(r57 r57Var) {
        switch (this.a) {
            case 0:
                return tl7.b;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new tl7(1);
            case 2:
                return new tl7(2);
            case 3:
                return new y70(0, new wo4(15));
            case 4:
                return new y70(0, new s9(16));
            case 5:
                return new tl7(3);
            case 6:
                return new tl7(4);
            case 7:
                return new tl7(5);
            case 8:
                return new d17(r57Var.h(Uri.class, AssetFileDescriptor.class), 0);
            case 9:
                return new d17(r57Var.h(Uri.class, ParcelFileDescriptor.class), 0);
            case 10:
                return new d17(r57Var.h(Uri.class, InputStream.class), 0);
            case 11:
                return new tl7(7);
            case 12:
                return new d17(r57Var.h(go2.class, InputStream.class), 1);
            default:
                return new hq7(r57Var.h(go2.class, InputStream.class));
        }
    }
}
