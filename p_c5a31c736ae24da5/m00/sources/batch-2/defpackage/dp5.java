package defpackage;

import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dp5 implements MemoryPressureListener {
    public final /* synthetic */ ReactHostImpl x;
    public final /* synthetic */ WeakReference y;

    public /* synthetic */ dp5(ReactHostImpl reactHostImpl, WeakReference weakReference) {
        this.x = reactHostImpl;
        this.y = weakReference;
    }

    public final void handleMemoryPressure(int i) {
        this.x.d.execute(new po(i, 6, this.y));
    }
}
