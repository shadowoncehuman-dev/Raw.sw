package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gb extends Drawable implements Animatable {
    public static final wo4 O = new wo4(14);
    public long A;
    public long B;
    public long C;
    public int D;
    public long E;
    public long F;
    public int G;
    public int I;
    public int J;
    public eq2 M;
    public final wb x;
    public final eg0 y;
    public volatile boolean z;
    public final long H = 8L;
    public final int K = 150;
    public volatile wo4 L = O;
    public final c7 N = new c7(2, this);

    public gb(wb wbVar) {
        this.x = wbVar;
        this.y = new eg0(wbVar);
    }

    public final void a() {
        wb wbVar = this.x;
        if (wbVar != null) {
            wbVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0181 */
    /* JADX WARN: Code duplicated, block: B:82:0x018f */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        long j;
        int iB;
        long j2;
        long j3;
        k71 k71Var;
        k10 k10Var;
        canvas.getClass();
        if (this.x == null || this.y == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jMax = this.z ? jUptimeMillis - this.A : (long) Math.max(this.B, 0.0d);
        eg0 eg0Var = this.y;
        eg0Var.getClass();
        wb wbVar = (wb) eg0Var.z;
        long jG = eg0Var.G();
        if (jG == 0) {
            long jC = 0;
            iB = 0;
            while (true) {
                jC += (long) wbVar.c(iB);
                int i = iB + 1;
                if (0 < jC) {
                    break;
                } else {
                    iB = i;
                }
            }
            j = 0;
        } else {
            if (wbVar.d() == 0) {
                j = 0;
            } else {
                j = 0;
                if (jMax / jG >= wbVar.d()) {
                    iB = -1;
                }
            }
            long j4 = jMax % jG;
            iB = 0;
            long jC2 = j;
            while (true) {
                jC2 += (long) wbVar.c(iB);
                int i2 = iB + 1;
                if (j4 < jC2) {
                    break;
                } else {
                    iB = i2;
                }
            }
        }
        if (iB == -1) {
            wb wbVar2 = this.x;
            wbVar2.getClass();
            iB = wbVar2.b() - 1;
            this.L.getClass();
            this.z = false;
        } else if (iB == 0 && this.D != -1 && jUptimeMillis >= this.C) {
            this.L.getClass();
        }
        wb wbVar3 = this.x;
        wbVar3.getClass();
        wbVar3.a = ((RealtimeSinceBootClock) wbVar3.e).now();
        a10 a10Var = (a10) wbVar3.c;
        boolean zC = a10Var.c(canvas, iB, 0);
        if (!zC) {
            System.currentTimeMillis();
        }
        if (!a10Var.e && (k71Var = a10Var.g) != null && (k10Var = a10Var.f) != null) {
            k10Var.g(k71Var, a10Var.b, a10Var, iB);
        }
        boolean z = zC;
        wbVar3.e();
        if (z) {
            this.L.getClass();
            this.D = iB;
            this.J = 0;
        }
        if (!z) {
            this.I++;
            g12.a.getClass();
            if (vo4.l(2)) {
                g12.n("Dropped a frame. Count: %s", Integer.valueOf(this.I), gb.class);
            }
            int i3 = this.J + 1;
            this.J = i3;
            int i4 = this.K;
            if (i4 > 0 && i3 >= i4) {
                g12.q(gb.class, "Animation circuit breaker tripped after %d consecutive dropped frames; stopping animation (frameToDraw=%d, totalDropped=%d)", Integer.valueOf(i3), Integer.valueOf(iB), Integer.valueOf(this.I));
                this.z = false;
                unscheduleSelf(this.N);
                this.L.getClass();
                return;
            }
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        if (this.z) {
            eg0 eg0Var2 = this.y;
            eg0Var2.getClass();
            long j5 = jUptimeMillis2 - this.A;
            wb wbVar4 = (wb) eg0Var2.z;
            long jG2 = eg0Var2.G();
            if (jG2 == j) {
                j2 = -1;
            } else {
                if (wbVar4.d() == 0) {
                    j2 = -1;
                } else {
                    j2 = -1;
                    if (j5 / jG2 >= wbVar4.d()) {
                    }
                    if (j3 != j2) {
                        long j6 = this.A + j3 + this.H;
                        this.C = j6;
                        scheduleSelf(this.N, j6);
                    } else {
                        this.L.getClass();
                        this.z = false;
                    }
                }
                long j7 = j5 % jG2;
                int iB2 = wbVar4.b();
                long jC3 = j;
                for (int i5 = 0; i5 < iB2 && jC3 <= j7; i5++) {
                    jC3 += (long) wbVar4.c(i5);
                }
                j3 = (jC3 - j7) + j5;
                if (j3 != j2) {
                    long j8 = this.A + j3 + this.H;
                    this.C = j8;
                    scheduleSelf(this.N, j8);
                } else {
                    this.L.getClass();
                    this.z = false;
                }
            }
            j3 = j2;
            if (j3 != j2) {
                long j9 = this.A + j3 + this.H;
                this.C = j9;
                scheduleSelf(this.N, j9);
            } else {
                this.L.getClass();
                this.z = false;
            }
        }
        this.B = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        wb wbVar = this.x;
        return wbVar != null ? ((a10) wbVar.c).l : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        wb wbVar = this.x;
        return wbVar != null ? ((a10) wbVar.c).k : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        wb wbVar = this.x;
        if (wbVar != null) {
            a10 a10Var = (a10) wbVar.c;
            a10Var.j = rect;
            hb hbVar = a10Var.d;
            ib ibVar = (ib) hbVar.z;
            if (!ib.a(ibVar.c, rect).equals(ibVar.d)) {
                ibVar = new ib(ibVar.a, ibVar.b, rect, ibVar.h);
            }
            if (ibVar != ((ib) hbVar.z)) {
                hbVar.z = ibVar;
                hbVar.A = new cj2(ibVar, hbVar.x, (rr5) hbVar.B);
            }
            a10Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        if (this.z) {
            return false;
        }
        long j = i;
        if (this.B == j) {
            return false;
        }
        this.B = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.M == null) {
            this.M = new eq2();
        }
        eq2 eq2Var = this.M;
        eq2Var.getClass();
        eq2Var.a = i;
        wb wbVar = this.x;
        if (wbVar != null) {
            ((a10) wbVar.c).i.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.M == null) {
            this.M = new eq2();
        }
        eq2 eq2Var = this.M;
        eq2Var.getClass();
        eq2Var.e = colorFilter;
        eq2Var.b = colorFilter != null;
        wb wbVar = this.x;
        if (wbVar != null) {
            ((a10) wbVar.c).i.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        wb wbVar;
        if (this.z || (wbVar = this.x) == null || wbVar.b() <= 1) {
            return;
        }
        this.z = true;
        this.J = 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.E;
        this.A = j;
        this.C = j;
        this.B = jUptimeMillis - this.F;
        this.D = this.G;
        invalidateSelf();
        this.L.getClass();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.E = jUptimeMillis - this.A;
            this.F = jUptimeMillis - this.B;
            this.G = this.D;
            this.z = false;
            this.A = 0L;
            this.C = 0L;
            this.B = -1L;
            this.D = -1;
            wb wbVar = this.x;
            if (wbVar != null) {
                wbVar.a();
            }
            unscheduleSelf(this.N);
            this.L.getClass();
        }
    }
}
