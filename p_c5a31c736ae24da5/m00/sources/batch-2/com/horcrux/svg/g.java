package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g extends RenderableView {
    public Canvas A;
    public final Paint B;
    public ReadableMap x;
    public ro2 y;
    public Bitmap z;

    public g(ReactContext reactContext) {
        super(reactContext);
        this.B = new Paint(1);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        o(canvas);
        clip(canvas, paint);
        i(canvas, paint, f);
        renderMarkers(canvas, paint, f);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        this.mPath = new Path();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (!(childAt instanceof m) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path path2 = virtualView.getPath(canvas, paint);
                if (path2 != null) {
                    this.mPath.addPath(path2, matrix);
                }
            }
        }
        return this.mPath;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        int iReactTagForTouch;
        VirtualView virtualView;
        int iHitTest;
        if (!this.mInvertible) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int iRound = Math.round(fArr2[0]);
        int iRound2 = Math.round(fArr2[1]);
        Path clipPath = getClipPath();
        if (clipPath != null) {
            if (this.mClipRegionPath != clipPath) {
                this.mClipRegionPath = clipPath;
                RectF rectF = new RectF();
                this.mClipBounds = rectF;
                clipPath.computeBounds(rectF, true);
                this.mClipRegion = getRegion(clipPath, this.mClipBounds);
            }
            if (!this.mClipRegion.contains(iRound, iRound2)) {
                return -1;
            }
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt instanceof VirtualView) {
                if (!(childAt instanceof m) && (iHitTest = (virtualView = (VirtualView) childAt).hitTest(fArr2)) != -1) {
                    return (virtualView.isResponsible() || iHitTest != childAt.getId()) ? iHitTest : getId();
                }
            } else if ((childAt instanceof SvgView) && (iReactTagForTouch = ((SvgView) childAt).reactTagForTouch(fArr2[0], fArr2[1])) != childAt.getId()) {
                return iReactTagForTouch;
            }
        }
        return -1;
    }

    public void i(Canvas canvas, Paint paint, float f) {
        n();
        SvgView svgView = getSvgView();
        RectF rectF = new RectF();
        if (this.mOpacity != 1.0f) {
            Bitmap bitmap = this.z;
            if (bitmap == null) {
                this.z = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.A = new Canvas(this.z);
            } else {
                bitmap.recycle();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.z = bitmapCreateBitmap;
                this.A.setBitmap(bitmapCreateBitmap);
            }
            this.A.save();
            this.A.setMatrix(canvas.getMatrix());
        } else {
            this.A = canvas;
        }
        this.elements = new ArrayList<>();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof m) || (childAt instanceof b)) {
                ((RenderableView) childAt).mergeProperties(this);
            } else if (childAt instanceof VirtualView) {
                VirtualView virtualView = (VirtualView) childAt;
                if (!"none".equals(virtualView.mDisplay)) {
                    boolean z = virtualView instanceof RenderableView;
                    if (z) {
                        ((RenderableView) virtualView).mergeProperties(this);
                    }
                    int iSaveAndSetupCanvas = virtualView.saveAndSetupCanvas(this.A, this.mCTM);
                    virtualView.render(this.A, paint, f);
                    RectF clientRect = virtualView.getClientRect();
                    if (clientRect != null) {
                        rectF.union(clientRect);
                    }
                    virtualView.restoreCanvas(this.A, iSaveAndSetupCanvas);
                    if (z) {
                        ((RenderableView) virtualView).resetProperties();
                    }
                    if (virtualView.isResponsible()) {
                        svgView.enableTouchEvents();
                    }
                    ArrayList<r15> arrayList = virtualView.elements;
                    if (arrayList != null) {
                        this.elements.addAll(arrayList);
                    }
                }
            } else if (childAt instanceof SvgView) {
                SvgView svgView2 = (SvgView) childAt;
                if (svgView2.getChildCount() > 0) {
                    View childAt2 = svgView2.getChildAt(0);
                    if (childAt2 instanceof g) {
                        ((g) childAt2).mergeProperties(this);
                    }
                }
                svgView2.drawChildren(canvas);
                if (svgView2.isResponsible()) {
                    svgView.enableTouchEvents();
                }
            }
        }
        if (this.mOpacity != 1.0f) {
            this.A.restore();
            int iSave = canvas.save();
            canvas.setMatrix(null);
            int i2 = (int) (this.mOpacity * 255.0f);
            Paint paint2 = this.B;
            paint2.setAlpha(i2);
            Bitmap bitmap2 = this.z;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
            }
            canvas.restoreToCount(iSave);
        }
        setClientRect(rectF);
        m();
    }

    public final void j(Canvas canvas, Paint paint, float f) {
        super.draw(canvas, paint, f);
    }

    public Path k(Canvas canvas, Paint paint) {
        Region.Op op = Region.Op.UNION;
        Path path = new Path();
        Path.Op opValueOf = Path.Op.valueOf(op.name());
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (!(childAt instanceof m) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path pathK = virtualView instanceof g ? ((g) virtualView).k(canvas, paint) : virtualView.getPath(canvas, paint);
                pathK.transform(matrix);
                path.op(pathK, opValueOf);
            }
        }
        return path;
    }

    public final ro2 l() {
        g textRoot = getTextRoot();
        textRoot.getClass();
        return textRoot.y;
    }

    public void m() {
        ro2 ro2VarL = l();
        ArrayList arrayList = ro2VarL.f;
        ArrayList arrayList2 = ro2VarL.e;
        ArrayList arrayList3 = ro2VarL.d;
        ArrayList arrayList4 = ro2VarL.c;
        ArrayList arrayList5 = ro2VarL.b;
        ArrayList arrayList6 = ro2VarL.a;
        arrayList6.remove(ro2VarL.L);
        ArrayList arrayList7 = ro2VarL.l;
        arrayList7.remove(ro2VarL.L);
        ArrayList arrayList8 = ro2VarL.m;
        arrayList8.remove(ro2VarL.L);
        ArrayList arrayList9 = ro2VarL.n;
        arrayList9.remove(ro2VarL.L);
        ArrayList arrayList10 = ro2VarL.o;
        arrayList10.remove(ro2VarL.L);
        ArrayList arrayList11 = ro2VarL.p;
        arrayList11.remove(ro2VarL.L);
        int i = ro2VarL.L - 1;
        ro2VarL.L = i;
        int i2 = ro2VarL.B;
        int i3 = ro2VarL.C;
        int i4 = ro2VarL.D;
        int i5 = ro2VarL.E;
        int i6 = ro2VarL.F;
        ro2VarL.r = (rc2) arrayList6.get(i);
        ro2VarL.B = ((Integer) arrayList7.get(ro2VarL.L)).intValue();
        ro2VarL.C = ((Integer) arrayList8.get(ro2VarL.L)).intValue();
        ro2VarL.D = ((Integer) arrayList9.get(ro2VarL.L)).intValue();
        ro2VarL.E = ((Integer) arrayList10.get(ro2VarL.L)).intValue();
        ro2VarL.F = ((Integer) arrayList11.get(ro2VarL.L)).intValue();
        if (i2 != ro2VarL.B) {
            arrayList5.remove(i2);
            ro2VarL.w = (ua6[]) arrayList5.get(ro2VarL.B);
            ro2VarL.G = ((Integer) ro2VarL.g.get(ro2VarL.B)).intValue();
        }
        if (i3 != ro2VarL.C) {
            arrayList4.remove(i3);
            ro2VarL.x = (ua6[]) arrayList4.get(ro2VarL.C);
            ro2VarL.H = ((Integer) ro2VarL.h.get(ro2VarL.C)).intValue();
        }
        if (i4 != ro2VarL.D) {
            arrayList3.remove(i4);
            ro2VarL.y = (ua6[]) arrayList3.get(ro2VarL.D);
            ro2VarL.I = ((Integer) ro2VarL.i.get(ro2VarL.D)).intValue();
        }
        if (i5 != ro2VarL.E) {
            arrayList2.remove(i5);
            ro2VarL.z = (ua6[]) arrayList2.get(ro2VarL.E);
            ro2VarL.J = ((Integer) ro2VarL.j.get(ro2VarL.E)).intValue();
        }
        if (i6 != ro2VarL.F) {
            arrayList.remove(i6);
            ro2VarL.A = (double[]) arrayList.get(ro2VarL.F);
            ro2VarL.K = ((Integer) ro2VarL.k.get(ro2VarL.F)).intValue();
        }
    }

    public void n() {
        ro2 ro2VarL = l();
        ro2VarL.f(this, this.x);
        ro2VarL.e();
    }

    public final void o(Canvas canvas) {
        RectF rectF = new RectF(canvas.getClipBounds());
        Matrix matrix = this.mMatrix;
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        this.y = new ro2(this.mScale, rectF.width(), rectF.height());
    }

    @Override // com.horcrux.svg.RenderableView
    public void resetProperties() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof RenderableView) {
                ((RenderableView) childAt).resetProperties();
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineTemplate(this, this.mName);
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof VirtualView) {
                ((VirtualView) childAt).saveDefinition();
            }
        }
    }
}
