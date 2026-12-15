package defpackage;

import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ea1 {
    public final r81 a;
    public t21 d;
    public v60 f;
    public wo4 g;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public boolean e = true;

    public ea1(r81 r81Var, v60 v60Var) {
        this.a = r81Var;
        this.f = v60Var;
    }

    public final y84 a(int i) {
        j37 ca1Var;
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.c;
        y84 y84Var = (y84) map.get(numValueOf);
        if (y84Var != null) {
            return y84Var;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        HashMap map2 = this.b;
        j37 ca1Var2 = (j37) map2.get(numValueOf2);
        if (ca1Var2 == null) {
            t21 t21Var = this.d;
            t21Var.getClass();
            if (i != 0) {
                if (i == 1) {
                    ca1Var = new ca1(SsMediaSource.Factory.class.asSubclass(y84.class), t21Var, 1);
                } else if (i == 2) {
                    ca1Var = new ca1(HlsMediaSource.Factory.class.asSubclass(y84.class), t21Var, 2);
                } else if (i == 3) {
                    ca1Var = new da1(0, Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(y84.class));
                } else if (i == 4) {
                    ca1Var2 = new ca1(this, t21Var, 3);
                } else {
                    p70.s(pa3.g(i, "Unrecognized contentType: "));
                    ca1Var2 = null;
                }
                ca1Var2 = ca1Var;
            } else {
                ca1Var2 = new ca1(DashMediaSource.Factory.class.asSubclass(y84.class), t21Var, 0);
            }
            map2.put(Integer.valueOf(i), ca1Var2);
        }
        y84 y84Var2 = (y84) ca1Var2.get();
        wo4 wo4Var = this.g;
        if (wo4Var != null) {
            y84Var2.e(wo4Var);
        }
        y84Var2.a(this.f);
        y84Var2.c(this.e);
        y84Var2.b();
        map.put(Integer.valueOf(i), y84Var2);
        return y84Var2;
    }
}
