package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g77 extends mm2 {
    public float Z;
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public int g0;
    public float R = Float.MIN_VALUE;
    public float S = Float.MIN_VALUE;
    public float T = Float.MIN_VALUE;
    public long U = 500L;
    public long V = 200L;
    public int W = 1;
    public int X = 1;
    public int Y = 1;
    public final Handler f0 = new Handler(Looper.getMainLooper());
    public final h35 h0 = new h35(25, this);

    public g77() {
        ((mm2) this).E = true;
    }

    public final void B() {
        super.B();
        this.R = Float.MIN_VALUE;
        this.S = Float.MIN_VALUE;
        this.T = Float.MIN_VALUE;
        this.U = 500L;
        this.V = 200L;
        this.W = 1;
        this.X = 1;
        ((mm2) this).E = true;
    }

    public final void a(boolean z) {
        super.a(z);
        k();
    }

    public final void u() {
        this.f0.removeCallbacksAndMessages(null);
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (J(motionEvent2)) {
            return;
        }
        int i = ((mm2) this).h;
        int actionMasked = motionEvent2.getActionMasked();
        if (i == 0) {
            this.b0 = 0.0f;
            this.c0 = 0.0f;
            this.Z = a51.j(motionEvent2, true);
            this.a0 = a51.k(motionEvent2, true);
        }
        if (actionMasked == 5 || actionMasked == 6) {
            this.b0 = (this.d0 - this.Z) + this.b0;
            this.c0 = (this.e0 - this.a0) + this.c0;
            this.d0 = a51.j(motionEvent2, true);
            float fK = a51.k(motionEvent2, true);
            this.e0 = fK;
            this.Z = this.d0;
            this.a0 = fK;
        } else {
            this.d0 = a51.j(motionEvent2, true);
            this.e0 = a51.k(motionEvent2, true);
        }
        if (this.Y < motionEvent2.getPointerCount()) {
            this.Y = motionEvent2.getPointerCount();
        }
        float f = (this.d0 - this.Z) + this.b0;
        if (this.R == Float.MIN_VALUE || Math.abs(f) <= this.R) {
            float f2 = (this.e0 - this.a0) + this.c0;
            if (this.S == Float.MIN_VALUE || Math.abs(f2) <= this.S) {
                float f3 = (f * f) + (f2 * f2);
                float f4 = this.T;
                if (f4 == Float.MIN_VALUE || f3 <= f4 * f4) {
                    h35 h35Var = this.h0;
                    Handler handler = this.f0;
                    if (i == 0) {
                        if (actionMasked == 0 || actionMasked == 11) {
                            d();
                        }
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(h35Var, this.U);
                        return;
                    }
                    if (i == 2) {
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 11) {
                                    if (actionMasked != 12) {
                                        return;
                                    }
                                }
                            }
                            handler.removeCallbacksAndMessages(null);
                            int i2 = this.g0 + 1;
                            this.g0 = i2;
                            if (i2 != this.W || this.Y < this.X) {
                                handler.postDelayed(h35Var, this.V);
                                return;
                            } else {
                                a(false);
                                return;
                            }
                        }
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(h35Var, this.U);
                        return;
                    }
                    return;
                }
            }
        }
        m();
    }

    public final void z() {
        this.g0 = 0;
        this.Y = 0;
        this.f0.removeCallbacksAndMessages(null);
    }
}
