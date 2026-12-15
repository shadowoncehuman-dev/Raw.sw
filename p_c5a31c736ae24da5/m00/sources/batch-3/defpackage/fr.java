package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioRecorder;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fr extends ry {
    public ny6 A;
    public volatile boolean B;
    public dc6 C;
    public final WeakReference z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr(mh mhVar, WeakReference weakReference) {
        super(mhVar);
        mhVar.getClass();
        this.z = weakReference;
    }

    @Override // defpackage.ry
    public final String c(String str) {
        return q23.v(str);
    }

    @Override // defpackage.ry
    public final void e() {
        i();
        super.e();
    }

    public final Object h(yq yqVar) throws gr {
        boolean zBindService;
        if (b() == ck6.z) {
            return Unit.INSTANCE;
        }
        ck6 ck6VarB = b();
        ck6 ck6Var = ck6.y;
        if (ck6VarB == ck6Var) {
            throw new gr("Tried binding to the recording service while the previous attempt is still ongoing.", 0);
        }
        if (b() == ck6.A) {
            throw new gr("Tried binding to the recording service while the unbinding process is ongoing.", 0);
        }
        dc6 dc6Var = new dc6(ej2.u(yqVar));
        if (b() == ck6.x || b() == ck6.B) {
            ReactApplicationContext reactApplicationContextF = a().b.f();
            if (reactApplicationContextF == null) {
                ry.d(this, "Binding with the expo-audio recording service failed: React context lost");
                dc6Var.resumeWith(new z46(new gr("Binding with the expo-audio recording service failed: React context lost", 0)));
            } else {
                ReactApplicationContext reactApplicationContextF2 = a().b.f();
                if (reactApplicationContextF2 != null) {
                    Intent intent = new Intent(reactApplicationContextF, (Class<?>) dr.class);
                    intent.setAction("expo.modules.audio.action.START_RECORDING");
                    reactApplicationContextF2.startService(intent);
                    zBindService = reactApplicationContextF2.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
                } else {
                    zBindService = false;
                }
                if (zBindService) {
                    synchronized (this) {
                        this.x = ck6Var;
                    }
                    this.C = dc6Var;
                    ny6 ny6Var = this.A;
                    if (ny6Var != null) {
                        ny6Var.i(null);
                    }
                    this.A = qj8.q(zj4.c(xj1.a), null, null, new z7(2, null, this), 3);
                } else {
                    dc6Var.resumeWith(new z46(new gr("Failed to start the recording service", 0)));
                }
            }
        }
        Object objA = dc6Var.a();
        return objA == ov0.x ? objA : Unit.INSTANCE;
    }

    public final void i() {
        ny6 ny6Var = this.A;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        this.A = null;
    }

    public final rt0 j() {
        dc6 dc6Var;
        synchronized (this) {
            dc6Var = this.C;
            this.C = null;
        }
        return dc6Var;
    }

    @Override // defpackage.ry, android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        i();
        rt0 rt0VarJ = j();
        if (rt0VarJ != null) {
            ((dc6) rt0VarJ).resumeWith(new z46(new gr("Service binding died", 0)));
        }
        super.onBindingDied(componentName);
    }

    @Override // defpackage.ry, android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        componentName.getClass();
        i();
        rt0 rt0VarJ = j();
        if (rt0VarJ != null) {
            ((dc6) rt0VarJ).resumeWith(new z46(new gr("Service returned null binding", 0)));
        }
        super.onNullBinding(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        i();
        if (((AudioRecorder) this.z.get()) == null || this.B) {
            ck6 ck6Var = ck6.B;
            synchronized (this) {
                this.x = ck6Var;
            }
            rt0 rt0VarJ = j();
            if (rt0VarJ != null) {
                ((dc6) rt0VarJ).resumeWith(new z46(new gr("The recorder has been deallocated", 0)));
                return;
            }
            return;
        }
        if (iBinder instanceof er) {
            dr0.q(iBinder);
        }
        rt0 rt0VarJ2 = j();
        if (rt0VarJ2 != null) {
            ((dc6) rt0VarJ2).resumeWith(new z46(new gr("Could not bind to the recording service - invalid binder type", 0)));
        }
        ck6 ck6Var2 = ck6.B;
        synchronized (this) {
            this.x = ck6Var2;
        }
    }

    @Override // defpackage.ry, android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        i();
        super.onServiceDisconnected(componentName);
    }
}
