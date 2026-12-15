package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yl8 implements Runnable {
    public final /* synthetic */ uq8 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ bn8 C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public yl8(bn8 bn8Var, String str, String str2, uq8 uq8Var, boolean z, ud8 ud8Var) {
        this.y = str;
        this.z = str2;
        this.A = uq8Var;
        this.B = z;
        this.D = ud8Var;
        this.C = bn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        RemoteException e;
        qp8 qp8Var;
        AtomicReference atomicReference;
        switch (this.x) {
            case 0:
                String str = this.z;
                String str2 = this.y;
                ud8 ud8Var = (ud8) this.D;
                bn8 bn8Var = this.C;
                Bundle bundle = new Bundle();
                try {
                    try {
                        bg8 bg8Var = bn8Var.B;
                        ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                        if (bg8Var == null) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.d(str2, str, "Failed to get user properties; not connected to service");
                            qp8Var = ni8Var.F;
                            ni8.e(qp8Var);
                            qp8Var.T1(ud8Var, bundle);
                            return;
                        }
                        List<kp8> listD = bg8Var.D(str2, str, this.B, this.A);
                        Bundle bundle2 = new Bundle();
                        if (listD != null) {
                            for (kp8 kp8Var : listD) {
                                String str3 = kp8Var.B;
                                String str4 = kp8Var.y;
                                if (str3 != null) {
                                    bundle2.putString(str4, str3);
                                } else {
                                    Long l = kp8Var.A;
                                    if (l != null) {
                                        bundle2.putLong(str4, l.longValue());
                                    } else {
                                        Double d = kp8Var.D;
                                        if (d != null) {
                                            bundle2.putDouble(str4, d.doubleValue());
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            bn8Var.t1();
                            qp8 qp8Var2 = ni8Var.F;
                            ni8.e(qp8Var2);
                            qp8Var2.T1(ud8Var, bundle2);
                            return;
                        } catch (RemoteException e2) {
                            e = e2;
                            bundle = bundle2;
                            yg8 yg8Var2 = ((ni8) ((ko8) bn8Var).y).C;
                            ni8.g(yg8Var2);
                            yg8Var2.D.d(str2, e, "Failed to get user properties; remote exception");
                            qp8Var = ((ni8) ((ko8) bn8Var).y).F;
                            ni8.e(qp8Var);
                            qp8Var.T1(ud8Var, bundle);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            bundle = bundle2;
                            qp8 qp8Var3 = ((ni8) ((ko8) bn8Var).y).F;
                            ni8.e(qp8Var3);
                            qp8Var3.T1(ud8Var, bundle);
                            throw th;
                        }
                    } catch (RemoteException e3) {
                        e = e3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.D;
                synchronized (atomicReference2) {
                    try {
                        try {
                            bn8 bn8Var2 = this.C;
                            bg8 bg8Var2 = bn8Var2.B;
                            if (bg8Var2 == null) {
                                yg8 yg8Var3 = ((ni8) ((ko8) bn8Var2).y).C;
                                ni8.g(yg8Var3);
                                yg8Var3.D.e(null, this.y, this.z, "(legacy) Failed to get user properties; not connected to service");
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(bg8Var2.D(this.y, this.z, this.B, this.A));
                            } else {
                                atomicReference2.set(bg8Var2.r(null, this.y, this.B, this.z));
                            }
                            bn8Var2.t1();
                            atomicReference = (AtomicReference) this.D;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e4) {
                            yg8 yg8Var4 = ((ni8) ((ko8) this.C).y).C;
                            ni8.g(yg8Var4);
                            yg8Var4.D.e(null, this.y, e4, "(legacy) Failed to get user properties; remote exception");
                            ((AtomicReference) this.D).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.D;
                        }
                    } catch (Throwable th4) {
                        ((AtomicReference) this.D).notify();
                        throw th4;
                    }
                }
                break;
        }
    }

    public yl8(bn8 bn8Var, AtomicReference atomicReference, String str, String str2, uq8 uq8Var, boolean z) {
        this.D = atomicReference;
        this.y = str;
        this.z = str2;
        this.A = uq8Var;
        this.B = z;
        this.C = bn8Var;
    }
}
