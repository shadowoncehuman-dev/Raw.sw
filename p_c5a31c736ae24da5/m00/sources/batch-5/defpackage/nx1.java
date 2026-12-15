package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nx1 implements mt3, bs0, f6 {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ nx1(int i, int i2, Object obj) {
        this.x = i2;
        this.z = obj;
        this.y = i;
    }

    public void accept(Object obj) {
        Throwable e;
        rq3 rq3Var;
        rq3 rq3Var2;
        r64 r64Var = (r64) this.z;
        int i = this.y;
        try {
            rq3Var2 = (rq3) ((et3) obj).get();
            t78.o(rq3Var2, "LibraryResult must not be null");
        } catch (InterruptedException e2) {
            e = e2;
            q40.J("MediaSessionStub", "Library operation failed", e);
            String str = rq3.d;
            nk6 nk6Var = new nk6("no error message provided", Bundle.EMPTY, -1);
            rq3Var = new rq3(nk6Var.a, SystemClock.elapsedRealtime(), nk6Var);
            rq3Var2 = rq3Var;
        } catch (CancellationException e3) {
            q40.J("MediaSessionStub", "Library operation cancelled", e3);
            String str2 = rq3.d;
            nk6 nk6Var2 = new nk6("no error message provided", Bundle.EMPTY, 1);
            rq3Var = new rq3(nk6Var2.a, SystemClock.elapsedRealtime(), nk6Var2);
            rq3Var2 = rq3Var;
        } catch (ExecutionException e4) {
            e = e4;
            q40.J("MediaSessionStub", "Library operation failed", e);
            String str3 = rq3.d;
            nk6 nk6Var3 = new nk6("no error message provided", Bundle.EMPTY, -1);
            rq3Var = new rq3(nk6Var3.a, SystemClock.elapsedRealtime(), nk6Var3);
            rq3Var2 = rq3Var;
        }
        try {
            q64 q64Var = r64Var.d;
            q64Var.getClass();
            q64Var.d(i, rq3Var2);
        } catch (RemoteException e5) {
            q40.J("MediaSessionStub", "Failed to send result to browser " + r64Var, e5);
        }
    }

    public boolean f(View view) {
        ((SideSheetBehavior) this.z).w(this.y);
        return true;
    }

    public void invoke(Object obj) {
        switch (this.x) {
            case 0:
                ((o55) obj).F(((v45) this.z).a, this.y);
                break;
            default:
                o55 o55Var = (o55) obj;
                o55Var.q(this.y, (y54) this.z);
                break;
        }
    }
}
