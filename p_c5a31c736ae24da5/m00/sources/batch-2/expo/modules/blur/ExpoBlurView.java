package expo.modules.blur;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import defpackage.de4;
import defpackage.l02;
import expo.modules.blur.enums.BlurMethod;
import expo.modules.blur.enums.TintStyle;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u001fJ\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020\bH\u0014¢\u0006\u0004\b'\u0010\nJ/\u0010,\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH\u0014¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101R\u0016\u00102\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\"\u00108\u001a\u0002078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006R"},
    d2 = {"Lexpo/modules/blur/ExpoBlurView;", "Ll02;", "Landroid/content/Context;", "context", "Lmh;", "appContext", "<init>", "(Landroid/content/Context;Lmh;)V", "", "configureBlurView", "()V", "applyCurrentBlurSettings", "", "useBlur", "", "radius", "applyBlurViewRadiusCompat", "(ZF)V", "useBlurView", "applyBlurViewOverlayColorCompat", "(Z)V", "updateClippingPathIfNeeded", "", "radii", "setBorderRadii", "([F)V", "", "blurTargetId", "setBlurTargetId", "(Ljava/lang/Integer;)V", "setBlurRadius", "(F)V", "Lexpo/modules/blur/enums/BlurMethod;", "method", "setBlurMethod", "(Lexpo/modules/blur/enums/BlurMethod;)V", "reductionFactor", "applyBlurReduction", "applyTint", "onAttachedToWindow", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "blurMethod", "Lexpo/modules/blur/enums/BlurMethod;", "blurReduction", "F", "blurRadius", "Lexpo/modules/blur/enums/TintStyle;", "tint", "Lexpo/modules/blur/enums/TintStyle;", "getTint$expo_blur_release", "()Lexpo/modules/blur/enums/TintStyle;", "setTint$expo_blur_release", "(Lexpo/modules/blur/enums/TintStyle;)V", "Lx20;", "blurConfiguration", "Lx20;", "Ljava/lang/Integer;", "Lexpo/modules/blur/ExpoBlurTargetView;", "blurTarget", "Lexpo/modules/blur/ExpoBlurTargetView;", "Landroid/graphics/Path;", "clippingPath", "Landroid/graphics/Path;", "Landroid/graphics/RectF;", "clippingRect", "Landroid/graphics/RectF;", "borderRadii", "[F", "needsClippingPathUpdate", "Z", "Lv20;", "blurView", "Lv20;", "expo-blur_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpoBlurView extends l02 {
    private x20 blurConfiguration;
    private BlurMethod blurMethod;
    private float blurRadius;
    private float blurReduction;
    private ExpoBlurTargetView blurTarget;
    private Integer blurTargetId;
    private final v20 blurView;
    private float[] borderRadii;
    private final Path clippingPath;
    private final RectF clippingRect;
    private boolean needsClippingPathUpdate;
    private TintStyle tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoBlurView(Context context, mh mhVar) {
        super(context, mhVar);
        context.getClass();
        mhVar.getClass();
        this.blurMethod = BlurMethod.NONE;
        this.blurReduction = 4.0f;
        this.blurRadius = 50.0f;
        this.tint = TintStyle.DEFAULT;
        this.blurConfiguration = x20.y;
        this.clippingPath = new Path();
        this.clippingRect = new RectF();
        this.borderRadii = new float[8];
        this.needsClippingPathUpdate = true;
        v20 v20Var = new v20(context);
        v20Var.x = new de4(1);
        v20Var.z = true;
        TypedArray typedArrayObtainStyledAttributes = v20Var.getContext().obtainStyledAttributes(null, uh5.a, 0, 0);
        v20Var.y = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        v20Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(v20Var);
        this.blurView = v20Var;
    }

    private final void applyBlurViewOverlayColorCompat(boolean useBlurView) {
        if (!useBlurView || this.blurTarget == null) {
            setBackgroundColor(this.tint.toBlurEffect(this.blurRadius));
            return;
        }
        v20 v20Var = this.blurView;
        int blurEffect = this.tint.toBlurEffect(this.blurRadius);
        v20Var.y = blurEffect;
        v20Var.x.c(blurEffect);
    }

    private final void applyBlurViewRadiusCompat(boolean useBlur, float radius) {
        if (!useBlur || this.blurTarget == null) {
            setBackgroundColor(this.tint.toBlurEffect(radius));
            return;
        }
        this.blurView.x.j(!(radius == 0.0f));
        if (radius > 0.0f) {
            this.blurView.x.l(radius / this.blurReduction);
            this.blurView.invalidate();
        }
    }

    private final void applyCurrentBlurSettings() throws y20 {
        setBlurRadius(this.blurRadius);
        setBlurMethod(this.blurMethod);
        applyTint();
    }

    private final void configureBlurView() throws y20 {
        View decorView;
        u20 blurTargetView;
        if (this.blurTarget == null || this.blurMethod == BlurMethod.NONE) {
            this.blurView.x.j(false);
            this.blurConfiguration = x20.y;
            return;
        }
        Window window = getAppContext().i().getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            throw new y20("Failed to find a decor view associated with the blur view");
        }
        ExpoBlurTargetView expoBlurTargetView = this.blurTarget;
        if (expoBlurTargetView == null || (blurTargetView = expoBlurTargetView.getBlurTargetView()) == null) {
            throw new y20("The BlurView targeting blur target with id: " + this.blurTargetId + " couldn't find the target");
        }
        v20 v20Var = this.blurView;
        v20Var.getClass();
        boolean z = u20.y;
        c71 c71Var = z ? null : new c71(v20Var.getContext());
        v20Var.x.destroy();
        int i = v20Var.y;
        if (z) {
            v20Var.x = new n16(v20Var, blurTargetView, i);
        } else {
            v20Var.x = new i95(v20Var, blurTargetView, i, c71Var);
        }
        v20Var.x.d(decorView.getBackground()).l(this.blurRadius / this.blurReduction);
        this.blurConfiguration = x20.z;
    }

    private final void updateClippingPathIfNeeded() {
        if (this.needsClippingPathUpdate) {
            this.clippingRect.set(0.0f, 0.0f, getWidth(), getHeight());
            this.clippingPath.reset();
            this.clippingPath.addRoundRect(this.clippingRect, this.borderRadii, Path.Direction.CW);
            this.needsClippingPathUpdate = false;
        }
    }

    public final void applyBlurReduction(float reductionFactor) {
        this.blurReduction = reductionFactor;
        setBlurRadius(this.blurRadius);
    }

    public final void applyTint() {
        if (this.blurConfiguration == x20.x) {
            return;
        }
        int i = my1.a[this.blurMethod.ordinal()];
        if (i == 1) {
            applyBlurViewOverlayColorCompat(false);
        } else if (i == 2) {
            applyBlurViewOverlayColorCompat(true);
        } else {
            if (i != 3) {
                c82.b();
                return;
            }
            applyBlurViewOverlayColorCompat(Build.VERSION.SDK_INT >= 31);
        }
        this.blurView.invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.getClass();
        for (float f : this.borderRadii) {
            if (f > 0.0f) {
                updateClippingPathIfNeeded();
                int iSave = canvas.save();
                canvas.clipPath(this.clippingPath);
                super.draw(canvas);
                canvas.restoreToCount(iSave);
                return;
            }
        }
        super.draw(canvas);
    }

    /* JADX INFO: renamed from: getTint$expo_blur_release, reason: from getter */
    public final TintStyle getTint() {
        return this.tint;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws y20 {
        super.onAttachedToWindow();
        if (this.blurConfiguration == x20.x) {
            configureBlurView();
            applyCurrentBlurSettings();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.needsClippingPathUpdate = true;
    }

    public final void setBlurMethod(BlurMethod method) throws y20 {
        method.getClass();
        this.blurMethod = method;
        BlurMethod blurMethod = BlurMethod.NONE;
        if (method != blurMethod && this.blurConfiguration != x20.z) {
            configureBlurView();
            applyTint();
            setBlurRadius(this.blurRadius);
        }
        if (this.blurTarget == null) {
            method = blurMethod;
        }
        if (this.blurConfiguration == x20.x) {
            return;
        }
        int i = my1.a[method.ordinal()];
        if (i == 1) {
            this.blurView.x.j(false);
        } else if (i == 2) {
            this.blurView.x.j(true);
            setBackgroundColor(0);
        } else {
            if (i != 3) {
                c82.b();
                return;
            }
            boolean z = Build.VERSION.SDK_INT >= 31;
            this.blurView.x.j(z);
            if (z) {
                setBackgroundColor(0);
            }
        }
        setBlurRadius(this.blurRadius);
    }

    public final void setBlurRadius(float radius) {
        this.blurRadius = radius;
        if (this.blurConfiguration == x20.x) {
            return;
        }
        int i = my1.a[this.blurMethod.ordinal()];
        if (i == 1) {
            applyBlurViewRadiusCompat(false, radius);
            return;
        }
        if (i == 2) {
            applyBlurViewRadiusCompat(true, radius);
        } else if (i == 3) {
            applyBlurViewRadiusCompat(Build.VERSION.SDK_INT >= 31, radius);
        } else {
            c82.b();
        }
    }

    public final void setBlurTargetId(Integer blurTargetId) throws zv1, y20 {
        if (t73.d(blurTargetId, this.blurTargetId)) {
            return;
        }
        View view = null;
        if (blurTargetId == null) {
            this.blurTarget = null;
        } else {
            mh appContext = getAppContext();
            int iIntValue = blurTargetId.intValue();
            r04 r04Var = appContext.b;
            if (r04Var == null) {
                throw new zv1();
            }
            ReactApplicationContext reactApplicationContextF = r04Var.f();
            if (reactApplicationContextF != null) {
                UIManager uIManagerT = t73.t(reactApplicationContextF);
                View viewResolveView = uIManagerT != null ? uIManagerT.resolveView(iIntValue) : null;
                if (viewResolveView != null) {
                    view = viewResolveView;
                }
            }
            this.blurTarget = (ExpoBlurTargetView) view;
        }
        this.blurTargetId = blurTargetId;
        configureBlurView();
    }

    public final void setBorderRadii(float[] radii) {
        radii.getClass();
        float[] fArr = new float[8];
        int i = 0;
        while (i < 8) {
            fArr[i] = TypedValue.applyDimension(1, (i < 0 || i >= radii.length) ? 0.0f : radii[i], getContext().getResources().getDisplayMetrics());
            i++;
        }
        this.borderRadii = fArr;
        this.needsClippingPathUpdate = true;
        invalidate();
    }

    public final void setTint$expo_blur_release(TintStyle tintStyle) {
        tintStyle.getClass();
        this.tint = tintStyle;
    }
}
