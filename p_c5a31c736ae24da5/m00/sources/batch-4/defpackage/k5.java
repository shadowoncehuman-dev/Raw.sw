package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k5 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ AccessibilityInfoModule b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k5(AccessibilityInfoModule accessibilityInfoModule, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = accessibilityInfoModule;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        int i = this.a;
        AccessibilityInfoModule accessibilityInfoModule = this.b;
        switch (i) {
            case 0:
                if (AccessibilityInfoModule.access$getReactApplicationContext(accessibilityInfoModule).hasActiveReactInstance()) {
                    AccessibilityInfoModule.access$updateAndSendReduceMotionChangeEvent(accessibilityInfoModule);
                }
                break;
            default:
                if (AccessibilityInfoModule.access$getReactApplicationContext(accessibilityInfoModule).hasActiveReactInstance()) {
                    AccessibilityInfoModule.access$updateAndSendHighTextContrastChangeEvent(accessibilityInfoModule);
                }
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                onChange(z, null);
                break;
            default:
                onChange(z, null);
                break;
        }
    }
}
