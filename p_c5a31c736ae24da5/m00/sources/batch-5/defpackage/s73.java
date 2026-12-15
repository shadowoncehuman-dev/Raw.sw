package defpackage;

import android.os.Handler;
import android.os.Looper;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s73 {
    public static final /* synthetic */ wj3[] e = {iz5.a.d(new ji4(s73.class, "interval", "getInterval()J", 0))};
    public final WeakReference a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final wy2 c = new wy2(0L, new l82(2, this));
    public boolean d;

    public s73(VideoPlayer videoPlayer) {
        this.a = new WeakReference(videoPlayer);
    }

    public final long a() {
        wj3 wj3Var = e[0];
        wy2 wy2Var = this.c;
        wy2Var.getClass();
        wj3Var.getClass();
        return ((Number) wy2Var.a).longValue();
    }

    public final void b() {
        if (a() <= 0) {
            return;
        }
        this.b.postDelayed(new lt1(13, new jd(26, this)), a());
    }
}
