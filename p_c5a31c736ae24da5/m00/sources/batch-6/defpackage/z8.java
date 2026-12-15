package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z8 {
    public o20 a;
    public ff8 b;
    public boolean c;
    public final Object d = new Object();
    public pc8 e;
    public final Context f;
    public final long g;

    public z8(Context context) {
        lq7.l(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    public static y8 a(Context context) {
        z8 z8Var = new z8(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z8Var.c();
            y8 y8VarE = z8Var.e();
            d(y8VarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            z8Var.b();
            return y8VarE;
        } catch (Throwable th) {
            try {
                d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                z8Var.b();
                throw th2;
            }
        }
    }

    public static void d(y8 y8Var, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (y8Var != null) {
                map.put("limit_ad_tracking", true != y8Var.b ? "0" : "1");
                String str = y8Var.c;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new i93(3, map).start();
        }
    }

    public final void b() {
        lq7.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f == null || this.a == null) {
                    return;
                }
                try {
                    if (this.c) {
                        k66.s().x(this.f, this.a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.c = false;
                this.b = null;
                this.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        lq7.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.c) {
                    b();
                }
                Context context = this.f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iB = wo2.b.b(context, 12451000);
                    if (iB != 0 && iB != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    o20 o20Var = new o20();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!k66.s().l(context, intent, o20Var, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.a = o20Var;
                        try {
                            IBinder iBinderA = o20Var.a();
                            int i = ye8.g;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.b = iInterfaceQueryLocalInterface instanceof ff8 ? (ff8) iInterfaceQueryLocalInterface : new de8(iBinderA);
                            this.c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new ap2();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final y8 e() {
        y8 y8Var;
        lq7.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.c) {
                    synchronized (this.d) {
                        pc8 pc8Var = this.e;
                        if (pc8Var == null || !pc8Var.A) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                lq7.l(this.a);
                lq7.l(this.b);
                try {
                    de8 de8Var = (de8) this.b;
                    de8Var.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z = true;
                    Parcel parcelA = de8Var.a(parcelObtain, 1);
                    String string = parcelA.readString();
                    parcelA.recycle();
                    de8 de8Var2 = (de8) this.b;
                    de8Var2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = jd8.a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelA2 = de8Var2.a(parcelObtain2, 2);
                    if (parcelA2.readInt() == 0) {
                        z = false;
                    }
                    parcelA2.recycle();
                    y8Var = new y8(string, z, 0);
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            pc8 pc8Var2 = this.e;
            if (pc8Var2 != null) {
                pc8Var2.z.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new pc8(this, j);
            }
        }
        return y8Var;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
