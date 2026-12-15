package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t66 extends mm2 {
    public s66 S;
    public double T;
    public double U;
    public final boolean R = true;
    public float V = Float.NaN;
    public float W = Float.NaN;
    public final pm4 X = new pm4(29, this);

    public final void C() {
        this.U = 0.0d;
        this.T = 0.0d;
    }

    public final void a(boolean z) {
        if (((mm2) this).h != 4) {
            C();
        }
        super.a(z);
    }

    public final boolean r() {
        return this.R;
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (((mm2) this).h == 0) {
            int actionMasked = motionEvent2.getActionMasked();
            if (actionMasked == 0) {
                motionEvent2.getClass();
                C();
                this.S = new s66(this.X);
                this.V = motionEvent.getX();
                this.W = motionEvent.getY();
            } else if (actionMasked == 5) {
                d();
            }
        }
        s66 s66Var = this.S;
        if (s66Var != null) {
            pm4 pm4Var = s66Var.a;
            int[] iArr = s66Var.i;
            int actionMasked2 = motionEvent2.getActionMasked();
            if (actionMasked2 == 0) {
                s66Var.h = false;
                iArr[0] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                iArr[1] = -1;
            } else if (actionMasked2 != 1) {
                if (actionMasked2 != 2) {
                    if (actionMasked2 == 5) {
                        if (!s66Var.h || s66Var.j) {
                            iArr[1] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                            s66Var.a(motionEvent2);
                        }
                        if (!s66Var.h) {
                            s66Var.h = true;
                            s66Var.c = motionEvent2.getEventTime();
                            s66Var.d = Double.NaN;
                        }
                    } else if (actionMasked2 == 6 && s66Var.h) {
                        int pointerId = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                        if (pointerId == iArr[0]) {
                            iArr[0] = iArr[1];
                            iArr[1] = -1;
                            if (!s66Var.j) {
                                s66Var.j = true;
                            }
                        } else if (pointerId == iArr[1]) {
                            iArr[1] = -1;
                            if (!s66Var.j) {
                                s66Var.j = true;
                            }
                        }
                    }
                } else if (s66Var.h) {
                    s66Var.a(motionEvent2);
                    if (!s66Var.j && pm4Var != null) {
                        t66 t66Var = (t66) pm4Var.y;
                        double d = t66Var.T;
                        double d2 = s66Var.e + d;
                        t66Var.T = d2;
                        long j = s66Var.b - s66Var.c;
                        if (j > 0) {
                            t66Var.U = (d2 - d) / j;
                        }
                        if (Math.abs(d2) >= 0.08726646259971647d && ((mm2) t66Var).h == 2) {
                            t66Var.a(false);
                        }
                    }
                }
            } else if (s66Var.h) {
                s66Var.j = false;
                s66Var.h = false;
                if (pm4Var != null) {
                    t66 t66Var2 = (t66) pm4Var.y;
                    if (((mm2) t66Var2).h == 4) {
                        t66Var2.k();
                    } else {
                        t66Var2.m();
                    }
                }
            }
        }
        s66 s66Var2 = this.S;
        if (s66Var2 != null) {
            PointF pointF = new PointF(s66Var2.f, s66Var2.g);
            om2 om2Var = ((mm2) this).F;
            if (om2Var != null) {
                om2Var.m(n(), pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.V = pointF.x;
            this.W = pointF.y;
        }
        if (motionEvent2.getActionMasked() == 1) {
            int i = ((mm2) this).h;
            if (i == 0) {
                e();
            } else {
                if (i != 2) {
                    return;
                }
                m();
            }
        }
    }

    public final void z() {
        this.S = null;
        this.V = Float.NaN;
        this.W = Float.NaN;
        C();
    }
}
