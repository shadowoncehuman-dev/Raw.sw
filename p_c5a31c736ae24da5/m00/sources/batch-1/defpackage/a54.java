package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a54 extends ResultReceiver {
    public final WeakReference x;

    public a54(b54 b54Var) {
        super(null);
        this.x = new WeakReference(b54Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        kw2 kw2Var;
        b54 b54Var = (b54) this.x.get();
        if (b54Var == null || bundle == null) {
            return;
        }
        synchronized (b54Var.b) {
            c74 c74Var = b54Var.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = x64.h;
            it7 it7Var = null;
            if (binder == null) {
                kw2Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof kw2)) {
                    jw2 jw2Var = new jw2();
                    jw2Var.g = binder;
                    kw2Var = jw2Var;
                } else {
                    kw2Var = (kw2) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (c74Var.x) {
                c74Var.z = kw2Var;
            }
            c74 c74Var2 = b54Var.e;
            try {
                Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                if (bundle2 != null) {
                    bundle2.setClassLoader(v05.class.getClassLoader());
                    Parcelable parcelable = bundle2.getParcelable("a");
                    if (!(parcelable instanceof ParcelImpl)) {
                        throw new IllegalArgumentException("Invalid parcel");
                    }
                    it7Var = ((ParcelImpl) parcelable).x;
                }
            } catch (RuntimeException unused) {
            }
            synchronized (c74Var2.x) {
                c74Var2.A = it7Var;
            }
            b54Var.a();
        }
    }
}
