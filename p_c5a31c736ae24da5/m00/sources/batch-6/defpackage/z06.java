package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import expo.modules.updates.reloadscreen.SpinnerSize;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z06 extends FrameLayout {
    public ImageView x;
    public u06 y;
    public final nt0 z;

    public z06(Activity activity) {
        super(activity, null, 0);
        ra1 ra1Var = xj1.a;
        this.z = zj4.c(m91.x);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public static final void a(z06 z06Var) {
        ImageView imageView = z06Var.x;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        u06 u06Var = z06Var.y;
        if (u06Var != null) {
            z06Var.setBackgroundColor(u06Var.a);
            pu6 pu6Var = u06Var.f;
            int i = pu6Var.b;
            SpinnerSize spinnerSize = pu6Var.c;
            spinnerSize.getClass();
            ProgressBar progressBar = new ProgressBar(z06Var.getContext());
            progressBar.setIndeterminate(true);
            int iB = z06Var.b(spinnerSize.getSize());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB);
            layoutParams.gravity = 17;
            progressBar.setLayoutParams(layoutParams);
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            if (indeterminateDrawable != null) {
                indeterminateDrawable.setTint(i);
            }
            z06Var.addView(progressBar);
        }
    }

    public final int b(float f) {
        return (int) (f * getContext().getResources().getDisplayMetrics().density);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zj4.j(this.z, null);
    }
}
