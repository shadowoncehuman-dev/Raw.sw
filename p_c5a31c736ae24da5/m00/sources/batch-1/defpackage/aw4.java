package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aw4 implements t21, ph6, o25, l27, xw4, ah8 {
    public static aw4 A;
    public static aw4 B;
    public Object x;
    public Object y;
    public Object z;

    public aw4(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.x = uuidRandomUUID;
        String string = ((UUID) this.x).toString();
        string.getClass();
        this.y = new y58(string, 0, cls.getName(), null, null, null, 0L, 0L, 0L, null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(1));
        zk.r0(strArr, linkedHashSet);
        this.z = linkedHashSet;
    }

    @Override // defpackage.ph6
    public void a(y05 y05Var) {
        long jD;
        long j;
        ((qb7) this.y).getClass();
        String str = sq7.a;
        qb7 qb7Var = (qb7) this.y;
        synchronized (qb7Var) {
            try {
                long j2 = qb7Var.c;
                jD = j2 != -9223372036854775807L ? j2 + qb7Var.b : qb7Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        qb7 qb7Var2 = (qb7) this.y;
        synchronized (qb7Var2) {
            j = qb7Var2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        ue2 ue2Var = (ue2) this.x;
        if (j != ue2Var.s) {
            te2 te2VarA = ue2Var.a();
            te2VarA.r = j;
            ue2 ue2Var2 = new ue2(te2VarA);
            this.x = ue2Var2;
            ((pd7) this.z).g(ue2Var2);
        }
        int iA = y05Var.a();
        ((pd7) this.z).e(iA, y05Var);
        ((pd7) this.z).a(jD, 1, iA, 0, null);
    }

    public nx4 b() {
        nx4 nx4Var = new nx4((UUID) this.x, (y58) this.y, (LinkedHashSet) this.z);
        rr0 rr0Var = ((y58) this.y).j;
        boolean z = !rr0Var.h.isEmpty() || rr0Var.d || rr0Var.b || rr0Var.c;
        y58 y58Var = (y58) this.y;
        if (y58Var.q) {
            if (z) {
                p70.s("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (y58Var.g > 0) {
                p70.s("Expedited jobs cannot be delayed");
                return null;
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.x = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        y58 y58Var2 = (y58) this.y;
        y58Var2.getClass();
        this.y = new y58(string, y58Var2.b, y58Var2.c, y58Var2.d, new a21(y58Var2.e), new a21(y58Var2.f), y58Var2.g, y58Var2.h, y58Var2.i, new rr0(y58Var2.j), y58Var2.k, y58Var2.l, y58Var2.m, y58Var2.n, y58Var2.o, y58Var2.p, y58Var2.q, y58Var2.r, y58Var2.s, y58Var2.u, y58Var2.v, y58Var2.w, 524288);
        return nx4Var;
    }

    @Override // defpackage.ph6
    public void c(qb7 qb7Var, c12 c12Var, yt5 yt5Var) {
        this.y = qb7Var;
        yt5Var.a();
        yt5Var.b();
        pd7 pd7VarU = c12Var.u(yt5Var.e, 5);
        this.z = pd7VarU;
        pd7VarU.g((ue2) this.x);
    }

    @Override // defpackage.l27
    public int d(long j) {
        long[] jArr = (long[]) this.z;
        int iB = sq7.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.l27
    public long e(int i) {
        long[] jArr = (long[]) this.z;
        t78.g(i >= 0);
        t78.g(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.ah8
    public void f(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((fp8) this.y).u(true, i, th, bArr, (String) this.z, (ArrayList) this.x);
    }

    public void g(uq3 uq3Var) {
        ek6 ek6Var = (ek6) this.z;
        if (ek6Var != null) {
            ek6Var.run();
        }
        ek6 ek6Var2 = new ek6((ir3) this.x, uq3Var);
        this.z = ek6Var2;
        ((Handler) this.y).postAtFrontOfQueue(ek6Var2);
    }

    @Override // defpackage.l27
    public List h(long j) {
        List list = (List) this.x;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.y;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                n28 n28Var = (n28) list.get(i);
                ly0 ly0Var = n28Var.a;
                if (ly0Var.e == -3.4028235E38f) {
                    arrayList2.add(n28Var);
                } else {
                    arrayList.add(ly0Var);
                }
            }
        }
        Collections.sort(arrayList2, new uy(19));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ky0 ky0VarA = ((n28) arrayList2.get(i3)).a.a();
            ky0VarA.e = (-1) - i3;
            ky0VarA.f = 1;
            arrayList.add(ky0VarA.a());
        }
        return arrayList;
    }

    public void i(wt wtVar) {
        a66 a66Var = new a66(28);
        pf7 pf7Var = (pf7) this.z;
        pu puVar = (pu) this.x;
        yr1 yr1Var = (yr1) this.y;
        sa1 sa1Var = pf7Var.c;
        n21 n21VarA = pu.a();
        n21VarA.G(puVar.a);
        n21VarA.z = hb5.x;
        n21VarA.y = puVar.b;
        pu puVarQ = n21VarA.q();
        sa6 sa6Var = new sa6(2);
        sa6Var.D = new HashMap();
        sa6Var.B = Long.valueOf(pf7Var.a.i());
        sa6Var.C = Long.valueOf(pf7Var.b.i());
        sa6Var.y = "FCM_CLIENT_EVENT_LOGGING";
        zc4 zc4Var = wtVar.a;
        zu4 zu4Var = kg5.a;
        zu4Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            zu4Var.c(zc4Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        sa6Var.A = new qr1(yr1Var, byteArrayOutputStream.toByteArray());
        sa6Var.z = null;
        sa1Var.b.execute(new cs(sa1Var, puVarQ, a66Var, sa6Var.x()));
    }

    @Override // defpackage.l27
    public int j() {
        return ((long[]) this.z).length;
    }

    public void k(Map map) {
        d68 d68Var = (d68) this.x;
        synchronized (d68Var) {
            d68Var.z = null;
            ((HashMap) d68Var.y).clear();
            ((HashMap) d68Var.y).putAll(map);
        }
    }

    public synchronized void l(long j, long j2, int i, int i2) {
        ((ni8) this.x).H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.z;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        or8 or8VarC = ((d98) this.y).c(new j87(0, Arrays.asList(new ud4(36301, i, 0, j, j2, null, null, 0, i2))));
        eg0 eg0Var = new eg0(this, jElapsedRealtime, 7);
        or8VarC.getClass();
        or8VarC.b(y77.a, eg0Var);
    }

    @Override // defpackage.t21
    public w21 m() {
        return new bw4((yv4) this.y, (String) this.z, (d68) this.x);
    }

    @Override // defpackage.xw4
    public void onComplete(p77 p77Var) {
        k76 k76Var = (k76) this.x;
        String str = (String) this.z;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.y;
        synchronized (k76Var.a) {
            k76Var.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // defpackage.o25
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        yi5 yi5Var = (yi5) this.y;
        if (i != 1) {
            return false;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            Toast.makeText(yi5Var.x, (String) this.x, 1).show();
        } else if (yi5Var.y != null) {
            yi5Var.b((String) this.z);
        }
        return true;
    }

    public aw4(Context context, ni8 ni8Var) {
        this.z = new AtomicLong(-1L);
        this.y = new d98(context, null, d98.k, new k87("measurement:api"), to2.c);
        this.x = ni8Var;
    }

    public aw4(String str) {
        te2 te2Var = new te2();
        te2Var.l = je4.p("video/mp2t");
        te2Var.m = je4.p(str);
        this.x = new ue2(te2Var);
    }

    public aw4(mi0 mi0Var, List list, aw4 aw4Var) {
        mi0Var.getClass();
        list.getClass();
        this.x = mi0Var;
        this.y = list;
        this.z = aw4Var;
    }

    public /* synthetic */ aw4(Object obj, String str, Serializable serializable) {
        this.y = obj;
        this.z = str;
        this.x = serializable;
    }

    public aw4(yv4 yv4Var) {
        this.y = yv4Var;
        this.x = new d68(16);
    }
}
