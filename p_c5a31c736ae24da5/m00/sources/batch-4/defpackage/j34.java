package defpackage;

import android.R;
import android.content.res.ColorStateList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j34 extends bg {
    public static final int[][] D = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList B;
    public boolean C;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.B == null) {
            int iW = qj8.w(getContext(), oc8.C(this, com.testranker.android.R.attr.colorControlActivated));
            int iW2 = qj8.w(getContext(), oc8.C(this, com.testranker.android.R.attr.colorOnSurface));
            int iW3 = qj8.w(getContext(), oc8.C(this, com.testranker.android.R.attr.colorSurface));
            this.B = new ColorStateList(D, new int[]{qj8.r(1.0f, iW3, iW), qj8.r(0.54f, iW3, iW2), qj8.r(0.38f, iW3, iW2), qj8.r(0.38f, iW3, iW2)});
        }
        return this.B;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.C = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
