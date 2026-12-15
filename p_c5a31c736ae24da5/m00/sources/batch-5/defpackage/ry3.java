package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.testranker.android.R;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ry3 extends yf {
    public static final ny3 N = new ny3();
    public final qy3 A;
    public final qy3 B;
    public sz3 C;
    public int D;
    public final oz3 E;
    public String F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final HashSet K;
    public final HashSet L;
    public xz3 M;

    public ry3(z97 z97Var) {
        String string;
        super(z97Var);
        this.A = new qy3(this, 1);
        this.B = new qy3(this, 0);
        this.D = 0;
        oz3 oz3Var = new oz3();
        this.E = oz3Var;
        this.H = false;
        this.I = false;
        this.J = true;
        HashSet hashSet = new HashSet();
        this.K = hashSet;
        this.L = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, ei5.a, R.attr.lottieAnimationViewStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(21);
        if (zHasValue && zHasValue2) {
            p70.s("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            throw null;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.I = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            oz3Var.y.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(19)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(19, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(18, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(6, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(5, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(13));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(15);
        float f = typedArrayObtainStyledAttributes.getFloat(15, 0.0f);
        if (zHasValue4) {
            hashSet.add(py3.y);
        }
        oz3Var.w(f);
        d(typedArrayObtainStyledAttributes.getBoolean(9, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            oz3Var.a(new xk3(new String[]{"**"}), uz3.I, new s58(new sp6(lq7.y(getContext(), typedArrayObtainStyledAttributes.getResourceId(7, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            int i = typedArrayObtainStyledAttributes.getInt(17, 0);
            setRenderMode(k16.values()[i >= k16.values().length ? 0 : i]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(2, 0);
            setAsyncUpdates(xm.values()[i2 >= k16.values().length ? 0 : i2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(12, false));
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setCompositionTask(xz3 xz3Var) {
        vz3 vz3Var = xz3Var.d;
        oz3 oz3Var = this.E;
        if (vz3Var != null && oz3Var == getDrawable() && oz3Var.x == vz3Var.a) {
            return;
        }
        this.K.add(py3.x);
        this.E.d();
        c();
        xz3Var.b(this.A);
        xz3Var.a(this.B);
        this.M = xz3Var;
    }

    public final void c() {
        xz3 xz3Var = this.M;
        if (xz3Var != null) {
            qy3 qy3Var = this.A;
            synchronized (xz3Var) {
                xz3Var.a.remove(qy3Var);
            }
            xz3 xz3Var2 = this.M;
            qy3 qy3Var2 = this.B;
            synchronized (xz3Var2) {
                xz3Var2.b.remove(qy3Var2);
            }
        }
    }

    public final void d(boolean z) {
        oz3 oz3Var = this.E;
        HashSet hashSet = (HashSet) oz3Var.K.x;
        pz3 pz3Var = pz3.x;
        boolean zAdd = z ? hashSet.add(pz3Var) : hashSet.remove(pz3Var);
        if (oz3Var.x == null || !zAdd) {
            return;
        }
        oz3Var.c();
    }

    public final void e() {
        this.K.add(py3.C);
        this.E.m();
    }

    public final void f(InputStream inputStream, String str) {
        setCompositionTask(ez3.a(str, new k60(inputStream, 5, str), new lt1(16, inputStream)));
    }

    public final void g(ZipInputStream zipInputStream, String str) {
        setCompositionTask(ez3.a(str, new k60(zipInputStream, 6, str), new lt1(17, zipInputStream)));
    }

    public xm getAsyncUpdates() {
        xm xmVar = this.E.k0;
        return xmVar != null ? xmVar : xm.x;
    }

    public boolean getAsyncUpdatesEnabled() {
        xm xmVar = this.E.k0;
        if (xmVar == null) {
            xmVar = xm.x;
        }
        return xmVar == xm.y;
    }

    public boolean getClipTextToBoundingBox() {
        return this.E.T;
    }

    public boolean getClipToCompositionBounds() {
        return this.E.M;
    }

    public zy3 getComposition() {
        Drawable drawable = getDrawable();
        oz3 oz3Var = this.E;
        if (drawable == oz3Var) {
            return oz3Var.x;
        }
        return null;
    }

    public long getDuration() {
        zy3 composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.E.y.E;
    }

    public String getImageAssetsFolder() {
        return this.E.E;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.E.L;
    }

    public float getMaxFrame() {
        return this.E.y.b();
    }

    public float getMinFrame() {
        return this.E.y.c();
    }

    public k25 getPerformanceTracker() {
        zy3 zy3Var = this.E.x;
        if (zy3Var != null) {
            return zy3Var.a;
        }
        return null;
    }

    public float getProgress() {
        return this.E.y.a();
    }

    public k16 getRenderMode() {
        return this.E.V ? k16.z : k16.y;
    }

    public int getRepeatCount() {
        return this.E.y.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.E.y.getRepeatMode();
    }

    public float getSpeed() {
        return this.E.y.A;
    }

    public final void h(String str, String str2) {
        setCompositionTask(ez3.a(str2, new bz3(getContext(), str, str2, 0), null));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof oz3) {
            boolean z = ((oz3) drawable).V;
            k16 k16Var = k16.z;
            if ((z ? k16Var : k16.y) == k16Var) {
                this.E.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        oz3 oz3Var = this.E;
        if (drawable2 == oz3Var) {
            super.invalidateDrawable(oz3Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.I) {
            return;
        }
        this.E.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof oy3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        oy3 oy3Var = (oy3) parcelable;
        super.onRestoreInstanceState(oy3Var.getSuperState());
        this.F = oy3Var.x;
        HashSet hashSet = this.K;
        py3 py3Var = py3.x;
        if (!hashSet.contains(py3Var) && !TextUtils.isEmpty(this.F)) {
            setAnimation(this.F);
        }
        this.G = oy3Var.y;
        if (!hashSet.contains(py3Var) && (i = this.G) != 0) {
            setAnimation(i);
        }
        if (!hashSet.contains(py3.y)) {
            this.E.w(oy3Var.z);
        }
        if (!hashSet.contains(py3.C) && oy3Var.A) {
            e();
        }
        if (!hashSet.contains(py3.B)) {
            setImageAssetsFolder(oy3Var.B);
        }
        if (!hashSet.contains(py3.z)) {
            setRepeatMode(oy3Var.C);
        }
        if (hashSet.contains(py3.A)) {
            return;
        }
        setRepeatCount(oy3Var.D);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        oy3 oy3Var = new oy3(super.onSaveInstanceState());
        oy3Var.x = this.F;
        oy3Var.y = this.G;
        oz3 oz3Var = this.E;
        zz3 zz3Var = oz3Var.y;
        zz3 zz3Var2 = oz3Var.y;
        oy3Var.z = zz3Var.a();
        if (oz3Var.isVisible()) {
            z = zz3Var2.J;
        } else {
            int i = oz3Var.q0;
            z = i == 2 || i == 3;
        }
        oy3Var.A = z;
        oy3Var.B = oz3Var.E;
        oy3Var.C = zz3Var2.getRepeatMode();
        oy3Var.D = zz3Var2.getRepeatCount();
        return oy3Var;
    }

    public void setAnimation(int i) {
        xz3 xz3VarA;
        this.G = i;
        this.F = null;
        if (isInEditMode()) {
            xz3VarA = new xz3(new vy2(i, 1, this), true);
        } else if (this.J) {
            Context context = getContext();
            String strK = ez3.k(context, i);
            xz3VarA = ez3.a(strK, new dz3(new WeakReference(context), context.getApplicationContext(), i, strK), null);
        } else {
            Context context2 = getContext();
            HashMap map = ez3.a;
            xz3VarA = ez3.a(null, new dz3(new WeakReference(context2), context2.getApplicationContext(), i, null), null);
        }
        setCompositionTask(xz3VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        f(new ByteArrayInputStream(str.getBytes()), null);
    }

    public void setAnimationFromUrl(String str) {
        xz3 xz3VarA;
        if (this.J) {
            Context context = getContext();
            HashMap map = ez3.a;
            String strI = dr0.i("url_", str);
            xz3VarA = ez3.a(strI, new bz3(context, str, strI, 0), null);
        } else {
            xz3VarA = ez3.a(null, new bz3(getContext(), str, null, 0), null);
        }
        setCompositionTask(xz3VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.E.R = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.E.S = z;
    }

    public void setAsyncUpdates(xm xmVar) {
        this.E.k0 = xmVar;
    }

    public void setCacheComposition(boolean z) {
        this.J = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        oz3 oz3Var = this.E;
        if (z != oz3Var.T) {
            oz3Var.T = z;
            oz3Var.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        oz3 oz3Var = this.E;
        if (z != oz3Var.M) {
            oz3Var.M = z;
            qo0 qo0Var = oz3Var.N;
            if (qo0Var != null) {
                qo0Var.L = z;
            }
            oz3Var.invalidateSelf();
        }
    }

    public void setComposition(zy3 zy3Var) {
        oz3 oz3Var = this.E;
        oz3Var.setCallback(this);
        boolean z = true;
        this.H = true;
        ArrayList arrayList = oz3Var.C;
        zz3 zz3Var = oz3Var.y;
        if (oz3Var.x == zy3Var) {
            z = false;
        } else {
            oz3Var.j0 = true;
            oz3Var.d();
            oz3Var.x = zy3Var;
            oz3Var.c();
            boolean z2 = zz3Var.I == null;
            zz3Var.I = zy3Var;
            if (z2) {
                zz3Var.j(Math.max(zz3Var.G, zy3Var.l), Math.min(zz3Var.H, zy3Var.m));
            } else {
                zz3Var.j((int) zy3Var.l, (int) zy3Var.m);
            }
            float f = zz3Var.E;
            zz3Var.E = 0.0f;
            zz3Var.D = 0.0f;
            zz3Var.h((int) f);
            zz3Var.f();
            oz3Var.w(zz3Var.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                nz3 nz3Var = (nz3) it.next();
                if (nz3Var != null) {
                    nz3Var.run();
                }
                it.remove();
            }
            arrayList.clear();
            zy3Var.a.a = oz3Var.P;
            oz3Var.e();
            Drawable.Callback callback = oz3Var.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(oz3Var);
            }
        }
        if (this.I) {
            oz3Var.m();
        }
        this.H = false;
        if (getDrawable() != oz3Var || z) {
            if (!z) {
                boolean zJ = oz3Var.j();
                setImageDrawable(null);
                setImageDrawable(oz3Var);
                if (zJ) {
                    oz3Var.o();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.L.iterator();
            while (it2.hasNext()) {
                LottieAnimationViewManager.b(((ty3) it2.next()).a, zy3Var);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        oz3 oz3Var = this.E;
        oz3Var.H = str;
        sa6 sa6VarI = oz3Var.i();
        if (sa6VarI != null) {
            sa6VarI.D = str;
        }
    }

    public void setFailureListener(sz3 sz3Var) {
        this.C = sz3Var;
    }

    public void setFallbackResource(int i) {
        this.D = i;
    }

    public void setFontAssetDelegate(nc2 nc2Var) {
        oz3 oz3Var = this.E;
        oz3Var.I = nc2Var;
        sa6 sa6Var = oz3Var.F;
        if (sa6Var != null) {
            sa6Var.C = nc2Var;
        }
    }

    public void setFontMap(Map<String, Typeface> map) {
        oz3 oz3Var = this.E;
        if (map == oz3Var.G) {
            return;
        }
        oz3Var.G = map;
        oz3Var.invalidateSelf();
    }

    public void setFrame(int i) {
        this.E.p(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.E.A = z;
    }

    public void setImageAssetDelegate(ez2 ez2Var) {
        n21 n21Var = this.E.D;
    }

    public void setImageAssetsFolder(String str) {
        this.E.E = str;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.G = 0;
        this.F = null;
        c();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.G = 0;
        this.F = null;
        c();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.G = 0;
        this.F = null;
        c();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.E.L = z;
    }

    public void setMaxFrame(int i) {
        this.E.q(i);
    }

    public void setMaxProgress(float f) {
        oz3 oz3Var = this.E;
        zy3 zy3Var = oz3Var.x;
        if (zy3Var == null) {
            oz3Var.C.add(new kz3(oz3Var, f, 0));
            return;
        }
        zz3 zz3Var = oz3Var.y;
        zz3Var.j(zz3Var.G, le4.f(zy3Var.l, zy3Var.m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.E.t(str);
    }

    public void setMinFrame(int i) {
        this.E.u(i);
    }

    public void setMinProgress(float f) {
        oz3 oz3Var = this.E;
        zy3 zy3Var = oz3Var.x;
        if (zy3Var == null) {
            oz3Var.C.add(new kz3(oz3Var, f, 1));
        } else {
            oz3Var.u((int) le4.f(zy3Var.l, zy3Var.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        oz3 oz3Var = this.E;
        if (oz3Var.Q == z) {
            return;
        }
        oz3Var.Q = z;
        qo0 qo0Var = oz3Var.N;
        if (qo0Var != null) {
            qo0Var.q(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        oz3 oz3Var = this.E;
        oz3Var.P = z;
        zy3 zy3Var = oz3Var.x;
        if (zy3Var != null) {
            zy3Var.a.a = z;
        }
    }

    public void setProgress(float f) {
        this.K.add(py3.y);
        this.E.w(f);
    }

    public void setRenderMode(k16 k16Var) {
        oz3 oz3Var = this.E;
        oz3Var.U = k16Var;
        oz3Var.e();
    }

    public void setRepeatCount(int i) {
        this.K.add(py3.A);
        this.E.y.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.K.add(py3.z);
        this.E.y.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.E.B = z;
    }

    public void setSpeed(float f) {
        this.E.y.A = f;
    }

    public void setTextDelegate(t87 t87Var) {
        this.E.J = t87Var;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.E.y.K = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        oz3 oz3Var;
        if (!this.H && drawable == (oz3Var = this.E) && oz3Var.j()) {
            this.I = false;
            oz3Var.l();
        } else if (!this.H && (drawable instanceof oz3)) {
            oz3 oz3Var2 = (oz3) drawable;
            if (oz3Var2.j()) {
                oz3Var2.l();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.E.r(str);
    }

    public void setMinFrame(String str) {
        this.E.v(str);
    }

    public void setAnimation(String str) {
        xz3 xz3VarA;
        this.F = str;
        this.G = 0;
        if (isInEditMode()) {
            xz3VarA = new xz3(new k60(this, 4, str), true);
        } else if (this.J) {
            Context context = getContext();
            HashMap map = ez3.a;
            String strI = dr0.i("asset_", str);
            xz3VarA = ez3.a(strI, new bz3(context.getApplicationContext(), str, strI, 1), null);
        } else {
            Context context2 = getContext();
            HashMap map2 = ez3.a;
            xz3VarA = ez3.a(null, new bz3(context2.getApplicationContext(), str, null, 1), null);
        }
        setCompositionTask(xz3VarA);
    }
}
