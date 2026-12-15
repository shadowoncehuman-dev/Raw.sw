package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z35 extends mm2 {
    public double S;
    public double T;
    public id6 W;
    public float X;
    public float Y;
    public final boolean R = true;
    public float U = Float.NaN;
    public float V = Float.NaN;
    public final rr5 Z = new rr5(23, this);

    public final void C() {
        this.T = 0.0d;
        this.S = 1.0d;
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

    /* JADX WARN: Code duplicated, block: B:101:0x018a */
    /* JADX WARN: Code duplicated, block: B:104:0x0196 */
    /* JADX WARN: Code duplicated, block: B:105:0x0198 */
    /* JADX WARN: Code duplicated, block: B:115:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:117:0x01cf */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:131:0x020f */
    /* JADX WARN: Code duplicated, block: B:132:0x0211 */
    /* JADX WARN: Code duplicated, block: B:133:0x0213 */
    /* JADX WARN: Code duplicated, block: B:134:0x0215 */
    /* JADX WARN: Code duplicated, block: B:136:0x021b */
    /* JADX WARN: Code duplicated, block: B:139:0x0234 */
    /* JADX WARN: Code duplicated, block: B:167:0x014d */
    /* JADX WARN: Code duplicated, block: B:170:0x011d */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc */
    /* JADX WARN: Code duplicated, block: B:61:0x00df */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:73:0x0102 */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 */
    /* JADX WARN: Code duplicated, block: B:75:0x0108 */
    /* JADX WARN: Code duplicated, block: B:77:0x010e */
    /* JADX WARN: Code duplicated, block: B:79:0x0111 */
    /* JADX WARN: Code duplicated, block: B:84:0x0132 */
    /* JADX WARN: Code duplicated, block: B:86:0x0135 */
    /* JADX WARN: Code duplicated, block: B:90:0x0161 */
    /* JADX WARN: Code duplicated, block: B:91:0x0163 */
    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        boolean z;
        boolean z2;
        int actionIndex;
        int i;
        int i2;
        float x;
        float y;
        float f;
        float f2;
        float fAbs;
        float fAbs2;
        int i3;
        float f3;
        float fHypot;
        int i4;
        z35 z35Var;
        double d;
        float f4;
        float f5;
        double d2;
        double d3;
        boolean z3;
        float fAbs3;
        motionEvent2.getClass();
        if (((mm2) this).h == 0) {
            int actionMasked = motionEvent2.getActionMasked();
            if (actionMasked == 0) {
                motionEvent2.getClass();
                View view = ((mm2) this).f;
                view.getClass();
                Context context = view.getContext();
                C();
                this.W = new id6(context, this.Z);
                this.Y = ViewConfiguration.get(context).getScaledTouchSlop();
                this.U = motionEvent.getX();
                this.V = motionEvent.getY();
            } else if (actionMasked == 5) {
                d();
            }
        }
        id6 id6Var = this.W;
        if (id6Var != null) {
            int i5 = id6Var.l;
            rr5 rr5Var = id6Var.a;
            id6Var.i = motionEvent2.getEventTime();
            int actionMasked2 = motionEvent2.getActionMasked();
            if (id6Var.d) {
                id6Var.p.onTouchEvent(motionEvent2);
            }
            int pointerCount = motionEvent2.getPointerCount();
            boolean z4 = (motionEvent2.getButtonState() & 32) != 0;
            boolean z5 = id6Var.o == 2 && !z4;
            boolean z6 = actionMasked2 == 1 || actionMasked2 == 3 || z5;
            if (actionMasked2 == 0 || z6) {
                if (id6Var.k) {
                    rr5Var.getClass();
                    id6Var.k = false;
                    id6Var.h = 0.0f;
                    id6Var.o = 0;
                } else if (id6Var.a() && z6) {
                    id6Var.k = false;
                    id6Var.h = 0.0f;
                    id6Var.o = 0;
                }
                if (!z6) {
                    if (!id6Var.k && id6Var.e && !id6Var.a() && !z6 && z4) {
                        id6Var.m = motionEvent2.getX();
                        id6Var.n = motionEvent2.getY();
                        id6Var.o = 2;
                        id6Var.h = 0.0f;
                    }
                    if (actionMasked2 != 0 || actionMasked2 == 6 || actionMasked2 == 5 || z5) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (actionMasked2 == 6) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        actionIndex = motionEvent2.getActionIndex();
                    } else {
                        actionIndex = -1;
                    }
                    if (z2) {
                        i = pointerCount - 1;
                    } else {
                        i = pointerCount;
                    }
                    if (id6Var.a()) {
                        f2 = id6Var.m;
                        f = id6Var.n;
                        if (motionEvent2.getY() < f) {
                            id6Var.q = true;
                        } else {
                            id6Var.q = false;
                        }
                    } else {
                        x = 0.0f;
                        y = 0.0f;
                        for (i2 = 0; i2 < pointerCount; i2++) {
                            if (actionIndex == i2) {
                                x = motionEvent2.getX(i2) + x;
                                y = motionEvent2.getY(i2) + y;
                            }
                        }
                        float f6 = i;
                        float f7 = x / f6;
                        f = y / f6;
                        f2 = f7;
                    }
                    fAbs = 0.0f;
                    fAbs2 = 0.0f;
                    for (i3 = 0; i3 < pointerCount; i3++) {
                        if (actionIndex == i3) {
                            fAbs = Math.abs(motionEvent2.getX(i3) - f2) + fAbs;
                            fAbs2 = Math.abs(motionEvent2.getY(i3) - f) + fAbs2;
                        }
                    }
                    float f8 = i;
                    f3 = (fAbs / f8) * 2.0f;
                    fHypot = 2.0f * (fAbs2 / f8);
                    if (id6Var.a()) {
                        fHypot = (float) Math.hypot(f3, fHypot);
                    }
                    boolean z7 = id6Var.k;
                    id6Var.b = f2;
                    id6Var.c = f;
                    if (!id6Var.a() && id6Var.k && (fHypot < 0.0f || z)) {
                        rr5Var.getClass();
                        id6Var.k = false;
                        id6Var.h = fHypot;
                    }
                    if (z) {
                        id6Var.f = fHypot;
                        id6Var.g = fHypot;
                        id6Var.h = fHypot;
                    }
                    if (id6Var.a()) {
                        i4 = i5;
                    } else {
                        i4 = 0;
                    }
                    if (!id6Var.k && fHypot >= i4 && (z7 || Math.abs(fHypot - id6Var.h) > i5)) {
                        id6Var.f = fHypot;
                        id6Var.g = fHypot;
                        id6Var.j = id6Var.i;
                        rr5Var.getClass();
                        ((z35) rr5Var.y).X = id6Var.f;
                        id6Var.k = true;
                    }
                    if (actionMasked2 == 2) {
                        id6Var.f = fHypot;
                        if (id6Var.k) {
                            rr5Var.getClass();
                            z35Var = (z35) rr5Var.y;
                            d = z35Var.S;
                            f4 = 1.0f;
                            if (id6Var.a()) {
                                boolean z8 = id6Var.q;
                                z3 = (!z8 && id6Var.f < id6Var.g) || (!z8 && id6Var.f > id6Var.g);
                                fAbs3 = Math.abs(1.0f - (id6Var.f / id6Var.g)) * 0.5f;
                                if (id6Var.g > i5) {
                                    if (z3) {
                                        f4 = 1.0f + fAbs3;
                                    } else {
                                        f4 = 1.0f - fAbs3;
                                    }
                                }
                            } else {
                                f5 = id6Var.g;
                                if (f5 > 0.0f) {
                                    f4 = id6Var.f / f5;
                                }
                            }
                            d2 = ((double) f4) * d;
                            z35Var.S = d2;
                            d3 = (id6Var.i - id6Var.j) / 1000.0d;
                            if (d3 > 0.0d) {
                                z35Var.T = (d2 - d) / d3;
                            }
                            if (Math.abs(z35Var.X - id6Var.f) >= z35Var.Y && ((mm2) z35Var).h == 2) {
                                z35Var.a(false);
                            }
                        }
                        id6Var.g = id6Var.f;
                        id6Var.j = id6Var.i;
                    }
                }
            } else {
                if (!id6Var.k) {
                    id6Var.m = motionEvent2.getX();
                    id6Var.n = motionEvent2.getY();
                    id6Var.o = 2;
                    id6Var.h = 0.0f;
                }
                if (actionMasked2 != 0) {
                    z = true;
                } else {
                    z = true;
                }
                if (actionMasked2 == 6) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    actionIndex = motionEvent2.getActionIndex();
                } else {
                    actionIndex = -1;
                }
                if (z2) {
                    i = pointerCount - 1;
                } else {
                    i = pointerCount;
                }
                if (id6Var.a()) {
                    f2 = id6Var.m;
                    f = id6Var.n;
                    if (motionEvent2.getY() < f) {
                        id6Var.q = true;
                    } else {
                        id6Var.q = false;
                    }
                } else {
                    x = 0.0f;
                    y = 0.0f;
                    while (i2 < pointerCount) {
                        if (actionIndex == i2) {
                            x = motionEvent2.getX(i2) + x;
                            y = motionEvent2.getY(i2) + y;
                        }
                    }
                    float f9 = i;
                    float f10 = x / f9;
                    f = y / f9;
                    f2 = f10;
                }
                fAbs = 0.0f;
                fAbs2 = 0.0f;
                while (i3 < pointerCount) {
                    if (actionIndex == i3) {
                        fAbs = Math.abs(motionEvent2.getX(i3) - f2) + fAbs;
                        fAbs2 = Math.abs(motionEvent2.getY(i3) - f) + fAbs2;
                    }
                }
                float f11 = i;
                f3 = (fAbs / f11) * 2.0f;
                fHypot = 2.0f * (fAbs2 / f11);
                if (id6Var.a()) {
                    fHypot = (float) Math.hypot(f3, fHypot);
                }
                boolean z9 = id6Var.k;
                id6Var.b = f2;
                id6Var.c = f;
                if (!id6Var.a()) {
                    rr5Var.getClass();
                    id6Var.k = false;
                    id6Var.h = fHypot;
                }
                if (z) {
                    id6Var.f = fHypot;
                    id6Var.g = fHypot;
                    id6Var.h = fHypot;
                }
                if (id6Var.a()) {
                    i4 = i5;
                } else {
                    i4 = 0;
                }
                if (!id6Var.k) {
                    id6Var.f = fHypot;
                    id6Var.g = fHypot;
                    id6Var.j = id6Var.i;
                    rr5Var.getClass();
                    ((z35) rr5Var.y).X = id6Var.f;
                    id6Var.k = true;
                }
                if (actionMasked2 == 2) {
                    id6Var.f = fHypot;
                    if (id6Var.k) {
                        rr5Var.getClass();
                        z35Var = (z35) rr5Var.y;
                        d = z35Var.S;
                        f4 = 1.0f;
                        if (id6Var.a()) {
                            boolean z10 = id6Var.q;
                            if (z10) {
                            }
                            fAbs3 = Math.abs(1.0f - (id6Var.f / id6Var.g)) * 0.5f;
                            if (id6Var.g > i5) {
                                if (z3) {
                                    f4 = 1.0f + fAbs3;
                                } else {
                                    f4 = 1.0f - fAbs3;
                                }
                            }
                        } else {
                            f5 = id6Var.g;
                            if (f5 > 0.0f) {
                                f4 = id6Var.f / f5;
                            }
                        }
                        d2 = ((double) f4) * d;
                        z35Var.S = d2;
                        d3 = (id6Var.i - id6Var.j) / 1000.0d;
                        if (d3 > 0.0d) {
                            z35Var.T = (d2 - d) / d3;
                        }
                        if (Math.abs(z35Var.X - id6Var.f) >= z35Var.Y) {
                            z35Var.a(false);
                        }
                    }
                    id6Var.g = id6Var.f;
                    id6Var.j = id6Var.i;
                }
            }
        }
        id6 id6Var2 = this.W;
        if (id6Var2 != null) {
            PointF pointF = new PointF(id6Var2.b, id6Var2.c);
            om2 om2Var = ((mm2) this).F;
            if (om2Var != null) {
                om2Var.m(n(), pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.U = pointF.x;
            this.V = pointF.y;
        }
        if (motionEvent2.getActionMasked() == 1) {
            int i6 = ((mm2) this).h;
            if (i6 == 0) {
                e();
            } else if (i6 != 4) {
                m();
            } else {
                k();
            }
        }
    }

    public final void z() {
        this.W = null;
        this.U = Float.NaN;
        this.V = Float.NaN;
        C();
    }
}
