package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class dl extends k45 {
    public final w10 a;
    public final jm4 b;

    public dl(w10 w10Var, jm4 jm4Var) {
        w10Var.getClass();
        jm4Var.getClass();
        this.a = w10Var;
        this.b = jm4Var;
    }

    @Override // defpackage.k45
    public final s71 a(int i, int i2, Bitmap.Config config) {
        config.getClass();
        s71 s71VarO0 = s71.o0(b(i, i2, config), this.a, (no2) this.b.y);
        s71VarO0.getClass();
        return s71VarO0;
    }

    public Bitmap b(int i, int i2, Bitmap.Config config) {
        config.getClass();
        Bitmap bitmap = (Bitmap) this.a.get(BitmapUtil.getSizeInByteForBitmap(i, i2, config));
        if (bitmap.getAllocationByteCount() >= BitmapUtil.getPixelSizeForBitmapConfig(config) * i * i2) {
            bitmap.reconfigure(i, i2, config);
            return bitmap;
        }
        a66.m("Check failed.");
        return null;
    }
}
