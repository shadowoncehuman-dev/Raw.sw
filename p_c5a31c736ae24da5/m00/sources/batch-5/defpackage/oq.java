package defpackage;

import android.content.ComponentName;
import android.os.IBinder;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oq extends ry {
    public volatile boolean A;
    public final WeakReference z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq(mh mhVar, WeakReference weakReference) {
        super(mhVar);
        mhVar.getClass();
        this.z = weakReference;
    }

    public final String c(String str) {
        return q23.u(str);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        if (((ow3) this.z.get()) == null || this.A) {
            ck6 ck6Var = ck6.B;
            synchronized (this) {
                ((ry) this).x = ck6Var;
            }
        } else {
            if (iBinder instanceof nq) {
                dr0.q(iBinder);
            }
            ry.d(this, "Could not bind to the playback service - invalid binder type");
            ck6 ck6Var2 = ck6.B;
            synchronized (this) {
                ((ry) this).x = ck6Var2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        super.onServiceDisconnected(componentName);
    }
}
