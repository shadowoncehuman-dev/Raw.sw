package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wm8 implements ServiceConnection, lx, mx {
    public volatile boolean x;
    public volatile sg8 y;
    public final /* synthetic */ bn8 z;

    public wm8(bn8 bn8Var) {
        this.z = bn8Var;
    }

    public final void a(xp0 xp0Var) {
        bn8 bn8Var = this.z;
        ii8 ii8Var = ((ni8) ((ko8) bn8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.l1();
        yg8 yg8Var = ((ni8) ((ko8) bn8Var).y).C;
        if (yg8Var == null || !((lj8) yg8Var).z) {
            yg8Var = null;
        }
        if (yg8Var != null) {
            yg8Var.L.c(xp0Var, "Service connection failed");
        }
        synchronized (this) {
            this.x = false;
            this.y = null;
        }
        ii8 ii8Var2 = ((ni8) ((ko8) this.z).y).D;
        ni8.g(ii8Var2);
        ii8Var2.p1(new e98(this, 20, xp0Var));
    }

    public final void e(int i) {
        ni8 ni8Var = (ni8) ((ko8) this.z).y;
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.l1();
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.K.b("Service connection suspended");
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        ii8Var2.p1(new d97(13, this));
    }

    public final void f() {
        ii8 ii8Var = ((ni8) ((ko8) this.z).y).D;
        ni8.g(ii8Var);
        ii8Var.l1();
        synchronized (this) {
            try {
                lq7.l(this.y);
                bg8 bg8Var = (bg8) this.y.s();
                ii8 ii8Var2 = ((ni8) ((ko8) this.z).y).D;
                ni8.g(ii8Var2);
                ii8Var2.p1(new nm8(this, bg8Var, 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.y = null;
                this.x = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ii8 ii8Var = ((ni8) ((ko8) this.z).y).D;
        ni8.g(ii8Var);
        ii8Var.l1();
        synchronized (this) {
            if (iBinder == null) {
                this.x = false;
                yg8 yg8Var = ((ni8) ((ko8) this.z).y).C;
                ni8.g(yg8Var);
                yg8Var.D.b("Service connected with null binder");
                return;
            }
            bg8 yf8Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    yf8Var = iInterfaceQueryLocalInterface instanceof bg8 ? (bg8) iInterfaceQueryLocalInterface : new yf8(iBinder);
                    yg8 yg8Var2 = ((ni8) ((ko8) this.z).y).C;
                    ni8.g(yg8Var2);
                    yg8Var2.L.b("Bound to IMeasurementService interface");
                } else {
                    yg8 yg8Var3 = ((ni8) ((ko8) this.z).y).C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.c(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                yg8 yg8Var4 = ((ni8) ((ko8) this.z).y).C;
                ni8.g(yg8Var4);
                yg8Var4.D.b("Service connect failed to get IMeasurementService");
            }
            if (yf8Var == null) {
                this.x = false;
                try {
                    k66 k66VarS = k66.s();
                    bn8 bn8Var = this.z;
                    k66VarS.x(((ni8) ((ko8) bn8Var).y).x, bn8Var.A);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                ii8 ii8Var2 = ((ni8) ((ko8) this.z).y).D;
                ni8.g(ii8Var2);
                ii8Var2.p1(new nm8(this, yf8Var, 0));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ni8 ni8Var = (ni8) ((ko8) this.z).y;
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.l1();
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.K.b("Service disconnected");
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        ii8Var2.p1(new e98(this, 18, componentName));
    }
}
