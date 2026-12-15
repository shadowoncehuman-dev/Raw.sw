package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uw implements o55 {
    public final /* synthetic */ BaseAudioPlayer x;

    public uw(BaseAudioPlayer baseAudioPlayer) {
        this.x = baseAudioPlayer;
    }

    public final void C(int i, p55 p55Var, p55 p55Var2) {
        if (i == 1) {
            this.x.N0(y14.R(new Pair("currentTime", Double.valueOf(p55Var2.f / 1000.0d))));
        }
    }

    public final void Q(boolean z) {
        BaseAudioPlayer baseAudioPlayer = this.x;
        Object obj = ((SharedRef) baseAudioPlayer).z;
        baseAudioPlayer.O = z;
        Function1 function1 = baseAudioPlayer.H;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        boolean z2 = !z && (((wx1) ((ExoPlayer) obj)).b0() == 4 || ((wx1) ((ExoPlayer) obj)).b0() == 2);
        if (!z2) {
            baseAudioPlayer.N = z;
        }
        if (z2) {
            return;
        }
        baseAudioPlayer.N0(y14.R(new Pair("playing", Boolean.valueOf(z))));
    }

    public final void c(u45 u45Var) {
        u45Var.getClass();
        this.x.K0(u45Var);
    }

    public final void n(boolean z) {
        this.x.H0();
    }

    public final void q(int i, y54 y54Var) {
        this.x.I0();
    }

    public final void u(int i) {
        BaseAudioPlayer baseAudioPlayer = this.x;
        boolean z = i == 4 && baseAudioPlayer.M != 4;
        baseAudioPlayer.M = i;
        if (z) {
            baseAudioPlayer.N = false;
        }
        baseAudioPlayer.J0(i, z);
    }
}
