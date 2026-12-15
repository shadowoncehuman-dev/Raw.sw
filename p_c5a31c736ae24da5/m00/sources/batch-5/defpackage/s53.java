package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s53 implements ServiceConnection {
    public final /* synthetic */ int x = 1;
    public final Object y;
    public final /* synthetic */ Object z;

    public s53(jv6 jv6Var, String str) {
        Objects.requireNonNull(jv6Var);
        this.z = jv6Var;
        this.y = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object bw2Var;
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                a51.p("Install Referrer service connected.");
                mr8 mr8Var = (mr8) obj;
                int i2 = cw2.g;
                if (iBinder == null) {
                    bw2Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    bw2Var = iInterfaceQueryLocalInterface instanceof dw2 ? (dw2) iInterfaceQueryLocalInterface : new bw2(iBinder);
                }
                mr8Var.c = bw2Var;
                mr8Var.a = 2;
                ((d68) this.y).D(0);
                break;
            default:
                jv6 jv6Var = (jv6) obj;
                if (iBinder == null) {
                    yg8 yg8Var = ((ni8) jv6Var.x).C;
                    ni8.g(yg8Var);
                    yg8Var.G.b("Install Referrer connection returned with null binder");
                } else {
                    try {
                        int i3 = ad8.g;
                        IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        bd8 zc8Var = iInterfaceQueryLocalInterface2 instanceof bd8 ? (bd8) iInterfaceQueryLocalInterface2 : new zc8(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 3);
                        ni8 ni8Var = (ni8) jv6Var.x;
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.L.b("Install Referrer Service connected");
                        ii8 ii8Var = ni8Var.D;
                        ni8.g(ii8Var);
                        ii8Var.p1(new e98(this, zc8Var, this));
                    } catch (RuntimeException e) {
                        yg8 yg8Var3 = ((ni8) jv6Var.x).C;
                        ni8.g(yg8Var3);
                        yg8Var3.G.c(e, "Exception occurred while calling Install Referrer API");
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i = this.x;
        Object obj = this.z;
        switch (i) {
            case 0:
                a51.q("Install Referrer service disconnected.");
                mr8 mr8Var = (mr8) obj;
                mr8Var.c = null;
                mr8Var.a = 0;
                xc0 xc0Var = (xc0) ((d68) this.y).y;
                if (xc0Var.t() instanceof mp4) {
                    xc0Var.resumeWith(new z46(new nj("Connection to install referrer service was lost.", null)));
                    break;
                }
                break;
            default:
                yg8 yg8Var = ((ni8) ((jv6) obj).x).C;
                ni8.g(yg8Var);
                yg8Var.L.b("Install Referrer Service disconnected");
                break;
        }
    }

    public s53(mr8 mr8Var, d68 d68Var) {
        this.z = mr8Var;
        this.y = d68Var;
    }
}
