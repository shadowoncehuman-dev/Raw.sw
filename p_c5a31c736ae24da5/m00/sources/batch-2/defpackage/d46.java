package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d46 {
    public static d46 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public sa6 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final c46 h = new c46(6);

    public static synchronized d46 c() {
        try {
            if (g == null) {
                g = new d46();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        c46 c46Var = h;
        c46Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c46Var.h(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        if (this.a == null) {
            this.a = new WeakHashMap();
        }
        rt6 rt6Var = (rt6) this.a.get(context);
        if (rt6Var == null) {
            rt6Var = new rt6(0);
            this.a.put(context, rt6Var);
        }
        int i2 = rt6Var.A;
        if (i2 != 0 && i <= rt6Var.y[i2 - 1]) {
            rt6Var.c(i, colorStateList);
            return;
        }
        if (rt6Var.x && i2 >= rt6Var.y.length) {
            eo7.a(rt6Var);
        }
        int i3 = rt6Var.A;
        if (i3 >= rt6Var.y.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            rt6Var.y = Arrays.copyOf(rt6Var.y, i7);
            rt6Var.z = Arrays.copyOf(rt6Var.z, i7);
        }
        rt6Var.y[i3] = i;
        rt6Var.z[i3] = colorStateList;
        rt6Var.A = i3 + 1;
    }

    public final Drawable b(Context context, int i) {
        LayerDrawable layerDrawableC0;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            ky3 ky3Var = (ky3) this.b.get(context);
            layerDrawableC0 = null;
            if (ky3Var == null || (weakReference = (WeakReference) ky3Var.b(j)) == null) {
                drawableNewDrawable = null;
            } else {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iD = u53.d(ky3Var.y, ky3Var.A, j);
                    if (iD >= 0) {
                        Object[] objArr = ky3Var.z;
                        Object obj = objArr[iD];
                        Object obj2 = l70.b;
                        if (obj != obj2) {
                            objArr[iD] = obj2;
                            ky3Var.x = true;
                        }
                    }
                    drawableNewDrawable = null;
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableC0 = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, 2131230777)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableC0 = sa6.c0(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC0 = sa6.c0(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC0 = sa6.c0(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC0 == null) {
            return layerDrawableC0;
        }
        layerDrawableC0.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableC0.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableC0;
                }
                ky3 ky3Var2 = (ky3) this.b.get(context);
                if (ky3Var2 == null) {
                    ky3Var2 = new ky3();
                    this.b.put(context, ky3Var2);
                }
                ky3Var2.e(j, new WeakReference(constantState2));
                return layerDrawableC0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || (!(drawableD instanceof ss7) && !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(context, i);
            if (drawableB == null) {
                drawableB = context.getDrawable(i);
            }
            if (drawableB != null) {
                drawableB = h(context, i, z, drawableB);
            }
            if (drawableB != null) {
                zl1.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        rt6 rt6Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListD0 = null;
        colorStateList = (weakHashMap == null || (rt6Var = (rt6) weakHashMap.get(context)) == null) ? null : (ColorStateList) rt6Var.b(i);
        if (colorStateList == null) {
            sa6 sa6Var = this.e;
            if (sa6Var != null) {
                colorStateListD0 = sa6Var.d0(context, i);
            }
            if (colorStateListD0 != null) {
                a(context, i, colorStateListD0);
            }
            colorStateList = colorStateListD0;
        }
        return colorStateList;
    }

    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        ColorStateList colorStateListG = g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        sa6 sa6Var = this.e;
        int i2 = R.attr.colorControlNormal;
        if (sa6Var != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = y97.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = tf.b;
                sa6.H0(drawableFindDrawableByLayerId, iC, mode2);
                sa6.H0(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), y97.c(context, R.attr.colorControlNormal), mode2);
                sa6.H0(layerDrawable.findDrawableByLayerId(android.R.id.progress), y97.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = y97.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = tf.b;
                sa6.H0(drawableFindDrawableByLayerId2, iB, mode3);
                sa6.H0(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), y97.c(context, R.attr.colorControlActivated), mode3);
                sa6.H0(layerDrawable2.findDrawableByLayerId(android.R.id.progress), y97.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        sa6 sa6Var2 = this.e;
        boolean z3 = false;
        if (sa6Var2 != null) {
            PorterDuff.Mode mode4 = tf.b;
            if (sa6.w(i, (int[]) sa6Var2.y)) {
                z2 = true;
                iRound = -1;
            } else {
                if (sa6.w(i, (int[]) sa6Var2.A)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zW = sa6.w(i, (int[]) sa6Var2.B);
                    i2 = android.R.attr.colorBackground;
                    if (zW) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 2131230797) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                drawableMutate2.setColorFilter(tf.c(y97.c(context, i2), mode4));
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
