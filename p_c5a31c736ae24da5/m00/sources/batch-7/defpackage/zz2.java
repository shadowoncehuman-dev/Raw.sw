package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zz2 extends ux {
    public final eo3 D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final rz3 H;
    public nr7 I;
    public nr7 J;
    public final mn1 K;
    public ov4 L;
    public sw M;

    public zz2(oz3 oz3Var, mo3 mo3Var) {
        super(oz3Var, mo3Var);
        this.D = new eo3(3, 0);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = mo3Var.g;
        zy3 zy3Var = oz3Var.x;
        this.H = zy3Var == null ? null : (rz3) ((HashMap) zy3Var.c()).get(str);
        k71 k71Var = ((ux) this).p.x;
        if (k71Var != null) {
            this.K = new mn1(this, this, k71Var);
        }
    }

    public final void d(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapS;
        super.d(rectF, matrix, z);
        rz3 rz3Var = this.H;
        if (rz3Var != null) {
            int i = rz3Var.b;
            int i2 = rz3Var.a;
            float fC = cr7.c();
            if (((ux) this).o.L || (bitmapS = s()) == null) {
                rectF.set(0.0f, 0.0f, i2 * fC, i * fC);
            } else {
                rectF.set(0.0f, 0.0f, bitmapS.getWidth() * fC, bitmapS.getHeight() * fC);
            }
            ((ux) this).n.mapRect(rectF);
        }
    }

    public final void f(s58 s58Var, Object obj) {
        super.f(s58Var, obj);
        if (obj == uz3.I) {
            this.I = new nr7(s58Var, null);
            return;
        }
        if (obj == uz3.L) {
            this.J = new nr7(s58Var, null);
            return;
        }
        mn1 mn1Var = this.K;
        if (obj == 5 && mn1Var != null) {
            mn1Var.c.j(s58Var);
            return;
        }
        if (obj == uz3.E && mn1Var != null) {
            mn1Var.c(s58Var);
            return;
        }
        if (obj == uz3.F && mn1Var != null) {
            mn1Var.e.j(s58Var);
            return;
        }
        if (obj == uz3.G && mn1Var != null) {
            mn1Var.f.j(s58Var);
        } else {
            if (obj != uz3.H || mn1Var == null) {
                return;
            }
            mn1Var.g.j(s58Var);
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i, jn1 jn1Var) {
        rz3 rz3Var;
        Bitmap bitmapS = s();
        if (bitmapS == null || bitmapS.isRecycled() || (rz3Var = this.H) == null) {
            return;
        }
        float fC = cr7.c();
        eo3 eo3Var = this.D;
        eo3Var.setAlpha(i);
        nr7 nr7Var = this.I;
        if (nr7Var != null) {
            eo3Var.setColorFilter((ColorFilter) nr7Var.e());
        }
        mn1 mn1Var = this.K;
        if (mn1Var != null) {
            jn1Var = mn1Var.b(matrix, i);
        }
        int width = bitmapS.getWidth();
        int height = bitmapS.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z = ((ux) this).o.L;
        Rect rect2 = this.F;
        if (z) {
            rect2.set(0, 0, (int) (rz3Var.a * fC), (int) (rz3Var.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapS.getWidth() * fC), (int) (bitmapS.getHeight() * fC));
        }
        boolean z2 = jn1Var != null;
        if (z2) {
            if (this.L == null) {
                this.L = new ov4();
            }
            if (this.M == null) {
                this.M = new sw(15, (byte) 0);
            }
            sw swVar = this.M;
            swVar.y = 255;
            swVar.z = null;
            jn1Var.getClass();
            jn1 jn1Var2 = new jn1(jn1Var);
            swVar.z = jn1Var2;
            jn1Var2.b(i);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapS, rect, rect2, eo3Var);
        if (z2) {
            this.L.c();
            if (this.L.c == 4) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030 */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1 */
    public final Bitmap s() {
        Bitmap bitmapD;
        Bitmap bitmap;
        nr7 nr7Var = this.J;
        if (nr7Var != null && (bitmap = (Bitmap) nr7Var.e()) != null) {
            return bitmap;
        }
        String str = ((ux) this).p.g;
        oz3 oz3Var = ((ux) this).o;
        n21 n21Var = oz3Var.D;
        if (n21Var != null) {
            Context contextH = oz3Var.h();
            Context context = (Context) n21Var.x;
            if (contextH != null) {
                if (context instanceof Application) {
                    contextH = contextH.getApplicationContext();
                }
                if (contextH != context) {
                    oz3Var.D = null;
                }
            } else if (context != null) {
                oz3Var.D = null;
            }
        }
        if (oz3Var.D == null) {
            Drawable.Callback callback = oz3Var.getCallback();
            String str2 = oz3Var.E;
            Map mapC = oz3Var.x.c();
            n21 n21Var2 = new n21();
            if (TextUtils.isEmpty(str2) || str2.charAt(str2.length() - 1) == '/') {
                n21Var2.y = str2;
            } else {
                n21Var2.y = str2.concat("/");
            }
            n21Var2.z = mapC;
            if (callback instanceof View) {
                n21Var2.x = ((View) callback).getContext().getApplicationContext();
            } else {
                n21Var2.x = null;
            }
            oz3Var.D = n21Var2;
        }
        n21 n21Var3 = oz3Var.D;
        if (n21Var3 != null) {
            String str3 = (String) n21Var3.y;
            rz3 rz3Var = (rz3) ((Map) n21Var3.z).get(str);
            if (rz3Var == null) {
                bitmapD = null;
            } else {
                int i = rz3Var.b;
                int i2 = rz3Var.a;
                bitmapD = rz3Var.f;
                if (bitmapD == null) {
                    Context context2 = (Context) n21Var3.x;
                    if (context2 == null) {
                        bitmapD = null;
                    } else {
                        String str4 = rz3Var.d;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = true;
                        options.inDensity = 160;
                        if (!str4.startsWith("data:") || str4.indexOf("base64,") <= 0) {
                            try {
                                if (TextUtils.isEmpty(str3)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str3 + str4), null, options);
                                    if (bitmapDecodeStream == null) {
                                        mx3.b("Decoded image `" + str + "` is null.");
                                        bitmapD = null;
                                    } else {
                                        bitmapD = cr7.d(i2, i, bitmapDecodeStream);
                                        synchronized (n21.C) {
                                            ((rz3) ((Map) n21Var3.z).get(str)).f = bitmapD;
                                        }
                                    }
                                } catch (IllegalArgumentException e) {
                                    mx3.c("Unable to decode image `" + str + "`.", e);
                                }
                            } catch (IOException e2) {
                                mx3.c("Unable to open asset.", e2);
                            }
                        } else {
                            try {
                                byte[] bArrDecode = Base64.decode(str4.substring(str4.indexOf(44) + 1), 0);
                                try {
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    if (bitmapDecodeByteArray == null) {
                                        mx3.b("Decoded image `" + str + "` is null.");
                                        bitmapD = null;
                                    } else {
                                        bitmapD = cr7.d(i2, i, bitmapDecodeByteArray);
                                        synchronized (n21.C) {
                                            ((rz3) ((Map) n21Var3.z).get(str)).f = bitmapD;
                                        }
                                    }
                                } catch (IllegalArgumentException e3) {
                                    mx3.c("Unable to decode image `" + str + "`.", e3);
                                }
                            } catch (IllegalArgumentException e4) {
                                mx3.c("data URL did not have correct base64 format.", e4);
                            }
                        }
                    }
                }
            }
        } else {
            bitmapD = null;
        }
        if (bitmapD != null) {
            return bitmapD;
        }
        rz3 rz3Var2 = this.H;
        if (rz3Var2 != null) {
            return rz3Var2.f;
        }
        return null;
    }
}
