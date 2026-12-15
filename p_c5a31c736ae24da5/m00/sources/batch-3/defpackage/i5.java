package defpackage;

import android.view.accessibility.AccessibilityManager;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i5 implements AccessibilityManager.AccessibilityStateChangeListener {
    public final /* synthetic */ AccessibilityInfoModule x;

    public i5(AccessibilityInfoModule accessibilityInfoModule) {
        this.x = accessibilityInfoModule;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        AccessibilityInfoModule.access$updateAndSendAccessibilityServiceChangeEvent(this.x, z);
    }
}
