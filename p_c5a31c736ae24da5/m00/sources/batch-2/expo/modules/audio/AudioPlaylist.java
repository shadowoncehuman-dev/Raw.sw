package expo.modules.audio;

import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.da1;
import defpackage.ea1;
import defpackage.ow3;
import defpackage.t78;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lexpo/modules/audio/AudioPlaylist;", "Lexpo/modules/audio/BaseAudioPlayer;", "Low3;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioPlaylist extends BaseAudioPlayer implements ow3 {
    public ArrayList Q;
    public float R;
    public int S;
    public boolean T;
    public final t64 U;
    public final oq V;
    public bp W;

    public AudioPlaylist(ReactApplicationContext reactApplicationContext, mh mhVar, List list, double d, s58 s58Var) {
        mhVar.getClass();
        list.getClass();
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
        ga1 ga1Var = new ga1(reactApplicationContext);
        ga1Var.b = s58Var;
        ea1 ea1Var = ga1Var.a;
        if (s58Var != ea1Var.d) {
            ea1Var.d = s58Var;
            ea1Var.b.clear();
            ea1Var.c.clear();
        }
        t78.s(!hx1Var.B);
        hx1Var.d = new da1(2, ga1Var);
        super(hx1Var.a(), mhVar, d, "playlistStatusUpdate");
        this.Q = new ArrayList(list);
        this.R = 1.0f;
        this.U = u53.e(reactApplicationContext, (q55) this.z, new jd(6, this));
        this.V = new oq(mhVar, new WeakReference(this));
        uw uwVar = new uw(this);
        this.L = uwVar;
        ((wx1) ((ExoPlayer) this.z)).n.a(uwVar);
        O0();
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void H0() {
        N0(y14.R(new Pair("isLoaded", Boolean.valueOf(((wx1) ((ExoPlayer) this.z)).b0() == 3))));
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void I0() {
        int iL0 = ((wx1) ((ExoPlayer) this.z)).l0();
        int i = this.S;
        if (iL0 != i) {
            m0("trackChanged", x14.U(new Pair[]{new Pair("previousIndex", Integer.valueOf(i)), new Pair("currentIndex", Integer.valueOf(iL0))}));
            N0(null);
            this.S = iL0;
        }
        N0(null);
    }

    @Override // defpackage.ow3
    public final oq J() {
        return this.V;
    }

    @Override // defpackage.ow3
    public final void K(boolean z) {
        this.T = z;
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void K0(u45 u45Var) {
        u45Var.getClass();
        N0(y14.R(new Pair("error", x14.U(new Pair[]{new Pair("message", u45Var.getMessage()), new Pair(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, Integer.valueOf(u45Var.x))}))));
    }

    @Override // expo.modules.audio.BaseAudioPlayer
    public final void M0() {
        this.V.A = true;
        this.U.a();
        if (this.T) {
            this.V.getClass();
        }
        this.V.g();
        super.M0();
    }

    public final void P0() {
        if (i()) {
            K(false);
            J().getClass();
        }
    }

    public final LoopMode Q0() {
        wx1 wx1Var = (wx1) ((ExoPlayer) this.z);
        wx1Var.z1();
        int i = wx1Var.I;
        if (i != 1) {
            return i != 2 ? LoopMode.NONE : LoopMode.ALL;
        }
        return LoopMode.SINGLE;
    }

    public final int R0() {
        return ((wx1) ((ExoPlayer) this.z)).y0().o();
    }

    public final void S0(LoopMode loopMode) {
        loopMode.getClass();
        ExoPlayer exoPlayer = (ExoPlayer) this.z;
        int i = qq.a[loopMode.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i != 3) {
                    c82.b();
                    return;
                }
                i2 = 0;
            }
        }
        ((wx1) exoPlayer).n0(i2);
        N0(y14.R(new Pair("loop", loopMode.getValue())));
    }

    @Override // defpackage.ow3
    public final boolean i() {
        return this.T;
    }

    @Override // defpackage.r45
    public final Map q() {
        Object obj = this.z;
        wx1 wx1Var = (wx1) ((ExoPlayer) obj);
        wx1Var.z1();
        boolean z = wx1Var.f0 == 0.0f;
        boolean z2 = wx1Var.b0() == 3;
        boolean z3 = wx1Var.b0() == 2;
        boolean zF0 = z3 ? this.N : wx1Var.f0();
        Pair pair = new Pair("id", this.D);
        Pair pair2 = new Pair("currentIndex", Integer.valueOf(((wx1) ((ExoPlayer) obj)).l0()));
        Pair pair3 = new Pair("trackCount", Integer.valueOf(R0()));
        Pair pair4 = new Pair("currentTime", Double.valueOf(E0()));
        Pair pair5 = new Pair("duration", Double.valueOf(F0()));
        Pair pair6 = new Pair("playing", Boolean.valueOf(zF0));
        Pair pair7 = new Pair("isBuffering", Boolean.valueOf(z3));
        Pair pair8 = new Pair("isLoaded", Boolean.valueOf(wx1Var.b0() != 4 ? z2 : true));
        Pair pair9 = new Pair("playbackRate", Float.valueOf(wx1Var.f0() ? wx1Var.e().a : this.R));
        Pair pair10 = new Pair("muted", Boolean.valueOf(z));
        wx1Var.z1();
        return x14.U(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair("volume", Float.valueOf(wx1Var.f0)), new Pair("loop", Q0().getValue()), new Pair("didJustFinish", Boolean.FALSE)});
    }

    @Override // defpackage.ow3
    public final void B(AudioLockScreenOptions audioLockScreenOptions) {
    }

    @Override // defpackage.ow3
    public final void G(Metadata metadata) {
    }
}
