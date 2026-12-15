package defpackage;

import android.os.Build;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class be extends ce {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ be(String str, int i, String str2) {
        super(str, str2);
        this.d = i;
    }

    @Override // defpackage.ce
    public final boolean a() {
        switch (this.d) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return Build.VERSION.SDK_INT >= 26;
            case 4:
                return Build.VERSION.SDK_INT >= 27;
            case 5:
                return Build.VERSION.SDK_INT >= 28;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }
}
