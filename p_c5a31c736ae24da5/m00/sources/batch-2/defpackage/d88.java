package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d88 implements xo2, yo2 {
    public final ud h;
    public final de i;
    public final ca7 j;
    public final int m;
    public final n88 n;
    public boolean o;
    public final /* synthetic */ zo2 s;
    public final LinkedList g = new LinkedList();
    public final HashSet k = new HashSet();
    public final HashMap l = new HashMap();
    public final ArrayList p = new ArrayList();
    public xp0 q = null;
    public int r = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public d88(zo2 zo2Var, uo2 uo2Var) {
        this.s = zo2Var;
        Looper looper = zo2Var.K.getLooper();
        n21 n21VarA = uo2Var.a();
        sa6 sa6Var = new sa6((tk) n21VarA.x, (String) n21VarA.y, (String) n21VarA.z);
        x78 x78Var = (x78) uo2Var.c.y;
        lq7.l(x78Var);
        ud udVarD = x78Var.d(uo2Var.a, looper, sa6Var, uo2Var.d, this, this);
        String str = uo2Var.b;
        if (str != null && (udVarD instanceof ox)) {
            ((ox) udVarD).P = str;
        }
        if (str != null && (udVarD instanceof ip4)) {
            dr0.q(udVarD);
            throw null;
        }
        this.h = udVarD;
        this.i = uo2Var.e;
        this.j = new ca7(2);
        this.m = uo2Var.g;
        if (!udVarD.j()) {
            this.n = null;
            return;
        }
        Context context = zo2Var.B;
        nm5 nm5Var = zo2Var.K;
        n21 n21VarA2 = uo2Var.a();
        this.n = new n88(context, nm5Var, new sa6((tk) n21VarA2.x, (String) n21VarA2.y, (String) n21VarA2.z));
    }

    @Override // defpackage.yo2
    public final void a(xp0 xp0Var) {
        o(xp0Var, null);
    }

    public final void b(xp0 xp0Var) {
        HashSet hashSet = this.k;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            q80.b();
        } else {
            if (ek8.n(xp0Var, xp0.C)) {
                this.h.d();
            }
            throw null;
        }
    }

    public final void c(Status status) {
        lq7.h(this.s.K);
        d(status, null, false);
    }

    public final void d(Status status, Exception exc, boolean z) {
        lq7.h(this.s.K);
        if ((status == null) == (exc == null)) {
            p70.s("Status XOR exception should be null");
            return;
        }
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            a98 a98Var = (a98) it.next();
            if (!z || a98Var.a == 2) {
                if (status != null) {
                    a98Var.a(status);
                } else {
                    a98Var.b(exc);
                }
                it.remove();
            }
        }
    }

    @Override // defpackage.xo2
    public final void e(int i) {
        Looper looperMyLooper = Looper.myLooper();
        nm5 nm5Var = this.s.K;
        if (looperMyLooper == nm5Var.getLooper()) {
            i(i);
        } else {
            nm5Var.post(new rb0(i, 5, this));
        }
    }

    @Override // defpackage.xo2
    public final void f() {
        Looper looperMyLooper = Looper.myLooper();
        nm5 nm5Var = this.s.K;
        if (looperMyLooper == nm5Var.getLooper()) {
            h();
        } else {
            nm5Var.post(new d97(6, this));
        }
    }

    public final void g() {
        LinkedList linkedList = this.g;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a98 a98Var = (a98) arrayList.get(i);
            if (!this.h.isConnected()) {
                return;
            }
            if (k(a98Var)) {
                linkedList.remove(a98Var);
            }
        }
    }

    public final void h() {
        zo2 zo2Var = this.s;
        lq7.h(zo2Var.K);
        this.q = null;
        b(xp0.C);
        nm5 nm5Var = zo2Var.K;
        if (this.o) {
            de deVar = this.i;
            nm5Var.removeMessages(11, deVar);
            nm5Var.removeMessages(9, deVar);
            this.o = false;
        }
        Iterator it = this.l.values().iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        g();
        j();
    }

    public final void i(int i) {
        zo2 zo2Var = this.s;
        nm5 nm5Var = zo2Var.K;
        lq7.h(zo2Var.K);
        this.q = null;
        this.o = true;
        String strI = this.h.i();
        ca7 ca7Var = this.j;
        ca7Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strI != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strI);
        }
        ca7Var.b(true, new Status(20, sb.toString(), null, null));
        de deVar = this.i;
        nm5Var.sendMessageDelayed(Message.obtain(nm5Var, 9, deVar), 5000L);
        nm5Var.sendMessageDelayed(Message.obtain(nm5Var, 11, deVar), 120000L);
        ((SparseIntArray) zo2Var.D.x).clear();
        Iterator it = this.l.values().iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
    }

    public final void j() {
        zo2 zo2Var = this.s;
        nm5 nm5Var = zo2Var.K;
        de deVar = this.i;
        nm5Var.removeMessages(12, deVar);
        nm5Var.sendMessageDelayed(nm5Var.obtainMessage(12, deVar), zo2Var.x);
    }

    public final boolean k(a98 a98Var) {
        v22 v22Var;
        if (!(a98Var instanceof g88)) {
            ca7 ca7Var = this.j;
            ud udVar = this.h;
            a98Var.d(ca7Var, udVar.j());
            try {
                a98Var.c(this);
                return true;
            } catch (DeadObjectException unused) {
                e(1);
                udVar.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        g88 g88Var = (g88) a98Var;
        v22[] v22VarArrG = g88Var.g(this);
        if (v22VarArrG == null || v22VarArrG.length == 0) {
            v22Var = null;
            break;
        }
        v22[] v22VarArrH = this.h.h();
        if (v22VarArrH == null) {
            v22VarArrH = new v22[0];
        }
        ok okVar = new ok(v22VarArrH.length);
        for (v22 v22Var2 : v22VarArrH) {
            okVar.put(v22Var2.x, Long.valueOf(v22Var2.b()));
        }
        int length = v22VarArrG.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                v22Var = null;
                break;
            }
            v22Var = v22VarArrG[i];
            Long l = (Long) okVar.get(v22Var.x);
            if (l == null || l.longValue() < v22Var.b()) {
                break;
            }
            i++;
        }
        if (v22Var == null) {
            ca7 ca7Var2 = this.j;
            ud udVar2 = this.h;
            a98Var.d(ca7Var2, udVar2.j());
            try {
                a98Var.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                e(1);
                udVar2.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.h.getClass().getName() + " could not execute call because it requires feature (" + v22Var.x + ", " + v22Var.b() + ").");
        if (!this.s.L || !g88Var.f(this)) {
            g88Var.b(new en7(v22Var));
            return true;
        }
        e88 e88Var = new e88(this.i, v22Var);
        int iIndexOf = this.p.indexOf(e88Var);
        ArrayList arrayList = this.p;
        if (iIndexOf >= 0) {
            e88 e88Var2 = (e88) arrayList.get(iIndexOf);
            this.s.K.removeMessages(15, e88Var2);
            nm5 nm5Var = this.s.K;
            nm5Var.sendMessageDelayed(Message.obtain(nm5Var, 15, e88Var2), 5000L);
            return false;
        }
        arrayList.add(e88Var);
        nm5 nm5Var2 = this.s.K;
        nm5Var2.sendMessageDelayed(Message.obtain(nm5Var2, 15, e88Var), 5000L);
        nm5 nm5Var3 = this.s.K;
        nm5Var3.sendMessageDelayed(Message.obtain(nm5Var3, 16, e88Var), 120000L);
        xp0 xp0Var = new xp0(2, null, null);
        if (!l(xp0Var)) {
            this.s.c(xp0Var, this.m);
        }
        return false;
    }

    public final boolean l(xp0 xp0Var) {
        synchronized (zo2.O) {
            try {
                zo2 zo2Var = this.s;
                if (zo2Var.H == null || !zo2Var.I.contains(this.i)) {
                    return false;
                }
                this.s.H.j(xp0Var, this.m);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        zo2 zo2Var = this.s;
        lq7.h(zo2Var.K);
        ud udVar = this.h;
        if (udVar.isConnected() || udVar.c()) {
            return;
        }
        try {
            hv7 hv7Var = zo2Var.D;
            Context context = zo2Var.B;
            SparseIntArray sparseIntArray = (SparseIntArray) hv7Var.x;
            lq7.l(context);
            int iG = udVar.g();
            int iB = ((SparseIntArray) hv7Var.x).get(iG, -1);
            if (iB == -1) {
                int i = 0;
                while (true) {
                    if (i >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > iG && sparseIntArray.get(iKeyAt) == 0) {
                        iB = 0;
                        break;
                    }
                    i++;
                }
                if (iB == -1) {
                    iB = ((vo2) hv7Var.y).b(context, iG);
                }
                sparseIntArray.put(iG, iB);
            }
            if (iB != 0) {
                xp0 xp0Var = new xp0(iB, null, null);
                Log.w("GoogleApiManager", "The service for " + udVar.getClass().getName() + " is not available: " + xp0Var.toString());
                o(xp0Var, null);
                return;
            }
            u9 u9Var = new u9();
            u9Var.C = zo2Var;
            u9Var.A = null;
            u9Var.B = null;
            u9Var.y = false;
            u9Var.z = udVar;
            u9Var.x = this.i;
            if (udVar.j()) {
                n88 n88Var = this.n;
                lq7.l(n88Var);
                Handler handler = n88Var.i;
                sa6 sa6Var = n88Var.l;
                fp6 fp6Var = n88Var.m;
                if (fp6Var != null) {
                    fp6Var.n();
                }
                sa6Var.D = Integer.valueOf(System.identityHashCode(n88Var));
                n88Var.m = (fp6) n88Var.j.d(n88Var.h, handler.getLooper(), sa6Var, (gp6) sa6Var.C, n88Var, n88Var);
                n88Var.n = u9Var;
                Set set = n88Var.k;
                if (set == null || set.isEmpty()) {
                    handler.post(new d97(8, n88Var));
                } else {
                    fp6 fp6Var2 = n88Var.m;
                    fp6Var2.getClass();
                    fp6Var2.e(new rr5(fp6Var2));
                }
            }
            try {
                udVar.e(u9Var);
            } catch (SecurityException e) {
                o(new xp0(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            o(new xp0(10, null, null), e2);
        }
    }

    public final void n(a98 a98Var) {
        lq7.h(this.s.K);
        boolean zIsConnected = this.h.isConnected();
        LinkedList linkedList = this.g;
        if (zIsConnected) {
            if (k(a98Var)) {
                j();
                return;
            } else {
                linkedList.add(a98Var);
                return;
            }
        }
        linkedList.add(a98Var);
        xp0 xp0Var = this.q;
        if (xp0Var == null || xp0Var.y == 0 || xp0Var.z == null) {
            m();
        } else {
            o(xp0Var, null);
        }
    }

    public final void o(xp0 xp0Var, RuntimeException runtimeException) {
        fp6 fp6Var;
        lq7.h(this.s.K);
        n88 n88Var = this.n;
        if (n88Var != null && (fp6Var = n88Var.m) != null) {
            fp6Var.n();
        }
        lq7.h(this.s.K);
        this.q = null;
        ((SparseIntArray) this.s.D.x).clear();
        b(xp0Var);
        if ((this.h instanceof f98) && xp0Var.y != 24) {
            zo2 zo2Var = this.s;
            zo2Var.y = true;
            nm5 nm5Var = zo2Var.K;
            nm5Var.sendMessageDelayed(nm5Var.obtainMessage(19), 300000L);
        }
        if (xp0Var.y == 4) {
            c(zo2.N);
            return;
        }
        if (this.g.isEmpty()) {
            this.q = xp0Var;
            return;
        }
        zo2 zo2Var2 = this.s;
        if (runtimeException != null) {
            lq7.h(zo2Var2.K);
            d(null, runtimeException, false);
            return;
        }
        boolean z = zo2Var2.L;
        de deVar = this.i;
        if (!z) {
            c(zo2.d(deVar, xp0Var));
            return;
        }
        d(zo2.d(deVar, xp0Var), null, true);
        if (this.g.isEmpty() || l(xp0Var) || this.s.c(xp0Var, this.m)) {
            return;
        }
        if (xp0Var.y == 18) {
            this.o = true;
        }
        if (!this.o) {
            c(zo2.d(this.i, xp0Var));
            return;
        }
        zo2 zo2Var3 = this.s;
        de deVar2 = this.i;
        nm5 nm5Var2 = zo2Var3.K;
        nm5Var2.sendMessageDelayed(Message.obtain(nm5Var2, 9, deVar2), 5000L);
    }

    public final void p(xp0 xp0Var) {
        lq7.h(this.s.K);
        ud udVar = this.h;
        udVar.b("onSignInFailed for " + udVar.getClass().getName() + " with " + String.valueOf(xp0Var));
        o(xp0Var, null);
    }

    public final void q() {
        lq7.h(this.s.K);
        Status status = zo2.M;
        c(status);
        this.j.b(false, status);
        for (kt3 kt3Var : (kt3[]) this.l.keySet().toArray(new kt3[0])) {
            n(new y88(new t77()));
        }
        b(new xp0(4, null, null));
        ud udVar = this.h;
        if (udVar.isConnected()) {
            udVar.f(new fv6(this));
        }
    }
}
