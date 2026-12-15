package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.imageutils.JfifUtil;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b46 implements ef4 {
    public final /* synthetic */ int a;
    public final Resources b;

    public /* synthetic */ b46(Resources resources, int i) {
        this.a = i;
        this.b = resources;
    }

    @Override // defpackage.ef4
    public final df4 a(r57 r57Var) {
        int i = this.a;
        Resources resources = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new bm(resources, r57Var.h(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new bm(resources, r57Var.h(Uri.class, InputStream.class));
            default:
                return new bm(resources, tl7.b);
        }
    }
}
