package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ey3 extends mm2 {
    public long R;
    public final float S;
    public float T;
    public int U;
    public float V;
    public float W;
    public long X;
    public long Y;
    public final Handler Z;
    public int a0;

    public ey3(Context context) {
        context.getClass();
        this.R = 500L;
        this.Z = new Handler(Looper.getMainLooper());
        ((mm2) this).E = true;
        float f = context.getResources().getDisplayMetrics().density * 10.0f;
        this.S = f;
        this.T = f;
        this.U = 1;
    }

    public static Pair L(MotionEvent motionEvent, boolean z) {
        if (z) {
            int pointerCount = motionEvent.getPointerCount();
            float f = 0.0f;
            float y = 0.0f;
            for (int i = 0; i < pointerCount; i++) {
                if (i != motionEvent.getActionIndex()) {
                    float x = motionEvent.getX(i) + f;
                    y = motionEvent.getY(i) + y;
                    f = x;
                }
            }
            return new Pair(Float.valueOf(f / (motionEvent.getPointerCount() - 1)), Float.valueOf(y / (motionEvent.getPointerCount() - 1)));
        }
        l63 l63VarY = j93.Y(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(il0.j0(l63VarY, 10));
        Iterator it = l63VarY.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                break;
            }
            arrayList.add(Float.valueOf(motionEvent.getX(k63Var.nextInt())));
        }
        float fV0 = (float) gl0.v0(arrayList);
        l63 l63VarY2 = j93.Y(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(il0.j0(l63VarY2, 10));
        Iterator it2 = l63VarY2.iterator();
        while (true) {
            k63 k63Var2 = (k63) it2;
            if (!k63Var2.z) {
                return new Pair(Float.valueOf(fV0), Float.valueOf((float) gl0.v0(arrayList2)));
            }
            arrayList2.add(Float.valueOf(motionEvent.getY(k63Var2.nextInt())));
        }
    }

    public final void A() {
        this.Z.removeCallbacksAndMessages(null);
    }

    public final void B() {
        super.B();
        this.R = 500L;
        this.T = this.S;
        this.U = 1;
        ((mm2) this).E = true;
    }

    public final void g(MotionEvent motionEvent) {
        this.Y = SystemClock.uptimeMillis();
        super.g(motionEvent);
    }

    public final void h(int i, int i2) {
        this.Y = SystemClock.uptimeMillis();
        super.h(i, i2);
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (J(motionEvent2)) {
            return;
        }
        if (((mm2) this).h == 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.Y = jUptimeMillis;
            this.X = jUptimeMillis;
            d();
            Pair pairL = L(motionEvent2, false);
            float fFloatValue = ((Number) pairL.x).floatValue();
            float fFloatValue2 = ((Number) pairL.y).floatValue();
            this.V = fFloatValue;
            this.W = fFloatValue2;
            this.a0++;
        }
        if (motionEvent2.getActionMasked() == 5) {
            this.a0++;
            Pair pairL2 = L(motionEvent2, false);
            float fFloatValue3 = ((Number) pairL2.x).floatValue();
            float fFloatValue4 = ((Number) pairL2.y).floatValue();
            this.V = fFloatValue3;
            this.W = fFloatValue4;
            if (this.a0 > this.U) {
                m();
                this.a0 = 0;
            }
        }
        int i = ((mm2) this).h;
        Handler handler = this.Z;
        if (i == 2 && this.a0 == this.U && (motionEvent2.getActionMasked() == 0 || motionEvent2.getActionMasked() == 5 || motionEvent2.getActionMasked() == 11)) {
            handler.removeCallbacksAndMessages(null);
            long j = this.R;
            if (j > 0) {
                handler.postDelayed(new lt1(15, this), j);
            } else if (j == 0) {
                a(false);
            }
        }
        if (motionEvent2.getActionMasked() == 1 || motionEvent2.getActionMasked() == 12) {
            this.a0--;
            handler.removeCallbacksAndMessages(null);
            if (((mm2) this).h == 4) {
                k();
                return;
            } else {
                m();
                return;
            }
        }
        if (motionEvent2.getActionMasked() == 6) {
            int i2 = this.a0 - 1;
            this.a0 = i2;
            if (i2 < this.U && ((mm2) this).h != 4) {
                m();
                this.a0 = 0;
                return;
            }
            Pair pairL3 = L(motionEvent2, true);
            float fFloatValue5 = ((Number) pairL3.x).floatValue();
            float fFloatValue6 = ((Number) pairL3.y).floatValue();
            this.V = fFloatValue5;
            this.W = fFloatValue6;
            return;
        }
        Pair pairL4 = L(motionEvent2, false);
        float fFloatValue7 = ((Number) pairL4.x).floatValue();
        float fFloatValue8 = ((Number) pairL4.y).floatValue();
        float f = fFloatValue7 - this.V;
        float f2 = fFloatValue8 - this.W;
        float f3 = (f2 * f2) + (f * f);
        float f4 = this.T;
        if (f3 > f4 * f4) {
            if (((mm2) this).h == 4) {
                e();
            } else {
                m();
            }
        }
    }

    public final void z() {
        this.a0 = 0;
    }
}
