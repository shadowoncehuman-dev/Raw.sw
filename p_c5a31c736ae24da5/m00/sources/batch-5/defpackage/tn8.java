package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tn8 {
    public static final zd8 a;
    public static final zd8 b;
    public static volatile ta8 c;
    public static final Object d;
    public static Context e;

    static {
        new zd8(fj8.N("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new zd8(fj8.N("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new zd8(fj8.N("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new zd8(fj8.N("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        a = new zd8(fj8.N("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        b = new zd8(fj8.N("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        d = new Object();
    }

    public static void a() {
        ta8 pa8Var;
        if (c != null) {
            return;
        }
        lq7.l(e);
        synchronized (d) {
            try {
                if (c == null) {
                    IBinder iBinderB = to1.c(e, to1.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = qa8.h;
                    if (iBinderB == null) {
                        pa8Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        pa8Var = iInterfaceQueryLocalInterface instanceof ta8 ? (ta8) iInterfaceQueryLocalInterface : new pa8(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 2);
                    }
                    c = pa8Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static wq6 b(String str, fk8 fk8Var, boolean z, boolean z2) {
        try {
            a();
            lq7.l(e);
            try {
                ta8 ta8Var = c;
                yu4 yu4Var = new yu4(e.getPackageManager());
                pa8 pa8Var = (pa8) ta8Var;
                Parcel parcelI = pa8Var.I();
                int i = ld8.a;
                boolean z3 = true;
                parcelI.writeInt(1);
                int iH1 = q58.h1(parcelI, 20293);
                q58.c1(parcelI, 1, str);
                q58.a1(parcelI, 2, fk8Var);
                q58.g1(parcelI, 3, 4);
                parcelI.writeInt(z ? 1 : 0);
                q58.g1(parcelI, 4, 4);
                parcelI.writeInt(z2 ? 1 : 0);
                q58.i1(parcelI, iH1);
                ld8.b(parcelI, yu4Var);
                Parcel parcelE = pa8Var.e(parcelI, 5);
                if (parcelE.readInt() == 0) {
                    z3 = false;
                }
                parcelE.recycle();
                return z3 ? wq6.B : new pr8(new zk8(z, str, fk8Var));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return wq6.j("module call", e2);
            }
        } catch (qo1 e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return wq6.j("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }
}
