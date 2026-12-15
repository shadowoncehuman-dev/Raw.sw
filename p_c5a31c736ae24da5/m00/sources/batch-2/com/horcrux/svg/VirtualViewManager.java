package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.TransformHelper;
import com.facebook.react.uimanager.ViewGroupManager;
import com.horcrux.svg.VirtualView;
import com.razorpay.rn.RazorpayModuleImpl;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class VirtualViewManager<V extends VirtualView> extends ViewGroupManager<VirtualView> {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = 5.0f;
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    protected final String mClassName;
    protected yw7 mDelegate;
    protected final SVGClass svgClass;
    private static final r34 sMatrixDecompositionContext = new r34();
    private static final double[] sTransformDecompositionArray = new double[16];
    private static final SparseArray<RenderableView> mTagToRenderableView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public enum SVGClass {
        RNSVGGroup,
        RNSVGPath,
        RNSVGText,
        RNSVGTSpan,
        RNSVGTextPath,
        RNSVGImage,
        RNSVGCircle,
        RNSVGEllipse,
        RNSVGLine,
        RNSVGRect,
        RNSVGClipPath,
        RNSVGDefs,
        RNSVGUse,
        RNSVGSymbol,
        RNSVGLinearGradient,
        RNSVGRadialGradient,
        RNSVGPattern,
        RNSVGMask,
        RNSVGFilter,
        RNSVGFeBlend,
        RNSVGFeColorMatrix,
        RNSVGFeComposite,
        RNSVGFeFlood,
        RNSVGFeGaussianBlur,
        RNSVGFeMerge,
        RNSVGFeOffset,
        RNSVGMarker,
        RNSVGForeignObject
    }

    public VirtualViewManager(SVGClass sVGClass) {
        this.svgClass = sVGClass;
        this.mClassName = sVGClass.toString();
    }

    public static RenderableView getRenderableViewByTag(int i) {
        return mTagToRenderableView.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidateSvgView(V v) {
        SvgView svgView = v.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
        if (v instanceof z0) {
            z0 z0Var = (z0) v;
            ViewParent parent = z0Var.getParent();
            while (parent instanceof z0) {
                z0Var = (z0) parent;
                parent = z0Var.getParent();
            }
            z0Var.clearChildCache();
        }
    }

    public static void runWhenViewIsAvailable(int i, Runnable runnable) {
        mTagToRunnable.put(i, runnable);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    public static void setRenderableView(int i, RenderableView renderableView) {
        mTagToRenderableView.put(i, renderableView);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(i);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(i);
        }
    }

    public void addEventEmitters(z97 z97Var, VirtualView virtualView) {
        super.addEventEmitters(z97Var, (View) virtualView);
        virtualView.setOnHierarchyChangeListener(new b1(this));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public oo3 createShadowNodeInstance() {
        return new gz7();
    }

    public VirtualView createViewInstance(z97 z97Var) {
        switch (c1.a[this.svgClass.ordinal()]) {
            case 1:
                return new g(z97Var);
            case 2:
                w15 w15Var = new w15(z97Var);
                q23.j = w15Var.mScale;
                w15Var.x = new Path();
                return w15Var;
            case 3:
                return new a(z97Var);
            case 4:
                return new c(z97Var);
            case 5:
                return new j(z97Var);
            case 6:
                return new p(z97Var);
            case 7:
                return new z0(z97Var);
            case 8:
                return new y0(z97Var);
            case 9:
                return new o97(z97Var);
            case 10:
                return new i(z97Var);
            case 11:
                return new b(z97Var);
            case 12:
                return new vc1(z97Var);
            case 13:
                return new a1(z97Var);
            case 14:
                return new x0(z97Var);
            case 15:
                k kVar = new k(z97Var);
                kVar.C = 1;
                kVar.D = null;
                return kVar;
            case 16:
                o oVar = new o(z97Var);
                oVar.E = 1;
                oVar.F = null;
                return oVar;
            case 17:
                n nVar = new n(z97Var);
                nVar.O = null;
                return nVar;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                m mVar = new m(z97Var);
                mVar.G = 1;
                mVar.H = 1;
                return mVar;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                return new e(z97Var);
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                p22 p22Var = new p22(z97Var);
                ua6 ua6Var = new ua6(0.0d);
                FilterRegion filterRegion = p22Var.y;
                filterRegion.mX = ua6Var;
                filterRegion.mY = new ua6(0.0d);
                filterRegion.mW = new ua6("100%");
                filterRegion.mH = new ua6("100%");
                return p22Var;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                return new q22(z97Var);
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                return new r22(z97Var);
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                d dVar = new d(z97Var);
                dVar.A = 1.0f;
                return dVar;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                return new s22(z97Var);
            case 25:
                return new t22(z97Var);
            case 26:
                return new u22(z97Var);
            case 27:
                l lVar = new l(z97Var);
                lVar.O = new Matrix();
                return lVar;
            case 28:
                f fVar = new f(z97Var);
                fVar.G = new Canvas(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
                return fVar;
            default:
                throw new IllegalStateException("Unexpected type " + this.svgClass.toString());
        }
    }

    public yw7 getDelegate() {
        return this.mDelegate;
    }

    public String getName() {
        return this.mClassName;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public Class<? extends oo3> getShadowNodeClass() {
        return gz7.class;
    }

    public void onAfterUpdateTransaction(VirtualView virtualView) {
        super.onAfterUpdateTransaction((View) virtualView);
        invalidateSvgView(virtualView);
    }

    public void onDropViewInstance(VirtualView virtualView) {
        super.onDropViewInstance((View) virtualView);
        mTagToRenderableView.remove(virtualView.getId());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @ls5(name = "clipPath")
    public void setClipPath(V v, String str) {
        v.setClipPath(str);
    }

    @ls5(name = "clipRule")
    public void setClipRule(V v, int i) {
        v.setClipRule(i);
    }

    @ls5(name = "display")
    public void setDisplay(V v, String str) {
        v.setDisplay(str);
    }

    @ls5(name = "markerEnd")
    public void setMarkerEnd(V v, String str) {
        v.setMarkerEnd(str);
    }

    @ls5(name = "markerMid")
    public void setMarkerMid(V v, String str) {
        v.setMarkerMid(str);
    }

    @ls5(name = "markerStart")
    public void setMarkerStart(V v, String str) {
        v.setMarkerStart(str);
    }

    @ls5(name = "mask")
    public void setMask(V v, String str) {
        v.setMask(str);
    }

    @ls5(name = "matrix")
    public void setMatrix(V v, Dynamic dynamic) {
        v.setMatrix(dynamic);
    }

    @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
    public void setName(V v, String str) {
        v.setName(str);
    }

    @ls5(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(V v, float f) {
        v.setOpacity(f);
    }

    @ls5(name = "pointerEvents")
    public void setPointerEvents(V v, String str) {
        if (str == null) {
            v.setPointerEvents(z75.B);
        } else {
            v.setPointerEvents(z75.valueOf(str.toUpperCase(Locale.US).replace("-", "_")));
        }
    }

    @ls5(name = "responsible")
    public void setResponsible(V v, boolean z) {
        v.setResponsible(z);
    }

    public void setTransform(VirtualView virtualView, ReadableArray readableArray) {
        setTransformProperty(virtualView, readableArray);
        Matrix matrix = virtualView.getMatrix();
        virtualView.mMatrix = matrix;
        virtualView.mInvertible = matrix.invert(virtualView.mInvMatrix);
    }

    public void setTransformProperty(VirtualView virtualView, ReadableArray readableArray) {
        if (readableArray == null) {
            virtualView.setTranslationX(ak4.E(0.0f));
            virtualView.setTranslationY(ak4.E(0.0f));
            virtualView.setRotation(0.0f);
            virtualView.setRotationX(0.0f);
            virtualView.setRotationY(0.0f);
            virtualView.setScaleX(1.0f);
            virtualView.setScaleY(1.0f);
            virtualView.setCameraDistance(0.0f);
            return;
        }
        r34 r34Var = sMatrixDecompositionContext;
        double[] dArr = r34Var.a;
        double[] dArr2 = r34Var.d;
        double[] dArr3 = r34Var.b;
        double[] dArr4 = r34Var.e;
        uo4.f(dArr);
        uo4.f(dArr3);
        uo4.f(r34Var.c);
        uo4.f(dArr2);
        uo4.f(dArr4);
        double[] dArr5 = sTransformDecompositionArray;
        float width = virtualView.getWidth();
        float height = virtualView.getHeight();
        r41 r41Var = TransformHelper.a;
        dArr5.getClass();
        TransformHelper.c(readableArray, dArr5, width, height, null);
        vv.m(dArr5, r34Var);
        virtualView.setTranslationX(ak4.E(sanitizeFloatPropertyValue((float) dArr2[0])));
        virtualView.setTranslationY(ak4.E(sanitizeFloatPropertyValue((float) dArr2[1])));
        virtualView.setRotation(sanitizeFloatPropertyValue((float) dArr4[2]));
        virtualView.setRotationX(sanitizeFloatPropertyValue((float) dArr4[0]));
        virtualView.setRotationY(sanitizeFloatPropertyValue((float) dArr4[1]));
        virtualView.setScaleX(sanitizeFloatPropertyValue((float) dArr3[0]));
        virtualView.setScaleY(sanitizeFloatPropertyValue((float) dArr3[1]));
        double[] dArr6 = r34Var.a;
        if (dArr6.length > 2) {
            float f = (float) dArr6[2];
            if (f == 0.0f) {
                f = 7.8125E-4f;
            }
            float f2 = (-1.0f) / f;
            float f3 = sn2.n().density;
            virtualView.setCameraDistance(f3 * f3 * f2 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        }
    }

    public void setMatrix(V v, ReadableArray readableArray) {
        v.setMatrix(readableArray);
    }

    @ls5(name = "transform")
    public void setTransform(V v, Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.Array) {
            return;
        }
        setTransform((VirtualView) v, dynamic.asArray());
    }
}
