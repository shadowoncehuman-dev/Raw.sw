package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wv extends Drawable {
    public final Context a;
    public s30 b;
    public k66 c;
    public boolean d = true;
    public Path e;
    public RectF f;
    public RectF g;
    public List h;
    public List i;
    public List j;
    public List k;
    public final Paint l;

    public wv(Context context, s30 s30Var, k66 k66Var) {
        this.a = context;
        this.b = s30Var;
        this.c = k66Var;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.l = paint;
    }

    public static float a(pq3 pq3Var, float f) {
        return pq3Var.b == qq3.y ? pq3Var.a(f) : ak4.E(pq3Var.a(f));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01fb */
    /* JADX WARN: Code duplicated, block: B:116:0x0217 */
    /* JADX WARN: Code duplicated, block: B:125:0x0232 */
    /* JADX WARN: Code duplicated, block: B:213:0x03f8 */
    /* JADX WARN: Code duplicated, block: B:214:0x03fb */
    /* JADX WARN: Code duplicated, block: B:216:0x03fe */
    /* JADX WARN: Code duplicated, block: B:218:0x0410 */
    /* JADX WARN: Code duplicated, block: B:225:0x043f */
    /* JADX WARN: Code duplicated, block: B:226:0x0441 */
    /* JADX WARN: Code duplicated, block: B:229:0x044f */
    /* JADX WARN: Code duplicated, block: B:230:0x0476 */
    /* JADX WARN: Code duplicated, block: B:234:0x0480 */
    /* JADX WARN: Code duplicated, block: B:236:0x0484 */
    /* JADX WARN: Code duplicated, block: B:9:0x001a */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        RectF rectF;
        int size;
        cw cwVar;
        zv zvVar;
        yv yvVar;
        float f;
        RectF rectF2;
        List list;
        float fA;
        float fA2;
        Pair pair;
        float f2;
        int iCeil;
        int i2;
        float f3;
        aw awVar;
        float fRint;
        int i3;
        float f4;
        int i4;
        float f5;
        float f6;
        int i5;
        float f7;
        int i6;
        float fRint2;
        Canvas canvas2 = canvas;
        canvas2.getClass();
        List list2 = this.h;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        float f8 = 0.0f;
        if (this.d) {
            this.d = false;
            k66 k66Var = this.c;
            Context context = this.a;
            RectF rectFU = k66Var != null ? k66Var.u(context, getLayoutDirection()) : null;
            RectF rectF3 = new RectF(rectFU != null ? ak4.E(rectFU.left) : 0.0f, rectFU != null ? ak4.E(rectFU.top) : 0.0f, rectFU != null ? ak4.E(rectFU.right) : 0.0f, rectFU != null ? ak4.E(rectFU.bottom) : 0.0f);
            this.f = new RectF(getBounds().left + rectF3.left, getBounds().top + rectF3.top, getBounds().right - rectF3.right, getBounds().bottom - rectF3.bottom);
            this.g = new RectF(getBounds());
            s30 s30Var = this.b;
            xo0 xo0VarC = s30Var != null ? s30Var.c(getLayoutDirection(), context, ak4.A(getBounds().width()), ak4.A(getBounds().height())) : null;
            s30 s30Var2 = this.b;
            if (s30Var2 == null || !s30Var2.b()) {
                i = 1;
                RectF rectF4 = this.g;
                if (rectF4 != null) {
                    Path path = new Path();
                    this.e = path;
                    path.addRect(rectF4, Path.Direction.CW);
                }
            } else {
                RectF rectF5 = this.g;
                if (rectF5 == null) {
                    i = 1;
                } else {
                    Path path2 = new Path();
                    this.e = path2;
                    i = 1;
                    path2.addRoundRect(rectF5, new float[]{xo0VarC != null ? ak4.E(xo0VarC.a.a) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.a.b) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.b.a) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.b.b) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.d.a) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.d.b) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.c.a) : 0.0f, xo0VarC != null ? ak4.E(xo0VarC.c.b) : 0.0f}, Path.Direction.CW);
                }
            }
        } else {
            i = 1;
        }
        RectF rectF6 = this.g;
        if (rectF6 == null || (rectF = this.f) == null || g07.n(rectF.width(), 0.0f) || rectF.width() < 0.0f || g07.n(rectF.height(), 0.0f) || rectF.height() < 0.0f || g07.n(rectF6.width(), 0.0f) || rectF6.width() < 0.0f || g07.n(rectF6.height(), 0.0f) || rectF6.height() < 0.0f) {
            return;
        }
        canvas2.save();
        Path path3 = this.e;
        if (path3 != null) {
            canvas2.clipPath(path3);
        }
        List list3 = this.h;
        if (list3 != null && (size = list3.size() - 1) >= 0) {
            while (true) {
                int i7 = size - 1;
                xv xvVar = (xv) list3.get(size);
                List list4 = this.i;
                if (list4 == null) {
                    cwVar = null;
                } else {
                    if (list4.isEmpty()) {
                        list4 = null;
                    }
                    if (list4 != null) {
                        cwVar = (cw) gl0.E0(size % list4.size(), list4);
                    } else {
                        cwVar = null;
                    }
                }
                List list5 = this.k;
                if (list5 == null) {
                    zvVar = null;
                } else {
                    if (list5.isEmpty()) {
                        list5 = null;
                    }
                    if (list5 != null) {
                        zvVar = (zv) gl0.E0(size % list5.size(), list5);
                    } else {
                        zvVar = null;
                    }
                }
                List list6 = this.j;
                if (list6 == null) {
                    yvVar = null;
                } else {
                    if (list6.isEmpty()) {
                        list6 = null;
                    }
                    if (list6 != null) {
                        yvVar = (yv) gl0.E0(size % list6.size(), list6);
                    } else {
                        yvVar = null;
                    }
                }
                float fWidth = rectF.width();
                float fHeight = rectF.height();
                float fWidth2 = rectF.width();
                float fHeight2 = rectF.height();
                if (cwVar != null) {
                    s58 s58Var = cwVar.a;
                    pq3 pq3Var = (pq3) s58Var.y;
                    pq3 pq3Var2 = (pq3) s58Var.z;
                    if (pq3Var != null && pq3Var2 != null) {
                        fWidth2 = a(pq3Var, fWidth);
                        fHeight2 = a(pq3Var2, fHeight);
                    }
                }
                aw awVar2 = zvVar != null ? zvVar.a : null;
                aw awVar3 = aw.z;
                if (awVar2 != awVar3 || fWidth2 <= f8 || g07.n(fWidth % fWidth2, f8)) {
                    f = f8;
                } else {
                    f = f8;
                    float fRint3 = (float) Math.rint(fWidth / fWidth2);
                    if (fRint3 > f) {
                        fWidth2 = fWidth / fRint3;
                    }
                }
                if ((zvVar != null ? zvVar.b : null) == awVar3 && fHeight2 > f) {
                    float f9 = f;
                    if (!g07.n(fHeight % fHeight2, f9)) {
                        float fRint4 = (float) Math.rint(fHeight / fHeight2);
                        if (fRint4 > f9) {
                            fHeight2 = fHeight / fRint4;
                        }
                    }
                }
                Float fValueOf = Float.valueOf(fWidth2);
                Float fValueOf2 = Float.valueOf(fHeight2);
                float fFloatValue = fValueOf.floatValue();
                float fFloatValue2 = fValueOf2.floatValue();
                float f10 = 0.0f;
                if (fFloatValue <= 0.0f || fFloatValue2 <= 0.0f) {
                    rectF2 = rectF;
                    list = list3;
                } else {
                    Shader shaderL = xvVar.a.l(fFloatValue, fFloatValue2);
                    Paint paint = this.l;
                    paint.setShader(shaderL);
                    Float fValueOf3 = Float.valueOf(0.0f);
                    RectF rectF7 = this.f;
                    if (rectF7 == null) {
                        pair = new Pair(fValueOf3, fValueOf3);
                    } else {
                        float fWidth3 = rectF7.width() - fFloatValue;
                        float fHeight3 = rectF7.height() - fFloatValue2;
                        if ((yvVar != null ? yvVar.b : null) != null) {
                            fA = a(yvVar.b, fWidth3);
                        } else {
                            fA = (yvVar != null ? yvVar.c : null) != null ? fWidth3 - a(yvVar.c, fWidth3) : 0.0f;
                        }
                        float f11 = fA + rectF7.left;
                        if ((yvVar != null ? yvVar.a : null) != null) {
                            fA2 = a(yvVar.a, fHeight3);
                        } else {
                            fA2 = (yvVar != null ? yvVar.d : null) != null ? fHeight3 - a(yvVar.d, fHeight3) : 0.0f;
                        }
                        pair = new Pair(Float.valueOf(f11), Float.valueOf(fA2 + rectF7.top));
                    }
                    float fFloatValue3 = ((Number) pair.x).floatValue();
                    float fFloatValue4 = ((Number) pair.y).floatValue();
                    aw awVar4 = aw.x;
                    aw awVar5 = zvVar != null ? zvVar.a : awVar4;
                    aw awVar6 = aw.y;
                    if (awVar5 == awVar6) {
                        float fWidth4 = rectF6.width() - (fFloatValue * 2.0f);
                        rectF2 = rectF;
                        list = list3;
                        float fRint5 = (float) Math.rint(fFloatValue);
                        if (fRint5 > 0.0f && (fWidth4 > 0.0f || g07.n(fWidth4, 0.0f))) {
                            int iFloor = (int) Math.floor(((float) Math.rint(fWidth4)) / fRint5);
                            int i8 = iFloor + 2;
                            f3 = (fWidth4 - (iFloor * fFloatValue)) / (iFloor + 1);
                            fFloatValue3 = rectF6.left;
                            i2 = i8;
                            f2 = fFloatValue;
                        }
                        if (zvVar != null) {
                            awVar = zvVar.b;
                        } else {
                            awVar = awVar4;
                        }
                        if (awVar == awVar6) {
                            float fHeight4 = rectF6.height() - (fFloatValue2 * 2.0f);
                            fRint2 = (float) Math.rint(fFloatValue2);
                            if (fRint2 <= 0.0f && (fHeight4 > 0.0f || g07.n(fHeight4, 0.0f))) {
                                int iFloor2 = (int) Math.floor(((float) Math.rint(fHeight4)) / fRint2);
                                f5 = (fHeight4 - (iFloor2 * fFloatValue2)) / (iFloor2 + 1);
                                f4 = rectF6.top;
                                i4 = iFloor2 + 2;
                            }
                            f10 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < i2) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f12 = f2;
                                    Paint paint2 = paint;
                                    float f13 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f12, f13, paint2);
                                    canvas.restore();
                                    i6++;
                                    f2 = f12;
                                    i5 = i5;
                                    f7 = f13 + f5 + f7;
                                    paint = paint2;
                                    canvas2 = canvas;
                                    fFloatValue2 = f13;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        } else {
                            if (awVar != awVar3 || awVar == awVar4) {
                                fRint = (float) Math.rint(fFloatValue2);
                                f10 = 0.0f;
                                if (fRint > 0.0f) {
                                    int iCeil2 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                                    int iCeil3 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil2;
                                    fFloatValue4 -= iCeil2 * fFloatValue2;
                                    i3 = iCeil3;
                                } else {
                                    i3 = i;
                                }
                                f4 = fFloatValue4;
                                i4 = i3;
                                f5 = 0.0f;
                            }
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < i2) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f14 = f2;
                                    Paint paint3 = paint;
                                    float f15 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f14, f15, paint3);
                                    canvas.restore();
                                    i6++;
                                    f2 = f14;
                                    i5 = i5;
                                    f7 = f15 + f5 + f7;
                                    paint = paint3;
                                    canvas2 = canvas;
                                    fFloatValue2 = f15;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        }
                        f4 = fFloatValue4;
                        i4 = i;
                        f5 = 0.0f;
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < i2) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f16 = f2;
                                Paint paint4 = paint;
                                float f17 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f16, f17, paint4);
                                canvas.restore();
                                i6++;
                                f2 = f16;
                                i5 = i5;
                                f7 = f17 + f5 + f7;
                                paint = paint4;
                                canvas2 = canvas;
                                fFloatValue2 = f17;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    } else {
                        rectF2 = rectF;
                        list = list3;
                        if (awVar5 == awVar3 || awVar5 == awVar4) {
                            float fRint6 = (float) Math.rint(fFloatValue);
                            if (fRint6 > 0.0f) {
                                int iCeil4 = (int) Math.ceil(((float) Math.rint(fFloatValue3)) / fRint6);
                                f2 = fFloatValue;
                                float f18 = fFloatValue3 - (iCeil4 * f2);
                                iCeil = ((int) Math.ceil(((float) Math.rint(rectF6.width() - fFloatValue3)) / fRint6)) + iCeil4;
                                fFloatValue3 = f18;
                            } else {
                                f2 = fFloatValue;
                                iCeil = i;
                            }
                            i2 = iCeil;
                        }
                        f3 = 0.0f;
                        if (zvVar != null) {
                            awVar = zvVar.b;
                        } else {
                            awVar = awVar4;
                        }
                        if (awVar == awVar6) {
                            float fHeight5 = rectF6.height() - (fFloatValue2 * 2.0f);
                            fRint2 = (float) Math.rint(fFloatValue2);
                            if (fRint2 <= 0.0f) {
                            }
                            f10 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < i2) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f19 = f2;
                                    Paint paint5 = paint;
                                    float f110 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f19, f110, paint5);
                                    canvas.restore();
                                    i6++;
                                    f2 = f19;
                                    i5 = i5;
                                    f7 = f110 + f5 + f7;
                                    paint = paint5;
                                    canvas2 = canvas;
                                    fFloatValue2 = f110;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        } else {
                            if (awVar != awVar3) {
                            }
                            fRint = (float) Math.rint(fFloatValue2);
                            f10 = 0.0f;
                            if (fRint > 0.0f) {
                                int iCeil5 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                                int iCeil6 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil5;
                                fFloatValue4 -= iCeil5 * fFloatValue2;
                                i3 = iCeil6;
                            } else {
                                i3 = i;
                            }
                            f4 = fFloatValue4;
                            i4 = i3;
                            f5 = 0.0f;
                            f6 = fFloatValue3;
                            i5 = 0;
                            while (i5 < i2) {
                                f7 = f4;
                                i6 = 0;
                                while (i6 < i4) {
                                    canvas2.save();
                                    canvas2.translate(f6, f7);
                                    float f111 = f2;
                                    Paint paint6 = paint;
                                    float f112 = fFloatValue2;
                                    canvas2.drawRect(0.0f, 0.0f, f111, f112, paint6);
                                    canvas.restore();
                                    i6++;
                                    f2 = f111;
                                    i5 = i5;
                                    f7 = f112 + f5 + f7;
                                    paint = paint6;
                                    canvas2 = canvas;
                                    fFloatValue2 = f112;
                                }
                                f6 += f2 + f3;
                                i5++;
                                canvas2 = canvas;
                                paint = paint;
                                fFloatValue2 = fFloatValue2;
                            }
                        }
                        f4 = fFloatValue4;
                        i4 = i;
                        f5 = 0.0f;
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < i2) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f113 = f2;
                                Paint paint7 = paint;
                                float f114 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f113, f114, paint7);
                                canvas.restore();
                                i6++;
                                f2 = f113;
                                i5 = i5;
                                f7 = f114 + f5 + f7;
                                paint = paint7;
                                canvas2 = canvas;
                                fFloatValue2 = f114;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    }
                    f2 = fFloatValue;
                    i2 = i;
                    f3 = 0.0f;
                    if (zvVar != null) {
                        awVar = zvVar.b;
                    } else {
                        awVar = awVar4;
                    }
                    if (awVar == awVar6) {
                        float fHeight6 = rectF6.height() - (fFloatValue2 * 2.0f);
                        fRint2 = (float) Math.rint(fFloatValue2);
                        if (fRint2 <= 0.0f) {
                        }
                        f10 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < i2) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f115 = f2;
                                Paint paint8 = paint;
                                float f116 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f115, f116, paint8);
                                canvas.restore();
                                i6++;
                                f2 = f115;
                                i5 = i5;
                                f7 = f116 + f5 + f7;
                                paint = paint8;
                                canvas2 = canvas;
                                fFloatValue2 = f116;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    } else {
                        if (awVar != awVar3) {
                        }
                        fRint = (float) Math.rint(fFloatValue2);
                        f10 = 0.0f;
                        if (fRint > 0.0f) {
                            int iCeil7 = (int) Math.ceil(((float) Math.rint(fFloatValue4)) / fRint);
                            int iCeil8 = ((int) Math.ceil(((float) Math.rint(rectF6.height() - fFloatValue4)) / fRint)) + iCeil7;
                            fFloatValue4 -= iCeil7 * fFloatValue2;
                            i3 = iCeil8;
                        } else {
                            i3 = i;
                        }
                        f4 = fFloatValue4;
                        i4 = i3;
                        f5 = 0.0f;
                        f6 = fFloatValue3;
                        i5 = 0;
                        while (i5 < i2) {
                            f7 = f4;
                            i6 = 0;
                            while (i6 < i4) {
                                canvas2.save();
                                canvas2.translate(f6, f7);
                                float f117 = f2;
                                Paint paint9 = paint;
                                float f118 = fFloatValue2;
                                canvas2.drawRect(0.0f, 0.0f, f117, f118, paint9);
                                canvas.restore();
                                i6++;
                                f2 = f117;
                                i5 = i5;
                                f7 = f118 + f5 + f7;
                                paint = paint9;
                                canvas2 = canvas;
                                fFloatValue2 = f118;
                            }
                            f6 += f2 + f3;
                            i5++;
                            canvas2 = canvas;
                            paint = paint;
                            fFloatValue2 = fFloatValue2;
                        }
                    }
                    f4 = fFloatValue4;
                    i4 = i;
                    f5 = 0.0f;
                    f10 = 0.0f;
                    f6 = fFloatValue3;
                    i5 = 0;
                    while (i5 < i2) {
                        f7 = f4;
                        i6 = 0;
                        while (i6 < i4) {
                            canvas2.save();
                            canvas2.translate(f6, f7);
                            float f119 = f2;
                            Paint paint10 = paint;
                            float f1110 = fFloatValue2;
                            canvas2.drawRect(0.0f, 0.0f, f119, f1110, paint10);
                            canvas.restore();
                            i6++;
                            f2 = f119;
                            i5 = i5;
                            f7 = f1110 + f5 + f7;
                            paint = paint10;
                            canvas2 = canvas;
                            fFloatValue2 = f1110;
                        }
                        f6 += f2 + f3;
                        i5++;
                        canvas2 = canvas;
                        paint = paint;
                        fFloatValue2 = fFloatValue2;
                    }
                }
                if (i7 < 0) {
                    break;
                }
                canvas2 = canvas;
                size = i7;
                f8 = f10;
                rectF = rectF2;
                list3 = list;
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.l.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.d = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.d = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.l.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
