package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d05 extends mm2 {
    public float S;
    public float T;
    public final float U;
    public float V;
    public boolean W;
    public boolean X;
    public float l0;
    public float m0;
    public float n0;
    public float o0;
    public float p0;
    public float q0;
    public VelocityTracker r0;
    public boolean s0;
    public long t0;
    public final boolean R = true;
    public float Y = Float.MAX_VALUE;
    public float Z = Float.MIN_VALUE;
    public float a0 = Float.MIN_VALUE;
    public float b0 = Float.MAX_VALUE;
    public float c0 = Float.MAX_VALUE;
    public float d0 = Float.MIN_VALUE;
    public float e0 = Float.MIN_VALUE;
    public float f0 = Float.MAX_VALUE;
    public float g0 = Float.MAX_VALUE;
    public float h0 = Float.MAX_VALUE;
    public float i0 = Float.MAX_VALUE;
    public int j0 = 1;
    public int k0 = 10;
    public final lt1 u0 = new lt1(29, this);
    public final Handler v0 = new Handler(Looper.getMainLooper());
    public e27 w0 = new e27();

    public d05(Context context) {
        this.V = Float.MIN_VALUE;
        context.getClass();
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.U = scaledTouchSlop;
        this.V = scaledTouchSlop;
    }

    public final void B() {
        super.B();
        this.Y = Float.MAX_VALUE;
        this.Z = Float.MIN_VALUE;
        this.a0 = Float.MIN_VALUE;
        this.b0 = Float.MAX_VALUE;
        this.c0 = Float.MAX_VALUE;
        this.d0 = Float.MIN_VALUE;
        this.e0 = Float.MIN_VALUE;
        this.f0 = Float.MAX_VALUE;
        this.g0 = Float.MAX_VALUE;
        this.h0 = Float.MAX_VALUE;
        this.i0 = Float.MAX_VALUE;
        this.V = this.U;
        this.W = false;
        this.X = false;
        this.j0 = 1;
        this.k0 = 10;
        this.t0 = 0L;
        this.s0 = false;
    }

    public final void C() {
        this.l0 = this.p0;
        this.m0 = this.q0;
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

    public final void u() {
        this.v0.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183 */
    /* JADX WARN: Code duplicated, block: B:103:0x0189 */
    /* JADX WARN: Code duplicated, block: B:106:0x0192 */
    /* JADX WARN: Code duplicated, block: B:109:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:112:0x01aa */
    /* JADX WARN: Code duplicated, block: B:115:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:118:0x01c3 */
    /* JADX WARN: Code duplicated, block: B:130:? */
    /* JADX WARN: Code duplicated, block: B:48:0x0110 */
    /* JADX WARN: Code duplicated, block: B:54:0x011d */
    /* JADX WARN: Code duplicated, block: B:57:0x0127 */
    /* JADX WARN: Code duplicated, block: B:60:0x012c */
    /* JADX WARN: Code duplicated, block: B:63:0x0133 */
    /* JADX WARN: Code duplicated, block: B:66:0x0138 */
    /* JADX WARN: Code duplicated, block: B:69:0x013f */
    /* JADX WARN: Code duplicated, block: B:76:0x014e */
    /* JADX WARN: Code duplicated, block: B:79:0x0154 */
    /* JADX WARN: Code duplicated, block: B:82:0x015b */
    /* JADX WARN: Code duplicated, block: B:85:0x0161 */
    /* JADX WARN: Code duplicated, block: B:88:0x0168 */
    /* JADX WARN: Code duplicated, block: B:91:0x016d */
    /* JADX WARN: Code duplicated, block: B:94:0x0174 */
    /* JADX WARN: Code duplicated, block: B:97:0x0179 */
    /*  JADX ERROR: OOOO000oooO0O in pass: IfRegionVisitor
        ooo0oOOo0o0Oo.OOOO000oooO0O: Iterative traversal limit reached: limit: 535, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$O0OO00O0oooo0o, blocks count: 107
        	at oO0OO0ooooo000o.O0OO00O0oooo0o.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:77)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.o0oOoo0oO00(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:11)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:8)
        */
    public final void w(android.view.MotionEvent r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d05.w(android.view.MotionEvent, android.view.MotionEvent):void");
    }

    public final void z() {
        this.v0.removeCallbacksAndMessages(null);
        VelocityTracker velocityTracker = this.r0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.r0 = null;
        }
        this.w0 = new e27();
    }
}
