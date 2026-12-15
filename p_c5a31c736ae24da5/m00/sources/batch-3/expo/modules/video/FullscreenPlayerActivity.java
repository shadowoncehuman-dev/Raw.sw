package expo.modules.video;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Rational;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.accessibility.CaptioningManager;
import android.widget.ImageButton;
import androidx.media3.ui.PlayerView;
import defpackage.fj2;
import defpackage.gj2;
import defpackage.gu7;
import defpackage.hu7;
import defpackage.ml0;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.notifications.R;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.ButtonOptions;
import expo.modules.video.records.FullscreenOptions;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FullscreenPlayerActivity extends Activity implements hu7 {
    public static final /* synthetic */ int I = 0;
    public PlayerView A;
    public VideoView B;
    public boolean C;
    public boolean D;
    public boolean E;
    public FullscreenOptions F;
    public jj2 G;
    public z27 H;
    public View x;
    public String y;
    public VideoPlayer z;

    @Override // defpackage.hu7
    public final void f() {
        if (this.E || isInPictureInPictureMode()) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        this.C = true;
        String str = this.y;
        if (str != null) {
            try {
                gu7 gu7Var = gu7.a;
                gu7.d(str).attachPlayer();
            } catch (xv7 unused) {
                Log.w("ExpoVideo", "VideoView " + str + " already unmounted when finishing fullscreen — skipping attachPlayer");
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            is.q(this);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @Override // defpackage.hu7
    public final void g(VideoView videoView, Collection collection) {
        collection.getClass();
    }

    @Override // defpackage.hu7
    public final void h(VideoView videoView, Collection collection) {
        videoView.getClass();
        collection.getClass();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        jj2 jj2Var = this.G;
        if (jj2Var != null) {
            mj2 mj2Var = (mj2) jj2Var.f;
            int i = configuration.orientation;
            if (((FullscreenOptions) jj2Var.e).getAutoExitOnRotate()) {
                if (jj2Var.c && i == 2) {
                    mj2Var.invoke();
                } else if (jj2Var.b && i == 1) {
                    mj2Var.invoke();
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        FullscreenOptions fullscreenOptions;
        wx1 wx1Var;
        super.onCreate(bundle);
        try {
            String stringExtra = getIntent().getStringExtra("player_uuid");
            if (stringExtra == null) {
                throw new gj2();
            }
            this.y = stringExtra;
            if (Build.VERSION.SDK_INT >= 33) {
                fullscreenOptions = (FullscreenOptions) o5.o(getIntent());
                if (fullscreenOptions == null) {
                    throw new fj2();
                }
            } else {
                Serializable serializableExtra = getIntent().getSerializableExtra("fullscreen_options");
                fullscreenOptions = serializableExtra instanceof FullscreenOptions ? (FullscreenOptions) serializableExtra : null;
                if (fullscreenOptions == null) {
                    throw new fj2();
                }
            }
            this.F = fullscreenOptions;
            String str = this.y;
            if (str == null) {
                throw new gj2();
            }
            gu7 gu7Var = gu7.a;
            this.B = gu7.d(str);
            FullscreenOptions fullscreenOptions2 = this.F;
            if (fullscreenOptions2 == null) {
                t73.J("options");
                throw null;
            }
            jj2 jj2Var = new jj2(this, fullscreenOptions2, new mj2(this, 0), new mj2(this, 1));
            this.G = jj2Var;
            z47 z47Var = (z47) jj2Var.h;
            if (((ij2) z47Var.getValue()).canDetectOrientation()) {
                ((ij2) z47Var.getValue()).enable();
            }
            setContentView(R.layout.fullscreen_player_activity);
            View viewFindViewById = findViewById(R.id.enclosing_layout);
            viewFindViewById.getClass();
            this.x = viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.player_view);
            viewFindViewById2.getClass();
            this.A = (PlayerView) viewFindViewById2;
            FullscreenOptions fullscreenOptions3 = this.F;
            if (fullscreenOptions3 == null) {
                t73.J("options");
                throw null;
            }
            setRequestedOrientation(fullscreenOptions3.getOrientation().toActivityOrientation());
            VideoView videoView = this.B;
            if (videoView == null) {
                t73.J("videoView");
                throw null;
            }
            VideoPlayer videoPlayer = videoView.getVideoPlayer();
            this.z = videoPlayer;
            if (videoPlayer != null && (wx1Var = videoPlayer.F) != null) {
                VideoView videoView2 = this.B;
                if (videoView2 == null) {
                    t73.J("videoView");
                    throw null;
                }
                PlayerView playerView = videoView2.getPlayerView();
                PlayerView playerView2 = this.A;
                if (playerView2 == null) {
                    t73.J("playerView");
                    throw null;
                }
                int i = PlayerView.h0;
                if (playerView != playerView2) {
                    playerView2.setPlayer(wx1Var);
                    if (playerView != null) {
                        playerView.setPlayer(null);
                    }
                }
                VideoPlayer videoPlayer2 = this.z;
                if (videoPlayer2 != null) {
                    videoPlayer2.N0();
                }
            }
            String str2 = this.y;
            if (str2 != null) {
                gu7.e.put(str2, new WeakReference(this));
            }
            gu7.j.add(new WeakReference(this));
            PlayerView playerView3 = this.A;
            if (playerView3 == null) {
                t73.J("playerView");
                throw null;
            }
            q55 player = playerView3.getPlayer();
            if (player != null) {
                nv7 nv7VarW = player.w();
                nv7VarW.getClass();
                PlayerView playerView4 = this.A;
                if (playerView4 == null) {
                    t73.J("playerView");
                    throw null;
                }
                int width = playerView4.getWidth();
                PlayerView playerView5 = this.A;
                if (playerView5 == null) {
                    t73.J("playerView");
                    throw null;
                }
                int height = playerView5.getHeight();
                VideoView videoView3 = this.B;
                if (videoView3 == null) {
                    t73.J("videoView");
                    throw null;
                }
                Rational rationalH = zj4.h(nv7VarW, width, height, videoView3.getContentFit());
                VideoView videoView4 = this.B;
                if (videoView4 != null) {
                    zj4.d(this, videoView4.getAutoEnterPiP(), rationalH);
                } else {
                    t73.J("videoView");
                    throw null;
                }
            }
        } catch (CodedException e) {
            Log.e("ExpoVideo", String.valueOf(e.getMessage()), e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        z27 z27Var = this.H;
        if (z27Var != null) {
            Object systemService = getSystemService("captioning");
            CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
            if (captioningManager != null) {
                captioningManager.removeCaptioningChangeListener(z27Var);
            }
            this.H = null;
        }
        VideoView videoView = this.B;
        if (videoView != null) {
            videoView.exitFullscreen();
        }
        ArrayList arrayList = gu7.j;
        ow6 ow6Var = new ow6(5, this);
        arrayList.getClass();
        ml0.o0(arrayList, ow6Var, false);
        String str = this.y;
        if (str != null) {
            gu7.e.remove(str);
        }
        jj2 jj2Var = this.G;
        if (jj2Var != null) {
            ((ij2) ((z47) jj2Var.h).getValue()).disable();
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        wx1 wx1Var;
        wx1 wx1Var2;
        VideoPlayer videoPlayer = this.z;
        if ((videoPlayer == null || !videoPlayer.Q) && !this.C) {
            boolean z = (videoPlayer == null || (wx1Var2 = videoPlayer.F) == null || !wx1Var2.f0()) ? false : true;
            this.D = z;
            if (z) {
                PlayerView playerView = this.A;
                if (playerView == null) {
                    t73.J("playerView");
                    throw null;
                }
                playerView.setUseController(false);
                VideoPlayer videoPlayer2 = this.z;
                if (videoPlayer2 != null && (wx1Var = videoPlayer2.F) != null) {
                    wx1Var.S(false);
                }
            }
        }
        jj2 jj2Var = this.G;
        if (jj2Var != null) {
            ((ij2) ((z47) jj2Var.h).getValue()).disable();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        VideoPlayer videoPlayer;
        wx1 wx1Var;
        PlayerView playerView = this.A;
        if (z) {
            if (playerView == null) {
                t73.J("playerView");
                throw null;
            }
            playerView.setUseController(false);
        } else {
            if (playerView == null) {
                t73.J("playerView");
                throw null;
            }
            VideoView videoView = this.B;
            if (videoView == null) {
                t73.J("videoView");
                throw null;
            }
            playerView.setUseController(videoView.getUseNativeControls());
        }
        if (this.D && z && (videoPlayer = this.z) != null && (wx1Var = videoPlayer.F) != null) {
            wx1Var.S(true);
        }
        super.onPictureInPictureModeChanged(z, configuration);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        boolean currentTrackHasSubtitles;
        super.onPostCreate(bundle);
        int i = Build.VERSION.SDK_INT;
        View view = this.x;
        if (i >= 30) {
            if (view == null) {
                t73.J("mContentView");
                throw null;
            }
            WindowInsetsController windowInsetsControllerM = ar5.m(view);
            if (windowInsetsControllerM != null) {
                m5.r(windowInsetsControllerM);
                ar5.A(windowInsetsControllerM, p38.a() | p38.m());
            }
        } else {
            if (view == null) {
                t73.J("mContentView");
                throw null;
            }
            view.setSystemUiVisibility(4871);
        }
        PlayerView playerView = this.A;
        if (playerView == null) {
            t73.J("playerView");
            throw null;
        }
        playerView.setFullscreenButtonClickListener(new js(21, this));
        PlayerView playerView2 = this.A;
        if (playerView2 == null) {
            t73.J("playerView");
            throw null;
        }
        View viewFindViewById = playerView2.findViewById(R.id.exo_fullscreen);
        viewFindViewById.getClass();
        ((ImageButton) viewFindViewById).setImageResource(2131231074);
        VideoPlayer videoPlayer = this.z;
        boolean z = videoPlayer != null ? videoPlayer.P : false;
        VideoView videoView = this.B;
        if (videoView == null) {
            t73.J("videoView");
            throw null;
        }
        ButtonOptions buttonOptionsCopy$default = ButtonOptions.copy$default(videoView.getButtonOptions(), false, false, false, false, null, false, false, true, 127, null);
        PlayerView playerView3 = this.A;
        if (playerView3 == null) {
            t73.J("playerView");
            throw null;
        }
        qs5.d(playerView3, buttonOptionsCopy$default, z);
        PlayerView playerView4 = this.A;
        if (playerView4 == null) {
            t73.J("playerView");
            throw null;
        }
        qs5.M(playerView4, z);
        PlayerView playerView5 = this.A;
        if (playerView5 == null) {
            t73.J("playerView");
            throw null;
        }
        VideoView videoView2 = this.B;
        if (videoView2 == null) {
            t73.J("videoView");
            throw null;
        }
        playerView5.setControllerAutoShow(videoView2.getControllerAutoShow());
        PlayerView playerView6 = this.A;
        if (playerView6 == null) {
            t73.J("playerView");
            throw null;
        }
        playerView6.addOnLayoutChangeListener(new nj2(this, z));
        PlayerView playerView7 = this.A;
        if (playerView7 == null) {
            t73.J("playerView");
            throw null;
        }
        VideoView videoView3 = this.B;
        if (videoView3 == null) {
            t73.J("videoView");
            throw null;
        }
        Boolean showSubtitles = videoView3.getButtonOptions().getShowSubtitles();
        if (showSubtitles != null) {
            currentTrackHasSubtitles = showSubtitles.booleanValue();
        } else {
            VideoView videoView4 = this.B;
            if (videoView4 == null) {
                t73.J("videoView");
                throw null;
            }
            currentTrackHasSubtitles = videoView4.getCurrentTrackHasSubtitles();
        }
        playerView7.setShowSubtitleButton(currentTrackHasSubtitles);
        PlayerView playerView8 = this.A;
        if (playerView8 == null) {
            t73.J("playerView");
            throw null;
        }
        q40.i(playerView8, this);
        Object systemService = getSystemService("captioning");
        CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        PlayerView playerView9 = this.A;
        if (playerView9 == null) {
            t73.J("playerView");
            throw null;
        }
        z27 z27Var = new z27(playerView9, this);
        this.H = z27Var;
        if (captioningManager != null) {
            captioningManager.addCaptioningChangeListener(z27Var);
        }
        PlayerView playerView10 = this.A;
        if (playerView10 != null) {
            playerView10.addOnLayoutChangeListener(new md0(1, this));
        } else {
            t73.J("playerView");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        jj2 jj2Var = this.G;
        if (jj2Var != null) {
            z47 z47Var = (z47) jj2Var.h;
            if (((ij2) z47Var.getValue()).canDetectOrientation()) {
                ((ij2) z47Var.getValue()).enable();
            }
        }
        PlayerView playerView = this.A;
        if (playerView == null) {
            t73.J("playerView");
            throw null;
        }
        playerView.setUseController(true);
        PlayerView playerView2 = this.A;
        if (playerView2 == null) {
            t73.J("playerView");
            throw null;
        }
        q40.i(playerView2, this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        this.E = false;
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        this.E = true;
        super.onStop();
    }

    @Override // defpackage.hu7
    public final void e() {
    }
}
