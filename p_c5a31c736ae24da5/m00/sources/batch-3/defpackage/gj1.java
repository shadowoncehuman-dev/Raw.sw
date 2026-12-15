package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gj1 implements li1, il2, q64 {
    public Object A;
    public Object B;
    public long x;
    public Object y;
    public Serializable z;

    public /* synthetic */ gj1(fp8 fp8Var) {
        this.B = fp8Var;
    }

    @Override // defpackage.li1
    public File P(rk3 rk3Var) {
        String strP = ((be1) this.y).p(rk3Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strP + " for for Key: " + rk3Var);
        }
        try {
            r21 r21VarB = k().B(strP);
            if (r21VarB != null) {
                return ((File[]) r21VarB.x)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // defpackage.q64
    public void a(int i, jk6 jk6Var) {
        Bundle bundle = Bundle.EMPTY;
        boolean zIsEmpty = bundle.isEmpty();
        Bundle bundle2 = jk6Var.c;
        if (zIsEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        d74 d74Var = ((x74) this.B).k;
        String str = jk6Var.b;
        d74Var.getClass();
        if (TextUtils.isEmpty(str)) {
            p70.s("event cannot be null or empty");
        } else {
            ((y64) d74Var.y).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // defpackage.li1
    public synchronized void clear() {
        try {
            try {
                fj1 fj1VarK = k();
                fj1VarK.close();
                qq7.a(fj1VarK.x);
                synchronized (this) {
                    this.B = null;
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
                }
                synchronized (this) {
                    this.B = null;
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.B = null;
                throw th;
            }
        }
    }

    @Override // defpackage.q64
    public void f(int i, m55 m55Var) {
        x74 x74Var = (x74) this.B;
        p75 p75Var = x74Var.g.t;
        int i2 = p75Var.m0(20) ? 4 : 0;
        if (x74Var.q != i2) {
            x74Var.q = i2;
            ((y64) x74Var.k.y).a.setFlags(i2 | 3);
        }
        x74Var.M(p75Var);
    }

    public void g(Throwable th) {
        if (this != ((x74) ((gj1) this.B).B).p) {
            return;
        }
        q40.I("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // defpackage.li1
    public void h0(rk3 rk3Var, t58 t58Var) {
        ri1 ri1Var;
        String strP = ((be1) this.y).p(rk3Var);
        be1 be1Var = (be1) this.A;
        synchronized (be1Var) {
            ri1Var = (ri1) ((HashMap) be1Var.y).get(strP);
            if (ri1Var == null) {
                k66 k66Var = (k66) be1Var.z;
                synchronized (((ArrayDeque) k66Var.x)) {
                    ri1Var = (ri1) ((ArrayDeque) k66Var.x).poll();
                }
                if (ri1Var == null) {
                    ri1Var = new ri1();
                }
                ((HashMap) be1Var.y).put(strP, ri1Var);
            }
            ri1Var.b++;
        }
        ri1Var.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strP + " for for Key: " + rk3Var);
            }
            try {
                fj1 fj1VarK = k();
                if (fj1VarK.B(strP) == null) {
                    cj2 cj2VarQ = fj1VarK.q(strP);
                    if (cj2VarQ == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strP));
                    }
                    try {
                        if (((tr1) t58Var.y).m(t58Var.z, cj2VarQ.l(), (hy4) t58Var.A)) {
                            fj1.e((fj1) cj2VarQ.B, cj2VarQ, true);
                            cj2VarQ.y = true;
                        }
                        if (!cj2VarQ.y) {
                            try {
                                cj2VarQ.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!cj2VarQ.y) {
                            try {
                                cj2VarQ.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            ((be1) this.A).v(strP);
        } catch (Throwable th2) {
            ((be1) this.A).v(strP);
            throw th2;
        }
    }

    @Override // defpackage.q64
    public void j(int i, uk6 uk6Var, boolean z, boolean z2, int i2) {
        x74 x74Var = (x74) this.B;
        x74Var.M(x74Var.g.t);
    }

    public synchronized fj1 k() {
        try {
            if (((fj1) this.B) == null) {
                this.B = fj1.J((File) this.z, this.x);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (fj1) this.B;
    }

    public void l() {
        x74 x74Var = (x74) this.B;
        p75 p75Var = x74Var.g.t;
        p75Var.C().getClass();
        ((y64) x74Var.k.y).a.setPlaybackToLocal((p75Var.m0(21) ? p75Var.A() : yn.i).b());
    }

    public void m(y54 y54Var) {
        s();
        x74 x74Var = (x74) this.B;
        d74 d74Var = x74Var.k;
        if (y54Var == null) {
            ((y64) d74Var.y).a.setRatingType(0);
        } else {
            ((y64) d74Var.y).a.setRatingType(kq3.e(y54Var.d.i));
        }
        x74Var.M(x74Var.g.t);
    }

    public void n(int i, p75 p75Var) {
        x74 x74Var = (x74) this.B;
        r(p75Var.W0());
        o(p75Var.m0(18) ? p75Var.e0() : d64.K);
        p75Var.X0();
        s();
        q(p75Var.F0());
        p(p75Var.x0());
        p75Var.C();
        l();
        int i2 = p75Var.m0(20) ? 4 : 0;
        if (x74Var.q != i2) {
            x74Var.q = i2;
            ((y64) x74Var.k.y).a.setFlags(i2 | 3);
        }
        m(p75Var.V0());
    }

    public void o(d64 d64Var) {
        x74 x74Var = (x74) this.B;
        d74 d74Var = x74Var.k;
        CharSequence queueTitle = ((b54) ((j18) d74Var.z).y).a.getQueueTitle();
        CharSequence charSequence = d64Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        p75 p75Var = x74Var.g.t;
        if (!x74Var.v.a(17) || !p75Var.k().a(17)) {
            charSequence = null;
        }
        ((y64) d74Var.y).a.setQueueTitle(charSequence);
    }

    public void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        x74 x74Var = (x74) ((gj1) this.B).B;
        if (this != x74Var.p) {
            return;
        }
        x74.D(x74Var.k, kq3.b((d64) this.y, (String) this.z, (Uri) this.A, this.x, bitmap));
        final l74 l74Var = x74Var.g;
        final int i = 1;
        sq7.S(l74Var.o, new Runnable() { // from class: f74
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                l74 l74Var2 = l74Var;
                switch (i2) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        j74 j74Var = l74Var2.u;
                        if (j74Var != null) {
                            l74Var2.t.p0(j74Var);
                        }
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        l74Var2.getClass();
                        break;
                    case 2:
                        l74.a(l74Var2);
                        break;
                    default:
                        l74Var2.t();
                        break;
                }
            }
        });
    }

    public void p(int i) {
        d74 d74Var = ((x74) this.B).k;
        int i2 = kq3.a;
        int i3 = 0;
        if (i != 0) {
            if (i == 1) {
                i3 = 1;
            } else if (i != 2) {
                q40.I("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                i3 = 2;
            }
        }
        y64 y64Var = (y64) d74Var.y;
        if (y64Var.j != i3) {
            y64Var.j = i3;
            synchronized (y64Var.d) {
                int iBeginBroadcast = y64Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y64Var.f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((iw2) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).d(i3);
                        } catch (RemoteException | SecurityException e) {
                            q40.m("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public void q(boolean z) {
        d74 d74Var = ((x74) this.B).k;
        int i = kq3.a;
        y64 y64Var = (y64) d74Var.y;
        if (y64Var.k != (z ? 1 : 0)) {
            y64Var.k = z ? 1 : 0;
            synchronized (y64Var.d) {
                int iBeginBroadcast = y64Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y64Var.f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((iw2) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).z(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            q40.m("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public void r(kb7 kb7Var) {
        t(kb7Var);
        s();
    }

    public void s() {
        Bitmap bitmap;
        Uri uri;
        x74 x74Var = (x74) this.B;
        l74 l74Var = x74Var.g;
        p75 p75Var = l74Var.t;
        y54 y54VarV0 = p75Var.V0();
        d64 d64VarX0 = p75Var.X0();
        long duration = -9223372036854775807L;
        if ((!p75Var.m0(16) || !p75Var.S0()) && p75Var.m0(16)) {
            duration = p75Var.getDuration();
        }
        String str = y54VarV0 != null ? y54VarV0.a : "";
        Uri uri2 = (y54VarV0 == null || (uri = y54VarV0.f.a) == null) ? null : uri;
        if (Objects.equals((d64) this.y, d64VarX0) && Objects.equals((String) this.z, str) && Objects.equals((Uri) this.A, uri2) && this.x == duration) {
            return;
        }
        this.z = str;
        this.A = uri2;
        this.y = d64VarX0;
        this.x = duration;
        et3 et3VarK = l74Var.m.k(d64VarX0);
        if (et3VarK != null) {
            x74Var.p = null;
            if (et3VarK.isDone()) {
                try {
                    bitmap = (Bitmap) vv.s(et3VarK);
                } catch (CancellationException | ExecutionException e) {
                    q40.I("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                    bitmap = null;
                }
            } else {
                gj1 gj1Var = new gj1();
                gj1Var.B = this;
                gj1Var.y = d64VarX0;
                gj1Var.z = str;
                gj1Var.A = uri2;
                gj1Var.x = duration;
                x74Var.p = gj1Var;
                Handler handler = l74Var.l;
                Objects.requireNonNull(handler);
                et3VarK.h(new jl2(et3VarK, 0, gj1Var), new fs(handler, 1));
                bitmap = null;
            }
        } else {
            bitmap = null;
        }
        x74.D(x74Var.k, kq3.b(d64VarX0, str, uri2, duration, bitmap));
    }

    public void t(kb7 kb7Var) {
        x74 x74Var = (x74) this.B;
        l74 l74Var = x74Var.g;
        p75 p75Var = l74Var.t;
        if (!x74Var.v.a(17) || !p75Var.k().a(17) || kb7Var.p()) {
            x74.C(x74Var.k, null);
            return;
        }
        int i = kq3.a;
        ArrayList arrayList = new ArrayList();
        jb7 jb7Var = new jb7();
        for (int i2 = 0; i2 < kb7Var.o(); i2++) {
            arrayList.add(kb7Var.m(i2, jb7Var, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        np0 np0Var = new np0(this, new AtomicInteger(0), arrayList, arrayList2, 3);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((y54) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                np0Var.run();
            } else {
                et3 et3VarO = l74Var.m.o(bArr);
                arrayList2.add(et3VarO);
                Handler handler = l74Var.l;
                Objects.requireNonNull(handler);
                et3VarO.h(np0Var, new fs(handler, 1));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009a */
    /* JADX WARN: Code duplicated, block: B:25:0x00cd */
    public boolean u(long j, zh8 zh8Var) {
        int size;
        if (((ArrayList) this.A) == null) {
            this.A = new ArrayList();
        }
        if (((ArrayList) this.z) == null) {
            this.z = new ArrayList();
        }
        if (((ArrayList) this.A).isEmpty() || ((((zh8) ((ArrayList) this.A).get(0)).t() / 1000) / 60) / 60 == ((zh8Var.t() / 1000) / 60) / 60) {
            long j2 = this.x + ((long) zh8Var.j());
            fp8 fp8Var = (fp8) this.B;
            if (!fp8Var.b0().q1(null, xf8.d1)) {
                fp8Var.b0();
                if (j2 < Math.max(0, ((Integer) xf8.j.a(null)).intValue())) {
                    this.x = j2;
                    ((ArrayList) this.A).add(zh8Var);
                    ((ArrayList) this.z).add(Long.valueOf(j));
                    size = ((ArrayList) this.A).size();
                    fp8Var.b0();
                    if (size < Math.max(1, ((Integer) xf8.k.a(null)).intValue())) {
                        return true;
                    }
                }
            } else if (((ArrayList) this.A).isEmpty()) {
                this.x = j2;
                ((ArrayList) this.A).add(zh8Var);
                ((ArrayList) this.z).add(Long.valueOf(j));
                size = ((ArrayList) this.A).size();
                fp8Var.b0();
                if (size < Math.max(1, ((Integer) xf8.k.a(null)).intValue())) {
                    return true;
                }
            } else {
                fp8Var.b0();
                if (j2 < Math.max(0, ((Integer) xf8.j.a(null)).intValue())) {
                    this.x = j2;
                    ((ArrayList) this.A).add(zh8Var);
                    ((ArrayList) this.z).add(Long.valueOf(j));
                    size = ((ArrayList) this.A).size();
                    fp8Var.b0();
                    if (size < Math.max(1, ((Integer) xf8.k.a(null)).intValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void v() {
        ph8 ph8Var = (ph8) this.B;
        ph8Var.f1();
        ((ni8) ((ko8) ph8Var).y).H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = ph8Var.k1().edit();
        editorEdit.remove((String) this.z);
        editorEdit.remove((String) this.A);
        editorEdit.putLong((String) this.y, jCurrentTimeMillis);
        editorEdit.apply();
    }

    @Override // defpackage.li1
    public void y0(rk3 rk3Var) {
        try {
            k().q0(((be1) this.y).p(rk3Var));
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", e);
            }
        }
    }

    @Override // defpackage.q64
    public void e() {
    }
}
