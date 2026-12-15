package expo.modules.audio;

import android.media.audiofx.Visualizer;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.da1;
import defpackage.ow3;
import defpackage.t78;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lexpo/modules/audio/AudioPlayer;", "Lexpo/modules/audio/BaseAudioPlayer;", "Low3;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioPlayer extends BaseAudioPlayer implements ow3 {
    public static final String X = iz5.a.b(AudioPlayer.class).j();
    public boolean Q;
    public boolean R;
    public boolean S;
    public final t64 T;
    public final oq U;
    public boolean V;
    public Visualizer W;

    public AudioPlayer(ReactApplicationContext reactApplicationContext, mh mhVar, b94 b94Var, double d, long j) {
        mhVar.getClass();
        hx1 hx1Var = new hx1(reactApplicationContext);
        Looper mainLooper = reactApplicationContext.getMainLooper();
        t78.s(!hx1Var.B);
        mainLooper.getClass();
        hx1Var.i = mainLooper;
        yn ynVar = yn.i;
        t78.s(!hx1Var.B);
        hx1Var.k = ynVar;
        t78.s(!hx1Var.B);
        hx1Var.l = true;
        t78.s(!hx1Var.B);
        hx1Var.r = 10000L;
        t78.s(!hx1Var.B);
        hx1Var.q = 10000L;
        if (j > 0) {
            HashMap map = new HashMap();
            map.put(g75.c.a, 144179200);
            int i = (int) j;
            int i2 = i < 50000 ? 50000 : i;
            z91.k("bufferForPlaybackMs", 1000, 0, "0");
            z91.k("bufferForPlaybackAfterRebufferMs", 2000, 0, "0");
            z91.k("minBufferMs", 50000, 1000, "bufferForPlaybackMs");
            z91.k("minBufferMs", 50000, 2000, "bufferForPlaybackAfterRebufferMs");
            z91.k("maxBufferMs", i2, 50000, "minBufferMs");
            z91 z91Var = new z91(new r61(), 50000, i2, i2, 2000, false, map);
            t78.s(!hx1Var.B);
            hx1Var.f = new da1(1, z91Var);
        }
        super(hx1Var.a(), mhVar, d, "playbackStatusUpdate");
        this.Q = true;
        this.T = u53.e(reactApplicationContext, (q55) this.z, new jd(5, this));
        this.U = new oq(mhVar, new WeakReference(this));
        new z47(new lh(mhVar, 1));
        uw uwVar = new uw(this);
        this.L = uwVar;
        ((wx1) ((ExoPlayer) this.z)).n.a(uwVar);
        if (b94Var != null) {
            this.M = 1;
            wx1 wx1Var = (wx1) ((ExoPlayer) this.z);
            wx1Var.z1();
            List listSingletonList = Collections.singletonList(b94Var);
            wx1Var.z1();
            wx1Var.z1();
            wx1Var.r1(listSingletonList, -1, -9223372036854775807L, true);
            wx1Var.b();
            O0();
        }
    }

    @Override // defpackage.ow3
    public final oq J() {
        return this.U;
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void J0(int i, boolean z) {
        String str;
        if (i == 1) {
            str = "idle";
        } else if (i == 2) {
            str = "buffering";
        } else if (i != 3) {
            str = i != 4 ? "unknown" : "ended";
        } else {
            str = "ready";
        }
        LinkedHashMap linkedHashMapV = x14.V(new Pair[]{new Pair("playbackState", str)});
        if (z) {
            linkedHashMapV.put("didJustFinish", Boolean.TRUE);
            linkedHashMapV.put("playing", Boolean.FALSE);
        }
        N0(linkedHashMapV);
    }

    @Override // defpackage.ow3
    public final void K(boolean z) {
        this.S = z;
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void K0(u45 u45Var) {
        u45Var.getClass();
        N0(y14.R(new Pair("error", u45Var.getMessage())));
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void M0() {
        this.T.a();
        boolean z = this.S;
        oq oqVar = this.U;
        if (z) {
            oqVar.getClass();
        }
        oqVar.g();
        Visualizer visualizer = this.W;
        if (visualizer != null) {
            visualizer.release();
        }
        super.M0();
    }

    @Override // defpackage.ow3
    public final boolean i() {
        return this.S;
    }

    @Override // defpackage.r45
    public final Map q() {
        String str;
        wx1 wx1Var = (wx1) ((ExoPlayer) this.z);
        wx1Var.z1();
        boolean z = wx1Var.f0 == 0.0f;
        wx1Var.z1();
        boolean z2 = wx1Var.I == 1;
        boolean z3 = wx1Var.b0() == 3;
        boolean z4 = wx1Var.b0() == 2;
        boolean zF0 = z4 ? this.N : wx1Var.f0();
        Pair pair = new Pair("id", this.D);
        Pair pair2 = new Pair("currentTime", Double.valueOf(E0()));
        int iB0 = wx1Var.b0();
        if (iB0 == 1) {
            str = "idle";
        } else if (iB0 == 2) {
            str = "buffering";
        } else if (iB0 != 3) {
            str = iB0 != 4 ? "unknown" : "ended";
        } else {
            str = "ready";
        }
        Pair pair3 = new Pair("playbackState", str);
        Pair pair4 = new Pair("timeControlStatus", zF0 ? "playing" : "paused");
        Pair pair5 = new Pair("reasonForWaitingToPlay", null);
        Pair pair6 = new Pair("mute", Boolean.valueOf(z));
        Pair pair7 = new Pair("duration", Double.valueOf(F0()));
        Pair pair8 = new Pair("playing", Boolean.valueOf(zF0));
        Pair pair9 = new Pair("loop", Boolean.valueOf(z2));
        Pair pair10 = new Pair("didJustFinish", Boolean.FALSE);
        Pair pair11 = new Pair("isLoaded", Boolean.valueOf(wx1Var.b0() == 4 ? true : z3));
        Pair pair12 = new Pair("playbackRate", Float.valueOf(wx1Var.e().a));
        Pair pair13 = new Pair("shouldCorrectPitch", Boolean.valueOf(this.Q));
        Pair pair14 = new Pair("isBuffering", Boolean.valueOf(z4));
        Pair pair15 = new Pair("isLive", Boolean.valueOf(wx1Var.S0()));
        long jH = wx1Var.h();
        return x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, new Pair("currentOffsetFromLive", jH == -9223372036854775807L ? null : Double.valueOf(jH / 1000.0d)), new Pair("error", null)});
    }

    @Override // expo.modules.audio.BaseAudioPlayer, expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        this.U.A = true;
        super.x0();
    }

    @Override // defpackage.ow3
    public final void B(AudioLockScreenOptions audioLockScreenOptions) {
    }

    @Override // defpackage.ow3
    public final void G(Metadata metadata) {
    }
}
