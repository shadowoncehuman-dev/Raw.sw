package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.os.Build;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zz3 extends ValueAnimator implements Choreographer.FrameCallback {
    public zy3 I;
    public final CopyOnWriteArraySet x = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet y = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet z = new CopyOnWriteArraySet();
    public float A = 1.0f;
    public boolean B = false;
    public long C = 0L;
    public float D = 0.0f;
    public float E = 0.0f;
    public int F = 0;
    public float G = -2.1474836E9f;
    public float H = 2.1474836E9f;
    public boolean J = false;
    public boolean K = false;

    public final float a() {
        zy3 zy3Var = this.I;
        if (zy3Var == null) {
            return 0.0f;
        }
        float f = this.E;
        float f2 = zy3Var.l;
        return (f - f2) / (zy3Var.m - f2);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.y.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.z.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.x.add(animatorUpdateListener);
    }

    public final float b() {
        zy3 zy3Var = this.I;
        if (zy3Var == null) {
            return 0.0f;
        }
        float f = this.H;
        return f == 2.1474836E9f ? zy3Var.m : f;
    }

    public final float c() {
        zy3 zy3Var = this.I;
        if (zy3Var == null) {
            return 0.0f;
        }
        float f = this.G;
        return f == -2.1474836E9f ? zy3Var.l : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        e(d());
        g(true);
    }

    public final boolean d() {
        return this.A < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.J) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        zy3 zy3Var = this.I;
        if (zy3Var == null || !this.J) {
            return;
        }
        long j2 = this.C;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / zy3Var.n) / Math.abs(this.A));
        float f = this.D;
        if (d()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        float fC = c();
        float fB = b();
        PointF pointF = le4.a;
        if (f2 >= fC && f2 <= fB) {
            z = true;
        }
        float f3 = this.D;
        float fB2 = le4.b(f2, c(), b());
        this.D = fB2;
        if (this.K) {
            fB2 = (float) Math.floor(fB2);
        }
        this.E = fB2;
        this.C = j;
        if (z) {
            if (!this.K || this.D != f3) {
                f();
            }
        } else if (getRepeatCount() == -1 || this.F < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.B = !this.B;
                this.A = -this.A;
            } else {
                float fB3 = d() ? b() : c();
                this.D = fB3;
                this.E = fB3;
            }
            this.C = j;
            if (!this.K || this.D != f3) {
                f();
            }
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.F++;
        } else {
            float fC2 = this.A < 0.0f ? c() : b();
            this.D = fC2;
            this.E = fC2;
            g(true);
            if (!this.K || this.D != f3) {
                f();
            }
            e(d());
        }
        if (this.I == null) {
            return;
        }
        float f4 = this.E;
        float f5 = this.G;
        if (f4 < f5 || f4 > this.H) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f5), Float.valueOf(this.H), Float.valueOf(this.E)));
        }
    }

    public final void e(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.y) {
            if (Build.VERSION.SDK_INT >= 26) {
                jm.q(animatorListener, this, z);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    public final void f() {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void g(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.J = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fB;
        float fC2;
        if (this.I == null) {
            return 0.0f;
        }
        if (d()) {
            fC = b() - this.E;
            fB = b();
            fC2 = c();
        } else {
            fC = this.E - c();
            fB = b();
            fC2 = c();
        }
        return fC / (fB - fC2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        zy3 zy3Var = this.I;
        if (zy3Var == null) {
            return 0L;
        }
        return (long) zy3Var.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(float f) {
        if (this.D == f) {
            return;
        }
        float fB = le4.b(f, c(), b());
        this.D = fB;
        if (this.K) {
            fB = (float) Math.floor(fB);
        }
        this.E = fB;
        this.C = 0L;
        f();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.J;
    }

    public final void j(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f2 + ")");
        }
        zy3 zy3Var = this.I;
        float f3 = zy3Var == null ? -3.4028235E38f : zy3Var.l;
        float f4 = zy3Var == null ? Float.MAX_VALUE : zy3Var.m;
        float fB = le4.b(f, f3, f4);
        float fB2 = le4.b(f2, f3, f4);
        if (fB == this.G && fB2 == this.H) {
            return;
        }
        this.G = fB;
        this.H = fB2;
        h((int) le4.b(this.E, fB, fB2));
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.y.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.x.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.y.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.z.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.x.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.B) {
            return;
        }
        this.B = false;
        this.A = -this.A;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw null;
    }
}
