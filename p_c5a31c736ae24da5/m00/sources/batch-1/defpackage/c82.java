package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c82 implements yn0, d12, kk2, fo2, qt0, qy2, t95 {
    public final /* synthetic */ int x;

    public /* synthetic */ c82(int i) {
        this.x = i;
    }

    public static /* synthetic */ void b() {
        throw new dp4();
    }

    public static /* synthetic */ void c(int i, int i2) {
        throw new IndexOutOfBoundsException("position=" + i + ((Object) ", limit=") + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(int i, Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void h(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void i(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void l(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void m(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void n(StringBuffer stringBuffer) throws IOException {
        throw new IOException(stringBuffer.toString());
    }

    public static /* synthetic */ void o(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void p(Object obj, Object obj2, String str) {
        throw new AssertionError(str + obj + obj2);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void r(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new rn3(str + obj);
    }

    public static /* synthetic */ void t(Object obj, String str) {
        throw new rn3(str + obj);
    }

    @Override // defpackage.qy2
    public boolean a(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    @Override // defpackage.kk2
    public Object apply(Object obj) {
        switch (this.x) {
            case 9:
                fo3 fo3Var = (fo3) obj;
                return fo3Var.a + ": " + fo3Var.b;
            case 12:
                return (jd7) obj;
            default:
                qt2 qt2Var = (qt2) obj;
                qt2Var.h();
                return e33.k(e74.E(qt2Var.f0.b, new a66(20)));
        }
    }

    @Override // defpackage.yn0
    public Object d(sa6 sa6Var) {
        return FirebaseInstallationsRegistrar.a(sa6Var);
    }

    @Override // defpackage.d12
    public a12[] e() {
        switch (this.x) {
            case 7:
                return new a12[]{new ja2()};
            default:
                return new a12[]{new jc2()};
        }
    }

    @Override // defpackage.qt0
    public Object f(p77 p77Var) throws IOException {
        Object obj;
        or8 or8Var = (or8) p77Var;
        synchronized (or8Var.a) {
            lq7.o("Task is not yet complete", or8Var.c);
            if (or8Var.d) {
                throw new CancellationException("Task is already canceled.");
            }
            boolean zIsInstance = IOException.class.isInstance(or8Var.f);
            Exception exc = or8Var.f;
            if (zIsInstance) {
                throw ((Throwable) IOException.class.cast(exc));
            }
            if (exc != null) {
                throw new q76(exc);
            }
            obj = or8Var.e;
        }
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            l("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            l("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            l(string3);
            return null;
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        l("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // defpackage.fo2
    public Object get() {
        boolean z = false;
        if (Build.VERSION.SDK_INT == 34) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            z = bitmapCopy == null;
            if (Log.isLoggable("GainmapWorkaroundCalc", 2)) {
                Log.v("GainmapWorkaroundCalc", "calculateNeedsGainmapDecodeWorkaround=" + z);
            }
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ c82(int i, Object obj) {
        this.x = i;
    }

    @Override // defpackage.t95
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public boolean mo0apply(Object obj) {
        ((ja0) obj).getClass();
        return true;
    }
}
