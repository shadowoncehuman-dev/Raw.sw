package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.work.Worker;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d97 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public d97(ih8 ih8Var, boolean z) {
        this.x = 12;
        this.y = ih8Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0208 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.y).z.D;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 1:
                ((Toolbar) this.y).u();
                return;
            case 2:
                ic7 ic7Var = (ic7) this.y;
                Window.Callback callback = ic7Var.f;
                Menu menuJ1 = ic7Var.j1();
                jb4 jb4Var = menuJ1 instanceof jb4 ? (jb4) menuJ1 : null;
                if (jb4Var != null) {
                    jb4Var.w();
                }
                try {
                    menuJ1.clear();
                    if (!callback.onCreatePanelMenu(0, menuJ1) || !callback.onPreparePanel(0, null, menuJ1)) {
                        menuJ1.clear();
                    }
                    if (jb4Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (jb4Var != null) {
                        jb4Var.v();
                    }
                }
                break;
            case 3:
                ((qw7) this.y).o(0);
                return;
            case 4:
                Worker worker = (Worker) this.y;
                try {
                    worker.B.i(worker.f());
                    return;
                } catch (Throwable th) {
                    worker.B.j(th);
                    return;
                }
            case 5:
                try {
                    throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
                } catch (Throwable th2) {
                    ((ol6) this.y).j(th2);
                    return;
                }
            case 6:
                ((d88) this.y).h();
                return;
            case 7:
                ud udVar = ((d88) ((fv6) this.y).x).h;
                udVar.b(udVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 8:
                ((n88) this.y).n.d(new xp0(4, null, null));
                return;
            case 9:
                i08 i08Var = (i08) this.y;
                synchronized (i08Var.a) {
                    try {
                        if (i08Var.b()) {
                            Log.e("WakeLock", String.valueOf(i08Var.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            i08Var.d();
                            if (i08Var.b()) {
                                i08Var.c = 1;
                                i08Var.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 10:
                if (((t77) this.y).c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 11:
                gh8 gh8Var = (gh8) this.y;
                synchronized (gh8Var.z) {
                    try {
                        vw4 vw4Var = (vw4) gh8Var.A;
                        if (vw4Var != null) {
                            vw4Var.d();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            case 12:
                ((ih8) this.y).a.K();
                return;
            case 13:
                bn8 bn8Var = ((wm8) this.y).z;
                bn8Var.r1(new ComponentName(((ni8) ((ko8) bn8Var).y).x, "com.google.android.gms.measurement.AppMeasurementService"));
                return;
            case 14:
                bn8 bn8Var2 = ((wm8) ((e98) this.y).z).z;
                ii8 ii8Var = ((ni8) ((ko8) bn8Var2).y).D;
                ni8.g(ii8Var);
                ii8Var.p1(new um8(bn8Var2, 0));
                return;
            case 15:
                on8 on8Var = (on8) this.y;
                wn8 wn8Var = (wn8) on8Var.z.y;
                wn8Var.f1();
                ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
                yg8 yg8Var = ni8Var.C;
                Context context = ni8Var.x;
                ni8.g(yg8Var);
                yg8Var.K.b("Application going to the background");
                ph8 ph8Var = ni8Var.B;
                ni8.e(ph8Var);
                ph8Var.Q.b(true);
                wn8Var.f1();
                wn8Var.B = true;
                qb8 qb8Var = ni8Var.A;
                if (!qb8Var.u1()) {
                    long j = on8Var.y;
                    x40 x40Var = wn8Var.D;
                    x40Var.a(false, false, j);
                    ((qn8) x40Var.z).c();
                }
                long j2 = on8Var.x;
                ni8.g(yg8Var);
                yg8Var.J.c(Long.valueOf(j2), "Application backgrounded at: timestamp_millis");
                fl8 fl8Var = ni8Var.J;
                ni8.f(fl8Var);
                fl8Var.f1();
                ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                fl8Var.h1();
                bn8 bn8VarJ = ni8Var2.j();
                bn8VarJ.f1();
                bn8VarJ.h1();
                if (bn8VarJ.n1()) {
                    qp8 qp8Var = ((ni8) ((ko8) bn8VarJ).y).F;
                    ni8.e(qp8Var);
                    if (qp8Var.M1() >= 242600) {
                        bn8 bn8VarJ2 = ni8Var2.j();
                        bn8VarJ2.f1();
                        bn8VarJ2.h1();
                        bn8VarJ2.u1(new dm8(bn8VarJ2, bn8VarJ2.w1(true), 2));
                    }
                } else {
                    bn8 bn8VarJ3 = ni8Var2.j();
                    bn8VarJ3.f1();
                    bn8VarJ3.h1();
                    bn8VarJ3.u1(new dm8(bn8VarJ3, bn8VarJ3.w1(true), 2));
                }
                if (qb8Var.q1(null, xf8.N0)) {
                    qp8 qp8Var2 = ni8Var.F;
                    ni8.e(qp8Var2);
                    long jN1 = qp8Var2.G1(context.getPackageName(), qb8Var.A) ? 1000L : qb8Var.n1(context.getPackageName(), xf8.E);
                    ni8.g(yg8Var);
                    yg8Var.L.c(Long.valueOf(jN1), "[sgtm] Scheduling batch upload with minimum latency in millis");
                    ni8.d(ni8Var.R);
                    ni8Var.R.k1(jN1);
                    return;
                }
                return;
            case 16:
                fp8 fp8Var = (fp8) this.y;
                fp8Var.z().f1();
                jv6 jv6Var = new jv6();
                jv6Var.x = fp8Var.I;
                fp8Var.H = jv6Var;
                ec8 ec8Var = new ec8(fp8Var);
                ec8Var.i1();
                fp8Var.z = ec8Var;
                ai8 ai8Var = fp8Var.x;
                qb8 qb8VarB0 = fp8Var.b0();
                lq7.l(ai8Var);
                qb8VarB0.B = ai8Var;
                dn8 dn8Var = new dn8(fp8Var);
                dn8Var.i1();
                fp8Var.F = dn8Var;
                ua8 ua8Var = new ua8(fp8Var);
                ua8Var.i1();
                fp8Var.C = ua8Var;
                dh8 dh8Var = new dh8(fp8Var, 1);
                dh8Var.i1();
                fp8Var.E = dh8Var;
                do8 do8Var = new do8(fp8Var);
                do8Var.i1();
                fp8Var.B = do8Var;
                fp8Var.A = new ih8(fp8Var);
                if (fp8Var.O != fp8Var.P) {
                    fp8Var.q().D.d(Integer.valueOf(fp8Var.O), Integer.valueOf(fp8Var.P), "Not all upload components initialized");
                }
                fp8Var.J.set(true);
                fp8Var.q().L.b("UploadController is now fully initialized");
                fp8Var.z().f1();
                ec8 ec8Var2 = fp8Var.z;
                fp8.R(ec8Var2);
                ec8Var2.q1();
                ec8 ec8Var3 = fp8Var.z;
                fp8.R(ec8Var3);
                ec8Var3.f1();
                ec8Var3.h1();
                if (ec8Var3.N1()) {
                    wf8 wf8Var = xf8.v0;
                    if (((Long) wf8Var.a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseV1 = ec8Var3.V1();
                        ni8 ni8Var3 = (ni8) ((ko8) ec8Var3).y;
                        ni8Var3.H.getClass();
                        int iDelete = sQLiteDatabaseV1.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(wf8Var.a(null))});
                        if (iDelete > 0) {
                            yg8 yg8Var2 = ni8Var3.C;
                            ni8.g(yg8Var2);
                            yg8Var2.L.c(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                        }
                    }
                }
                if (fp8Var.F.F.d() == 0) {
                    py6 py6Var = fp8Var.F.F;
                    fp8Var.h0().getClass();
                    py6Var.h(System.currentTimeMillis());
                }
                fp8Var.K();
                return;
            case 17:
                ni8 ni8Var4 = (ni8) ((mf) this.y).b;
                ni8.d(ni8Var4.R);
                ni8Var4.R.k1(((Long) xf8.D.a(null)).longValue());
                return;
            default:
                ni8 ni8Var5 = (ni8) this.y;
                qp8 qp8Var3 = ni8Var5.F;
                fl8 fl8Var2 = ni8Var5.J;
                ni8.e(qp8Var3);
                qp8Var3.f1();
                if (qp8Var3.B1() != 1) {
                    yg8 yg8Var3 = ni8Var5.C;
                    ni8.g(yg8Var3);
                    yg8Var3.G.b("registerTrigger called but app not eligible");
                    return;
                }
                ni8.f(fl8Var2);
                fl8Var2.f1();
                bk8 bk8Var = fl8Var2.J;
                if (bk8Var != null) {
                    bk8Var.c();
                }
                ni8.f(fl8Var2);
                new Thread(new zj8(fl8Var2, 3)).start();
                return;
        }
    }

    public /* synthetic */ d97(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public d97(fp8 fp8Var, s00 s00Var) {
        this.x = 16;
        this.y = fp8Var;
    }

    public d97(Worker worker, ol6 ol6Var) {
        this.x = 5;
        this.y = ol6Var;
    }
}
