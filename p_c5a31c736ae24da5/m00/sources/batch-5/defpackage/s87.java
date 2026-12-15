package defpackage;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s87 {
    public static final Path a = new Path();
    public static final Paint b = new Paint();
    public static final hj2 c = new hj2(4, 0.75f, true, 2);
    public static final hj2 d = new hj2(4, 0.75f, true, 1);

    public static final void a(int i, int i2, Canvas canvas, Layout layout, int i3, r87 r87Var, dk2 dk2Var) {
        int color;
        float fA;
        int i4 = i;
        Canvas canvas2 = canvas;
        canvas2.getClass();
        r87Var.getClass();
        TextPaint paint = layout.getPaint();
        paint.getClass();
        if (i3 != 0) {
            color = i3;
        } else {
            CharSequence text = layout.getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            ForegroundColorSpan[] foregroundColorSpanArr = spanned != null ? (ForegroundColorSpan[]) spanned.getSpans(i4, i4 + 1, ForegroundColorSpan.class) : null;
            color = (foregroundColorSpanArr == null || foregroundColorSpanArr.length == 0) ? paint.getColor() : ((ForegroundColorSpan) zk.l0(foregroundColorSpanArr)).getForegroundColor();
        }
        if (r87Var == r87.y || r87Var == r87.z) {
            fA = Build.VERSION.SDK_INT >= 29 ? l16.a(paint) : paint.getFontMetrics().descent * 0.1f;
        } else {
            float f = paint.density * 1.5f;
            fA = Build.VERSION.SDK_INT >= 29 ? Math.max(l16.a(paint), f) : Math.max(paint.getFontMetrics().descent * 0.1f, f);
        }
        float f2 = fA;
        Paint paint2 = b;
        paint2.set(paint);
        paint2.setColor(color);
        paint2.setStrokeWidth(f2);
        paint2.setStyle(Paint.Style.STROKE);
        int i5 = 1;
        paint2.setAntiAlias(true);
        float f3 = 2.0f;
        r87 r87Var2 = r87.A;
        if (r87Var == r87Var2 || r87Var == r87.B) {
            hj2 hj2Var = r87Var == r87Var2 ? c : d;
            Float fValueOf = Float.valueOf(f2);
            Object dashPathEffect = hj2Var.get(fValueOf);
            if (dashPathEffect == null) {
                dashPathEffect = new DashPathEffect(r87Var == r87Var2 ? new float[]{f2, f2 * 2.0f} : new float[]{4.0f * f2, f2 * 2.0f}, 0.0f);
                hj2Var.put(fValueOf, dashPathEffect);
            }
            paint2.setPathEffect((PathEffect) dashPathEffect);
        }
        int lineForOffset = layout.getLineForOffset(i4);
        int lineForOffset2 = layout.getLineForOffset(i2);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i6 = lineForOffset;
        while (true) {
            float lineBaseline = layout.getLineBaseline(i6);
            float primaryHorizontal = i6 == lineForOffset ? layout.getPrimaryHorizontal(i4) : layout.getLineLeft(i6);
            float f4 = f3;
            float primaryHorizontal2 = i6 == lineForOffset2 ? layout.getPrimaryHorizontal(i2) : layout.getLineRight(i6);
            float fMin = Math.min(primaryHorizontal, primaryHorizontal2);
            float fMax = Math.max(primaryHorizontal, primaryHorizontal2);
            float fFloatValue = ((Number) dk2Var.g(paint2, Float.valueOf(lineBaseline), Float.valueOf(f2))).floatValue();
            float f5 = paint.density;
            int iOrdinal = r87Var.ordinal();
            if (iOrdinal == 0) {
                canvas.drawLine(fMin, fFloatValue, fMax, fFloatValue, paint2);
            } else if (iOrdinal != i5) {
                Path path = a;
                if (iOrdinal == 2 || iOrdinal == 3) {
                    path.reset();
                    path.moveTo(fMin, fFloatValue);
                    path.lineTo(fMax, fFloatValue);
                    canvas2.drawPath(path, paint2);
                } else {
                    if (iOrdinal != 4) {
                        c82.b();
                        return;
                    }
                    float fMax2 = Math.max(1.0f, f2);
                    float fK = (vl8.K((fMax2 * f4) + 0.5f) * f4) + 1.0f;
                    float fK2 = vl8.K((fMax2 * 3.0f) + 0.5f) + 0.5f;
                    path.reset();
                    path.moveTo(fMin, fFloatValue);
                    while (fMin < fMax) {
                        float f6 = (fK / f4) + fMin;
                        float f7 = fMin + fK;
                        float f8 = fFloatValue;
                        path.cubicTo(f6, fFloatValue + fK2, f6, fFloatValue - fK2, f7, f8);
                        fMin = f7;
                        fFloatValue = f8;
                    }
                    canvas2.drawPath(path, paint2);
                }
            } else {
                canvas2.drawLine(fMin, fFloatValue, fMax, fFloatValue, paint2);
                float f9 = fFloatValue + (f5 * f4) + f2;
                canvas.drawLine(fMin, f9, fMax, f9, paint2);
            }
            if (i6 == lineForOffset2) {
                return;
            }
            i6++;
            canvas2 = canvas;
            f3 = f4;
            lineForOffset2 = lineForOffset2;
            i5 = 1;
            i4 = i;
        }
    }
}
