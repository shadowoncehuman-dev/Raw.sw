package defpackage;

import android.os.RemoteException;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class r74 implements Runnable {
    public final /* synthetic */ w74 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ x74 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ y74 z;

    public /* synthetic */ r74(x74 x74Var, int i, y74 y74Var, w74 w74Var, boolean z) {
        this.x = x74Var;
        this.y = i;
        this.z = y74Var;
        this.A = w74Var;
        this.B = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w74 w74Var = this.A;
        x74 x74Var = this.x;
        l74 l74Var = x74Var.g;
        if (l74Var.j()) {
            return;
        }
        boolean zIsActive = ((y64) x74Var.k.y).a.isActive();
        int i = this.y;
        y74 y74Var = this.z;
        if (!zIsActive) {
            StringBuilder sbL = d37.l("Ignore incoming player command before initialization. command=", i, ", pid=");
            sbL.append(y74Var.a.b);
            q40.I("MediaSessionLegacyStub", sbL.toString());
            return;
        }
        r64 r64VarK = x74Var.K(y74Var);
        if (!x74Var.f.K(r64VarK, i)) {
            if (i != 1 || l74Var.t.m()) {
                return;
            }
            q40.I("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        wo4 wo4Var = l74Var.e;
        l74Var.s(r64VarK);
        wo4Var.getClass();
        try {
            w74Var.c(r64VarK);
        } catch (RemoteException e) {
            q40.J("MediaSessionLegacyStub", "Exception in " + r64VarK, e);
        }
        if (this.B) {
            new SparseBooleanArray().append(i, true);
            l74Var.p(r64VarK);
        }
    }
}
