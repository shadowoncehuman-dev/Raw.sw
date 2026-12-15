package defpackage;

import android.app.Activity;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kp5 {
    public final ReactHostImpl a;

    public kp5(ReactHostImpl reactHostImpl) {
        this.a = reactHostImpl;
    }

    public final Activity a() {
        WeakReference weakReference = (WeakReference) this.a.m.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
