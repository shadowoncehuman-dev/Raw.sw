package defpackage;

import android.media.AudioTrack;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zr {
    public final yr a;
    public final int b;
    public final no2 c;
    public int d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;

    public zr(AudioTrack audioTrack, no2 no2Var) {
        this.a = new yr(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = no2Var;
        a(0);
    }

    public final void a(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = -9223372036854775807L;
            this.e = System.nanoTime() / 1000;
            this.f = 10000L;
            return;
        }
        if (i == 1) {
            this.f = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000L;
        } else if (i == 4) {
            this.f = 500000L;
        } else {
            a2.f();
        }
    }
}
