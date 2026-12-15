package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q30 extends Drawable {
    public static final /* synthetic */ wj3[] z = {iz5.a.d(new ji4(q30.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};
    public final Context a;
    public final z b;
    public s30 c;
    public k66 d;
    public Integer[] f;
    public xo0 h;
    public Path k;
    public Path n;
    public Path o;
    public Path p;
    public Path q;
    public Path r;
    public PointF s;
    public PointF t;
    public PointF u;
    public PointF v;
    public RectF w;
    public RectF x;
    public RectF y;
    public final p30 e = new p30(this);
    public rl0 g = new rl0(-16777216, -16777216, -16777216, -16777216);
    public int i = 255;
    public final float j = 0.8f;
    public final Paint l = new Paint(1);
    public boolean m = true;

    public q30(Context context, z zVar, s30 s30Var, k66 k66Var) {
        this.a = context;
        this.b = zVar;
        this.c = s30Var;
        this.d = k66Var;
    }

    public static void d(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double dAbs = Math.abs(d3 - d) / 2.0d;
        double dAbs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = dAbs2 * dAbs2;
        double d16 = dAbs * dAbs;
        double d17 = (d16 * d13 * d13) + d15;
        double d18 = 2.0d * dAbs * dAbs * d14 * d13;
        double d19 = (-(d16 * ((d14 * d14) - d15))) / d17;
        double d20 = d17 * 2.0d;
        double dSqrt = ((-d18) / d20) - Math.sqrt(Math.pow(d18 / d20, 2.0d) + d19);
        double d21 = (d13 * dSqrt) + d14;
        double d22 = dSqrt + d9;
        double d23 = d21 + d10;
        if (Double.isNaN(d22) || Double.isNaN(d23)) {
            return;
        }
        pointF.x = (float) d22;
        pointF.y = (float) d23;
    }

    public static float e(float f, float f2) {
        float f3 = f - f2;
        if (f3 < 0.0f) {
            return 0.0f;
        }
        return f3;
    }

    public static DashPathEffect f(t30 t30Var, float f) {
        int iOrdinal = t30Var.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
        }
        if (iOrdinal == 2) {
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        c82.b();
        return null;
    }

    public static int g(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * ((i2 + (i2 >> 7)) >> 7)) >> 8) << 24);
    }

    public final RectF a() {
        k66 k66Var = this.d;
        if (k66Var == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        RectF rectFU = k66Var.u(this.a, getLayoutDirection());
        return new RectF(Float.isNaN(rectFU.left) ? 0.0f : ak4.E(rectFU.left), Float.isNaN(rectFU.top) ? 0.0f : ak4.E(rectFU.top), Float.isNaN(rectFU.right) ? 0.0f : ak4.E(rectFU.right), Float.isNaN(rectFU.bottom) ? 0.0f : ak4.E(rectFU.bottom));
    }

    public final void b(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (i == 0) {
            return;
        }
        if (this.k == null) {
            this.k = new Path();
        }
        int iG = g(i, this.i);
        Paint paint = this.l;
        paint.setColor(iG);
        Path path = this.k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.k;
        if (path2 != null) {
            path2.moveTo(f, f2);
        }
        Path path3 = this.k;
        if (path3 != null) {
            path3.lineTo(f3, f4);
        }
        Path path4 = this.k;
        if (path4 != null) {
            path4.lineTo(f5, f6);
        }
        Path path5 = this.k;
        if (path5 != null) {
            path5.lineTo(f7, f8);
        }
        Path path6 = this.k;
        if (path6 != null) {
            path6.lineTo(f, f2);
        }
        Path path7 = this.k;
        if (path7 != null) {
            canvas.drawPath(path7, paint);
        }
    }

    public final t30 c() {
        wj3 wj3Var = z[0];
        p30 p30Var = this.e;
        p30Var.getClass();
        wj3Var.getClass();
        return (t30) ((bv4) p30Var).a;
    }

    /* JADX WARN: Code duplicated, block: B:325:0x045c */
    /* JADX WARN: Code duplicated, block: B:520:0x086d */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        char c;
        char c2;
        char c3;
        rl0 rl0Var;
        int i;
        xo0 xo0VarC;
        char c4;
        float f;
        Paint paint;
        float f2;
        float f3;
        float f4;
        Path path;
        float f5;
        Path path2;
        float f6;
        Canvas canvas2;
        Integer num;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        DashPathEffect dashPathEffectF;
        canvas.getClass();
        t30 t30VarC = c();
        z zVar = this.b;
        Paint paint2 = this.l;
        if (t30VarC != null) {
            if (c() != null) {
                float f7 = zVar != null ? ((float[]) zVar.c)[8] : Float.NaN;
                if (Float.isNaN(f7)) {
                    f7 = 0.0f;
                }
                dashPathEffectF = f(t30VarC, f7);
            } else {
                dashPathEffectF = null;
            }
            paint2.setPathEffect(dashPathEffectF);
        }
        Integer[] numArr = this.f;
        Context context = this.a;
        if (numArr != null) {
            int layoutDirection = getLayoutDirection();
            context.getClass();
            if (layoutDirection == 0) {
                c = 3;
                c2 = 5;
                c3 = 4;
                Integer num2 = numArr[5];
                int iIntValue4 = (num2 == null && (num2 = numArr[1]) == null && (num2 = numArr[7]) == null && (num2 = numArr[0]) == null) ? -16777216 : num2.intValue();
                Integer num3 = numArr[9];
                int iIntValue5 = (num3 == null && (num3 = numArr[3]) == null && (num3 = numArr[11]) == null && (num3 = numArr[8]) == null && (num3 = numArr[0]) == null) ? -16777216 : num3.intValue();
                Integer num4 = numArr[6];
                int iIntValue6 = (num4 == null && (num4 = numArr[2]) == null && (num4 = numArr[7]) == null && (num4 = numArr[0]) == null) ? -16777216 : num4.intValue();
                Integer num5 = numArr[10];
                if (num5 == null && (num5 = numArr[4]) == null && (num5 = numArr[11]) == null && (num5 = numArr[8]) == null) {
                    Integer num6 = numArr[0];
                    iIntValue = num6 != null ? num6.intValue() : -16777216;
                } else {
                    iIntValue = num5.intValue();
                }
                rl0Var = new rl0(iIntValue4, iIntValue5, iIntValue6, iIntValue);
            } else {
                if (layoutDirection != 1) {
                    p70.s("Expected resolved layout direction");
                    return;
                }
                c = 3;
                if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
                    Integer num7 = numArr[6];
                    int iIntValue7 = (num7 == null && (num7 = numArr[2]) == null && (num7 = numArr[7]) == null && (num7 = numArr[0]) == null) ? -16777216 : num7.intValue();
                    Integer num8 = numArr[9];
                    int iIntValue8 = (num8 == null && (num8 = numArr[3]) == null && (num8 = numArr[11]) == null && (num8 = numArr[8]) == null && (num8 = numArr[0]) == null) ? -16777216 : num8.intValue();
                    c2 = 5;
                    Integer num9 = numArr[5];
                    int iIntValue9 = (num9 == null && (num9 = numArr[1]) == null && (num9 = numArr[7]) == null && (num9 = numArr[0]) == null) ? -16777216 : num9.intValue();
                    c3 = 4;
                    Integer num10 = numArr[10];
                    if (num10 == null && (num10 = numArr[4]) == null && (num10 = numArr[11]) == null && (num10 = numArr[8]) == null) {
                        Integer num11 = numArr[0];
                        iIntValue3 = num11 != null ? num11.intValue() : -16777216;
                    } else {
                        iIntValue3 = num10.intValue();
                    }
                    rl0Var = new rl0(iIntValue7, iIntValue8, iIntValue9, iIntValue3);
                } else {
                    c2 = 5;
                    c3 = 4;
                    Integer num12 = numArr[6];
                    int iIntValue10 = (num12 == null && (num12 = numArr[1]) == null && (num12 = numArr[7]) == null && (num12 = numArr[0]) == null) ? -16777216 : num12.intValue();
                    Integer num13 = numArr[9];
                    int iIntValue11 = (num13 == null && (num13 = numArr[3]) == null && (num13 = numArr[11]) == null && (num13 = numArr[8]) == null && (num13 = numArr[0]) == null) ? -16777216 : num13.intValue();
                    Integer num14 = numArr[5];
                    int iIntValue12 = (num14 == null && (num14 = numArr[2]) == null && (num14 = numArr[7]) == null && (num14 = numArr[0]) == null) ? -16777216 : num14.intValue();
                    Integer num15 = numArr[10];
                    if (num15 == null && (num15 = numArr[4]) == null && (num15 = numArr[11]) == null && (num15 = numArr[8]) == null) {
                        Integer num16 = numArr[0];
                        iIntValue2 = num16 != null ? num16.intValue() : -16777216;
                    } else {
                        iIntValue2 = num15.intValue();
                    }
                    rl0Var = new rl0(iIntValue10, iIntValue11, iIntValue12, iIntValue2);
                }
            }
        } else {
            c = 3;
            c2 = 5;
            c3 = 4;
            rl0Var = this.g;
        }
        this.g = rl0Var;
        s30 s30Var = this.c;
        if (s30Var == null || !s30Var.b()) {
            RectF rectFA = a();
            int iK = vl8.K(rectFA.left);
            int iK2 = vl8.K(rectFA.top);
            int iK3 = vl8.K(rectFA.right);
            int iK4 = vl8.K(rectFA.bottom);
            if (iK > 0 || iK3 > 0 || iK2 > 0 || iK4 > 0) {
                Rect bounds = getBounds();
                bounds.getClass();
                int i2 = bounds.left;
                int i3 = bounds.top;
                rl0 rl0Var2 = this.g;
                int i4 = rl0Var2.a;
                int i5 = rl0Var2.b;
                int i6 = rl0Var2.c;
                int i7 = rl0Var2.d;
                if (Color.alpha(i4) < 255 || Color.alpha(i5) < 255 || Color.alpha(i6) < 255 || Color.alpha(i7) < 255) {
                    i = 0;
                } else {
                    i = (iK4 > 0 ? i7 : -1) & (iK > 0 ? i4 : -1) & (iK2 > 0 ? i5 : -1) & (iK3 > 0 ? i6 : -1);
                    if (iK <= 0) {
                        i4 = 0;
                    }
                    if (iK2 <= 0) {
                        i5 = 0;
                    }
                    int i8 = i4 | i5;
                    if (iK3 <= 0) {
                        i6 = 0;
                    }
                    int i9 = i8 | i6;
                    if (iK4 <= 0) {
                        i7 = 0;
                    }
                    if (i != (i9 | i7)) {
                        i = 0;
                    }
                }
                if (i == 0) {
                    paint2.setAntiAlias(false);
                    int iWidth = bounds.width();
                    int iHeight = bounds.height();
                    if (iK > 0) {
                        float f8 = i2;
                        float f9 = i2 + iK;
                        int i10 = i3 + iHeight;
                        b(canvas, this.g.a, f8, i3, f9, i3 + iK2, f9, i10 - iK4, f8, i10);
                    }
                    if (iK2 > 0) {
                        float f10 = i2;
                        float f11 = i3;
                        float f12 = i3 + iK2;
                        int i11 = i2 + iWidth;
                        b(canvas, this.g.b, f10, f11, i2 + iK, f12, i11 - iK3, f12, i11, f11);
                    }
                    if (iK3 > 0) {
                        int i12 = i2 + iWidth;
                        float f13 = i12;
                        float f14 = i3;
                        int i13 = i3 + iHeight;
                        float f15 = i12 - iK3;
                        b(canvas, this.g.c, f13, f14, f13, i13, f15, i13 - iK4, f15, i3 + iK2);
                    }
                    if (iK4 > 0) {
                        float f16 = i2;
                        int i14 = i3 + iHeight;
                        float f17 = i14;
                        int i15 = i2 + iWidth;
                        float f18 = i14 - iK4;
                        b(canvas, this.g.d, f16, f17, i15, f17, i15 - iK3, f18, i2 + iK, f18);
                    }
                    paint2.setAntiAlias(true);
                    return;
                }
                if (Color.alpha(i) != 0) {
                    int i16 = bounds.right;
                    int i17 = bounds.bottom;
                    paint2.setColor(g(i, this.i));
                    paint2.setStyle(Paint.Style.STROKE);
                    Path path3 = new Path();
                    this.n = path3;
                    if (iK > 0) {
                        path3.reset();
                        int iK5 = vl8.K(rectFA.left);
                        h(iK5);
                        paint2.setStrokeWidth(iK5);
                        Path path4 = this.n;
                        if (path4 != null) {
                            path4.moveTo((iK5 / 2) + i2, i3);
                        }
                        Path path5 = this.n;
                        if (path5 != null) {
                            path5.lineTo((iK5 / 2) + i2, i17);
                        }
                        Path path6 = this.n;
                        if (path6 != null) {
                            canvas.drawPath(path6, paint2);
                        }
                    }
                    if (iK2 > 0) {
                        Path path7 = this.n;
                        if (path7 != null) {
                            path7.reset();
                        }
                        int iK6 = vl8.K(rectFA.top);
                        h(iK6);
                        paint2.setStrokeWidth(iK6);
                        Path path8 = this.n;
                        if (path8 != null) {
                            path8.moveTo(i2, (iK6 / 2) + i3);
                        }
                        Path path9 = this.n;
                        if (path9 != null) {
                            path9.lineTo(i16, (iK6 / 2) + i3);
                        }
                        Path path10 = this.n;
                        if (path10 != null) {
                            canvas.drawPath(path10, paint2);
                        }
                    }
                    if (iK3 > 0) {
                        Path path11 = this.n;
                        if (path11 != null) {
                            path11.reset();
                        }
                        int iK7 = vl8.K(rectFA.right);
                        h(iK7);
                        paint2.setStrokeWidth(iK7);
                        Path path12 = this.n;
                        if (path12 != null) {
                            path12.moveTo(i16 - (iK7 / 2), i3);
                        }
                        Path path13 = this.n;
                        if (path13 != null) {
                            path13.lineTo(i16 - (iK7 / 2), i17);
                        }
                        Path path14 = this.n;
                        if (path14 != null) {
                            canvas.drawPath(path14, paint2);
                        }
                    }
                    if (iK4 > 0) {
                        Path path15 = this.n;
                        if (path15 != null) {
                            path15.reset();
                        }
                        int iK8 = vl8.K(rectFA.bottom);
                        h(iK8);
                        paint2.setStrokeWidth(iK8);
                        Path path16 = this.n;
                        if (path16 != null) {
                            path16.moveTo(i2, i17 - (iK8 / 2));
                        }
                        Path path17 = this.n;
                        if (path17 != null) {
                            path17.lineTo(i16, i17 - (iK8 / 2));
                        }
                        Path path18 = this.n;
                        if (path18 != null) {
                            canvas.drawPath(path18, paint2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        float f19 = 0.5f;
        if (this.m) {
            this.m = false;
            Path path19 = this.r;
            if (path19 == null) {
                path19 = new Path();
            }
            this.r = path19;
            Path path20 = this.q;
            if (path20 == null) {
                path20 = new Path();
            }
            this.q = path20;
            this.o = new Path();
            RectF rectF = this.w;
            if (rectF == null) {
                rectF = new RectF();
            }
            this.w = rectF;
            RectF rectF2 = this.x;
            if (rectF2 == null) {
                rectF2 = new RectF();
            }
            this.x = rectF2;
            RectF rectF3 = this.y;
            if (rectF3 == null) {
                rectF3 = new RectF();
            }
            this.y = rectF3;
            Path path21 = this.r;
            if (path21 != null) {
                path21.reset();
            }
            Path path22 = this.q;
            if (path22 != null) {
                path22.reset();
            }
            RectF rectF4 = this.w;
            if (rectF4 != null) {
                rectF4.set(getBounds());
            }
            RectF rectF5 = this.x;
            if (rectF5 != null) {
                rectF5.set(getBounds());
            }
            RectF rectF6 = this.y;
            if (rectF6 != null) {
                rectF6.set(getBounds());
            }
            RectF rectFA2 = a();
            if (Color.alpha(this.g.a) != 0 || Color.alpha(this.g.b) != 0 || Color.alpha(this.g.c) != 0 || Color.alpha(this.g.d) != 0) {
                RectF rectF7 = this.w;
                if (rectF7 != null) {
                    rectF7.top += rectFA2.top;
                }
                if (rectF7 != null) {
                    rectF7.bottom -= rectFA2.bottom;
                }
                if (rectF7 != null) {
                    rectF7.left += rectFA2.left;
                }
                if (rectF7 != null) {
                    rectF7.right -= rectFA2.right;
                }
            }
            RectF rectF8 = this.y;
            if (rectF8 != null) {
                rectF8.top = (rectFA2.top * 0.5f) + rectF8.top;
            }
            if (rectF8 != null) {
                rectF8.bottom -= rectFA2.bottom * 0.5f;
            }
            if (rectF8 != null) {
                rectF8.left = (rectFA2.left * 0.5f) + rectF8.left;
            }
            if (rectF8 != null) {
                rectF8.right -= rectFA2.right * 0.5f;
            }
            s30 s30Var2 = this.c;
            if (s30Var2 != null) {
                int layoutDirection2 = getLayoutDirection();
                RectF rectF9 = this.x;
                float fA = rectF9 != null ? ak4.A(rectF9.width()) : 0.0f;
                RectF rectF10 = this.x;
                xo0VarC = s30Var2.c(layoutDirection2, context, fA, rectF10 != null ? ak4.A(rectF10.height()) : 0.0f);
            } else {
                xo0VarC = null;
            }
            this.h = xo0VarC;
            zu0 zu0VarA = xo0VarC != null ? xo0VarC.a.a() : new zu0(0.0f, 0.0f);
            float f20 = zu0VarA.b;
            float f21 = zu0VarA.a;
            xo0 xo0Var = this.h;
            zu0 zu0VarA2 = xo0Var != null ? xo0Var.b.a() : new zu0(0.0f, 0.0f);
            float f22 = zu0VarA2.b;
            float f23 = zu0VarA2.a;
            xo0 xo0Var2 = this.h;
            zu0 zu0VarA3 = xo0Var2 != null ? xo0Var2.c.a() : new zu0(0.0f, 0.0f);
            c4 = 0;
            float f24 = zu0VarA3.b;
            float f25 = zu0VarA3.a;
            xo0 xo0Var3 = this.h;
            zu0 zu0VarA4 = xo0Var3 != null ? xo0Var3.d.a() : new zu0(0.0f, 0.0f);
            f = 0.0f;
            float f26 = zu0VarA4.b;
            paint = paint2;
            float f27 = zu0VarA4.a;
            float fE = e(f21, rectFA2.left);
            float fE2 = e(f20, rectFA2.top);
            float fE3 = e(f23, rectFA2.right);
            float fE4 = e(f22, rectFA2.top);
            float fE5 = e(f27, rectFA2.right);
            float fE6 = e(f26, rectFA2.bottom);
            float fE7 = e(f25, rectFA2.left);
            float fE8 = e(f24, rectFA2.bottom);
            RectF rectF11 = this.w;
            if (rectF11 != null) {
                Path path23 = this.r;
                f2 = f20;
                f3 = f21;
                if (path23 != null) {
                    float[] fArr = new float[8];
                    fArr[0] = fE;
                    fArr[1] = fE2;
                    fArr[2] = fE3;
                    fArr[c] = fE4;
                    fArr[c3] = fE5;
                    fArr[c2] = fE6;
                    fArr[6] = fE7;
                    fArr[7] = fE8;
                    path23.addRoundRect(rectF11, fArr, Path.Direction.CW);
                }
            } else {
                f2 = f20;
                f3 = f21;
            }
            RectF rectF12 = this.x;
            if (rectF12 != null && (path2 = this.q) != null) {
                float f28 = zu0VarA.a;
                float f29 = zu0VarA.b;
                float f30 = zu0VarA2.a;
                float f31 = zu0VarA2.b;
                float f32 = zu0VarA4.a;
                float f33 = zu0VarA4.b;
                float f34 = zu0VarA3.a;
                float f35 = zu0VarA3.b;
                float[] fArr2 = new float[8];
                fArr2[0] = f28;
                fArr2[1] = f29;
                fArr2[2] = f30;
                fArr2[c] = f31;
                fArr2[c3] = f32;
                fArr2[c2] = f33;
                fArr2[6] = f34;
                fArr2[7] = f35;
                path2.addRoundRect(rectF12, fArr2, Path.Direction.CW);
            }
            if (zVar != null) {
                float[] fArr3 = (float[]) zVar.c;
                int i18 = zVar.a;
                if (i18 == 0) {
                    f5 = 0.0f;
                } else {
                    int[] iArr = z.e;
                    int i19 = iArr[8] & i18;
                    if (i19 != 0) {
                        f5 = fArr3[8];
                    } else if (!zVar.b) {
                        f5 = 0.0f;
                    } else if ((i18 & iArr[6]) != 0) {
                        f5 = fArr3[6];
                    } else if (i19 != 0) {
                        f5 = fArr3[8];
                    } else {
                        f5 = 0.0f;
                    }
                }
                f4 = f5 / 2.0f;
            } else {
                f4 = 0.0f;
            }
            Path path24 = this.o;
            if (path24 != null) {
                RectF rectF13 = new RectF(getBounds());
                float f36 = f3 + f4;
                float f37 = f2 + f4;
                float f38 = f23 + f4;
                float f39 = f22 + f4;
                float f40 = f27 + f4;
                float f41 = f26 + f4;
                float f42 = f25 + f4;
                float f43 = f24 + f4;
                float[] fArr4 = new float[8];
                fArr4[0] = f36;
                fArr4[1] = f37;
                fArr4[2] = f38;
                fArr4[c] = f39;
                fArr4[c3] = f40;
                fArr4[c2] = f41;
                fArr4[6] = f42;
                fArr4[7] = f43;
                path24.addRoundRect(rectF13, fArr4, Path.Direction.CW);
            }
            xo0 xo0Var4 = this.h;
            if (xo0Var4 == null || !xo0Var4.b()) {
                Path path25 = this.p;
                if (path25 == null) {
                    path25 = new Path();
                }
                this.p = path25;
                path25.reset();
                RectF rectF14 = this.y;
                if (rectF14 != null && (path = this.p) != null) {
                    float f44 = rectFA2.left * 0.5f;
                    float f45 = f3 - f44;
                    float f46 = rectFA2.top * 0.5f;
                    float f47 = rectFA2.right * 0.5f;
                    float f48 = rectFA2.bottom * 0.5f;
                    float f49 = f25 - f44;
                    float[] fArr5 = new float[8];
                    fArr5[0] = f45;
                    fArr5[1] = f2 - f46;
                    fArr5[2] = f23 - f47;
                    fArr5[c] = f22 - f46;
                    fArr5[c3] = f27 - f47;
                    fArr5[c2] = f26 - f48;
                    fArr5[6] = f49;
                    fArr5[7] = f24 - f48;
                    path.addRoundRect(rectF14, fArr5, Path.Direction.CW);
                }
            }
            RectF rectF15 = this.w;
            RectF rectF16 = this.x;
            if (rectF15 != null && rectF16 != null) {
                PointF pointF = this.u;
                if (pointF == null) {
                    pointF = new PointF();
                }
                this.u = pointF;
                float f50 = rectF15.left;
                pointF.x = f50;
                float f51 = rectF15.top;
                pointF.y = f51;
                double d = f50;
                double d2 = f51;
                d(d, d2, (2.0f * fE) + f50, (2.0f * fE2) + f51, rectF16.left, rectF16.top, d, d2, pointF);
                PointF pointF2 = this.s;
                if (pointF2 == null) {
                    pointF2 = new PointF();
                }
                this.s = pointF2;
                float f52 = rectF15.left;
                pointF2.x = f52;
                float f53 = rectF15.bottom;
                pointF2.y = f53;
                double d3 = f52;
                double d4 = (2.0f * fE7) + f52;
                double d5 = f53;
                d(d3, f53 - (2.0f * fE8), d4, d5, rectF16.left, rectF16.bottom, d3, d5, pointF2);
                PointF pointF3 = this.v;
                if (pointF3 == null) {
                    pointF3 = new PointF();
                }
                this.v = pointF3;
                float f54 = rectF15.right;
                pointF3.x = f54;
                float f55 = rectF15.top;
                pointF3.y = f55;
                double d6 = f55;
                double d7 = f54;
                d(f54 - (2.0f * fE3), d6, d7, (2.0f * fE4) + f55, rectF16.right, rectF16.top, d7, d6, pointF3);
                PointF pointF4 = this.t;
                if (pointF4 == null) {
                    pointF4 = new PointF();
                }
                this.t = pointF4;
                float f56 = rectF15.right;
                pointF4.x = f56;
                float f57 = rectF15.bottom;
                pointF4.y = f57;
                double d8 = f56;
                double d9 = f57;
                d(f56 - (2.0f * fE5), f57 - (2.0f * fE6), d8, d9, rectF16.right, rectF16.bottom, d8, d9, pointF4);
            }
        } else {
            c4 = 0;
            f19 = 0.5f;
            f = 0.0f;
            paint = paint2;
        }
        canvas.save();
        Path path26 = this.q;
        if (path26 == null) {
            a66.m("Required value was null.");
            return;
        }
        canvas.clipPath(path26);
        RectF rectFA3 = a();
        if (rectFA3.top > f || rectFA3.bottom > f || rectFA3.left > f || rectFA3.right > f) {
            float f58 = zVar != null ? ((float[]) zVar.c)[8] : Float.NaN;
            float f59 = !Float.isNaN(f58) ? f58 : f;
            Integer[] numArr2 = this.f;
            int iIntValue13 = (numArr2 == null || (num = numArr2[c4]) == null) ? -16777216 : num.intValue();
            if (rectFA3.top == f59 && rectFA3.bottom == f59 && rectFA3.left == f59 && rectFA3.right == f59) {
                rl0 rl0Var3 = this.g;
                if (rl0Var3.a == iIntValue13 && rl0Var3.b == iIntValue13 && rl0Var3.c == iIntValue13 && rl0Var3.d == iIntValue13) {
                    if (f59 > f) {
                        Paint paint3 = paint;
                        paint3.setColor(g(iIntValue13, this.i));
                        paint3.setStyle(Paint.Style.STROKE);
                        paint3.setStrokeWidth(f59);
                        xo0 xo0Var5 = this.h;
                        if (xo0Var5 == null || !xo0Var5.b()) {
                            Path path27 = this.p;
                            if (path27 == null) {
                                a66.m("Required value was null.");
                                return;
                            }
                            canvas.drawPath(path27, paint3);
                        } else {
                            RectF rectF17 = this.y;
                            if (rectF17 != null) {
                                xo0 xo0Var6 = this.h;
                                float f60 = (xo0Var6 != null ? xo0Var6.a.a().a : f) - (rectFA3.left * f19);
                                xo0 xo0Var7 = this.h;
                                canvas.drawRoundRect(rectF17, f60, (xo0Var7 != null ? xo0Var7.a.a().b : f) - (rectFA3.top * f19), paint3);
                            }
                        }
                    }
                    canvas2 = canvas;
                }
            }
            paint.setStyle(Paint.Style.FILL);
            int i20 = Build.VERSION.SDK_INT;
            Path path28 = this.r;
            if (i20 >= 26) {
                if (path28 == null) {
                    a66.m("Required value was null.");
                    return;
                }
                yx.z(canvas, path28);
            } else {
                if (path28 == null) {
                    a66.m("Required value was null.");
                    return;
                }
                canvas.clipPath(path28, Region.Op.DIFFERENCE);
            }
            RectF rectF18 = this.x;
            if (rectF18 == null) {
                a66.m("Required value was null.");
                return;
            }
            float f61 = rectF18.left;
            float f62 = rectF18.right;
            float f63 = rectF18.top;
            float f64 = rectF18.bottom;
            PointF pointF5 = this.u;
            if (pointF5 == null) {
                a66.m("Required value was null.");
                return;
            }
            PointF pointF6 = this.v;
            if (pointF6 == null) {
                a66.m("Required value was null.");
                return;
            }
            PointF pointF7 = this.s;
            if (pointF7 == null) {
                a66.m("Required value was null.");
                return;
            }
            PointF pointF8 = this.t;
            if (pointF8 == null) {
                a66.m("Required value was null.");
                return;
            }
            float f65 = rectFA3.left;
            float f66 = this.j;
            if (f65 > f) {
                b(canvas, this.g.a, f61, f63 - f66, pointF5.x, pointF5.y - f66, pointF7.x, pointF7.y + f66, f61, f64 + f66);
            }
            if (rectFA3.top > f) {
                b(canvas, this.g.b, f61 - f66, f63, pointF5.x - f66, pointF5.y, pointF6.x + f66, pointF6.y, f62 + f66, f63);
            }
            if (rectFA3.right > f) {
                f6 = f62;
                b(canvas, this.g.c, f6, f63 - f66, pointF6.x, pointF6.y - f66, pointF8.x, pointF8.y + f66, f62, f64 + f66);
            } else {
                f6 = f62;
            }
            if (rectFA3.bottom > f) {
                canvas2 = canvas;
                b(canvas2, this.g.d, f61 - f66, f64, pointF7.x - f66, pointF7.y, pointF8.x + f66, pointF8.y, f6 + f66, f64);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int iAlpha = Color.alpha(g(this.g.a, this.i));
        int[] iArr = {Color.alpha(g(this.g.b, this.i)), Color.alpha(g(this.g.c, this.i)), Color.alpha(g(this.g.d, this.i))};
        for (int i = 0; i < 3; i++) {
            iAlpha = Math.max(iAlpha, iArr[i]);
        }
        if (iAlpha == 0) {
            return -2;
        }
        int iAlpha2 = Color.alpha(g(this.g.a, this.i));
        int[] iArr2 = {Color.alpha(g(this.g.b, this.i)), Color.alpha(g(this.g.c, this.i)), Color.alpha(g(this.g.d, this.i))};
        for (int i2 = 0; i2 < 3; i2++) {
            iAlpha2 = Math.min(iAlpha2, iArr2[i2]);
        }
        return iAlpha2 == 255 ? -1 : -3;
    }

    public final void h(int i) {
        t30 t30VarC = c();
        if (t30VarC != null) {
            this.l.setPathEffect(c() != null ? f(t30VarC, i) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.m = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.i = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
