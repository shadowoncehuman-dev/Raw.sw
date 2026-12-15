package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ru5 implements AccessibilityManager.AccessibilityStateChangeListener {
    public final /* synthetic */ uu5 x;

    public /* synthetic */ ru5(uu5 uu5Var) {
        this.x = uu5Var;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        if (z) {
            return;
        }
        uu5 uu5Var = this.x;
        int childCount = uu5Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uu5Var.getChildAt(i);
            childAt.getClass();
            zj4.B(childAt);
        }
    }
}
