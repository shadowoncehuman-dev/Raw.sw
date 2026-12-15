package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class du7 extends bu7 implements Choreographer.VsyncCallback {
    public final Handler B;

    public du7(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.B = sq7.p(null);
    }

    public final void a() {
        ((bu7) this).y.registerDisplayListener(this, sq7.p(null));
        l24.g(((bu7) this).x, this);
    }

    public final void b() {
        ((bu7) this).y.unregisterDisplayListener(this);
        this.B.removeCallbacksAndMessages(null);
        l24.o(((bu7) this).x, this);
        ((bu7) this).z = -9223372036854775807L;
        ((bu7) this).A = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            l24.g(((bu7) this).x, this);
        }
    }

    @Override // android.view.Choreographer.VsyncCallback
    public final void onVsync(Choreographer.FrameData frameData) {
        ((bu7) this).z = l24.a(frameData);
        Choreographer.FrameTimeline[] frameTimelineArrM = l24.m(frameData);
        if (frameTimelineArrM.length >= 2) {
            long jB = l24.b(frameTimelineArrM[1]) - l24.b(frameTimelineArrM[0]);
            ((bu7) this).A = jB != 0 ? jB : -9223372036854775807L;
        } else {
            ((bu7) this).A = -9223372036854775807L;
        }
        this.B.postDelayed(new h35(28, this), 500L);
    }
}
