package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bi1 implements ef4 {
    public final /* synthetic */ int a;
    public final Context b;

    public /* synthetic */ bi1(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.ef4
    public final df4 a(r57 r57Var) {
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new bm(context, this);
            case 1:
                return new bm(context, this);
            case 2:
                return new bm(context, this);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return new s94(context, 0);
            case 4:
                return new s94(context, 1);
            case 5:
                return new s94(context, 2);
            case 6:
                return new bm(context, r57Var.h(Integer.class, AssetFileDescriptor.class));
            default:
                return new bm(context, r57Var.h(Integer.class, InputStream.class));
        }
    }
}
