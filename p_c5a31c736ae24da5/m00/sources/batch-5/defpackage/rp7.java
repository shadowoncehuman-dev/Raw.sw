package defpackage;

import android.os.Bundle;
import expo.modules.updates.UpdatesModule;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rp7 {
    public static final Map g;
    public static final Map h;
    public final ax5 a;
    public final p07 b;
    public final Set c;
    public final k71 d;
    public sp7 e = sp7.x;
    public xo7 f = new xo7(false, false, false, false, false, false, 0, null, null, null, null, null, 0.0d, null, 0, null, null);

    static {
        qp7 qp7Var = qp7.StartStartup;
        qp7 qp7Var2 = qp7.EndStartup;
        qp7 qp7Var3 = qp7.Check;
        qp7 qp7Var4 = qp7.Download;
        qp7 qp7Var5 = qp7.Restart;
        Set setZ0 = zk.z0(new qp7[]{qp7Var, qp7Var2, qp7Var3, qp7Var4, qp7Var5});
        sp7 sp7Var = sp7.x;
        Pair pair = new Pair(sp7Var, setZ0);
        qp7 qp7Var6 = qp7.CheckCompleteAvailable;
        qp7 qp7Var7 = qp7.CheckCompleteUnavailable;
        qp7 qp7Var8 = qp7.CheckError;
        Set setZ1 = zk.z0(new qp7[]{qp7Var6, qp7Var7, qp7Var8});
        sp7 sp7Var2 = sp7.y;
        Pair pair2 = new Pair(sp7Var2, setZ1);
        qp7 qp7Var9 = qp7.DownloadCompleteUnavailable;
        qp7 qp7Var10 = qp7.DownloadCompleteWithUpdate;
        qp7 qp7Var11 = qp7.DownloadCompleteWithRollback;
        qp7 qp7Var12 = qp7.DownloadError;
        qp7 qp7Var13 = qp7.DownloadProgress;
        Set setZ2 = zk.z0(new qp7[]{qp7Var9, qp7Var10, qp7Var11, qp7Var12, qp7Var13});
        sp7 sp7Var3 = sp7.z;
        Pair pair3 = new Pair(sp7Var3, setZ2);
        sp7 sp7Var4 = sp7.A;
        g = x14.U(new Pair[]{pair, pair2, pair3, new Pair(sp7Var4, ir1.x)});
        h = x14.U(new Pair[]{new Pair(qp7Var, sp7Var), new Pair(qp7Var2, sp7Var), new Pair(qp7Var3, sp7Var2), new Pair(qp7Var6, sp7Var), new Pair(qp7Var7, sp7Var), new Pair(qp7Var8, sp7Var), new Pair(qp7Var4, sp7Var3), new Pair(qp7Var13, sp7Var3), new Pair(qp7Var9, sp7Var), new Pair(qp7Var10, sp7Var), new Pair(qp7Var11, sp7Var), new Pair(qp7Var12, sp7Var), new Pair(qp7Var5, sp7Var4)});
    }

    public rp7(ax5 ax5Var, p07 p07Var, Set set, nt0 nt0Var) {
        this.a = ax5Var;
        this.b = p07Var;
        this.c = set;
        this.d = new k71(ax5Var, new d66(this), nt0Var);
    }

    public final void a(t78 t78Var) {
        t78Var.getClass();
        k71 k71Var = this.d;
        k71Var.getClass();
        qj8.q((nt0) k71Var.A, null, null, new do2(k71Var, t78Var, null, 2), 3);
    }

    public final void b(ko8 ko8Var) {
        String str;
        if (ko8Var instanceof ep7) {
            str = ((ep7) ko8Var).z;
            str.getClass();
        } else if (ko8Var instanceof jp7) {
            str = ((jp7) ko8Var).z;
            str.getClass();
        } else {
            str = null;
        }
        String strConcat = str != null ? ", error = ".concat(str) : "";
        this.a.u("UpdatesState: invalid transition requested, event dropped: state = " + this.e + ", event = " + ((qp7) ko8Var.y) + strConcat, ho7.y, null, null);
    }

    public final void c() {
        gy2 gy2Var;
        xo7 xo7Var = this.f;
        xo7Var.getClass();
        p07 p07Var = this.b;
        ax5 ax5Var = (ax5) p07Var.x;
        ax5.a(ax5Var, "Sending state machine context to observer");
        WeakReference weakReference = (WeakReference) p07Var.y;
        ho7 ho7Var = ho7.D;
        if (weakReference == null || (gy2Var = (gy2) weakReference.get()) == null) {
            lx3 lx3Var = (lx3) ax5Var.x;
            ix3 ix3Var = ix3.A;
            String strE = ax5.e("Unable to send state machine context to observer, no observer", ho7Var, ix3Var, null, null, null);
            lx3Var.getClass();
            lx3Var.b(ix3Var, strE, null);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putBundle("context", xo7Var.b());
            ((UpdatesModule) gy2Var).sendEvent("Expo.nativeUpdatesStateChangeEvent", bundle);
            ax5.a(ax5Var, "Sent state machine context to observer");
        } catch (Exception e) {
            ax5Var.b("Could not send state machine context to observer", e, ho7Var, null);
        }
    }
}
