package expo.modules.audio;

import android.media.AudioRecord;
import defpackage.dr0;
import expo.modules.kotlin.sharedobjects.SharedObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/audio/AudioStream;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioStream extends SharedObject {
    public final String A;
    public AudioRecord B;
    public ny6 C;
    public final nt0 D;
    public int E;
    public int F;
    public boolean G;
    public long H;
    public tr I;
    public final Object J;
    public final AudioStreamOptions z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioStream(mh mhVar, AudioStreamOptions audioStreamOptions) {
        super(mhVar.b);
        mhVar.getClass();
        audioStreamOptions.getClass();
        this.z = audioStreamOptions;
        this.A = dr0.e();
        ra1 ra1Var = xj1.a;
        this.D = zj4.c(m91.x);
        this.J = new Object();
    }

    public final void D0() {
        lx3 lx3VarF;
        nt0 nt0Var;
        if (this.G) {
            this.G = false;
            ny6 ny6Var = this.C;
            if (ny6Var != null) {
                ny6Var.i(null);
            }
            this.C = null;
            AudioRecord audioRecord = this.B;
            if (audioRecord != null) {
                audioRecord.stop();
            }
            AudioRecord audioRecord2 = this.B;
            if (audioRecord2 != null) {
                audioRecord2.release();
            }
            this.B = null;
            mh mhVarU0 = u0();
            if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                qj8.q(nt0Var, null, null, new aq(1, null, this), 3);
            }
            synchronized (this.J) {
                tr trVar = this.I;
                if (trVar != null) {
                    try {
                        trVar.b();
                    } catch (Exception e) {
                        mh mhVarU1 = u0();
                        if (mhVarU1 != null && (lx3VarF = mhVarU1.f()) != null) {
                            lx3VarF.b(ix3.C, "AudioStream: failed to auto-finalize file recording on stream stop", e);
                        }
                    }
                    this.I = null;
                }
            }
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        lx3 lx3VarF;
        D0();
        synchronized (this.J) {
            try {
                tr trVar = this.I;
                if (trVar != null) {
                    trVar.b();
                }
            } catch (Exception e) {
                mh mhVarU0 = u0();
                if (mhVarU0 != null && (lx3VarF = mhVarU0.f()) != null) {
                    lx3VarF.b(ix3.C, "AudioStream: Failed to finalise file recording during cleanup", e);
                }
            }
            this.I = null;
        }
    }
}
