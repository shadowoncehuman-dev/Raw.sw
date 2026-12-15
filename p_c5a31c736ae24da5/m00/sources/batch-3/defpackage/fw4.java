package defpackage;

import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.ImageProgressEvent;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fw4 implements gc5 {
    public final WeakReference x;

    public fw4(WeakReference weakReference) {
        this.x = weakReference;
    }

    public final void d(long j, long j2, boolean z) {
        ExpoImageViewWrapper expoImageViewWrapper;
        rw7 onProgress$expo_image_release;
        if (j2 <= 0 || z || (expoImageViewWrapper = (ExpoImageViewWrapper) this.x.get()) == null || (onProgress$expo_image_release = expoImageViewWrapper.getOnProgress$expo_image_release()) == null) {
            return;
        }
        ((wq6) onProgress$expo_image_release).d(new ImageProgressEvent((int) j, (int) j2));
    }
}
