package defpackage;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.media3.ui.PlayerView;
import expo.modules.video.VideoView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lu35;", "Luf2;", "<init>", "()V", "expo-video_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class u35 extends uf2 {
    public final String t0 = u35.class.getSimpleName() + "_" + UUID.randomUUID();
    public WeakReference u0;

    public final void C(Bundle bundle) {
        super.C(bundle);
        if (this.u0 == null) {
            ov ovVar = new ov(s());
            ovVar.j(this);
            ovVar.e(true, true);
        }
    }

    public final void L(boolean z) {
        w35 w35Var;
        w35 w35Var2;
        Activity activity;
        mh mhVar;
        lx3 lx3VarF;
        WeakReference weakReference = this.u0;
        if (!z) {
            if (weakReference == null || (w35Var = (w35) weakReference.get()) == null || !w35Var.A) {
                return;
            }
            VideoView videoView = (VideoView) w35Var.B.get();
            if (videoView != null) {
                w35Var.i(videoView);
            }
            Iterator it = w35Var.d().iterator();
            while (it.hasNext()) {
                ((VideoView) it.next()).onStopPictureInPicture((VideoView) w35Var.B.get());
            }
            w35Var.A = false;
            return;
        }
        if (weakReference == null || (w35Var2 = (w35) weakReference.get()) == null) {
            return;
        }
        ArrayList arrayListD = w35Var2.d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (((VideoView) obj).getAutoEnterPiP()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1 && (mhVar = (mh) w35Var2.x.get()) != null && (lx3VarF = mhVar.f()) != null) {
            lx3VarF.b(ix3.C, "expo-video: Detected multiple `VideoViews` with `startsPictureInPictureAutomatically` set to `true`while entering picture in picture. To ensure no visual issues when auto-entering PiP, make sure that there is only one active `VideoView` with that property.", null);
        }
        VideoView videoView2 = (VideoView) w35Var2.B.get();
        if (videoView2 != null && (activity = (Activity) w35Var2.y.get()) != null) {
            PlayerView playerView = videoView2.getPlayerView();
            View decorView = activity.getWindow().getDecorView();
            decorView.getClass();
            ViewGroup viewGroup = (ViewGroup) decorView.findViewById(R.id.content);
            ViewParent parent = playerView.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(playerView);
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (!t73.d(childAt, playerView)) {
                    w35Var2.E.put(Integer.valueOf(childAt.getId()), Integer.valueOf(childAt.getVisibility()));
                    viewGroup.getChildAt(i).setVisibility(8);
                }
            }
            viewGroup.addView(playerView, new FrameLayout.LayoutParams(-1, -1));
        }
        Iterator it2 = w35Var2.d().iterator();
        while (it2.hasNext()) {
            ((VideoView) it2.next()).onStartPictureInPicture(videoView2);
        }
        w35Var2.A = true;
    }
}
