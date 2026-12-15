package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.canhub.cropper.CropImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p10 implements nv0 {
    public final int A;
    public final WeakReference B;
    public hc3 C = qx4.a();
    public final Context x;
    public final Uri y;
    public final int z;

    public p10(Context context, CropImageView cropImageView, Uri uri) {
        this.x = context;
        this.y = uri;
        this.B = new WeakReference(cropImageView);
        DisplayMetrics displayMetrics = cropImageView.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        double d = f > 1.0f ? 1.0d / ((double) f) : 1.0d;
        this.z = (int) (((double) displayMetrics.widthPixels) * d);
        this.A = (int) (((double) displayMetrics.heightPixels) * d);
    }

    public final fv0 a() {
        ra1 ra1Var = xj1.a;
        return n04.a.plus(this.C);
    }
}
