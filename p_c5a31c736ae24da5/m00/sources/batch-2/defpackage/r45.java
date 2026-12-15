package defpackage;

import expo.modules.audio.BaseAudioPlayer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface r45 {
    static void p(r45 r45Var, Float f) {
        nt0 nt0Var;
        BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) r45Var;
        mh mhVarU0 = baseAudioPlayer.u0();
        if (mhVarU0 == null || (nt0Var = mhVarU0.h) == null) {
            return;
        }
        qj8.q(nt0Var, null, null, new cz1(f, baseAudioPlayer, true, (rt0) null), 3);
    }

    Map q();
}
