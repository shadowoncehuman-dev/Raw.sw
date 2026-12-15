package defpackage;

import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cu7 extends bu7 implements Choreographer.FrameCallback {
    public final void a() {
        long refreshRate;
        ((bu7) this).y.registerDisplayListener(this, sq7.p(null));
        ((bu7) this).x.postFrameCallback(this);
        Display display = ((bu7) this).y.getDisplay(0);
        if (display != null) {
            refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
        } else {
            q40.I("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        ((bu7) this).A = refreshRate;
    }

    public final void b() {
        ((bu7) this).y.unregisterDisplayListener(this);
        ((bu7) this).x.removeFrameCallback(this);
        ((bu7) this).z = -9223372036854775807L;
        ((bu7) this).A = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ((bu7) this).z = j;
        ((bu7) this).x.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        long refreshRate;
        if (i == 0) {
            ((bu7) this).x.postFrameCallback(this);
            Display display = ((bu7) this).y.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                q40.I("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            ((bu7) this).A = refreshRate;
        }
    }
}
