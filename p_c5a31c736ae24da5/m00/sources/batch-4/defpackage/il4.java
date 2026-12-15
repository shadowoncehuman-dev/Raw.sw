package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class il4 extends FrameLayout implements pl4 {
    public boolean x;
    public boolean y;
    public boolean z;

    public final void a() {
        setVisibility((!this.z || (!this.x && this.y)) ? 8 : 0);
    }

    public final void c(mb4 mb4Var) {
        a();
    }

    public mb4 getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setDividersEnabled(boolean z) {
        this.z = z;
        a();
    }

    @Override // defpackage.pl4
    public void setExpanded(boolean z) {
        this.x = z;
        a();
    }

    @Override // defpackage.pl4
    public void setOnlyShowWhenExpanded(boolean z) {
        this.y = z;
        a();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
