package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z91 implements yt3 {
    public static final g06 r;
    public final jb7 a;
    public final hb7 b;
    public final r61 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final i33 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        c33 c33Var = e33.y;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        vj8.b(6, objArr);
        r = e33.i(6, objArr);
    }

    public z91(r61 r61Var, int i, int i2, int i3, int i4, boolean z, Map map) {
        k("bufferForPlaybackMs", 1000, 0, "0");
        k("bufferForPlaybackForLocalPlaybackMs", 1000, 0, "0");
        k("bufferForPlaybackAfterRebufferMs", 2000, 0, "0");
        k("bufferForPlaybackAfterRebufferForLocalPlaybackMs", i4, 0, "0");
        k("minBufferMs", 50000, 1000, "bufferForPlaybackMs");
        k("minBufferForLocalPlaybackMs", i, 1000, "bufferForPlaybackForLocalPlaybackMs");
        k("minBufferMs", 50000, 2000, "bufferForPlaybackAfterRebufferMs");
        k("minBufferForLocalPlaybackMs", i, i4, "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        k("maxBufferMs", i2, 50000, "minBufferMs");
        k("maxBufferForLocalPlaybackMs", i3, i, "minBufferForLocalPlaybackMs");
        k("backBufferDurationMs", 0, 0, "0");
        this.a = new jb7();
        this.b = new hb7();
        this.c = r61Var;
        this.d = sq7.O(50000L);
        this.e = sq7.O(i);
        this.f = sq7.O(i2);
        this.g = sq7.O(i3);
        long jO = sq7.O(1000L);
        this.h = jO;
        this.i = jO;
        this.j = sq7.O(2000L);
        this.k = sq7.O(i4);
        this.l = -1;
        this.m = z;
        this.n = sq7.O(0L);
        this.p = new ConcurrentHashMap();
        this.o = i33.a(map);
        this.q = -1L;
    }

    public static void k(String str, int i, int i2, String str2) {
        t78.k(i >= i2, "%s cannot be less than %s", str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(xt3 xt3Var, jy1[] jy1VarArr) {
        g75 g75Var = xt3Var.a;
        Integer num = (Integer) this.o.get(g75Var.a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        y91 y91Var = (y91) this.p.get(g75Var);
        y91Var.getClass();
        if (iIntValue == -1) {
            boolean zL = l(xt3Var);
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
                                i3 = zL ? 19660800 : 131072000;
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
                    iIntValue = sq7.j(i2, 13107200, 210239488);
                }
            }
        }
        y91Var.c = iIntValue;
        m();
    }

    public final boolean b() {
        return false;
    }

    public final boolean c() {
        Iterator it = this.p.values().iterator();
        while (it.hasNext()) {
            if (((y91) it.next()).b) {
                return false;
            }
        }
        return true;
    }

    public final void d(g75 g75Var) {
        ConcurrentHashMap concurrentHashMap = this.p;
        y91 y91Var = (y91) concurrentHashMap.get(g75Var);
        if (y91Var != null) {
            int i = y91Var.a - 1;
            y91Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(g75Var);
                m();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.q = -1L;
        }
    }

    public final void e(g75 g75Var) {
        ConcurrentHashMap concurrentHashMap = this.p;
        y91 y91Var = (y91) concurrentHashMap.get(g75Var);
        if (y91Var != null) {
            int i = y91Var.a - 1;
            y91Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(g75Var);
                m();
            }
        }
    }

    public final long f() {
        return this.n;
    }

    public final void g(g75 g75Var) {
        long id = Thread.currentThread().getId();
        long j = this.q;
        t78.r("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        this.q = id;
        ConcurrentHashMap concurrentHashMap = this.p;
        y91 y91Var = (y91) concurrentHashMap.get(g75Var);
        if (y91Var == null) {
            y91 y91Var2 = new y91();
            y91Var2.a = 1;
            concurrentHashMap.put(g75Var, y91Var2);
        } else {
            y91Var.a++;
        }
        y91 y91Var3 = (y91) concurrentHashMap.get(g75Var);
        y91Var3.getClass();
        Integer num = (Integer) this.o.get(g75Var.a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        y91Var3.c = iIntValue;
        y91Var3.b = false;
    }

    public final r9 h(g75 g75Var) {
        n21 n21Var = new n21();
        n21Var.z = this;
        n21Var.x = new HashMap();
        n21Var.y = g75Var;
        return n21Var;
    }

    public final boolean i(xt3 xt3Var) {
        int i;
        g75 g75Var = xt3Var.a;
        long j = xt3Var.d;
        y91 y91Var = (y91) this.p.get(g75Var);
        y91Var.getClass();
        y91 y91Var2 = (y91) this.p.get(g75Var);
        y91Var2.getClass();
        synchronized (y91Var2) {
            i = y91Var2.d;
        }
        int i2 = i * this.c.y;
        y91 y91Var3 = (y91) this.p.get(g75Var);
        y91Var3.getClass();
        boolean z = i2 >= y91Var3.c;
        if (g75Var.equals(g75.c)) {
            return !z;
        }
        boolean zL = l(xt3Var);
        long jMin = zL ? this.e : this.d;
        long j2 = zL ? this.g : this.f;
        float f = xt3Var.e;
        if (f > 1.0f) {
            jMin = Math.min(sq7.z(jMin, f), j2);
        }
        if (j < Math.max(jMin, 500000L)) {
            boolean z2 = (zL ? this.m : false) || !z;
            y91Var.b = z2;
            if (!z2 && j < 500000) {
                q40.I("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= j2 || z) {
            y91Var.b = false;
        }
        return y91Var.b;
    }

    public final boolean j(xt3 xt3Var) {
        long jMin;
        int i;
        boolean zL = l(xt3Var);
        g75 g75Var = xt3Var.a;
        long jC = sq7.C(xt3Var.d, xt3Var.e);
        if (xt3Var.f) {
            jMin = zL ? this.k : this.j;
        } else {
            jMin = zL ? this.i : this.h;
        }
        long j = xt3Var.g;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin <= 0 || jC >= jMin) {
            return true;
        }
        if (!(zL ? this.m : false)) {
            y91 y91Var = (y91) this.p.get(g75Var);
            y91Var.getClass();
            synchronized (y91Var) {
                i = y91Var.d;
            }
            int i2 = i * this.c.y;
            y91 y91Var2 = (y91) this.p.get(g75Var);
            y91Var2.getClass();
            if (i2 >= y91Var2.c) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(xt3 xt3Var) {
        kb7 kb7Var = xt3Var.b;
        u54 u54Var = kb7Var.m(kb7Var.g(xt3Var.c.a, this.b).c, this.a, 0L).b.b;
        if (u54Var == null) {
            return false;
        }
        String scheme = u54Var.a.getScheme();
        return TextUtils.isEmpty(scheme) || r.contains(scheme);
    }

    public final void m() {
        ConcurrentHashMap concurrentHashMap = this.p;
        boolean zIsEmpty = concurrentHashMap.isEmpty();
        r61 r61Var = this.c;
        int i = 0;
        if (zIsEmpty) {
            synchronized (r61Var) {
                if (r61Var.x) {
                    r61Var.b(0);
                }
            }
        } else {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                i += ((y91) it.next()).c;
            }
            r61Var.b(i);
        }
    }
}
