package defpackage;

import android.graphics.Path;
import android.view.MotionEvent;
import android.view.VelocityTracker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma6 implements d96 {
    public float a;
    public float b;
    public Object c = new Path();

    public ma6(z40 z40Var) {
        if (z40Var == null) {
            return;
        }
        z40Var.y(this);
    }

    public void a(float f, float f2, float f3, float f4) {
        ((Path) this.c).quadTo(f, f2, f3, f4);
        this.a = f3;
        this.b = f4;
    }

    public void b(float f, float f2) {
        ((Path) this.c).moveTo(f, f2);
        this.a = f;
        this.b = f2;
    }

    public void c(float f, float f2, float f3, float f4, float f5, float f6) {
        ((Path) this.c).cubicTo(f, f2, f3, f4, f5, f6);
        this.a = f5;
        this.b = f6;
    }

    public void close() {
        ((Path) this.c).close();
    }

    public void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        sa6.r(this.a, this.b, f, f2, f3, z, z2, f4, f5, this);
        this.a = f4;
        this.b = f5;
    }

    public void e(float f, float f2) {
        ((Path) this.c).lineTo(f, f2);
        this.a = f;
        this.b = f2;
    }

    public void f(MotionEvent motionEvent) {
        if (((VelocityTracker) this.c) == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = (VelocityTracker) this.c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.a = velocityTracker.getXVelocity();
                this.b = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.c = null;
            }
        }
    }
}
