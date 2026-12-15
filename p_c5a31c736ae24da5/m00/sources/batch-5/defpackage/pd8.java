package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pd8 extends wc8 implements ud8 {
    public final AtomicReference g;
    public boolean h;

    public pd8() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.g = new AtomicReference();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object I(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L2a
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            return r3
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received: "
            java.lang.String r2 = ", "
            java.lang.String r3 = pa3.l(r1, r4, r2, r3)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L2a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd8.I(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) yc8.a(parcel, Bundle.CREATOR);
        yc8.d(parcel);
        w(bundle);
        parcel2.writeNoException();
        return true;
    }

    public final String e(long j) {
        return (String) I(f(j), String.class);
    }

    public final Bundle f(long j) {
        Bundle bundle;
        AtomicReference atomicReference = this.g;
        synchronized (atomicReference) {
            if (!this.h) {
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.g.get();
        }
        return bundle;
    }

    @Override // defpackage.ud8
    public final void w(Bundle bundle) {
        AtomicReference atomicReference = this.g;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.h = true;
                    this.g.notify();
                } catch (Throwable th) {
                    this.g.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
