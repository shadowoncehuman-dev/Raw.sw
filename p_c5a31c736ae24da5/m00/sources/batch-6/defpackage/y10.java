package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y10 implements p36, u43 {
    public final /* synthetic */ int x = 1;
    public final Object y;
    public final Object z;

    public y10(x10 x10Var, Bitmap bitmap) {
        xq7.j(bitmap, "Bitmap must not be null");
        this.y = bitmap;
        xq7.j(x10Var, "BitmapPool must not be null");
        this.z = x10Var;
    }

    public static y10 b(x10 x10Var, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new y10(x10Var, bitmap);
    }

    public final Class a() {
        switch (this.x) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    public final int e() {
        switch (this.x) {
            case 0:
                return hl0.H((Bitmap) this.y);
            default:
                return ((p36) this.z).e();
        }
    }

    public final Object get() {
        switch (this.x) {
            case 0:
                return (Bitmap) this.y;
            default:
                return new BitmapDrawable((Resources) this.y, (Bitmap) ((p36) this.z).get());
        }
    }

    public final void initialize() {
        switch (this.x) {
            case 0:
                ((Bitmap) this.y).prepareToDraw();
                break;
            default:
                p36 p36Var = (p36) this.z;
                if (p36Var instanceof u43) {
                    ((u43) p36Var).initialize();
                }
                break;
        }
    }

    public final void recycle() {
        switch (this.x) {
            case 0:
                ((x10) this.z).g((Bitmap) this.y);
                break;
            default:
                ((p36) this.z).recycle();
                break;
        }
    }

    public y10(Resources resources, p36 p36Var) {
        xq7.j(resources, "Argument must not be null");
        this.y = resources;
        xq7.j(p36Var, "Argument must not be null");
        this.z = p36Var;
    }
}
