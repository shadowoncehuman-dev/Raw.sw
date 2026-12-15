package expo.modules.blur;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.e20;
import defpackage.l02;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0014J#\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0015J+\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0016J)\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0019J#\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b-\u0010\u0011J\u0019\u0010.\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b.\u0010\u0011J\u001f\u00101\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0014¢\u0006\u0004\b1\u0010\"J7\u00108\u001a\u00020\u000f2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0012H\u0014¢\u0006\u0004\b8\u00109R\u001a\u0010;\u001a\u00020:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"},
    d2 = {"Lexpo/modules/blur/ExpoBlurTargetView;", "Ll02;", "Landroid/content/Context;", "context", "Lmh;", "appContext", "<init>", "(Landroid/content/Context;Lmh;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "Landroid/widget/LinearLayout$LayoutParams;", "toHostLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/LinearLayout$LayoutParams;", "Landroid/view/View;", "child", "", "addView", "(Landroid/view/View;)V", "", "index", "(Landroid/view/View;I)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "width", "height", "(Landroid/view/View;II)V", "view", "updateViewLayout", "removeView", "removeViewAt", "(I)V", "start", "count", "removeViews", "(II)V", "removeViewsInLayout", "removeAllViews", "()V", "removeAllViewsInLayout", "getChildCount", "()I", "getChildAt", "(I)Landroid/view/View;", "indexOfChild", "(Landroid/view/View;)I", "startViewTransition", "endViewTransition", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "Lu20;", "blurTargetView", "Lu20;", "getBlurTargetView$expo_blur_release", "()Lu20;", "expo-blur_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpoBlurTargetView extends l02 {
    private final u20 blurTargetView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoBlurTargetView(Context context, mh mhVar) {
        super(context, mhVar);
        context.getClass();
        mhVar.getClass();
        pj7 pj7Var = new pj7(context);
        if (u20.y) {
            ((u20) pj7Var).x = e20.h();
        }
        this.blurTargetView = pj7Var;
        super.addView(pj7Var, new LinearLayout.LayoutParams(-1, -1));
    }

    private final LinearLayout.LayoutParams toHostLayoutParams(ViewGroup.LayoutParams params) {
        if (params == null) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        return params instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) params : new LinearLayout.LayoutParams(params);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        u20 u20Var = this.blurTargetView;
        if (child == u20Var) {
            super.addView(child, toHostLayoutParams(params));
        } else {
            u20Var.addView(child, params);
        }
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        u20 u20Var = this.blurTargetView;
        if (view == u20Var) {
            super.endViewTransition(view);
        } else {
            u20Var.endViewTransition(view);
        }
    }

    /* JADX INFO: renamed from: getBlurTargetView$expo_blur_release, reason: from getter */
    public final u20 getBlurTargetView() {
        return this.blurTargetView;
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int index) {
        return this.blurTargetView.getChildAt(index);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.blurTargetView.getChildCount();
    }

    @Override // android.view.ViewGroup
    public int indexOfChild(View child) {
        u20 u20Var = this.blurTargetView;
        return child == u20Var ? super.indexOfChild(child) : u20Var.indexOfChild(child);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        this.blurTargetView.layout(0, 0, right - left, bottom - top);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(size, size2);
        this.blurTargetView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        this.blurTargetView.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        this.blurTargetView.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        u20 u20Var = this.blurTargetView;
        if (view == u20Var) {
            super.removeView(view);
        } else {
            u20Var.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        this.blurTargetView.removeViewAt(index);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
        this.blurTargetView.removeViews(start, count);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
        this.blurTargetView.removeViewsInLayout(start, count);
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        u20 u20Var = this.blurTargetView;
        if (view == u20Var) {
            super.startViewTransition(view);
        } else {
            u20Var.startViewTransition(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams params) {
        u20 u20Var = this.blurTargetView;
        if (view == u20Var) {
            super.updateViewLayout(view, toHostLayoutParams(params));
        } else {
            u20Var.updateViewLayout(view, params);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        u20 u20Var = this.blurTargetView;
        if (child == u20Var) {
            super.addView(child, index);
        } else {
            u20Var.addView(child, index);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        u20 u20Var = this.blurTargetView;
        if (child == u20Var) {
            super.addView(child);
        } else {
            u20Var.addView(child);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        u20 u20Var = this.blurTargetView;
        if (child == u20Var) {
            super.addView(child, index, toHostLayoutParams(params));
        } else {
            u20Var.addView(child, index, params);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        u20 u20Var = this.blurTargetView;
        if (child == u20Var) {
            super.addView(child, width, height);
        } else {
            u20Var.addView(child, width, height);
        }
    }
}
