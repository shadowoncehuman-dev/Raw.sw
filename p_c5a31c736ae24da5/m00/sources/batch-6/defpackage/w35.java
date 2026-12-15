package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.PlayerView;
import expo.modules.video.VideoView;
import expo.modules.video.player.VideoPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w35 implements hu7, wv7 {
    public boolean A;
    public u35 C;
    public final WeakReference x;
    public final WeakReference y;
    public boolean z;
    public WeakReference B = new WeakReference(null);
    public final ArrayList D = new ArrayList();
    public final LinkedHashMap E = new LinkedHashMap();

    public w35(mh mhVar) {
        this.x = new WeakReference(mhVar);
        this.y = new WeakReference(mhVar.d());
        gu7 gu7Var = gu7.a;
        gu7.j.add(new WeakReference(this));
    }

    public static VideoView c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((VideoView) obj).getPipParams().a) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            VideoView videoView = (VideoView) obj2;
            videoView.getClass();
            if (videoView.getGlobalVisibleRect(new Rect())) {
                arrayList3.add(obj2);
            }
        }
        List listP0 = gl0.P0(gl0.W0(arrayList3, new y94(14)));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList2) {
            VideoView videoView2 = (VideoView) obj3;
            VideoPlayer videoPlayer = videoView2.getVideoPlayer();
            if ((videoPlayer != null && videoPlayer.L0()) || videoView2.getWasAutoPaused()) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : listP0) {
            VideoPlayer videoPlayer2 = ((VideoView) obj4).getVideoPlayer();
            if (videoPlayer2 != null && videoPlayer2.L0()) {
                arrayList5.add(obj4);
            }
        }
        return (VideoView) gl0.D0(il0.k0(hl0.T(new List[]{arrayList5, arrayList4, listP0, arrayList2})));
    }

    public final void a(VideoView videoView) {
        Activity activity = (Activity) this.y.get();
        if (activity != null) {
            zj4.e(activity, zj4.i(videoView.getPlayerView()));
            zj4.d(activity, this.z, videoView.getPipParams().e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e */
    /* JADX WARN: Code duplicated, block: B:17:0x0048 */
    /* JADX WARN: Code duplicated, block: B:34:0x0060 */
    public final void b() {
        ArrayList arrayListD;
        Iterator it;
        VideoView videoView;
        boolean z;
        Activity activity;
        VideoView videoViewC = c(d());
        this.B = new WeakReference(videoViewC);
        ArrayList arrayListD2 = d();
        if (!arrayListD2.isEmpty()) {
            Iterator it2 = arrayListD2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayListD = d();
                    if (!arrayListD.isEmpty()) {
                        break;
                    }
                    it = arrayListD.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            videoView = (VideoView) it.next();
                            if (!videoView.getPipParams().a) {
                            }
                        }
                    }
                } else if (!((VideoView) it2.next()).getPipParams().d) {
                    continue;
                }
                z = false;
                break;
            }
        }
        arrayListD = d();
        if (!arrayListD.isEmpty()) {
            it = arrayListD.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                videoView = (VideoView) it.next();
                if (!videoView.getPipParams().a && videoView.getPipParams().b) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.z = z;
        if (!z && (activity = (Activity) this.y.get()) != null) {
            zj4.d(activity, this.z, null);
        }
        if (videoViewC != null) {
            a(videoViewC);
        }
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            VideoView videoView = (VideoView) ((WeakReference) it.next()).get();
            if (videoView != null) {
                arrayList.add(videoView);
            }
        }
        return arrayList;
    }

    public final void e() {
        Object next;
        nt0 nt0Var;
        Iterator it = d().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((VideoView) next).getPipParams().c);
        VideoView videoViewC = (VideoView) next;
        if (videoViewC == null) {
            videoViewC = c(d());
        }
        this.B = new WeakReference(videoViewC);
        if (videoViewC != null) {
            a(videoViewC);
        }
        mh mhVar = (mh) this.x.get();
        if (mhVar == null || (nt0Var = mhVar.h) == null) {
            return;
        }
        qj8.q(nt0Var, null, null, new v35(this, null, 0), 3);
    }

    public final void f() {
        nt0 nt0Var;
        mh mhVar = (mh) this.x.get();
        if (mhVar == null || (nt0Var = mhVar.h) == null) {
            return;
        }
        qj8.q(nt0Var, null, null, new v35(this, null, 1), 3);
    }

    public final void g(VideoView videoView, Collection collection) {
        collection.getClass();
        WeakReference weakReference = new WeakReference(videoView);
        ArrayList arrayList = this.D;
        arrayList.add(weakReference);
        if (arrayList.size() == 1) {
            Object obj = this.y.get();
            xf2 xf2Var = obj instanceof xf2 ? (xf2) obj : null;
            if (xf2Var != null) {
                u35 u35Var = new u35();
                u35Var.u0 = new WeakReference(this);
                this.C = u35Var;
                lg2 lg2VarO = xf2Var.o();
                lg2VarO.getClass();
                ov ovVar = new ov(lg2VarO);
                ovVar.h(0, u35Var, u35Var.t0, 1);
                ovVar.e(true, true);
            }
        }
        videoView.addVideoViewListener(this);
        if (this.A) {
            return;
        }
        this.B = new WeakReference(c(d()));
    }

    public final void h(VideoView videoView, Collection collection) {
        videoView.getClass();
        collection.getClass();
        i1 i1Var = new i1(18, videoView);
        ArrayList arrayList = this.D;
        arrayList.getClass();
        ml0.o0(arrayList, i1Var, false);
        if (arrayList.isEmpty()) {
            j();
        }
        videoView.removeVideoViewListener(this);
        b();
    }

    public final void i(VideoView videoView) {
        Activity activity = (Activity) this.y.get();
        if (activity == null) {
            return;
        }
        PlayerView playerView = videoView != null ? videoView.getPlayerView() : null;
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        ViewGroup viewGroup = (ViewGroup) decorView.findViewById(R.id.content);
        viewGroup.removeView(playerView);
        if (videoView != null) {
            videoView.addView(playerView);
        }
        int childCount = viewGroup.getChildCount();
        int i = 0;
        while (true) {
            LinkedHashMap linkedHashMap = this.E;
            if (i >= childCount) {
                linkedHashMap.clear();
                return;
            }
            View childAt = viewGroup.getChildAt(i);
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(childAt.getId()));
            if (num != null) {
                childAt.setVisibility(num.intValue());
            }
            i++;
        }
    }

    public final void j() {
        u35 u35Var = this.C;
        if (u35Var != null) {
            WeakReference weakReference = u35Var.u0;
            if (weakReference != null) {
                weakReference.clear();
            }
            u35Var.u0 = null;
        }
        Object obj = this.y.get();
        xf2 xf2Var = obj instanceof xf2 ? (xf2) obj : null;
        if (xf2Var != null) {
            u35 u35Var2 = this.C;
            if (u35Var2 == null) {
                return;
            }
            lg2 lg2VarO = xf2Var.o();
            lg2VarO.getClass();
            ov ovVar = new ov(lg2VarO);
            ovVar.j(u35Var2);
            ovVar.e(true, true);
        }
        this.C = null;
    }
}
