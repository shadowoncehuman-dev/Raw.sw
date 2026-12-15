package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b91 implements gu3 {
    public static final x61 L = new x61(9);
    public qi2 C;
    public t58 D;
    public Handler E;
    public bt2 F;
    public et2 G;
    public Uri H;
    public at2 I;
    public boolean J;
    public final jm4 x;
    public final it2 y;
    public final wo4 z;
    public final CopyOnWriteArrayList B = new CopyOnWriteArrayList();
    public final HashMap A = new HashMap();
    public long K = -9223372036854775807L;

    public b91(jm4 jm4Var, wo4 wo4Var, it2 it2Var) {
        this.x = jm4Var;
        this.y = it2Var;
        this.z = wo4Var;
    }

    public final at2 a(boolean z, Uri uri) {
        HashMap map = this.A;
        at2 at2Var = ((a91) map.get(uri)).A;
        if (at2Var != null && z) {
            if (!uri.equals(this.H)) {
                List list = this.G.e;
                for (int i = 0; i < list.size(); i++) {
                    if (uri.equals(((dt2) list.get(i)).a)) {
                        at2 at2Var2 = this.I;
                        if (at2Var2 != null && at2Var2.o) {
                            break;
                        }
                        this.H = uri;
                        a91 a91Var = (a91) map.get(uri);
                        at2 at2Var3 = a91Var.A;
                        if (at2Var3 != null && at2Var3.o) {
                            this.I = at2Var3;
                            this.F.z(at2Var3);
                            break;
                        }
                        a91Var.f(b(uri));
                        break;
                    }
                }
            }
            a91 a91Var2 = (a91) map.get(uri);
            at2 at2Var4 = a91Var2.A;
            if (!a91Var2.H) {
                a91Var2.H = true;
                if (at2Var4 != null && !at2Var4.o) {
                    a91Var2.c(true);
                }
            }
        }
        return at2Var;
    }

    public final Uri b(Uri uri) {
        ws2 ws2Var;
        at2 at2Var = this.I;
        if (at2Var == null || !at2Var.v.e || (ws2Var = (ws2) at2Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ws2Var.b));
        int i = ws2Var.c;
        if (i != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return builderBuildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i;
        a91 a91Var = (a91) this.A.get(uri);
        if (a91Var.A == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, sq7.c0(a91Var.A.u));
        at2 at2Var = a91Var.A;
        return at2Var.o || (i = at2Var.d) == 2 || i == 1 || a91Var.B + jMax > jElapsedRealtime;
    }

    @Override // defpackage.gu3
    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.z.getClass();
        this.C.G(au3Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.gu3
    public final void j(iu3 iu3Var, long j, long j2) {
        et2 et2Var;
        d15 d15Var = (d15) iu3Var;
        ft2 ft2Var = (ft2) d15Var.C;
        boolean z = ft2Var instanceof at2;
        if (z) {
            String str = ft2Var.a;
            et2 et2Var2 = et2.n;
            Uri uri = Uri.parse(str);
            te2 te2Var = new te2();
            te2Var.a = "0";
            te2Var.l = je4.p("application/x-mpegURL");
            List listSingletonList = Collections.singletonList(new dt2(uri, new ue2(te2Var), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            et2Var = new et2("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            et2Var = (et2) ft2Var;
        }
        this.G = et2Var;
        this.H = ((dt2) et2Var.e.get(0)).a;
        this.B.add(new z81(this));
        List list2 = et2Var.d;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            Uri uri2 = (Uri) list2.get(i);
            this.A.put(uri2, new a91(this, uri2));
        }
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        a91 a91Var = (a91) this.A.get(this.H);
        if (z) {
            a91Var.g((at2) ft2Var, au3Var);
        } else {
            a91Var.c(false);
        }
        this.z.getClass();
        this.C.H(au3Var, 4);
    }

    @Override // defpackage.gu3
    public final void m(iu3 iu3Var, long j, long j2, int i) {
        au3 au3Var;
        d15 d15Var = (d15) iu3Var;
        if (i == 0) {
            long j3 = d15Var.x;
            au3Var = new au3(d15Var.y, j);
        } else {
            long j4 = d15Var.x;
            f31 f31Var = d15Var.y;
            h07 h07Var = d15Var.A;
            au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        }
        this.C.M(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // defpackage.gu3
    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        int i2 = d15Var.z;
        this.z.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3) || ((cause instanceof z21) && ((z21) cause).x == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z = jMin == -9223372036854775807L;
        this.C.K(au3Var, i2, iOException, z);
        return z ? t58.D : new x53(0, jMin, false);
    }
}
