package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import expo.modules.notifications.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fc5 extends FrameLayout {
    public double A;
    public ProgressBar B;
    public Integer x;
    public boolean y;
    public boolean z;

    private final void setColor(ProgressBar progressBar) {
        Drawable indeterminateDrawable = progressBar.isIndeterminate() ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        Integer num = this.x;
        if (num != null) {
            indeterminateDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            indeterminateDrawable.clearColorFilter();
        }
    }

    public final void a() {
        ProgressBar progressBar = this.B;
        if (progressBar == null) {
            jf4.p("setStyle() not called");
            return;
        }
        progressBar.setIndeterminate(this.y);
        setColor(progressBar);
        progressBar.setProgress((int) (this.A * 1000.0d));
        progressBar.setVisibility(this.z ? 0 : 4);
    }

    public final boolean getAnimating$ReactAndroid() {
        return this.z;
    }

    public final Integer getColor$ReactAndroid() {
        return this.x;
    }

    public final boolean getIndeterminate$ReactAndroid() {
        return this.y;
    }

    public final double getProgress$ReactAndroid() {
        return this.A;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(R.id.react_test_id);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    public final void setAnimating$ReactAndroid(boolean z) {
        this.z = z;
    }

    public final void setColor$ReactAndroid(Integer num) {
        this.x = num;
    }

    public final void setIndeterminate$ReactAndroid(boolean z) {
        this.y = z;
    }

    public final void setProgress$ReactAndroid(double d) {
        this.A = d;
    }

    public final void setStyle$ReactAndroid(String str) {
        ProgressBar progressBar;
        ReactProgressBarViewManager.Companion.getClass();
        int iA = ks5.a(str);
        Context context = getContext();
        synchronized (ReactProgressBarViewManager.access$getProgressBarCtorLock$cp()) {
            progressBar = new ProgressBar(context, null, iA);
        }
        progressBar.setMax(1000);
        this.B = progressBar;
        removeAllViews();
        addView(this.B, new ViewGroup.LayoutParams(-1, -1));
    }
}
