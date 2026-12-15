package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dv7 implements yt3 {
    public final r61 a;
    public long b;
    public long c;
    public long d;
    public long e;
    public int f;
    public boolean g;
    public final long h;
    public final HashMap i;
    public long j;

    public dv7() {
        r61 r61Var = new r61();
        k("bufferForPlaybackMs", 1000, 0, "0");
        k("bufferForPlaybackAfterRebufferMs", 2000, 0, "0");
        k("minBufferMs", 50000, 1000, "bufferForPlaybackMs");
        k("minBufferMs", 50000, 2000, "bufferForPlaybackAfterRebufferMs");
        k("maxBufferMs", 50000, 50000, "minBufferMs");
        k("backBufferDurationMs", 0, 0, "0");
        this.a = r61Var;
        long jO = sq7.O(50000L);
        this.b = jO;
        this.c = jO;
        this.d = sq7.O(1000L);
        this.e = sq7.O(2000L);
        this.f = -1;
        this.g = false;
        this.h = sq7.O(0L);
        this.i = new HashMap();
        this.j = -1L;
    }

    public static void k(String str, int i, int i2, String str2) {
        t78.f(str + " cannot be less than " + str2, i >= i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.yt3
    public final void a(xt3 xt3Var, jy1[] jy1VarArr) {
        x91 x91Var = (x91) this.i.get(xt3Var.a);
        x91Var.getClass();
        int iMax = this.f;
        if (iMax == -1) {
            int length = jy1VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < length) {
                    jy1 jy1Var = jy1VarArr[i];
                    if (jy1Var != null) {
                        switch (jy1Var.c().c) {
                            case -2:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            case 1:
                                i2 += i3;
                                break;
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 2:
                                i3 = 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                            case 4:
                                i3 = 26214400;
                                i2 += i3;
                                break;
                            default:
                                a66.i();
                                break;
                        }
                        return;
                    }
                    i++;
                } else {
                    iMax = Math.max(13107200, i2);
                }
            }
        }
        x91Var.b = iMax;
        m();
    }

    @Override // defpackage.yt3
    public final boolean b() {
        return false;
    }

    @Override // defpackage.yt3
    public final boolean c() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            if (((x91) it.next()).a) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.yt3
    public final void d(g75 g75Var) {
        HashMap map = this.i;
        if (map.remove(g75Var) != null) {
            m();
        }
        if (map.isEmpty()) {
            this.j = -1L;
        }
    }

    @Override // defpackage.yt3
    public final void e(g75 g75Var) {
        if (this.i.remove(g75Var) != null) {
            m();
        }
    }

    @Override // defpackage.yt3
    public final long f() {
        return this.h;
    }

    @Override // defpackage.yt3
    public final void g(g75 g75Var) {
        long id = Thread.currentThread().getId();
        long j = this.j;
        t78.r("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        this.j = id;
        HashMap map = this.i;
        if (!map.containsKey(g75Var)) {
            map.put(g75Var, new x91());
        }
        x91 x91Var = (x91) map.get(g75Var);
        x91Var.getClass();
        int i = this.f;
        if (i == -1) {
            i = 13107200;
        }
        x91Var.b = i;
        x91Var.a = false;
    }

    @Override // defpackage.yt3
    public final r9 h(g75 g75Var) {
        return this.a;
    }

    @Override // defpackage.yt3
    public final boolean i(xt3 xt3Var) {
        int i;
        x91 x91Var = (x91) this.i.get(xt3Var.a);
        x91Var.getClass();
        r61 r61Var = this.a;
        synchronized (r61Var) {
            i = r61Var.A * r61Var.y;
        }
        boolean z = true;
        boolean z2 = i >= l();
        long jMin = this.b;
        float f = xt3Var.e;
        if (f > 1.0f) {
            jMin = Math.min(sq7.z(jMin, f), this.c);
        }
        long jMax = Math.max(jMin, 500000L);
        long j = xt3Var.d;
        if (j < jMax) {
            if (!this.g && z2) {
                z = false;
            }
            x91Var.a = z;
            if (!z && j < 500000) {
                q40.I("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= this.c || z2) {
            x91Var.a = false;
        }
        return x91Var.a;
    }

    @Override // defpackage.yt3
    public final boolean j(xt3 xt3Var) {
        int i;
        long jC = sq7.C(xt3Var.d, xt3Var.e);
        long jMin = xt3Var.f ? this.e : this.d;
        long j = xt3Var.g;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin <= 0 || jC >= jMin) {
            return true;
        }
        if (this.g) {
            return false;
        }
        r61 r61Var = this.a;
        synchronized (r61Var) {
            i = r61Var.A * r61Var.y;
        }
        return i >= l();
    }

    public final int l() {
        Iterator it = this.i.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((x91) it.next()).b;
        }
        return i;
    }

    public final void m() {
        boolean zIsEmpty = this.i.isEmpty();
        r61 r61Var = this.a;
        if (!zIsEmpty) {
            r61Var.b(l());
            return;
        }
        synchronized (r61Var) {
            if (r61Var.x) {
                r61Var.b(0);
            }
        }
    }
}
