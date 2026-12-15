package defpackage;

import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fp5 implements u81 {
    public final /* synthetic */ ReactHostImpl x;

    public /* synthetic */ fp5(ReactHostImpl reactHostImpl) {
        this.x = reactHostImpl;
    }

    public final void b() {
        AtomicInteger atomicInteger = ReactHostImpl.y;
        UiThreadUtil.assertOnUiThread();
        u81 u81Var = this.x.q;
        if (u81Var != null) {
            u81Var.b();
        }
    }
}
