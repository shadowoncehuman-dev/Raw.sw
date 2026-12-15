package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a10 {
    public final k45 a;
    public final j10 b;
    public final pm4 c;
    public final hb d;
    public final boolean e;
    public final k10 f;
    public final k71 g;
    public final Bitmap.Config h = Bitmap.Config.ARGB_8888;
    public final Paint i = new Paint(6);
    public Rect j;
    public int k;
    public int l;

    public a10(k45 k45Var, j10 j10Var, pm4 pm4Var, hb hbVar, boolean z, k10 k10Var, k71 k71Var) {
        this.a = k45Var;
        this.b = j10Var;
        this.c = pm4Var;
        this.d = hbVar;
        this.e = z;
        this.f = k10Var;
        this.g = k71Var;
        new Path();
        new Matrix();
        d();
    }

    public final void a() {
        if (!this.e) {
            this.b.clear();
            return;
        }
        k10 k10Var = this.f;
        if (k10Var != null) {
            k10Var.f();
        }
    }

    public final boolean b(int i, s71 s71Var, Canvas canvas, int i2) {
        if (s71Var == null || !s71.Z(s71Var)) {
            return false;
        }
        Bitmap bitmap = (Bitmap) s71Var.J();
        Rect rect = this.j;
        Paint paint = this.i;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        } else {
            rect.width();
            rect.height();
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        }
        if (i2 == 3 || this.e) {
            return true;
        }
        this.b.h(i, s71Var);
        return true;
    }

    public final boolean c(Canvas canvas, int i, int i2) throws Throwable {
        Throwable th;
        s71 s71VarN;
        boolean zB;
        boolean zW;
        boolean zW2;
        s71 s71Var = null;
        try {
            boolean z = false;
            int i3 = 1;
            if (this.e) {
                k10 k10Var = this.f;
                s71 s71VarE = k10Var != null ? k10Var.e(i, canvas.getWidth(), canvas.getHeight()) : null;
                try {
                    if (s71VarE == null || !s71VarE.K()) {
                        if (k10Var != null) {
                            k10Var.h(canvas.getWidth(), canvas.getHeight());
                        }
                        s71.w(s71VarE);
                        return false;
                    }
                    Bitmap bitmap = (Bitmap) s71VarE.J();
                    Paint paint = this.i;
                    Rect rect = this.j;
                    if (rect == null) {
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    } else {
                        rect.width();
                        rect.height();
                        canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                    }
                    s71VarE.close();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    s71Var = s71VarE;
                    s71.w(s71Var);
                    throw th;
                }
            }
            j10 j10Var = this.b;
            if (i2 != 0) {
                hb hbVar = this.d;
                if (i2 == 1) {
                    s71VarN = j10Var.m();
                    if (s71VarN == null || !s71VarN.K()) {
                        zW = false;
                    } else {
                        zW = hbVar.w(i, (Bitmap) s71VarN.J());
                        if (!zW) {
                            s71VarN.close();
                        }
                    }
                    if (zW && b(i, s71VarN, canvas, 1)) {
                        z = true;
                    }
                    zB = z;
                    i3 = 2;
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            s71VarN = j10Var.i();
                            zB = b(i, s71VarN, canvas, 3);
                            i3 = -1;
                        }
                        return false;
                    }
                    try {
                        s71VarN = this.a.a(this.k, this.l, this.h);
                        if (s71VarN.K()) {
                            zW2 = hbVar.w(i, (Bitmap) s71VarN.J());
                            if (!zW2) {
                                s71VarN.close();
                            }
                        } else {
                            zW2 = false;
                        }
                        if (zW2 && b(i, s71VarN, canvas, 2)) {
                            z = true;
                        }
                        zB = z;
                        i3 = 3;
                    } catch (RuntimeException e) {
                        g12.p(a10.class, "Failed to create frame bitmap", e);
                    }
                }
            } else {
                s71VarN = j10Var.n(i);
                zB = b(i, s71VarN, canvas, 0);
            }
            s71.w(s71VarN);
            return (zB || i3 == -1) ? zB : c(canvas, i, i3);
        } catch (Throwable th3) {
            th = th3;
            s71.w(s71Var);
            throw th;
        }
    }

    public final void d() {
        hb hbVar = this.d;
        int iK = ((ib) hbVar.z).c.k();
        this.k = iK;
        if (iK == -1) {
            Rect rect = this.j;
            this.k = rect != null ? rect.width() : -1;
        }
        int iH = ((ib) hbVar.z).c.h();
        this.l = iH;
        if (iH == -1) {
            Rect rect2 = this.j;
            this.l = rect2 != null ? rect2.height() : -1;
        }
    }
}
