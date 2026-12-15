package defpackage;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de2 extends LinearLayout {
    public final fe2 x;
    public final j40 y;

    public de2(ContextThemeWrapper contextThemeWrapper, fe2 fe2Var) {
        super(contextThemeWrapper);
        this.x = fe2Var;
        j40 j40Var = new j40(contextThemeWrapper);
        j40Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        j40Var.setVisibility(8);
        this.y = j40Var;
        setOrientation(1);
        fe2Var.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(j40Var);
        addView(fe2Var);
    }

    public final View getContentView$react_native_screens_release() {
        return this.x;
    }

    public final void setGrabberVisible$react_native_screens_release(boolean z) {
        this.y.setVisibility(z ? 0 : 8);
    }
}
