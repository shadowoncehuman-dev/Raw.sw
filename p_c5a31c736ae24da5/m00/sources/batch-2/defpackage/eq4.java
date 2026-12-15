package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eq4 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public eq4(fq4 fq4Var, Context context, String str, String str2, cd5 cd5Var) {
        this.x = 0;
        this.z = fq4Var;
        this.y = context;
        this.A = str;
        this.B = str2;
        this.C = cd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        AtomicReference atomicReference;
        qp8 qp8Var;
        switch (this.x) {
            case 0:
                try {
                    zA = fq4.a((fq4) this.z, (Context) this.y, (String) this.A, (String) this.B);
                    break;
                } catch (Throwable th) {
                    Log.w("NotificationImage", "attachBigPicture failed", th);
                    zA = false;
                }
                ((cd5) this.C).a(zA);
                return;
            case 1:
                try {
                    if (!(((t2) ((ol6) this.z)).x instanceof w1)) {
                        String string = ((UUID) this.A).toString();
                        y58 y58VarH = ((l58) this.C).c.h(string);
                        if (y58VarH == null || d37.a(y58VarH.b)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((l58) this.C).b.f(string, (sd2) this.B);
                        ((Context) this.y).startService(k57.c((Context) this.y, hm5.R(y58VarH), (sd2) this.B));
                    }
                    ((ol6) this.z).i(null);
                    return;
                } catch (Throwable th2) {
                    ((ol6) this.z).j(th2);
                    return;
                }
            case 2:
                jj8 jj8Var = (jj8) this.z;
                uq8 uq8Var = (uq8) this.y;
                Bundle bundle = (Bundle) this.B;
                eg8 eg8Var = (eg8) this.C;
                String str = (String) this.A;
                fp8 fp8Var = jj8Var.g;
                fp8Var.x();
                try {
                    eg8Var.E(fp8Var.a0(bundle, uq8Var));
                    return;
                } catch (RemoteException e) {
                    fp8Var.q().D.d(str, e, "Failed to return trigger URIs for app");
                    return;
                }
            case 3:
                AtomicReference atomicReference2 = (AtomicReference) this.z;
                synchronized (atomicReference2) {
                    try {
                        try {
                            bn8 bn8Var = (bn8) this.C;
                            bg8 bg8Var = bn8Var.B;
                            if (bg8Var == null) {
                                yg8 yg8Var = ((ni8) ((ko8) bn8Var).y).C;
                                ni8.g(yg8Var);
                                yg8Var.D.e(null, (String) this.A, (String) this.B, "(legacy) Failed to get conditional properties; not connected to service");
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(bg8Var.A((String) this.A, (String) this.B, (uq8) this.y));
                            } else {
                                atomicReference2.set(bg8Var.p(null, (String) this.A, (String) this.B));
                            }
                            bn8Var.t1();
                            atomicReference = (AtomicReference) this.z;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e2) {
                            yg8 yg8Var2 = ((ni8) ((ko8) ((bn8) this.C)).y).C;
                            ni8.g(yg8Var2);
                            yg8Var2.D.e(null, (String) this.A, e2, "(legacy) Failed to get conditional properties; remote exception");
                            ((AtomicReference) this.z).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.z;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.z).notify();
                        throw th3;
                    }
                }
                break;
            default:
                ud8 ud8Var = (ud8) this.y;
                String str2 = (String) this.B;
                String str3 = (String) this.A;
                bn8 bn8Var2 = (bn8) this.C;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        bg8 bg8Var2 = bn8Var2.B;
                        if (bg8Var2 == null) {
                            ni8 ni8Var = (ni8) ((ko8) bn8Var2).y;
                            yg8 yg8Var3 = ni8Var.C;
                            ni8.g(yg8Var3);
                            yg8Var3.D.d(str3, str2, "Failed to get conditional properties; not connected to service");
                            qp8Var = ni8Var.F;
                        } else {
                            arrayList = qp8.V1(bg8Var2.A(str3, str2, (uq8) this.z));
                            bn8Var2.t1();
                            qp8Var = ((ni8) ((ko8) bn8Var2).y).F;
                        }
                    } catch (RemoteException e3) {
                        yg8 yg8Var4 = ((ni8) ((ko8) bn8Var2).y).C;
                        ni8.g(yg8Var4);
                        yg8Var4.D.e(str3, str2, e3, "Failed to get conditional properties; remote exception");
                    }
                    ni8.e(qp8Var);
                    qp8Var.U1(ud8Var, arrayList);
                    return;
                } catch (Throwable th4) {
                    qp8 qp8Var2 = ((ni8) ((ko8) bn8Var2).y).F;
                    ni8.e(qp8Var2);
                    qp8Var2.U1(ud8Var, arrayList);
                    throw th4;
                }
        }
    }

    public /* synthetic */ eq4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.x = i;
        this.C = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
        this.y = obj5;
    }

    public /* synthetic */ eq4(jj8 jj8Var, uq8 uq8Var, Bundle bundle, eg8 eg8Var, String str) {
        this.x = 2;
        this.z = jj8Var;
        this.y = uq8Var;
        this.B = bundle;
        this.C = eg8Var;
        this.A = str;
    }

    public eq4(bn8 bn8Var, String str, String str2, uq8 uq8Var, ud8 ud8Var) {
        this.x = 4;
        this.A = str;
        this.B = str2;
        this.z = uq8Var;
        this.y = ud8Var;
        this.C = bn8Var;
    }
}
