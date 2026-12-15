package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import io.sentry.a2;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ep2 implements fo2 {
    public static ep2 z;
    public final Object x;
    public volatile Object y;

    public ep2() {
        this.x = new CopyOnWriteArraySet();
    }

    public static ep2 b(Context context) {
        lq7.l(context);
        synchronized (ep2.class) {
            if (z == null) {
                zd8 zd8Var = tn8.a;
                synchronized (tn8.class) {
                    if (tn8.e == null) {
                        tn8.e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                z = new ep2(context);
            }
        }
        return z;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z2) {
        lb8 lb8Var;
        int i;
        if (packageInfo != null) {
            if (z2 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z2 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                lb8 lb8Var2 = z2 ? pm8.c : pm8.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    if (byteArray != null) {
                        va8 va8Var = fb8.y;
                        Object[] objArr = {byteArray};
                        hj7.T(1, objArr);
                        lb8Var = new lb8(1, objArr);
                    } else {
                        va8 va8Var2 = fb8.y;
                        lb8Var = lb8.B;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfoC = l10.c(packageInfo);
                    if (signingInfoC == null || l10.t(signingInfoC) || l10.w(signingInfoC) == null) {
                        va8 va8Var3 = fb8.y;
                        lb8Var = lb8.B;
                    } else {
                        va8 va8Var4 = fb8.y;
                        Object[] objArrCopyOf = new Object[4];
                        Signature[] signatureArrW = l10.w(signingInfoC);
                        int length = signatureArrW.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            byte[] byteArray2 = signatureArrW[i3].toByteArray();
                            byteArray2.getClass();
                            int length2 = objArrCopyOf.length;
                            int i5 = i4 + 1;
                            if (i5 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i5 <= length2) {
                                i = length2;
                            } else {
                                i = (length2 >> 1) + length2 + 1;
                                if (i < i5) {
                                    int iHighestOneBit = Integer.highestOneBit(i4);
                                    i = iHighestOneBit + iHighestOneBit;
                                }
                                if (i < 0) {
                                    i = Integer.MAX_VALUE;
                                }
                            }
                            if (i > length2) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i);
                            }
                            objArrCopyOf[i4] = byteArray2;
                            i3++;
                            i4 = i5;
                        }
                        lb8Var = i4 == 0 ? lb8.B : new lb8(i4, objArrCopyOf);
                    }
                }
                if (lb8Var.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                fb8 fb8VarF = lb8Var.f();
                int size = fb8VarF.size();
                int i6 = 0;
                while (i6 < size) {
                    byte[] bArr = (byte[]) fb8VarF.get(i6);
                    va8 va8VarListIterator = lb8Var2.listIterator(0);
                    do {
                        int i7 = i6 + 1;
                        if (!va8VarListIterator.hasNext()) {
                            i6 = i7;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) va8VarListIterator.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z2 ? f(packageInfo, pm8.a) : f(packageInfo, pm8.a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static fj8 f(PackageInfo packageInfo, fj8... fj8VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            fk8 fk8Var = new fk8(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < fj8VarArr.length; i++) {
                if (fj8VarArr[i].equals(fk8Var)) {
                    return fj8VarArr[i];
                }
            }
        }
        return null;
    }

    public li1 a() {
        if (((li1) this.y) == null) {
            synchronized (this) {
                try {
                    if (((li1) this.y) == null) {
                        this.y = ((ki1) this.x).build();
                    }
                    if (((li1) this.y) == null) {
                        this.y = new so4(22);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (li1) this.y;
    }

    public Object c(Context context) {
        if (this.y == null) {
            synchronized (this) {
                try {
                    if (this.y == null) {
                        this.y = ((a2) this.x).e(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.y;
    }

    public boolean d(int i) {
        wq6 wq6VarI;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = ((Context) this.x).getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            wq6VarI = wq6.i("no pkgs");
        } else {
            wq6VarI = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    lq7.l(wq6VarI);
                    break;
                }
                String str = packagesForUid[i2];
                if (str == null) {
                    wq6VarI = wq6.i("null pkg");
                } else if (str.equals((String) this.y)) {
                    wq6VarI = wq6.B;
                } else {
                    zd8 zd8Var = tn8.a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            tn8.a();
                            boolean zL = ((pa8) tn8.c).L();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zL) {
                                boolean zA = bp2.a((Context) this.x);
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    lq7.l(tn8.e);
                                    try {
                                        tn8.a();
                                        lq7.l(tn8.e);
                                        Context context = (Context) yu4.M(yu4.L(new yu4(tn8.e)));
                                        try {
                                            pa8 pa8Var = (pa8) tn8.c;
                                            Parcel parcelI = pa8Var.I();
                                            int i3 = ld8.a;
                                            parcelI.writeInt(1);
                                            int iH1 = q58.h1(parcelI, 20293);
                                            q58.c1(parcelI, 1, str);
                                            q58.g1(parcelI, 2, 4);
                                            parcelI.writeInt(zA ? 1 : 0);
                                            q58.g1(parcelI, 3, 4);
                                            parcelI.writeInt(0);
                                            q58.a1(parcelI, 4, new yu4(context));
                                            q58.g1(parcelI, 5, 4);
                                            parcelI.writeInt(0);
                                            q58.g1(parcelI, 6, 4);
                                            parcelI.writeInt(1);
                                            q58.g1(parcelI, 8, 4);
                                            parcelI.writeInt(0);
                                            q58.i1(parcelI, iH1);
                                            Parcel parcelE = pa8Var.e(parcelI, 6);
                                            tq8 tq8Var = (tq8) ld8.a(parcelE, tq8.CREATOR);
                                            parcelE.recycle();
                                            if (tq8Var.x) {
                                                q58.f1(tq8Var.A);
                                                wq6VarI = new wq6(true, null, null);
                                            } else {
                                                String str2 = tq8Var.y;
                                                PackageManager.NameNotFoundException nameNotFoundException = a51.y(tq8Var.z) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (str2 == null) {
                                                    str2 = "error checking package certificate";
                                                }
                                                q58.f1(tq8Var.A);
                                                a51.y(tq8Var.z);
                                                wq6VarI = new wq6(false, str2, nameNotFoundException);
                                            }
                                        } catch (RemoteException e) {
                                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                                            wq6VarI = wq6.j("module call", e);
                                        }
                                    } catch (qo1 e2) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                        wq6VarI = wq6.j("module init: ".concat(String.valueOf(e2.getMessage())), e2);
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = ((Context) this.x).getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zA2 = bp2.a((Context) this.x);
                                    if (packageInfo == null) {
                                        wq6VarI = wq6.i("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            wq6VarI = wq6.i("single cert required");
                                        } else {
                                            fk8 fk8Var = new fk8(packageInfo.signatures[0].toByteArray());
                                            String str3 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                wq6 wq6VarB = tn8.b(str3, fk8Var, zA2, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (!wq6VarB.x || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0) {
                                                    wq6VarI = wq6VarB;
                                                } else {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        wq6 wq6VarB2 = tn8.b(str3, fk8Var, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (wq6VarB2.x) {
                                                            wq6VarI = wq6.i("debuggable release cert app rejected");
                                                        } else {
                                                            wq6VarI = wq6VarB;
                                                        }
                                                    } catch (Throwable th2) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th3;
                                            }
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException e3) {
                                    wq6VarI = wq6.j("no pkg ".concat(str), e3);
                                }
                            }
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } catch (RemoteException | qo1 e4) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (wq6VarI.x) {
                        this.y = str;
                    }
                }
                if (wq6VarI.x) {
                    break;
                }
                i2++;
            }
        }
        if (!wq6VarI.x && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th5 = (Throwable) wq6VarI.z;
            if (th5 != null) {
                Log.d("GoogleCertificatesRslt", wq6VarI.h(), th5);
            } else {
                Log.d("GoogleCertificatesRslt", wq6VarI.h());
            }
        }
        return wq6VarI.x;
    }

    public Object get() {
        if (this.y == null) {
            synchronized (this) {
                try {
                    if (this.y == null) {
                        Object obj = ((fo2) this.x).get();
                        xq7.j(obj, "Argument must not be null");
                        this.y = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.y;
    }

    public ep2(Context context) {
        this.x = context.getApplicationContext();
    }

    public ep2(a2 a2Var) {
        this.y = null;
        this.x = a2Var;
    }

    public /* synthetic */ ep2(Object obj) {
        this.x = obj;
    }
}
