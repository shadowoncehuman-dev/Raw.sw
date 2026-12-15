package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import com.facebook.soloader.c;
import com.facebook.soloader.e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hw extends km7 implements iw5 {
    public final ArrayList e;
    public boolean f;

    public hw(Context context, String str, boolean z) {
        super(context, str, z);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = false;
        arrayList.add(new z02(context, new File(context.getApplicationInfo().sourceDir), str));
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                z02 z02Var = new z02(context, new File(str2), str);
                c cVar = new c(z02Var, z02Var);
                try {
                    boolean z2 = cVar.q().length != 0;
                    cVar.close();
                    if (z2) {
                        Log.w("BackupSoSource", "adding backup source from split: " + z02Var.toString());
                        this.e.add(z02Var);
                    }
                } catch (Throwable th) {
                    try {
                        cVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException e) {
            Log.w("BackupSoSource", "failed to read split apks", e);
        }
    }

    public final ks6 a(Context context) {
        hw hwVar = new hw(context, this.a.getName(), true);
        try {
            hwVar.d(0);
            return hwVar;
        } catch (IOException e) {
            c82.o(e);
            return null;
        }
    }

    @Override // defpackage.fi1
    public final String b() {
        return "BackupSoSource";
    }

    @Override // defpackage.fi1
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f) {
            return super.c(str, i, threadPolicy);
        }
        return 0;
    }

    @Override // defpackage.km7
    public final void d(int i) {
        if ((i & 8) != 0) {
            return;
        }
        super.d(i);
        this.f = true;
    }

    @Override // defpackage.km7
    public final byte[] e() {
        ArrayList arrayList = this.e;
        Context context = this.d;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            PackageManager packageManager = context.getPackageManager();
            int i = 0;
            if (packageManager != null) {
                try {
                    i = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
            }
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcelObtain.writeByteArray(((z02) it.next()).e());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.km7
    public final jm7[] f() {
        z02 z02Var = (z02) this.e.get(0);
        z02Var.getClass();
        c cVar = new c(z02Var, z02Var);
        try {
            y02[] y02VarArrQ = cVar.x;
            if (y02VarArrQ == null) {
                y02VarArrQ = cVar.q();
                cVar.x = y02VarArrQ;
            }
            cVar.close();
            return y02VarArrQ;
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.km7
    public final e g() {
        return new gw(this);
    }

    public final boolean j(String str) {
        for (jm7 jm7Var : new gw(this).i()) {
            if (jm7Var.x.equals(str)) {
                Log.e("SoLoader", "Found " + str + " in BackupSoSource");
                Log.e("SoLoader", "Preparing BackupSoSource");
                d(0);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fi1
    public final String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sbN = bv0.n("BackupSoSource[root = ", name, " flags = ");
        sbN.append(this.b);
        sbN.append(" apks = ");
        sbN.append(this.e.toString());
        sbN.append("]");
        return sbN.toString();
    }
}
