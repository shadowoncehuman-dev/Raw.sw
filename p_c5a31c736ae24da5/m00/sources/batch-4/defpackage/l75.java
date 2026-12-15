package defpackage;

import android.os.Build;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l75 implements o55, View.OnClickListener, d65, u55 {
    public final hb7 x = new hb7();
    public Object y;
    public final /* synthetic */ PlayerView z;

    public l75(PlayerView playerView) {
        this.z = playerView;
    }

    public final void A(zd7 zd7Var) {
        PlayerView playerView = this.z;
        q55 q55Var = playerView.P;
        q55Var.getClass();
        kb7 kb7VarY0 = q55Var.m0(17) ? q55Var.y0() : kb7.a;
        if (kb7VarY0.p()) {
            this.y = null;
        } else {
            boolean zM0 = q55Var.m0(30);
            hb7 hb7Var = this.x;
            if (!zM0 || q55Var.d0().a.isEmpty()) {
                Object obj = this.y;
                if (obj != null) {
                    int iB = kb7VarY0.b(obj);
                    if (iB != -1) {
                        if (q55Var.l0() == kb7VarY0.f(iB, hb7Var, false).c) {
                            return;
                        }
                    }
                    this.y = null;
                }
            } else {
                this.y = kb7VarY0.f(q55Var.u(), hb7Var, true).b;
            }
        }
        playerView.n(false);
    }

    public final void C(int i, p55 p55Var, p55 p55Var2) {
        e65 e65Var;
        int i2 = PlayerView.h0;
        PlayerView playerView = this.z;
        if (playerView.d() && playerView.e0 && (e65Var = playerView.I) != null) {
            e65Var.g();
        }
    }

    public final void G() {
        PlayerView playerView = this.z;
        View view = playerView.z;
        if (view != null) {
            view.setVisibility(4);
            if (!playerView.b()) {
                playerView.c();
                return;
            }
            ImageView imageView = playerView.D;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    public final void O(int i, int i2) {
        PlayerView playerView = this.z;
        View view = playerView.A;
        if (Build.VERSION.SDK_INT == 34 && (view instanceof SurfaceView) && playerView.g0) {
            r21 r21Var = playerView.C;
            r21Var.getClass();
            playerView.L.post(new cs(r21Var, (SurfaceView) view, new h35(3, playerView), 18));
        }
    }

    public final void a(nv7 nv7Var) {
        PlayerView playerView;
        q55 q55Var;
        if (nv7Var.equals(nv7.d) || (q55Var = (playerView = this.z).P) == null || q55Var.b0() == 1) {
            return;
        }
        playerView.j();
    }

    public final void o(int i, boolean z) {
        int i2 = PlayerView.h0;
        PlayerView playerView = this.z;
        playerView.k();
        if (!playerView.d() || !playerView.e0) {
            playerView.e(false);
            return;
        }
        e65 e65Var = playerView.I;
        if (e65Var != null) {
            e65Var.g();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = PlayerView.h0;
        this.z.i();
    }

    public final void u(int i) {
        int i2 = PlayerView.h0;
        PlayerView playerView = this.z;
        playerView.k();
        playerView.m();
        if (!playerView.d() || !playerView.e0) {
            playerView.e(false);
            return;
        }
        e65 e65Var = playerView.I;
        if (e65Var != null) {
            e65Var.g();
        }
    }

    public final void y(my0 my0Var) {
        SubtitleView subtitleView = this.z.F;
        if (subtitleView != null) {
            subtitleView.setCues(my0Var.a);
        }
    }
}
