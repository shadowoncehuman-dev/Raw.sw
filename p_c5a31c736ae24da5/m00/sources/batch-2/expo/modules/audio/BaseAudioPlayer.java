package expo.modules.audio;

import androidx.media3.exoplayer.ExoPlayer;
import defpackage.dr0;
import defpackage.r45;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/audio/BaseAudioPlayer;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Landroidx/media3/exoplayer/ExoPlayer;", "Lr45;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseAudioPlayer extends SharedRef<ExoPlayer> implements r45 {
    public final double B;
    public final String C;
    public final String D;
    public boolean E;
    public boolean F;
    public float G;
    public Function1 H;
    public t4 I;
    public pj2 J;
    public final nt0 K;
    public uw L;
    public int M;
    public boolean N;
    public boolean O;
    public ny6 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAudioPlayer(wx1 wx1Var, mh mhVar, double d, String str) {
        super(wx1Var, mhVar.b);
        mhVar.getClass();
        this.B = d;
        this.C = str;
        this.D = dr0.e();
        this.G = 1.0f;
        ra1 ra1Var = xj1.a;
        this.K = zj4.c(n04.a);
        this.M = 1;
    }

    public final double E0() {
        return ((wx1) ((ExoPlayer) this.z)).Q0() / 1000.0d;
    }

    public final double F0() {
        wx1 wx1Var = (wx1) ((ExoPlayer) this.z);
        if (wx1Var.getDuration() != -9223372036854775807L) {
            return wx1Var.getDuration() / 1000.0d;
        }
        return 0.0d;
    }

    public final boolean G0() {
        return ((wx1) ((ExoPlayer) this.z)).f0();
    }

    public void H0() {
        N0(null);
    }

    public void I0() {
        N0(null);
    }

    public void J0(int i, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("didJustFinish", Boolean.TRUE);
            linkedHashMap.put("playing", Boolean.FALSE);
        }
        N0(linkedHashMap);
    }

    public void K0(u45 u45Var) {
        u45Var.getClass();
    }

    public final void L0() {
        ((wx1) ((ExoPlayer) this.z)).S(false);
    }

    public void M0() {
        uw uwVar = this.L;
        Object obj = this.z;
        if (uwVar != null) {
            ((wx1) ((ExoPlayer) obj)).p0(uwVar);
        }
        zj4.j(this.K, null);
        ((wx1) ((ExoPlayer) obj)).k1();
    }

    public final void N0(Map map) {
        Map mapQ = q();
        if (map != null) {
            mapQ = x14.W(mapQ, map);
        }
        m0(this.C, mapQ);
    }

    public final void O0() {
        ny6 ny6Var = this.P;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        this.P = qj8.q(this.K, null, null, new z7(7, null, new bc2(new bc2(new vw(this, null, 1), 0, new q31(1, new ii(3, null, this))), 3, new vw(this, null, 2))), 3);
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void x0() {
        t4 t4Var = this.I;
        if (t4Var != null) {
            t4Var.invoke();
        }
        this.I = null;
        ra1 ra1Var = xj1.a;
        qj8.q(qo2.x, n04.a, null, new vw(this, null, 0), 2);
    }
}
