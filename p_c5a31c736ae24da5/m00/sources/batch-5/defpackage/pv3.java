package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pv3 extends a07 {
    public final /* synthetic */ xb5 C;
    public final /* synthetic */ ky D;
    public final /* synthetic */ d23 E;
    public final /* synthetic */ CancellationSignal F;
    public final /* synthetic */ qv3 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv3(qv3 qv3Var, ax axVar, xb5 xb5Var, ky kyVar, xb5 xb5Var2, ky kyVar2, d23 d23Var, CancellationSignal cancellationSignal) {
        super(axVar, xb5Var, kyVar, "LocalThumbnailBitmapSdk29Producer");
        this.G = qv3Var;
        this.C = xb5Var2;
        this.D = kyVar2;
        this.E = d23Var;
        this.F = cancellationSignal;
    }

    public final void b(Object obj) {
        s71.w((s71) obj);
    }

    public final Map c(Object obj) {
        return j33.a("createdThumbnail", String.valueOf(((s71) obj) != null));
    }

    public final Object d() {
        String strA;
        Bitmap bitmapC;
        String strA2;
        d23 d23Var = this.E;
        k36 k36Var = d23Var.h;
        Uri uri = d23Var.b;
        Size size = new Size(k36Var != null ? k36Var.a : 2048, k36Var != null ? k36Var.b : 2048);
        qv3 qv3Var = this.G;
        ContentResolver contentResolver = qv3Var.b;
        boolean zBooleanValue = qv3Var.c.booleanValue();
        CancellationSignal cancellationSignal = this.F;
        if (zBooleanValue) {
            bitmapC = (!qv3Var.d.booleanValue() || "content".equals(uri.getScheme())) ? jd2.c(contentResolver, uri, size, cancellationSignal) : null;
            if (bitmapC == null) {
                try {
                    strA2 = dq7.a(contentResolver, uri);
                } catch (IllegalArgumentException unused) {
                    strA2 = null;
                }
                if (strA2 != null) {
                    String strA3 = x94.a(strA2);
                    bitmapC = strA3 != null ? u17.h0(strA3, "video/", false) : false ? jd2.d(new File(strA2), size, cancellationSignal) : jd2.z(new File(strA2), size, cancellationSignal);
                }
            }
        } else {
            try {
                strA = dq7.a(contentResolver, uri);
            } catch (IllegalArgumentException unused2) {
                strA = null;
            }
            if (strA != null) {
                String strA4 = x94.a(strA);
                bitmapC = strA4 != null ? u17.h0(strA4, "video/", false) : false ? jd2.d(new File(strA), size, cancellationSignal) : jd2.z(new File(strA), size, cancellationSignal);
            } else {
                bitmapC = null;
            }
            if (bitmapC == null) {
                bitmapC = jd2.c(contentResolver, uri, size, cancellationSignal);
            }
        }
        if (bitmapC == null) {
            return null;
        }
        if (ta4.y == null) {
            ta4.y = new ta4(7);
        }
        ta4 ta4Var = ta4.y;
        q33 q33Var = q33.d;
        int i = t71.F;
        t71 t71Var = new t71(bitmapC, ta4Var, q33Var);
        ky kyVar = this.D;
        kyVar.h("thumbnail", "image_format");
        t71Var.e(kyVar.f);
        return s71.m0(t71Var);
    }

    public final void e() {
        super.e();
        this.F.cancel();
    }

    public final void f(Exception exc) {
        super.f(exc);
        xb5 xb5Var = this.C;
        ky kyVar = this.D;
        xb5Var.h(kyVar, "LocalThumbnailBitmapSdk29Producer", false);
        kyVar.j("local", "thumbnail_bitmap");
    }

    public final void g(Object obj) {
        s71 s71Var = (s71) obj;
        super.g(s71Var);
        boolean z = s71Var != null;
        xb5 xb5Var = this.C;
        ky kyVar = this.D;
        xb5Var.h(kyVar, "LocalThumbnailBitmapSdk29Producer", z);
        kyVar.j("local", "thumbnail_bitmap");
    }
}
