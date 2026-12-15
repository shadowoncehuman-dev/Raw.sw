package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ss7 extends js7 {
    public static final PorterDuff.Mode G = PorterDuff.Mode.SRC_IN;
    public ColorFilter A;
    public boolean B;
    public boolean C;
    public final float[] D;
    public final Matrix E;
    public final Rect F;
    public qs7 y;
    public PorterDuffColorFilter z;

    public ss7() {
        this.C = true;
        this.D = new float[9];
        this.E = new Matrix();
        this.F = new Rect();
        qs7 qs7Var = new qs7();
        qs7Var.c = null;
        qs7Var.d = G;
        qs7Var.b = new ps7();
        this.y = qs7Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = ((js7) this).x;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.F;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.A;
        if (colorFilter == null) {
            colorFilter = this.z;
        }
        Matrix matrix = this.E;
        canvas.getMatrix(matrix);
        float[] fArr = this.D;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        qs7 qs7Var = this.y;
        Bitmap bitmap = qs7Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != qs7Var.f.getHeight()) {
            qs7Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            qs7Var.k = true;
        }
        boolean z = this.C;
        qs7 qs7Var2 = this.y;
        if (!z) {
            qs7Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(qs7Var2.f);
            ps7 ps7Var = qs7Var2.b;
            ps7Var.a(ps7Var.g, ps7.p, canvas2, iMin, iMin2);
        } else if (qs7Var2.k || qs7Var2.g != qs7Var2.c || qs7Var2.h != qs7Var2.d || qs7Var2.j != qs7Var2.e || qs7Var2.i != qs7Var2.b.getRootAlpha()) {
            qs7 qs7Var3 = this.y;
            qs7Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(qs7Var3.f);
            ps7 ps7Var2 = qs7Var3.b;
            ps7Var2.a(ps7Var2.g, ps7.p, canvas3, iMin, iMin2);
            qs7 qs7Var4 = this.y;
            qs7Var4.g = qs7Var4.c;
            qs7Var4.h = qs7Var4.d;
            qs7Var4.i = qs7Var4.b.getRootAlpha();
            qs7Var4.j = qs7Var4.e;
            qs7Var4.k = false;
        }
        qs7 qs7Var5 = this.y;
        if (qs7Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (qs7Var5.l == null) {
                Paint paint2 = new Paint();
                qs7Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            qs7Var5.l.setAlpha(qs7Var5.b.getRootAlpha());
            qs7Var5.l.setColorFilter(colorFilter);
            paint = qs7Var5.l;
        }
        canvas.drawBitmap(qs7Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getAlpha() : this.y.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.y.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getColorFilter() : this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((js7) this).x != null) {
            return new rs7(((js7) this).x.getConstantState());
        }
        this.y.a = getChangingConfigurations();
        return this.y;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.y.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.y.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        qs7 qs7Var = this.y;
        qs7Var.b = new ps7();
        TypedArray typedArrayU = tn2.u(resources, theme, attributeSet, ve2.a);
        qs7 qs7Var2 = this.y;
        ps7 ps7Var = qs7Var2.b;
        int i3 = !tn2.p(xmlPullParser, "tintMode") ? -1 : typedArrayU.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        qs7Var2.d = mode;
        ColorStateList colorStateListA = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayU.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                of7.m(typedValue, "Failed to resolve attribute at index 1: ");
                return;
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = typedArrayU.getResources();
                int resourceId = typedArrayU.getResourceId(1, 0);
                ThreadLocal threadLocal = yl0.a;
                try {
                    colorStateListA = yl0.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            qs7Var2.c = colorStateList;
        }
        boolean z = qs7Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayU.getBoolean(5, z);
        }
        qs7Var2.e = z;
        float f = ps7Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayU.getFloat(7, f);
        }
        ps7Var.j = f;
        float f2 = ps7Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayU.getFloat(8, f2);
        }
        ps7Var.k = f2;
        if (ps7Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayU.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayU.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        ps7Var.h = typedArrayU.getDimension(3, ps7Var.h);
        float dimension = typedArrayU.getDimension(2, ps7Var.i);
        ps7Var.i = dimension;
        if (ps7Var.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayU.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayU.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = ps7Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayU.getFloat(4, alpha);
        }
        ps7Var.setAlpha(alpha);
        String string = typedArrayU.getString(0);
        if (string != null) {
            ps7Var.m = string;
            ps7Var.o.put(string, ps7Var);
        }
        typedArrayU.recycle();
        qs7Var.a = getChangingConfigurations();
        qs7Var.k = true;
        qs7 qs7Var3 = this.y;
        ps7 ps7Var2 = qs7Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        ms7 ms7Var = ps7Var2.g;
        ok okVar = ps7Var2.o;
        arrayDeque.push(ms7Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                ms7 ms7Var2 = (ms7) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    ls7 ls7Var = new ls7();
                    ls7Var.e = 0.0f;
                    ls7Var.g = 1.0f;
                    ls7Var.h = 1.0f;
                    ls7Var.i = 0.0f;
                    ls7Var.j = 1.0f;
                    ls7Var.k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    ls7Var.l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    ls7Var.m = join2;
                    ls7Var.n = 4.0f;
                    TypedArray typedArrayU2 = tn2.u(resources, theme, attributeSet, ve2.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayU2.getString(0);
                        if (string2 != null) {
                            ((os7) ls7Var).b = string2;
                        }
                        String string3 = typedArrayU2.getString(2);
                        if (string3 != null) {
                            ((os7) ls7Var).a = u53.j(string3);
                        }
                        ls7Var.f = tn2.o(typedArrayU2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = ls7Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayU2.getFloat(12, f3);
                        }
                        ls7Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayU2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = ls7Var.l;
                        if (i6 == 0) {
                            cap = cap2;
                        } else if (i6 != 1) {
                            cap = i6 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        ls7Var.l = cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayU2.getInt(9, -1) : -1;
                        Paint.Join join3 = ls7Var.m;
                        if (i7 == 0) {
                            join = join2;
                        } else if (i7 != 1) {
                            join = i7 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        ls7Var.m = join;
                        float f4 = ls7Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayU2.getFloat(10, f4);
                        }
                        ls7Var.n = f4;
                        ls7Var.d = tn2.o(typedArrayU2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = ls7Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayU2.getFloat(11, f5);
                        }
                        ls7Var.g = f5;
                        float f6 = ls7Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayU2.getFloat(4, f6);
                        }
                        ls7Var.e = f6;
                        float f7 = ls7Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayU2.getFloat(6, f7);
                        }
                        ls7Var.j = f7;
                        float f8 = ls7Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayU2.getFloat(7, f8);
                        }
                        ls7Var.k = f8;
                        float f9 = ls7Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayU2.getFloat(5, f9);
                        }
                        ls7Var.i = f9;
                        int i8 = ((os7) ls7Var).c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = typedArrayU2.getInt(13, i8);
                        }
                        ((os7) ls7Var).c = i8;
                    }
                    typedArrayU2.recycle();
                    ms7Var2.b.add(ls7Var);
                    if (ls7Var.getPathName() != null) {
                        okVar.put(ls7Var.getPathName(), ls7Var);
                    }
                    qs7Var3.a = qs7Var3.a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        ks7 ks7Var = new ks7();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayU3 = tn2.u(resources, theme, attributeSet, ve2.d);
                            String string4 = typedArrayU3.getString(0);
                            if (string4 != null) {
                                ((os7) ks7Var).b = string4;
                            }
                            String string5 = typedArrayU3.getString(1);
                            if (string5 != null) {
                                ((os7) ks7Var).a = u53.j(string5);
                            }
                            ((os7) ks7Var).c = !tn2.p(xmlPullParser, "fillType") ? 0 : typedArrayU3.getInt(2, 0);
                            typedArrayU3.recycle();
                        }
                        ms7Var2.b.add(ks7Var);
                        if (ks7Var.getPathName() != null) {
                            okVar.put(ks7Var.getPathName(), ks7Var);
                        }
                        qs7Var3.a = qs7Var3.a;
                    } else if ("group".equals(name)) {
                        ms7 ms7Var3 = new ms7();
                        TypedArray typedArrayU4 = tn2.u(resources, theme, attributeSet, ve2.b);
                        float f10 = ms7Var3.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = typedArrayU4.getFloat(5, f10);
                        }
                        ms7Var3.c = f10;
                        ms7Var3.d = typedArrayU4.getFloat(1, ms7Var3.d);
                        ms7Var3.e = typedArrayU4.getFloat(2, ms7Var3.e);
                        float f11 = ms7Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayU4.getFloat(3, f11);
                        }
                        ms7Var3.f = f11;
                        float f12 = ms7Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayU4.getFloat(4, f12);
                        }
                        ms7Var3.g = f12;
                        float f13 = ms7Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayU4.getFloat(6, f13);
                        }
                        ms7Var3.h = f13;
                        float f14 = ms7Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayU4.getFloat(7, f14);
                        }
                        ms7Var3.i = f14;
                        String string6 = typedArrayU4.getString(0);
                        if (string6 != null) {
                            ms7Var3.k = string6;
                        }
                        ms7Var3.c();
                        typedArrayU4.recycle();
                        ms7Var2.b.add(ms7Var3);
                        arrayDeque.push(ms7Var3);
                        if (ms7Var3.getGroupName() != null) {
                            okVar.put(ms7Var3.getGroupName(), ms7Var3);
                        }
                        qs7Var3.a = qs7Var3.a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.z = a(qs7Var.c, qs7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.isAutoMirrored() : this.y.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        qs7 qs7Var = this.y;
        if (qs7Var == null) {
            return false;
        }
        ps7 ps7Var = qs7Var.b;
        if (ps7Var.n == null) {
            ps7Var.n = Boolean.valueOf(ps7Var.g.a());
        }
        if (ps7Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.y.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.B && super.mutate() == this) {
            qs7 qs7Var = this.y;
            qs7 qs7Var2 = new qs7();
            qs7Var2.c = null;
            qs7Var2.d = G;
            if (qs7Var != null) {
                qs7Var2.a = qs7Var.a;
                ps7 ps7Var = new ps7(qs7Var.b);
                qs7Var2.b = ps7Var;
                if (qs7Var.b.e != null) {
                    ps7Var.e = new Paint(qs7Var.b.e);
                }
                if (qs7Var.b.d != null) {
                    qs7Var2.b.d = new Paint(qs7Var.b.d);
                }
                qs7Var2.c = qs7Var.c;
                qs7Var2.d = qs7Var.d;
                qs7Var2.e = qs7Var.e;
            }
            this.y = qs7Var2;
            this.B = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        qs7 qs7Var = this.y;
        ColorStateList colorStateList = qs7Var.c;
        if (colorStateList == null || (mode = qs7Var.d) == null) {
            z = false;
        } else {
            this.z = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        ps7 ps7Var = qs7Var.b;
        if (ps7Var.n == null) {
            ps7Var.n = Boolean.valueOf(ps7Var.g.a());
        }
        if (ps7Var.n.booleanValue()) {
            boolean zB = qs7Var.b.g.b(iArr);
            qs7Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.y.b.getRootAlpha() != i) {
            this.y.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.y.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.A = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        qs7 qs7Var = this.y;
        if (qs7Var.c != colorStateList) {
            qs7Var.c = colorStateList;
            this.z = a(colorStateList, qs7Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        qs7 qs7Var = this.y;
        if (qs7Var.d != mode) {
            qs7Var.d = mode;
            this.z = a(qs7Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public ss7(qs7 qs7Var) {
        this.C = true;
        this.D = new float[9];
        this.E = new Matrix();
        this.F = new Rect();
        this.y = qs7Var;
        this.z = a(qs7Var.c, qs7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
