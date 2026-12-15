package defpackage;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oz1 extends f5 {
    public final /* synthetic */ boolean d;

    public oz1(boolean z) {
        this.d = z;
    }

    public final void d(v5 v5Var, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        view.getClass();
        int i = Build.VERSION.SDK_INT;
        boolean z = this.d;
        if (i >= 28) {
            l5.r(accessibilityNodeInfo, z);
        } else {
            v5Var.h(1, z);
        }
        ((f5) this).a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }
}
