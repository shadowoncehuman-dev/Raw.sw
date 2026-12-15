package expo.modules.video.player;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import androidx.media3.ui.PlayerView;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.f75;
import defpackage.gf4;
import defpackage.gu7;
import defpackage.hx1;
import defpackage.i71;
import defpackage.ml0;
import defpackage.s58;
import defpackage.u45;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.VideoView;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.enums.VideoChangeFrameRateStrategy;
import expo.modules.video.records.BufferOptions;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.PlayerBuilderOptions;
import expo.modules.video.records.ScrubbingModeOptions;
import expo.modules.video.records.SeekTolerance;
import expo.modules.video.records.VideoSize;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/video/player/VideoPlayer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class VideoPlayer extends SharedObject implements AutoCloseable {
    public static final /* synthetic */ wj3[] j0;
    public final ArrayList A;
    public final s58 B;
    public final dv7 C;
    public final zu7 D;
    public final zu7 E;
    public final wx1 F;
    public final z92 G;
    public final d55 H;
    public final t64 I;
    public final s73 J;
    public final wy2 K;
    public VideoSource L;
    public final wy2 M;
    public float N;
    public PlayerStatus O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public float T;
    public boolean U;
    public final wy2 V;
    public final wy2 W;
    public final wy2 X;
    public BufferOptions Y;
    public AudioMixingMode Z;
    public boolean a0;
    public VideoTrack b0;
    public SeekTolerance c0;
    public ScrubbingModeOptions d0;
    public List e0;
    public VideoSize f0;
    public final cj2 g0;
    public final yu7 h0;
    public final wu7 i0;
    public final Context z;

    static {
        ji4 ji4Var = new ji4(VideoPlayer.class, "currentVideoView", "getCurrentVideoView()Lexpo/modules/video/VideoView;", 0);
        jz5 jz5Var = iz5.a;
        j0 = new wj3[]{jz5Var.d(ji4Var), pa3.e(VideoPlayer.class, "playing", "getPlaying()Z", 0, jz5Var), pa3.e(VideoPlayer.class, "commitedSource", "getCommitedSource()Lexpo/modules/video/records/VideoSource;", 0, jz5Var), pa3.e(VideoPlayer.class, "volume", "getVolume()F", 0, jz5Var), pa3.e(VideoPlayer.class, "muted", "getMuted()Z", 0, jz5Var), pa3.e(VideoPlayer.class, "playbackParameters", "getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;", 0, jz5Var), pa3.e(VideoPlayer.class, "keepScreenOnWhilePlaying", "getKeepScreenOnWhilePlaying()Z", 0, jz5Var)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayer(Context context, mh mhVar, VideoSource videoSource, PlayerBuilderOptions playerBuilderOptions) throws qv1 {
        Object next;
        VideoChangeFrameRateStrategy videoChangeFrameRateStrategy;
        yn1 seekForwardIncrement;
        yn1 seekBackwardIncrement;
        super(mhVar.b);
        mhVar.getClass();
        this.z = context;
        pa1 pa1Var = new pa1(context);
        pa1Var.b.y = 1;
        pa1Var.c = true;
        this.A = new ArrayList();
        this.B = new s58(new uu7(this, 0));
        dv7 dv7Var = new dv7();
        this.C = dv7Var;
        this.D = new zu7(this, 1);
        this.E = new zu7(this, 0);
        new cc1(context);
        hx1 hx1Var = new hx1(context, new da1(3, pa1Var), new io(context, 1));
        Looper mainLooper = context.getMainLooper();
        t78.s(!hx1Var.B);
        mainLooper.getClass();
        hx1Var.i = mainLooper;
        t78.s(!hx1Var.B);
        hx1Var.f = new da1(1, dv7Var);
        bo1 bo1Var = bo1.A;
        if (playerBuilderOptions != null && (seekBackwardIncrement = playerBuilderOptions.getSeekBackwardIncrement()) != null) {
            long j = j93.j(yn1.i(seekBackwardIncrement.x, bo1Var), 1L, 999000L);
            t78.g(j > 0);
            t78.s(!hx1Var.B);
            hx1Var.q = j;
        }
        if (playerBuilderOptions != null && (seekForwardIncrement = playerBuilderOptions.getSeekForwardIncrement()) != null) {
            long j2 = j93.j(yn1.i(seekForwardIncrement.x, bo1Var), 1L, 999000L);
            t78.g(j2 > 0);
            t78.s(!hx1Var.B);
            hx1Var.r = j2;
        }
        wx1 wx1VarA = hx1Var.a();
        if (playerBuilderOptions != null && (videoChangeFrameRateStrategy = playerBuilderOptions.getVideoChangeFrameRateStrategy()) != null) {
            int media3Strategy = videoChangeFrameRateStrategy.toMedia3Strategy();
            wx1VarA.z1();
            if (wx1VarA.c0 != media3Strategy) {
                wx1VarA.c0 = media3Strategy;
                wx1VarA.q1(2, 5, Integer.valueOf(media3Strategy));
            }
        }
        this.F = wx1VarA;
        this.H = new d55(mhVar, new WeakReference(this));
        i71 i71Var = new i71(context, wx1VarA);
        i71Var.B = pa3.g(wx1VarA.hashCode(), "ExpoVideoBasicMediaSession_");
        this.I = i71Var.a();
        this.J = new s73(this);
        Boolean bool = Boolean.FALSE;
        this.K = new wy2(bool, new uu7(this, 1));
        this.L = videoSource;
        this.M = new wy2(null, new uu7(this, 2));
        this.N = 1.0f;
        this.O = PlayerStatus.IDLE;
        this.V = new wy2(Float.valueOf(1.0f), new vu7(mhVar, this, 0));
        this.W = new wy2(bool, new vu7(mhVar, this, 1));
        this.X = new wy2(b55.d, new jo(this, 1), new vu7(mhVar, this, 2));
        this.Y = new BufferOptions(null, 0L, false, 0.0d, 15, null);
        this.Z = AudioMixingMode.AUTO;
        this.c0 = new SeekTolerance(0.0d, 0.0d, 3, null);
        this.d0 = new ScrubbingModeOptions(false, false, false, false, false, 31, null);
        this.e0 = dr1.x;
        this.g0 = new cj2(this, mhVar);
        yu7 yu7Var = new yu7(this);
        this.h0 = yu7Var;
        wu7 wu7Var = new wu7(this);
        this.i0 = wu7Var;
        wx1VarA.n.a(yu7Var);
        y61 y61Var = wx1VarA.t;
        y61Var.getClass();
        y61Var.C.a(wu7Var);
        LinkedHashMap linkedHashMap = gu7.f;
        Collection collection = (List) linkedHashMap.get(this);
        linkedHashMap.put(this, collection == null ? new ArrayList() : collection);
        no noVar = gu7.h;
        if (noVar == null) {
            t73.J("audioFocusManager");
            throw null;
        }
        ArrayList arrayList = noVar.z;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t73.d(((WeakReference) next).get(), this));
        if (((WeakReference) next) == null) {
            arrayList.add(new WeakReference(this));
        }
        F0(noVar);
        noVar.f();
        mh mhVarU0 = u0();
        if (mhVarU0 == null) {
            throw new qv1();
        }
        this.G = new z92(mhVarU0, this, this.B, new gf4(21, this));
        qj8.q(mhVar.h, null, null, new lo(this, null, 12), 3);
    }

    public static final PlayerStatus D0(VideoPlayer videoPlayer, int i) {
        if (i == 1) {
            return PlayerStatus.IDLE;
        }
        if (i == 2) {
            return PlayerStatus.LOADING;
        }
        if (i == 3) {
            return PlayerStatus.READY_TO_PLAY;
        }
        if (i != 4) {
            return PlayerStatus.IDLE;
        }
        wx1 wx1Var = videoPlayer.F;
        wx1Var.z1();
        return wx1Var.t0.f != null ? PlayerStatus.ERROR : PlayerStatus.IDLE;
    }

    public static final void E0(VideoPlayer videoPlayer, PlayerStatus playerStatus, u45 u45Var) {
        PlayerStatus playerStatus2 = videoPlayer.O;
        videoPlayer.O = playerStatus;
        PlaybackError playbackError = u45Var != null ? new PlaybackError(u45Var) : null;
        if (playbackError == null && videoPlayer.F.b0() == 4) {
            videoPlayer.Q0(new u65());
        }
        if (videoPlayer.O != playerStatus2) {
            videoPlayer.Q0(new x65(playerStatus, playerStatus2, playbackError));
        }
    }

    public final void F0(cv7 cv7Var) {
        cv7Var.getClass();
        synchronized (this.A) {
            try {
                ArrayList arrayList = this.A;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (t73.d(((WeakReference) it.next()).get(), cv7Var)) {
                        }
                    }
                }
                this.A.add(new WeakReference(cv7Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final double G0() {
        wx1 wx1Var = this.F;
        if (wx1Var.o() == null) {
            return -1.0d;
        }
        if (wx1Var.b0() == 2) {
            return 0.0d;
        }
        return wx1Var.Y() / 1000.0d;
    }

    public final Long H0() {
        jb7 jb7Var = new jb7();
        wx1 wx1Var = this.F;
        if (!wx1Var.y0().p()) {
            wx1Var.y0().n(wx1Var.l0(), jb7Var);
        }
        long j = jb7Var.e;
        if (j == -9223372036854775807L) {
            return null;
        }
        return Long.valueOf(wx1Var.Q0() + j);
    }

    public final Float I0() {
        wx1 wx1Var = this.F;
        if (wx1Var.h() == -9223372036854775807L) {
            return null;
        }
        return Float.valueOf(wx1Var.h() / 1000.0f);
    }

    public final VideoView J0() {
        wj3 wj3Var = j0[0];
        s58 s58Var = this.B;
        s58Var.getClass();
        wj3Var.getClass();
        return (VideoView) ((WeakReference) s58Var.z).get();
    }

    public final boolean K0() {
        wj3 wj3Var = j0[4];
        wy2 wy2Var = this.W;
        wy2Var.getClass();
        wj3Var.getClass();
        return ((Boolean) wy2Var.a).booleanValue();
    }

    public final boolean L0() {
        wj3 wj3Var = j0[1];
        wy2 wy2Var = this.K;
        wy2Var.getClass();
        wj3Var.getClass();
        return ((Boolean) wy2Var.a).booleanValue();
    }

    public final float M0() {
        wj3 wj3Var = j0[3];
        wy2 wy2Var = this.V;
        wy2Var.getClass();
        wj3Var.getClass();
        return ((Number) wy2Var.a).floatValue();
    }

    public final void N0() {
        PlayerView playerView;
        VideoView videoViewJ0 = J0();
        if (t73.d((videoViewJ0 == null || (playerView = videoViewJ0.getPlayerView()) == null) ? null : playerView.getPlayer(), this.F)) {
            a66.m("The player has been notified of disconnection from the player view, even though it's still connected.");
        } else {
            R0(null);
        }
    }

    public final void O0() {
        this.e0 = dr1.x;
        VideoTrack videoTrack = this.b0;
        this.b0 = null;
        Q0(new e75(null, videoTrack));
        VideoSource videoSource = this.L;
        b94 mediaSource = videoSource != null ? videoSource.toMediaSource(this.z) : null;
        wx1 wx1Var = this.F;
        if (mediaSource == null) {
            wx1Var.n();
            wx1Var.b();
            this.a0 = false;
            return;
        }
        wx1Var.z1();
        List listSingletonList = Collections.singletonList(mediaSource);
        wx1Var.z1();
        wx1Var.z1();
        wx1Var.r1(listSingletonList, -1, -9223372036854775807L, true);
        wx1Var.b();
        this.M.a(j0[2], videoSource);
        this.L = null;
        this.a0 = true;
    }

    public final void P0(cv7 cv7Var) {
        cv7Var.getClass();
        synchronized (this.A) {
            ml0.p0(this.A, new ow6(6, cv7Var));
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0200 */
    /* JADX WARN: Code duplicated, block: B:133:? */
    public final void Q0(hm5 hm5Var) {
        ArrayList arrayList;
        VideoPlayer videoPlayer;
        synchronized (this.A) {
            ArrayList arrayList2 = this.A;
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                cv7 cv7Var = (cv7) ((WeakReference) it.next()).get();
                if (cv7Var != null) {
                    arrayList.add(cv7Var);
                }
            }
        }
        if (hm5Var instanceof x65) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                x65 x65Var = (x65) hm5Var;
                ((cv7) it2.next()).onStatusChanged(this, x65Var.e, x65Var.f, x65Var.g);
            }
        } else if (hm5Var instanceof r65) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                r65 r65Var = (r65) hm5Var;
                ((cv7) it3.next()).onIsPlayingChanged(this, r65Var.e, r65Var.f);
            }
        } else if (hm5Var instanceof f75) {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                f75 f75Var = (f75) hm5Var;
                ((cv7) it4.next()).onVolumeChanged(this, f75Var.e, f75Var.f);
            }
        } else if (hm5Var instanceof w65) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                w65 w65Var = (w65) hm5Var;
                ((cv7) it5.next()).onSourceChanged(this, w65Var.e, w65Var.f);
            }
        } else if (hm5Var instanceof t65) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                t65 t65Var = (t65) hm5Var;
                ((cv7) it6.next()).onPlaybackRateChanged(this, t65Var.e, t65Var.f);
            }
        } else if (hm5Var instanceof c75) {
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                ((cv7) it7.next()).onTracksChanged(this, ((c75) hm5Var).e);
            }
        } else if (hm5Var instanceof b75) {
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                ((cv7) it8.next()).onTrackSelectionParametersChanged(this, ((b75) hm5Var).e);
            }
        } else if (hm5Var instanceof a75) {
            Iterator it9 = arrayList.iterator();
            while (it9.hasNext()) {
                ((cv7) it9.next()).onTimeUpdate(this, ((a75) hm5Var).e);
            }
        } else if (hm5Var instanceof u65) {
            Iterator it10 = arrayList.iterator();
            while (it10.hasNext()) {
                ((cv7) it10.next()).onPlayedToEnd(this);
            }
        } else if (hm5Var instanceof s65) {
            Iterator it11 = arrayList.iterator();
            while (it11.hasNext()) {
                s65 s65Var = (s65) hm5Var;
                ((cv7) it11.next()).onMutedChanged(this, s65Var.e, s65Var.f);
            }
        } else if (hm5Var instanceof n65) {
            Iterator it12 = arrayList.iterator();
            while (it12.hasNext()) {
                n65 n65Var = (n65) hm5Var;
                ((cv7) it12.next()).onAudioMixingModeChanged(this, n65Var.e, n65Var.f);
            }
        } else if (hm5Var instanceof e75) {
            Iterator it13 = arrayList.iterator();
            while (it13.hasNext()) {
                e75 e75Var = (e75) hm5Var;
                ((cv7) it13.next()).onVideoTrackChanged(this, e75Var.e, e75Var.f);
            }
        } else {
            if (!(hm5Var instanceof v65)) {
                if (hm5Var instanceof d75) {
                    Iterator it14 = arrayList.iterator();
                    while (it14.hasNext()) {
                        d75 d75Var = (d75) hm5Var;
                        ((cv7) it14.next()).onVideoSourceLoaded(this, d75Var.e, Double.valueOf(d75Var.f), d75Var.g, d75Var.h, d75Var.i);
                    }
                } else {
                    videoPlayer = this;
                    if (hm5Var instanceof z65) {
                        Iterator it15 = arrayList.iterator();
                        while (it15.hasNext()) {
                            z65 z65Var = (z65) hm5Var;
                            ((cv7) it15.next()).onTargetViewChanged(videoPlayer, z65Var.e, z65Var.f);
                        }
                    }
                }
                if (hm5Var.S()) {
                    videoPlayer.m0(hm5Var.V(), hm5Var.T());
                }
            }
            Iterator it16 = arrayList.iterator();
            while (it16.hasNext()) {
                ((cv7) it16.next()).onRenderedFirstFrame(this);
            }
        }
        videoPlayer = this;
        if (hm5Var.S()) {
            videoPlayer.m0(hm5Var.V(), hm5Var.T());
        }
    }

    public final void R0(VideoView videoView) {
        wj3 wj3Var = j0[0];
        s58 s58Var = this.B;
        s58Var.getClass();
        wj3Var.getClass();
        Object obj = ((WeakReference) s58Var.z).get();
        s58Var.z = new WeakReference(videoView);
        ((uu7) s58Var.y).invoke(obj, videoView);
    }

    public final void S0(float f) {
        this.V.a(j0[3], Float.valueOf(f));
    }

    public final void T0() throws qv1 {
        boolean zBindService;
        lx3 lx3VarF;
        d55 d55Var = this.H;
        d55Var.getClass();
        mh mhVarU0 = u0();
        if (mhVarU0 == null) {
            throw new qv1();
        }
        int i = j02.y;
        Context context = this.z;
        context.getClass();
        ReactApplicationContext reactApplicationContextF = mhVarU0.b.f();
        if (reactApplicationContextF != null) {
            Intent intent = new Intent(context, (Class<?>) j02.class);
            intent.setAction("androidx.media3.session.MediaSessionService");
            reactApplicationContextF.startService(intent);
            zBindService = reactApplicationContextF.bindService(intent, d55Var, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } else {
            zBindService = false;
        }
        if (zBindService || (lx3VarF = mhVarU0.f()) == null) {
            return;
        }
        lx3VarF.a("Expo-video has failed to bind with the playback service binder. Make sure that the expo-video config plugin is properly configured to avoid issues with displaying the now playing notification and sustaining background playback.");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        cj2 cj2Var = this.g0;
        wj3[] wj3VarArr = j0;
        wj3 wj3Var = wj3VarArr[6];
        cj2Var.getClass();
        wj3Var.getClass();
        qj8.q(((mh) cj2Var.z).h, null, null, new bv7(cj2Var, null, 0), 3);
        cj2Var.y = false;
        this.J.c.a(s73.e[0], 0L);
        synchronized (this.A) {
            this.A.clear();
        }
        this.H.getClass();
        this.H.getClass();
        this.I.a();
        gu7.f.remove(this);
        no noVar = gu7.h;
        if (noVar == null) {
            t73.J("audioFocusManager");
            throw null;
        }
        P0(noVar);
        ml0.p0(noVar.z, new jo(this, 0));
        noVar.f();
        qo2 qo2Var = qo2.x;
        ra1 ra1Var = xj1.a;
        qj8.q(qo2Var, n04.a, null, new lo(this, null, 13), 2);
        this.L = null;
        this.M.a(wj3VarArr[2], null);
    }

    public final void x0() {
        close();
    }
}
