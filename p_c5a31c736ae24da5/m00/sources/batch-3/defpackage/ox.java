package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ox {
    public static final v22[] U = new v22[0];
    public final yp8 A;
    public final wo2 B;
    public final mc8 C;
    public ma8 F;
    public nx G;
    public IInterface H;
    public xe8 J;
    public final lx L;
    public final mx M;
    public final int N;
    public final String O;
    public volatile String P;
    public y8 y;
    public final Context z;
    public volatile String x = null;
    public final Object D = new Object();
    public final Object E = new Object();
    public final ArrayList I = new ArrayList();
    public int K = 1;
    public xp0 Q = null;
    public boolean R = false;
    public volatile gj8 S = null;
    public final AtomicInteger T = new AtomicInteger(0);

    public ox(Context context, Looper looper, yp8 yp8Var, wo2 wo2Var, int i, lx lxVar, mx mxVar, String str) {
        lq7.m(context, "Context must not be null");
        this.z = context;
        lq7.m(looper, "Looper must not be null");
        lq7.m(yp8Var, "Supervisor must not be null");
        this.A = yp8Var;
        lq7.m(wo2Var, "API availability must not be null");
        this.B = wo2Var;
        this.C = new mc8(this, looper);
        this.N = i;
        this.L = lxVar;
        this.M = mxVar;
        this.O = str;
    }

    public final void b(String str) {
        this.x = str;
        n();
    }

    public final boolean c() {
        boolean z;
        synchronized (this.D) {
            int i = this.K;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public final void d() {
        if (!isConnected() || this.y == null) {
            of7.n("Failed to connect when checking package");
        }
    }

    public final void e(nx nxVar) {
        this.G = nxVar;
        y(2, null);
    }

    public final void f(fv6 fv6Var) {
        ((d88) fv6Var.x).s.K.post(new d97(7, fv6Var));
    }

    public abstract int g();

    public final v22[] h() {
        gj8 gj8Var = this.S;
        if (gj8Var == null) {
            return null;
        }
        return gj8Var.y;
    }

    public final String i() {
        return this.x;
    }

    public final boolean isConnected() {
        boolean z;
        synchronized (this.D) {
            z = this.K == 4;
        }
        return z;
    }

    public boolean j() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(tv2 tv2Var, Set set) {
        Throwable e;
        Bundle bundleQ = q();
        String str = this.P;
        int i = this.N;
        int i2 = wo2.a;
        Scope[] scopeArr = xm2.L;
        Bundle bundle = new Bundle();
        v22[] v22VarArr = xm2.M;
        xm2 xm2Var = new xm2(6, i, i2, null, null, scopeArr, bundle, null, v22VarArr, v22VarArr, true, 0, false, str);
        xm2Var.A = this.z.getPackageName();
        xm2Var.D = bundleQ;
        if (set != null) {
            xm2Var.C = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            Account accountO = o();
            if (accountO == null) {
                accountO = new Account("<<default account>>", "com.google");
            }
            xm2Var.E = accountO;
            if (tv2Var != 0) {
                xm2Var.B = ((w78) tv2Var).h;
            }
        }
        xm2Var.F = U;
        xm2Var.G = p();
        if (w()) {
            xm2Var.J = true;
        }
        try {
            synchronized (this.E) {
                try {
                    ma8 ma8Var = this.F;
                    if (ma8Var != null) {
                        ma8Var.a(new be8(this, this.T.get()), xm2Var);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i3 = this.T.get();
            mc8 mc8Var = this.C;
            mc8Var.sendMessage(mc8Var.obtainMessage(6, i3, 3));
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.T.get();
            ef8 ef8Var = new ef8(this, 8, null, null);
            mc8 mc8Var2 = this.C;
            mc8Var2.sendMessage(mc8Var2.obtainMessage(1, i4, -1, ef8Var));
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.T.get();
            ef8 ef8Var2 = new ef8(this, 8, null, null);
            mc8 mc8Var3 = this.C;
            mc8Var3.sendMessage(mc8Var3.obtainMessage(1, i5, -1, ef8Var2));
        }
    }

    public final void l() {
        int iB = this.B.b(this.z, g());
        if (iB == 0) {
            e(new rr5(this));
            return;
        }
        y(1, null);
        this.G = new rr5(this);
        int i = this.T.get();
        mc8 mc8Var = this.C;
        mc8Var.sendMessage(mc8Var.obtainMessage(3, i, iB, null));
    }

    public abstract IInterface m(IBinder iBinder);

    public final void n() {
        this.T.incrementAndGet();
        ArrayList arrayList = this.I;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ka8 ka8Var = (ka8) arrayList.get(i);
                    synchronized (ka8Var) {
                        ka8Var.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.E) {
            this.F = null;
        }
        y(1, null);
    }

    public Account o() {
        return null;
    }

    public v22[] p() {
        return U;
    }

    public Bundle q() {
        return new Bundle();
    }

    public Set r() {
        return Collections.EMPTY_SET;
    }

    public final IInterface s() {
        IInterface iInterface;
        synchronized (this.D) {
            try {
                if (this.K == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.H;
                lq7.m(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String t();

    public abstract String u();

    public boolean v() {
        return g() >= 211700000;
    }

    public boolean w() {
        return this instanceof ya8;
    }

    public final /* synthetic */ boolean x(int i, int i2, IInterface iInterface) {
        synchronized (this.D) {
            try {
                if (this.K != i) {
                    return false;
                }
                y(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(int i, IInterface iInterface) {
        y8 y8Var;
        lq7.g((i == 4) == (iInterface != null));
        synchronized (this.D) {
            try {
                this.K = i;
                this.H = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    xe8 xe8Var = this.J;
                    if (xe8Var != null) {
                        yp8 yp8Var = this.A;
                        String str = this.y.c;
                        lq7.l(str);
                        this.y.getClass();
                        if (this.O == null) {
                            this.z.getClass();
                        }
                        yp8Var.c(str, xe8Var, this.y.b);
                        this.J = null;
                    }
                } else if (i == 2 || i == 3) {
                    xe8 xe8Var2 = this.J;
                    if (xe8Var2 != null && (y8Var = this.y) != null) {
                        String str2 = y8Var.c;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        yp8 yp8Var2 = this.A;
                        String str3 = this.y.c;
                        lq7.l(str3);
                        this.y.getClass();
                        if (this.O == null) {
                            this.z.getClass();
                        }
                        yp8Var2.c(str3, xe8Var2, this.y.b);
                        this.T.incrementAndGet();
                    }
                    xe8 xe8Var3 = new xe8(this, this.T.get());
                    this.J = xe8Var3;
                    String strU = u();
                    boolean zV = v();
                    this.y = new y8(strU, zV, 4);
                    if (zV && g() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.y.c)));
                    }
                    yp8 yp8Var3 = this.A;
                    String str4 = this.y.c;
                    lq7.l(str4);
                    this.y.getClass();
                    String name = this.O;
                    if (name == null) {
                        name = this.z.getClass().getName();
                    }
                    xp0 xp0VarB = yp8Var3.b(new qm8(str4, this.y.b), xe8Var3, name, null);
                    if (!(xp0VarB.y == 0)) {
                        String str5 = this.y.c;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = xp0VarB.y;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (xp0VarB.z != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", xp0VarB.z);
                        }
                        int i3 = this.T.get();
                        zf8 zf8Var = new zf8(this, i2, bundle);
                        mc8 mc8Var = this.C;
                        mc8Var.sendMessage(mc8Var.obtainMessage(7, i3, -1, zf8Var));
                    }
                } else if (i == 4) {
                    lq7.l(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
