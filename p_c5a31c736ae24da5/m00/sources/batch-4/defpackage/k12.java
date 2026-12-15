package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k12 implements Choreographer.FrameCallback {
    public volatile boolean x;
    public boolean y;
    public final /* synthetic */ l12 z;

    public k12(l12 l12Var) {
        this.z = l12Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        UiThreadUtil.assertOnUiThread();
        if (this.y) {
            this.x = false;
        } else {
            jn5 jn5Var = jn5.f;
            if (jn5Var == null) {
                a66.m("ReactChoreographer needs to be initialized.");
                return;
            }
            jn5Var.b(in5.TIMERS_EVENTS, this.z.B);
        }
        Trace.beginSection(xq7.V("BatchEventDispatchedListeners"));
        try {
            Iterator it = this.z.A.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((jz) it.next()).onBatchEventDispatched();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
