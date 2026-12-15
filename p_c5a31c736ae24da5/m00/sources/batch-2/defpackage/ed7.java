package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ed7 extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, ny4 {
    public final GestureDetector B;
    public final nu6 z;
    public final PointF x = new PointF();
    public final PointF y = new PointF();
    public final float A = 25.0f;
    public volatile float C = 3.1415927f;

    public ed7(Context context, nu6 nu6Var) {
        this.z = nu6Var;
        this.B = new GestureDetector(context, this);
    }

    @Override // defpackage.ny4
    public final void a(float f, float[] fArr) {
        this.C = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.x.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.x.x) / this.A;
        float y = motionEvent2.getY();
        PointF pointF = this.x;
        float f3 = (y - pointF.y) / this.A;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.C;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        PointF pointF2 = this.y;
        pointF2.x -= (fCos * x) - (fSin * f3);
        float f4 = (fCos * f3) + (fSin * x) + pointF2.y;
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        nu6 nu6Var = this.z;
        PointF pointF3 = this.y;
        synchronized (nu6Var) {
            float f5 = pointF3.y;
            nu6Var.D = f5;
            Matrix.setRotateM(nu6Var.B, 0, -f5, (float) Math.cos(nu6Var.E), (float) Math.sin(nu6Var.E), 0.0f);
            Matrix.setRotateM(nu6Var.C, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.z.H.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.B.onTouchEvent(motionEvent);
    }
}
