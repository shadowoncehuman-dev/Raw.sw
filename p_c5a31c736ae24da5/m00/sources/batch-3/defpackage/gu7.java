package defpackage;

import expo.modules.video.FullscreenPlayerActivity;
import expo.modules.video.VideoView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gu7 {
    public static w35 c;
    public static no h;
    public static nc1 i;
    public static final gu7 a = new gu7();
    public static WeakReference b = new WeakReference(null);
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final LinkedHashMap e = new LinkedHashMap();
    public static final LinkedHashMap f = new LinkedHashMap();
    public static final c18 g = new c18();
    public static final ArrayList j = new ArrayList();

    public static void a() {
        Iterator it = d.values().iterator();
        while (it.hasNext()) {
            ((VideoView) it.next()).setKeepScreenOn(!g.x.isEmpty());
        }
    }

    public static void b(String str) {
        FullscreenPlayerActivity fullscreenPlayerActivity;
        str.getClass();
        WeakReference weakReference = (WeakReference) e.get(str);
        if (weakReference == null || (fullscreenPlayerActivity = (FullscreenPlayerActivity) weakReference.get()) == null) {
            return;
        }
        fullscreenPlayerActivity.finish();
    }

    public static nc1 c() {
        nc1 nc1Var = i;
        if (nc1Var != null) {
            return nc1Var;
        }
        t73.J("cache");
        throw null;
    }

    public static VideoView d(String str) throws xv7 {
        str.getClass();
        VideoView videoView = (VideoView) d.get(str);
        if (videoView != null) {
            return videoView;
        }
        throw new xv7(dr0.j("VideoView with id: ", str, " not found"), null);
    }

    public static void e(VideoView videoView) {
        videoView.getClass();
        String videoViewId = videoView.getVideoViewId();
        LinkedHashMap linkedHashMap = d;
        linkedHashMap.remove(videoViewId);
        Iterator it = j.iterator();
        while (it.hasNext()) {
            hu7 hu7Var = (hu7) ((WeakReference) it.next()).get();
            if (hu7Var != null) {
                hu7Var.h(videoView, linkedHashMap.values());
            }
        }
    }
}
