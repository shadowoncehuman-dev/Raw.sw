package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ClockHandView extends View {
    public static final /* synthetic */ int K = 0;
    public final int A;
    public final float B;
    public final Paint C;
    public final RectF D;
    public final int E;
    public float F;
    public boolean G;
    public double H;
    public int I;
    public int J;
    public final ValueAnimator x;
    public boolean y;
    public final ArrayList z;

    public ClockHandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.x = valueAnimator;
        this.z = new ArrayList();
        Paint paint = new Paint();
        this.C = paint;
        this.D = new RectF();
        this.J = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.i, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        hm5.c0(context, R.attr.motionDurationLong2, 200);
        hm5.d0(context, R.attr.motionEasingEmphasizedInterpolator, ic.b);
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.E = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        valueAnimator.addUpdateListener(new vj0(0, this));
        valueAnimator.addListener(new wj0());
    }

    public final void a(float f) {
        this.x.cancel();
        b(f);
    }

    public final void b(float f) {
        float f2 = f % 360.0f;
        this.F = f2;
        this.H = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.J;
        int iRound = this.I;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f3 = width;
        float f4 = iRound;
        float fCos = (((float) Math.cos(this.H)) * f4) + f3;
        float fSin = (f4 * ((float) Math.sin(this.H))) + height;
        float f5 = this.A;
        this.D.set(fCos - f5, fSin - f5, fCos + f5, fSin + f5);
        for (ClockFaceView clockFaceView : this.z) {
            if (Math.abs(clockFaceView.g0 - f2) > 0.001f) {
                clockFaceView.g0 = f2;
                clockFaceView.m();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int i = this.J;
        int iRound = this.I;
        if (i == 2) {
            iRound = Math.round(iRound * 0.66f);
        }
        float f = width;
        float f2 = iRound;
        float fCos = (((float) Math.cos(this.H)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.H))) + f3;
        Paint paint = this.C;
        paint.setStrokeWidth(0.0f);
        int i2 = this.A;
        canvas.drawCircle(fCos, fSin, i2, paint);
        double dSin = Math.sin(this.H);
        double d = iRound - i2;
        paint.setStrokeWidth(this.E);
        canvas.drawLine(f, f3, width + ((int) (Math.cos(this.H) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.B, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.x.isRunning()) {
            return;
        }
        a(this.F);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.G = false;
            z = true;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z2 = this.G;
            if (this.y) {
                this.J = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) <= ((float) Math.round(((float) this.I) * 0.66f)) + TypedValue.applyDimension(1, 12.0f, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.G;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.F != f;
        if (z && z5) {
            z3 = true;
        } else if (z5 || z2) {
            a(f);
            z3 = true;
        }
        this.G = z4 | z3;
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }
}
