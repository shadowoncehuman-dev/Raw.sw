package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.horcrux.svg.events.SvgOnLayoutEvent;
import defpackage.o82;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class RenderableView extends VirtualView {
    private static final int CAP_BUTT = 0;
    static final int CAP_ROUND = 1;
    private static final int CAP_SQUARE = 2;
    private static final int FILL_RULE_EVENODD = 0;
    static final int FILL_RULE_NONZERO = 1;
    private static final int JOIN_BEVEL = 2;
    private static final int JOIN_MITER = 0;
    static final int JOIN_ROUND = 1;
    private static final int VECTOR_EFFECT_DEFAULT = 0;
    private static final int VECTOR_EFFECT_NON_SCALING_STROKE = 1;
    static RenderableView contextElement;
    private static final Pattern regex = Pattern.compile("[0-9.-]+");
    public ReadableArray fill;
    public float fillOpacity;
    public Path.FillType fillRule;
    private ArrayList<String> mAttributeList;
    private RenderableView mCaller;
    private int mCurrentColor;
    String mFilter;
    private ArrayList<String> mLastMergedList;
    private ArrayList<Object> mOriginProperties;
    private ArrayList<String> mPropList;
    public ReadableArray stroke;
    public ua6[] strokeDasharray;
    public float strokeDashoffset;
    public Paint.Cap strokeLinecap;
    public Paint.Join strokeLinejoin;
    public float strokeMiterlimit;
    public float strokeOpacity;
    public ua6 strokeWidth;
    public int vectorEffect;

    public RenderableView(ReactContext reactContext) {
        super(reactContext);
        this.vectorEffect = 0;
        this.strokeWidth = new ua6(1.0d);
        this.strokeOpacity = 1.0f;
        this.strokeMiterlimit = 4.0f;
        this.strokeDashoffset = 0.0f;
        this.strokeLinecap = Paint.Cap.BUTT;
        this.strokeLinejoin = Paint.Join.MITER;
        this.mCurrentColor = 0;
        this.fillOpacity = 1.0f;
        this.fillRule = Path.FillType.WINDING;
        setPivotX(0.0f);
        setPivotY(0.0f);
    }

    private ArrayList<String> getAttributeList() {
        return this.mAttributeList;
    }

    private boolean hasOwnProperty(String str) {
        ArrayList<String> arrayList = this.mAttributeList;
        return arrayList != null && arrayList.contains(str);
    }

    private void setupPaint(Paint paint, float f, ReadableArray readableArray) {
        float f2;
        float f3;
        int[] iArr;
        float[] fArr;
        float[] fArr2;
        int[] iArr2;
        double d;
        ReadableArray readableArray2;
        RenderableView renderableView;
        ReadableArray readableArray3;
        int i = readableArray.getInt(0);
        char c = 4;
        int i2 = 1;
        if (i == 0) {
            if (readableArray.size() != 2) {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * ((double) f) * 255.0d : 255.0f * f), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
                return;
            } else {
                int iIntValue = readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1);
                paint.setColor((iIntValue & 16777215) | (Math.round((iIntValue >>> 24) * f) << 24));
                return;
            }
        }
        if (i != 1) {
            if (i == 2) {
                int currentColor = getCurrentColor();
                paint.setColor((currentColor & 16777215) | (Math.round((currentColor >>> 24) * f) << 24));
                return;
            }
            if (i != 3) {
                if (i != 4 || (renderableView = contextElement) == null || (readableArray3 = renderableView.stroke) == null) {
                    return;
                }
                setupPaint(paint, f, readableArray3);
                return;
            }
            RenderableView renderableView2 = contextElement;
            if (renderableView2 == null || (readableArray2 = renderableView2.fill) == null) {
                return;
            }
            setupPaint(paint, f, readableArray2);
            return;
        }
        o50 definedBrush = getSvgView().getDefinedBrush(readableArray.getString(1));
        if (definedBrush != null) {
            RectF rectF = this.mBox;
            float f4 = this.mScale;
            int i3 = definedBrush.a;
            ua6[] ua6VarArr = definedBrush.b;
            boolean z = definedBrush.d;
            if (!z) {
                rectF = new RectF(definedBrush.g);
            }
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (z) {
                f3 = rectF.left;
                f2 = rectF.top;
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            RectF rectF2 = new RectF(f3, f2, fWidth + f3, fHeight + f2);
            float fWidth2 = rectF2.width();
            float fHeight2 = rectF2.height();
            float f5 = rectF2.left;
            float f6 = rectF2.top;
            float textSize = paint.getTextSize();
            if (i3 == 3) {
                double d2 = fWidth2;
                double dA = definedBrush.a(ua6VarArr[0], d2, f4, textSize);
                double d3 = fHeight2;
                double dA2 = definedBrush.a(ua6VarArr[1], d3, f4, textSize);
                double dA3 = definedBrush.a(ua6VarArr[2], d2, f4, textSize);
                double dA4 = definedBrush.a(ua6VarArr[3], d3, f4, textSize);
                if (dA3 <= 1.0d || dA4 <= 1.0d) {
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) dA3, (int) dA4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                n nVar = definedBrush.h;
                nVar.getClass();
                float f7 = nVar.I;
                float f8 = nVar.mScale;
                float f9 = nVar.J;
                RectF rectF3 = new RectF(f7 * f8, f9 * f8, (f7 + nVar.K) * f8, (f9 + nVar.L) * f8);
                if (rectF3.width() > 0.0f && rectF3.height() > 0.0f) {
                    RectF rectF4 = new RectF((float) dA, (float) dA2, (float) dA3, (float) dA4);
                    n nVar2 = definedBrush.h;
                    canvas.concat(a51.m(rectF3, rectF4, nVar2.M, nVar2.N));
                }
                if (definedBrush.e) {
                    canvas.scale(fWidth2 / f4, fHeight2 / f4);
                }
                definedBrush.h.draw(canvas, new Paint(), f);
                Matrix matrix = new Matrix();
                Matrix matrix2 = definedBrush.f;
                if (matrix2 != null) {
                    matrix.preConcat(matrix2);
                }
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                return;
            }
            int size = definedBrush.c.size();
            if (size == 0) {
                g12.s("ReactNative", "Gradient contains no stops");
                return;
            }
            int i4 = size / 2;
            int[] iArr3 = new int[i4];
            float[] fArr3 = new float[i4];
            ReadableArray readableArray4 = definedBrush.c;
            int i5 = 0;
            while (i5 < i4) {
                char c2 = c;
                int i6 = i5 * 2;
                fArr3[i5] = (float) readableArray4.getDouble(i6);
                int i7 = readableArray4.getInt(i6 + 1);
                iArr3[i5] = (i7 & 16777215) | (Math.round((i7 >>> 24) * f) << 24);
                i5++;
                c = c2;
                i2 = i2;
                definedBrush = definedBrush;
            }
            char c3 = c;
            int i8 = i2;
            o50 o50Var = definedBrush;
            if (i4 == i8) {
                int[] iArr4 = new int[2];
                iArr4[0] = iArr3[0];
                iArr4[i8] = iArr3[0];
                float[] fArr4 = new float[2];
                fArr4[0] = fArr3[0];
                fArr4[i8] = fArr3[0];
                g12.s("ReactNative", "Gradient contains only one stop");
                iArr = iArr4;
                fArr = fArr4;
            } else {
                iArr = iArr3;
                fArr = fArr3;
            }
            if (i3 == i8) {
                double d4 = fWidth2;
                double d5 = f5;
                double dA5 = o50Var.a(ua6VarArr[0], d4, f4, textSize) + d5;
                double d6 = fHeight2;
                double d7 = f6;
                LinearGradient linearGradient = new LinearGradient((float) dA5, (float) (o50Var.a(ua6VarArr[i8], d6, f4, textSize) + d7), (float) (d5 + o50Var.a(ua6VarArr[2], d4, f4, textSize)), (float) (o50Var.a(ua6VarArr[3], d6, f4, textSize) + d7), iArr, fArr, Shader.TileMode.CLAMP);
                if (o50Var.f != null) {
                    Matrix matrix3 = new Matrix();
                    matrix3.preConcat(o50Var.f);
                    linearGradient.setLocalMatrix(matrix3);
                }
                paint.setShader(linearGradient);
                return;
            }
            int[] iArr5 = iArr;
            float[] fArr5 = fArr;
            if (i3 == 2) {
                double d8 = fWidth2;
                double dA6 = o50Var.a(ua6VarArr[2], d8, f4, textSize);
                double d9 = fHeight2;
                double dA7 = o50Var.a(ua6VarArr[3], d9, f4, textSize);
                if (dA6 <= 0.0d || dA7 <= 0.0d) {
                    fArr2 = new float[]{fArr5[0], fArr5[fArr5.length - 1]};
                    iArr2 = new int[]{iArr5[iArr5.length - 1], iArr5[iArr5.length - 1]};
                    dA6 = d8;
                    d = d9;
                } else {
                    d = dA7;
                    iArr2 = iArr5;
                    fArr2 = fArr5;
                }
                double d10 = d / dA6;
                RadialGradient radialGradient = new RadialGradient((float) (((double) f5) + o50Var.a(ua6VarArr[c3], d8, f4, textSize)), (float) ((((double) f6) / d10) + o50Var.a(ua6VarArr[5], d9 / d10, f4, textSize)), (float) dA6, iArr2, fArr2, Shader.TileMode.CLAMP);
                Matrix matrix4 = new Matrix();
                matrix4.preScale(1.0f, (float) d10);
                Matrix matrix5 = o50Var.f;
                if (matrix5 != null) {
                    matrix4.preConcat(matrix5);
                }
                radialGradient.setLocalMatrix(matrix4);
                paint.setShader(radialGradient);
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        float f2 = f * this.mOpacity;
        boolean z = this.mPath == null;
        if (z) {
            Path path = getPath(canvas, paint);
            this.mPath = path;
            path.setFillType(this.fillRule);
        }
        boolean z2 = this.vectorEffect == 1;
        Path path2 = this.mPath;
        if (z2) {
            path2 = new Path();
            this.mPath.transform(this.mCTM, path2);
            canvas.setMatrix(null);
        }
        if (z || path2 != this.mPath) {
            RectF rectF = new RectF();
            this.mBox = rectF;
            path2.computeBounds(rectF, true);
        }
        RectF rectF2 = new RectF(this.mBox);
        this.mCTM.mapRect(rectF2);
        setClientRect(rectF2);
        clip(canvas, paint);
        if (setupFillPaint(paint, this.fillOpacity * f2)) {
            if (z) {
                Path path3 = new Path();
                this.mFillPath = path3;
                paint.getFillPath(path2, path3);
            }
            canvas.drawPath(path2, paint);
        }
        if (setupStrokePaint(paint, this.strokeOpacity * f2)) {
            if (z) {
                Path path4 = new Path();
                this.mStrokePath = path4;
                paint.getFillPath(path2, path4);
            }
            canvas.drawPath(path2, paint);
        }
        renderMarkers(canvas, paint, f2);
    }

    public int getCurrentColor() {
        int i = this.mCurrentColor;
        if (i != 0) {
            return i;
        }
        RenderableView renderableView = this.mCaller;
        if (renderableView != null) {
            return renderableView.getCurrentColor();
        }
        ViewParent parent = getParent();
        if (parent instanceof VirtualView) {
            return ((RenderableView) parent).getCurrentColor();
        }
        if (parent instanceof SvgView) {
            return ((SvgView) parent).mCurrentColor;
        }
        return 0;
    }

    public Rect getHitSlopRect() {
        if (this.mPointerEvents == z75.z) {
            return new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        return null;
    }

    @Override // com.horcrux.svg.VirtualView
    public abstract Path getPath(Canvas canvas, Paint paint);

    public Region getRegion(Path path, RectF rectF) {
        Region region = new Region();
        region.setPath(path, new Region((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
        return region;
    }

    @Override // com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        Region region;
        Region region2;
        if (this.mPath == null || !this.mInvertible || this.mPointerEvents == z75.y) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int iRound = Math.round(fArr2[0]);
        int iRound2 = Math.round(fArr2[1]);
        initBounds();
        Region region3 = this.mRegion;
        if ((region3 != null && region3.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && (region.contains(iRound, iRound2) || ((region2 = this.mMarkerRegion) != null && region2.contains(iRound, iRound2))))) {
            if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                return getId();
            }
            return -1;
        }
        return -1;
    }

    public void initBounds() {
        if (this.mRegion == null && this.mFillPath != null) {
            RectF rectF = new RectF();
            this.mFillBounds = rectF;
            this.mFillPath.computeBounds(rectF, true);
            this.mRegion = getRegion(this.mFillPath, this.mFillBounds);
        }
        if (this.mRegion == null && this.mPath != null) {
            RectF rectF2 = new RectF();
            this.mFillBounds = rectF2;
            this.mPath.computeBounds(rectF2, true);
            this.mRegion = getRegion(this.mPath, this.mFillBounds);
        }
        if (this.mStrokeRegion == null && this.mStrokePath != null) {
            RectF rectF3 = new RectF();
            this.mStrokeBounds = rectF3;
            this.mStrokePath.computeBounds(rectF3, true);
            this.mStrokeRegion = getRegion(this.mStrokePath, this.mStrokeBounds);
        }
        if (this.mMarkerRegion == null && this.mMarkerPath != null) {
            RectF rectF4 = new RectF();
            this.mMarkerBounds = rectF4;
            this.mMarkerPath.computeBounds(rectF4, true);
            this.mMarkerRegion = getRegion(this.mMarkerPath, this.mMarkerBounds);
        }
        Path clipPath = getClipPath();
        if (clipPath == null || this.mClipRegionPath == clipPath) {
            return;
        }
        this.mClipRegionPath = clipPath;
        RectF rectF5 = new RectF();
        this.mClipBounds = rectF5;
        clipPath.computeBounds(rectF5, true);
        this.mClipRegion = getRegion(clipPath, this.mClipBounds);
    }

    public void mergeProperties(RenderableView renderableView) {
        this.mCaller = renderableView;
        ArrayList<String> attributeList = renderableView.getAttributeList();
        if (attributeList == null || attributeList.size() == 0) {
            return;
        }
        this.mOriginProperties = new ArrayList<>();
        this.mAttributeList = this.mPropList == null ? new ArrayList<>() : new ArrayList<>(this.mPropList);
        int size = attributeList.size();
        for (int i = 0; i < size; i++) {
            try {
                String str = attributeList.get(i);
                Field field = getClass().getField(str);
                Object obj = field.get(renderableView);
                this.mOriginProperties.add(field.get(this));
                if (!hasOwnProperty(str)) {
                    this.mAttributeList.add(str);
                    field.set(this, obj);
                }
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        this.mLastMergedList = attributeList;
    }

    public void onReceiveNativeEvent() {
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), SvgOnLayoutEvent.EVENT_NAME, Arguments.createMap());
    }

    @Override // com.horcrux.svg.VirtualView
    public void render(Canvas canvas, Paint paint, float f) {
        RectF rectF;
        RectF rectF2 = null;
        m mVar = this.mMask != null ? (m) getSvgView().getDefinedMask(this.mMask) : null;
        e eVar = this.mFilter != null ? (e) getSvgView().getDefinedFilter(this.mFilter) : null;
        if (mVar == null && eVar == null) {
            draw(canvas, paint, f);
            return;
        }
        if (eVar != null) {
            Paint paint2 = new Paint(2);
            canvas.saveLayer(null, paint2);
            Bitmap currentBitmap = getSvgView().getCurrentBitmap();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            canvas2.setMatrix(canvas.getMatrix());
            draw(canvas2, paint, f);
            initBounds();
            RectF clientRect = getClientRect();
            if ((this instanceof i) && clientRect == null) {
                return;
            }
            HashMap map = eVar.x;
            map.clear();
            map.put("SourceGraphic", bitmapCreateBitmap);
            map.put("SourceAlpha", FilterUtils.applySourceAlphaFilter(bitmapCreateBitmap));
            map.put("BackgroundImage", currentBitmap);
            map.put("BackgroundAlpha", FilterUtils.applySourceAlphaFilter(currentBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), bitmapCreateBitmap.getConfig());
            Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
            Rect cropRect = eVar.A.getCropRect(eVar, eVar.y, clientRect);
            int i = 0;
            int i2 = 0;
            while (i2 < eVar.getChildCount()) {
                View childAt = eVar.getChildAt(i2);
                if (childAt instanceof o82) {
                    o82 o82Var = (o82) childAt;
                    bitmapCreateBitmap2.eraseColor(i);
                    FilterRegion filterRegion = o82Var.y;
                    t82 t82Var = eVar.z;
                    Rect cropRect2 = filterRegion.getCropRect(o82Var, t82Var, t82Var == t82.z ? new RectF(cropRect) : clientRect);
                    canvas3.drawBitmap(o82Var.i(map, bitmapCreateBitmap), cropRect2, cropRect2, (Paint) null);
                    Bitmap bitmapCopy = bitmapCreateBitmap2.copy(Bitmap.Config.ARGB_8888, true);
                    String str = o82Var.x;
                    if (str != null) {
                        map.put(str, bitmapCopy);
                    }
                    bitmapCreateBitmap = bitmapCopy;
                } else {
                    Log.e("RNSVG", "Invalid `Filter` child: Filter children can only be `Fe...` components");
                }
                i2++;
                eVar = eVar;
                i = 0;
            }
            bitmapCreateBitmap2.eraseColor(i);
            rectF2 = null;
            canvas3.drawBitmap(bitmapCreateBitmap, cropRect, cropRect, (Paint) null);
            int iSave = canvas.save();
            canvas.setMatrix(null);
            canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint2);
            canvas.restoreToCount(iSave);
        } else {
            canvas.saveLayer(null, new Paint());
            draw(canvas, paint, f);
        }
        if (mVar != null) {
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.saveLayer(rectF2, paint3);
            if (mVar.H == 1) {
                Paint paint4 = new Paint();
                paint4.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2125f, 0.7154f, 0.0721f, 0.0f, 0.0f})));
                canvas.saveLayer(null, paint4);
            } else {
                canvas.saveLayer(null, paint);
            }
            if (mVar.G == 2) {
                float fRelativeOnWidth = (float) relativeOnWidth(mVar.C);
                float fRelativeOnHeight = (float) relativeOnHeight(mVar.D);
                rectF = new RectF(fRelativeOnWidth, fRelativeOnHeight, ((float) relativeOnWidth(mVar.E)) + fRelativeOnWidth, ((float) relativeOnHeight(mVar.F)) + fRelativeOnHeight);
            } else {
                RectF clientRect2 = getClientRect();
                if ((this instanceof i) && clientRect2 == null) {
                    return;
                }
                this.mInvCTM.mapRect(clientRect2);
                float fRelativeOnFraction = (float) relativeOnFraction(mVar.C, clientRect2.width());
                float fRelativeOnFraction2 = (float) relativeOnFraction(mVar.D, clientRect2.height());
                float fRelativeOnFraction3 = (float) relativeOnFraction(mVar.E, clientRect2.width());
                float fRelativeOnFraction4 = (float) relativeOnFraction(mVar.F, clientRect2.height());
                float f2 = clientRect2.left + fRelativeOnFraction;
                float f3 = clientRect2.top + fRelativeOnFraction2;
                rectF = new RectF(f2, f3, fRelativeOnFraction3 + f2, fRelativeOnFraction4 + f3);
            }
            canvas.clipRect(rectF);
            mVar.draw(canvas, paint, 1.0f);
            canvas.restore();
            canvas.saveLayer(null, paint3);
            canvas.clipRect(rectF);
            mVar.draw(canvas, paint, 1.0f);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:34:0x00fc */
    public void renderMarkers(Canvas canvas, Paint paint, float f) {
        char c;
        int i;
        int i2;
        l lVar;
        char c2;
        u75 u75Var;
        int i3;
        u75 u75VarC;
        u75 u75VarC2;
        u75 u75VarC3;
        u75 u75VarC4;
        u75 u75Var2;
        u75 u75VarC5;
        long j;
        l lVar2 = (l) getSvgView().getDefinedMarker(this.mMarkerStart);
        l lVar3 = (l) getSvgView().getDefinedMarker(this.mMarkerMid);
        l lVar4 = (l) getSvgView().getDefinedMarker(this.mMarkerEnd);
        ArrayList<r15> arrayList = this.elements;
        if (arrayList != null) {
            if (lVar2 == null && lVar3 == null && lVar4 == null) {
                return;
            }
            contextElement = this;
            tk5.d = new ArrayList();
            char c3 = 0;
            tk5.e = 0;
            tk5.f = new u75(0.0d, 0.0d);
            tk5.g = new u75(0.0d, 0.0d);
            Iterator<r15> it = arrayList.iterator();
            while (true) {
                c = 4;
                if (!it.hasNext()) {
                    break;
                }
                r15 next = it.next();
                char c4 = c3;
                u75[] u75VarArr = next.b;
                u75 u75Var3 = null;
                int i4 = next.a;
                int iY = bv0.y(i4);
                if (iY != 0) {
                    if (iY == 1) {
                        u75 u75Var4 = u75VarArr[1];
                        u75 u75Var5 = tk5.f;
                        u75 u75Var6 = u75VarArr[c4];
                        u75 u75VarC6 = tk5.c(u75Var6, u75Var5);
                        u75 u75VarC7 = tk5.c(u75Var4, u75Var6);
                        if (tk5.b(u75VarC6)) {
                            u75VarC6 = u75VarC7;
                        } else if (tk5.b(u75VarC7)) {
                            u75VarC7 = u75VarC6;
                        }
                        u75 u75Var7 = u75VarC6;
                        u75VarC4 = u75VarC7;
                        u75Var2 = u75Var4;
                        u75VarC5 = u75Var7;
                    } else if (iY == 2 || iY == 3) {
                        u75Var2 = u75VarArr[c4];
                        u75VarC5 = tk5.c(u75Var2, tk5.f);
                        u75VarC4 = tk5.c(u75Var2, tk5.f);
                    } else if (iY != 4) {
                        i3 = 2;
                        u75Var = null;
                        u75VarC = null;
                        u75Var2 = u75Var;
                        u75VarC4 = u75VarC;
                        u75VarC5 = u75Var3;
                    } else {
                        u75Var2 = tk5.g;
                        u75VarC5 = tk5.c(u75Var2, tk5.f);
                        u75VarC4 = tk5.c(u75Var2, tk5.f);
                    }
                    i3 = 2;
                } else {
                    u75Var = u75VarArr[2];
                    u75 u75VarC8 = tk5.c(u75VarArr[c4], tk5.f);
                    i3 = 2;
                    u75VarC = tk5.c(u75VarArr[2], u75VarArr[1]);
                    if (tk5.b(u75VarC8)) {
                        u75 u75Var8 = u75VarArr[c4];
                        u75 u75Var9 = u75VarArr[1];
                        u75 u75Var10 = u75VarArr[2];
                        u75VarC2 = tk5.c(u75Var9, u75Var8);
                        u75VarC3 = tk5.c(u75Var10, u75Var9);
                        if (tk5.b(u75VarC2)) {
                            u75VarC2 = u75VarC3;
                        } else if (tk5.b(u75VarC3)) {
                            u75VarC3 = u75VarC2;
                        }
                    } else if (tk5.b(u75VarC)) {
                        u75 u75Var11 = tk5.f;
                        u75 u75Var12 = u75VarArr[c4];
                        u75 u75Var13 = u75VarArr[1];
                        u75VarC2 = tk5.c(u75Var12, u75Var11);
                        u75VarC3 = tk5.c(u75Var13, u75Var12);
                        if (tk5.b(u75VarC2)) {
                            u75VarC2 = u75VarC3;
                        } else if (tk5.b(u75VarC3)) {
                            u75VarC3 = u75VarC2;
                        }
                    } else {
                        u75Var3 = u75VarC8;
                        u75Var2 = u75Var;
                        u75VarC4 = u75VarC;
                        u75VarC5 = u75Var3;
                    }
                    u75 u75Var14 = u75VarC2;
                    u75VarC4 = u75VarC3;
                    u75Var2 = u75Var;
                    u75VarC5 = u75Var14;
                }
                tk5.i = u75VarC5;
                int i5 = tk5.e;
                if (i5 > 0) {
                    int i6 = i5 == 1 ? 1 : i3;
                    tk5.d.add(new tk5(i6, tk5.f, tk5.a(i6)));
                }
                tk5.h = u75VarC4;
                tk5.f = u75Var2;
                if (i4 == 3) {
                    tk5.g = next.b[c4];
                } else {
                    if (i4 == 5) {
                        j = 0;
                        tk5.g = new u75(0.0d, 0.0d);
                    }
                    tk5.e++;
                    c3 = c4;
                    lVar2 = lVar2;
                }
                j = 0;
                tk5.e++;
                c3 = c4;
                lVar2 = lVar2;
            }
            l lVar5 = lVar2;
            char c5 = c3;
            int i7 = 1;
            int i8 = 2;
            tk5.d.add(new tk5(3, tk5.f, tk5.a(3)));
            ArrayList arrayList2 = tk5.d;
            ua6 ua6Var = this.strokeWidth;
            float fRelativeOnOther = (float) (ua6Var != null ? relativeOnOther(ua6Var) : 1.0d);
            this.mMarkerPath = new Path();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                tk5 tk5Var = (tk5) it2.next();
                int iY2 = bv0.y(tk5Var.a);
                if (iY2 != 0) {
                    i2 = i7;
                    if (iY2 != i2) {
                        i = i8;
                        lVar = iY2 != i ? null : lVar4;
                    } else {
                        i = i8;
                        lVar = lVar3;
                    }
                } else {
                    i = i8;
                    i2 = i7;
                    lVar = lVar5;
                }
                if (lVar == null) {
                    i7 = i2;
                    i8 = i;
                } else {
                    Matrix matrix = lVar.O;
                    int iSaveAndSetupCanvas = lVar.saveAndSetupCanvas(canvas, lVar.mCTM);
                    matrix.reset();
                    u75 u75Var15 = tk5Var.b;
                    matrix.setTranslate((float) u75Var15.a, (float) u75Var15.b);
                    double d = "auto".equals(lVar.H) ? -1.0d : Double.parseDouble(lVar.H);
                    if (d == -1.0d) {
                        d = tk5Var.c;
                    }
                    matrix.preRotate(((float) d) + 180.0f);
                    if ("strokeWidth".equals(lVar.G)) {
                        float f2 = fRelativeOnOther / lVar.mScale;
                        matrix.preScale(f2, f2);
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, (float) lVar.relativeOnWidth(lVar.E), (float) lVar.relativeOnHeight(lVar.F));
                    if (lVar.M != null) {
                        float f3 = lVar.I;
                        float f4 = lVar.mScale;
                        c2 = c;
                        float f5 = lVar.J;
                        float[] fArr = new float[9];
                        a51.m(new RectF(f3 * f4, f5 * f4, (f3 + lVar.K) * f4, (f5 + lVar.L) * f4), rectF, lVar.M, lVar.N).getValues(fArr);
                        matrix.preScale(fArr[c5], fArr[c2]);
                    } else {
                        c2 = c;
                    }
                    matrix.preTranslate((float) (-lVar.relativeOnWidth(lVar.C)), (float) (-lVar.relativeOnHeight(lVar.D)));
                    canvas.concat(matrix);
                    lVar.i(canvas, paint, f);
                    lVar.restoreCanvas(canvas, iSaveAndSetupCanvas);
                    this.mMarkerPath.addPath(lVar.getPath(canvas, paint), matrix);
                    c = c2;
                    it2 = it2;
                    lVar3 = lVar3;
                    i8 = 2;
                    i7 = 1;
                }
            }
            contextElement = null;
        }
    }

    public void resetProperties() {
        ArrayList<String> arrayList = this.mLastMergedList;
        if (arrayList == null || this.mOriginProperties == null) {
            return;
        }
        try {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                getClass().getField(this.mLastMergedList.get(size)).set(this, this.mOriginProperties.get(size));
            }
            this.mLastMergedList = null;
            this.mOriginProperties = null;
            this.mAttributeList = this.mPropList;
            this.mCaller = null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public void setCurrentColor(Integer num) {
        this.mCurrentColor = num != null ? num.intValue() : 0;
        invalidate();
        clearChildCache();
    }

    public void setFill(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.fill = null;
            invalidate();
            return;
        }
        ReadableType type = dynamic.getType();
        if (type.equals(ReadableType.Map)) {
            setFill(dynamic.asMap());
            return;
        }
        int i = 0;
        if (type.equals(ReadableType.Number)) {
            this.fill = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(dynamic.asInt())});
        } else if (type.equals(ReadableType.Array)) {
            this.fill = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double d = Double.parseDouble(matcher.group());
                int i2 = i + 1;
                if (i < 3) {
                    d /= 255.0d;
                }
                javaOnlyArray.pushDouble(d);
                i = i2;
            }
            this.fill = javaOnlyArray;
        }
        invalidate();
    }

    public void setFillOpacity(float f) {
        this.fillOpacity = f;
        invalidate();
    }

    public void setFillRule(int i) {
        if (i == 0) {
            this.fillRule = Path.FillType.EVEN_ODD;
        } else if (i != 1) {
            jf4.p(bv0.g("fillRule ", i, " unrecognized"));
            return;
        }
        invalidate();
    }

    public void setFilter(String str) {
        this.mFilter = str;
        invalidate();
    }

    @Override // android.view.View
    public void setId(int i) {
        super.setId(i);
        VirtualViewManager.setRenderableView(i, this);
    }

    public void setPropList(ReadableArray readableArray) {
        if (readableArray != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.mAttributeList = arrayList;
            this.mPropList = arrayList;
            for (int i = 0; i < readableArray.size(); i++) {
                this.mPropList.add(readableArray.getString(i));
            }
        }
        invalidate();
    }

    public void setStroke(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.stroke = null;
            invalidate();
            return;
        }
        if (dynamic.getType().equals(ReadableType.Map)) {
            setStroke(dynamic.asMap());
            return;
        }
        ReadableType type = dynamic.getType();
        int i = 0;
        if (type.equals(ReadableType.Number)) {
            this.stroke = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(dynamic.asInt())});
        } else if (type.equals(ReadableType.Array)) {
            this.stroke = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double d = Double.parseDouble(matcher.group());
                int i2 = i + 1;
                if (i < 3) {
                    d /= 255.0d;
                }
                javaOnlyArray.pushDouble(d);
                i = i2;
            }
            this.stroke = javaOnlyArray;
        }
        invalidate();
    }

    public void setStrokeDasharray(Dynamic dynamic) {
        ArrayList arrayListA = ua6.a(dynamic);
        if (arrayListA != null) {
            if (arrayListA.size() % 2 == 1) {
                arrayListA.addAll(arrayListA);
            }
            this.strokeDasharray = (ua6[]) arrayListA.toArray(new ua6[0]);
        } else {
            this.strokeDasharray = null;
        }
        invalidate();
    }

    public void setStrokeDashoffset(float f) {
        this.strokeDashoffset = f * this.mScale;
        invalidate();
    }

    public void setStrokeLinecap(int i) {
        if (i == 0) {
            this.strokeLinecap = Paint.Cap.BUTT;
        } else if (i == 1) {
            this.strokeLinecap = Paint.Cap.ROUND;
        } else {
            if (i != 2) {
                jf4.p(bv0.g("strokeLinecap ", i, " unrecognized"));
                return;
            }
            this.strokeLinecap = Paint.Cap.SQUARE;
        }
        invalidate();
    }

    public void setStrokeLinejoin(int i) {
        if (i == 0) {
            this.strokeLinejoin = Paint.Join.MITER;
        } else if (i == 1) {
            this.strokeLinejoin = Paint.Join.ROUND;
        } else {
            if (i != 2) {
                jf4.p(bv0.g("strokeLinejoin ", i, " unrecognized"));
                return;
            }
            this.strokeLinejoin = Paint.Join.BEVEL;
        }
        invalidate();
    }

    public void setStrokeMiterlimit(float f) {
        this.strokeMiterlimit = f;
        invalidate();
    }

    public void setStrokeOpacity(float f) {
        this.strokeOpacity = f;
        invalidate();
    }

    public void setStrokeWidth(Dynamic dynamic) {
        this.strokeWidth = dynamic.isNull() ? new ua6(1.0d) : ua6.b(dynamic);
        invalidate();
    }

    public void setVectorEffect(int i) {
        this.vectorEffect = i;
        invalidate();
    }

    public boolean setupFillPaint(Paint paint, float f) {
        ReadableArray readableArray = this.fill;
        if (readableArray == null || readableArray.size() <= 0) {
            return false;
        }
        paint.reset();
        paint.setFlags(385);
        paint.setStyle(Paint.Style.FILL);
        setupPaint(paint, f, this.fill);
        return true;
    }

    public boolean setupStrokePaint(Paint paint, float f) {
        ReadableArray readableArray;
        paint.reset();
        double dRelativeOnOther = relativeOnOther(this.strokeWidth);
        if (dRelativeOnOther == 0.0d || (readableArray = this.stroke) == null || readableArray.size() == 0) {
            return false;
        }
        paint.setFlags(385);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.strokeLinecap);
        paint.setStrokeJoin(this.strokeLinejoin);
        paint.setStrokeMiter(this.strokeMiterlimit * this.mScale);
        paint.setStrokeWidth((float) dRelativeOnOther);
        setupPaint(paint, f, this.stroke);
        ua6[] ua6VarArr = this.strokeDasharray;
        if (ua6VarArr == null) {
            return true;
        }
        int length = ua6VarArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) relativeOnOther(this.strokeDasharray[i]);
        }
        paint.setPathEffect(new DashPathEffect(fArr, this.strokeDashoffset));
        return true;
    }

    public void setFill(ReadableMap readableMap) {
        if (readableMap == null) {
            this.fill = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.fill = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(readableMap.getInt("payload"))});
            } else if (type.equals(ReadableType.Map)) {
                this.fill = JavaOnlyArray.of(new Object[]{0, readableMap.getMap("payload")});
            }
        } else if (i == 1) {
            this.fill = JavaOnlyArray.of(new Object[]{1, readableMap.getString("brushRef")});
        } else {
            this.fill = JavaOnlyArray.of(new Object[]{Integer.valueOf(i)});
        }
        invalidate();
    }

    public void setStroke(ReadableMap readableMap) {
        if (readableMap == null) {
            this.stroke = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.stroke = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(readableMap.getInt("payload"))});
            } else if (type.equals(ReadableType.Map)) {
                this.stroke = JavaOnlyArray.of(new Object[]{0, readableMap.getMap("payload")});
            }
        } else if (i == 1) {
            this.stroke = JavaOnlyArray.of(new Object[]{1, readableMap.getString("brushRef")});
        } else {
            this.stroke = JavaOnlyArray.of(new Object[]{Integer.valueOf(i)});
        }
        invalidate();
    }
}
