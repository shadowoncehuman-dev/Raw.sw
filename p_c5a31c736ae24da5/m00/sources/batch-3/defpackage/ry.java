package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ry implements ServiceConnection {
    public volatile ck6 x;
    public final WeakReference y;

    public ry(mh mhVar) {
        mhVar.getClass();
        this.x = ck6.x;
        this.y = new WeakReference(mhVar);
    }

    public static void d(ry ryVar, String str) {
        ryVar.getClass();
        try {
            lx3 lx3VarF = ryVar.a().f();
            if (lx3VarF != null) {
                lx3VarF.a(ryVar.c(str));
            }
        } catch (Exception e) {
            Log.e("BaseServiceConnection", "Failed to log binding error: ".concat(str), e);
        }
    }

    public final mh a() throws qv1 {
        mh mhVar = (mh) this.y.get();
        if (mhVar != null) {
            return mhVar;
        }
        throw new qv1();
    }

    public final ck6 b() {
        ck6 ck6Var;
        synchronized (this) {
            ck6Var = this.x;
        }
        return ck6Var;
    }

    public abstract String c(String str);

    public void e() {
        try {
            lx3 lx3VarF = a().f();
            if (lx3VarF != null) {
                lx3VarF.a(c("Service died unexpectedly"));
            }
        } catch (Exception e) {
            Log.e("BaseServiceConnection", "Failed to log service death", e);
        }
    }

    public final void f(ck6 ck6Var) {
        synchronized (this) {
            this.x = ck6Var;
        }
    }

    public final void g() {
        if (b() == ck6.z || b() == ck6.y) {
            ck6 ck6Var = ck6.A;
            synchronized (this) {
                this.x = ck6Var;
            }
            try {
                try {
                    ReactApplicationContext reactApplicationContextF = a().b.f();
                    if (reactApplicationContextF != null) {
                        reactApplicationContextF.unbindService(this);
                    }
                    ck6 ck6Var2 = ck6.x;
                    synchronized (this) {
                        this.x = ck6Var2;
                    }
                } catch (IllegalArgumentException e) {
                    Log.d("BaseServiceConnection", "Service was already unbound: " + e.getMessage());
                    ck6 ck6Var3 = ck6.x;
                    synchronized (this) {
                        this.x = ck6Var3;
                    }
                } catch (Exception e2) {
                    lx3 lx3VarF = a().f();
                    if (lx3VarF != null) {
                        lx3VarF.a("Unexpected error unbinding service: " + e2.getMessage());
                    }
                    ck6 ck6Var4 = ck6.x;
                    synchronized (this) {
                        this.x = ck6Var4;
                    }
                }
            } catch (Throwable th) {
                ck6 ck6Var5 = ck6.x;
                synchronized (this) {
                    this.x = ck6Var5;
                    throw th;
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        f(ck6.x);
        e();
        super.onBindingDied(componentName);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        componentName.getClass();
        ck6 ck6Var = ck6.B;
        synchronized (this) {
            this.x = ck6Var;
        }
        d(this, "Could not bind to the service. Check AndroidManifest.xml for proper service and permission declarations.");
        super.onNullBinding(componentName);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        f(ck6.x);
        e();
    }
}
