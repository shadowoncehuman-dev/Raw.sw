package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qt1 extends Handler {
    public final hq6 a;
    public final ax5 b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g;

    public qt1(Looper looper, hq6 hq6Var, ax5 ax5Var) {
        super(looper);
        this.a = hq6Var;
        this.b = ax5Var;
        this.c = hl0.f(new pt1[]{pt1.x, pt1.y, pt1.z, pt1.A});
        this.g = new ArrayList();
    }

    public final void a() throws Exception {
        ArrayList arrayList = this.c;
        final int i = 0;
        int iOrdinal = ((pt1) arrayList.remove(0)).ordinal();
        hq6 hq6Var = this.a;
        ax5 ax5Var = this.b;
        if (iOrdinal == 0) {
            ax5.d(ax5Var, "UpdatesErrorRecovery: attempting to fetch a new update, waiting");
            hz6 hz6Var = (hz6) hq6Var.x;
            nt0 nt0Var = hz6Var.I;
            bo7 bo7Var = hz6Var.B;
            nt1 nt1Var = hz6Var.N;
            if (nt1Var == nt1.z) {
                a();
                return;
            }
            nt1 nt1Var2 = nt1.y;
            if (nt1Var != nt1Var2 && bo7Var.f == ao7.x) {
                arrayList.remove(pt1.y);
                a();
                return;
            }
            this.e = true;
            if (nt1Var != nt1Var2 && !hz6Var.O.j) {
                hz6Var.N = nt1Var2;
                qj8.q(nt0Var, null, null, new mp6(new g16(hz6Var.A, bo7Var, hz6Var.G, hz6Var.C, hz6Var.E, hz6Var.D, hz6Var.R(), nt0Var), hz6Var, null, 1), 3);
            }
            postDelayed(new Runnable(this) { // from class: ot1
                public final /* synthetic */ qt1 y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    int i2 = i;
                    qt1 qt1Var = this.y;
                    switch (i2) {
                        case 0:
                            if (qt1Var.e) {
                                qt1Var.e = false;
                                qt1Var.c.remove(pt1.y);
                                qt1Var.a();
                                break;
                            }
                            break;
                        default:
                            qt1Var.d = false;
                            break;
                    }
                }
            }, 5000L);
            return;
        }
        if (iOrdinal == 1) {
            ax5.d(ax5Var, "UpdatesErrorRecovery: launching new update");
            jm4 jm4Var = new jm4(14, this);
            hq6Var.getClass();
            nr1.x((nr1) ((hz6) hq6Var.x).H.y, false, jm4Var);
            return;
        }
        if (iOrdinal == 2) {
            ax5.d(ax5Var, "UpdatesErrorRecovery: falling back to older update");
            jm4 jm4Var2 = new jm4(14, this);
            hq6Var.getClass();
            nr1.x((nr1) ((hz6) hq6Var.x).H.y, false, jm4Var2);
            return;
        }
        if (iOrdinal != 3) {
            c82.b();
            return;
        }
        ArrayList arrayList2 = this.g;
        Object obj = arrayList2.get(0);
        obj.getClass();
        ax5Var.getClass();
        ax5Var.b("UpdatesErrorRecovery: could not recover from error, crashing", (Exception) obj, ho7.F, null);
        Object obj2 = arrayList2.get(0);
        obj2.getClass();
        Exception exc = (Exception) obj2;
        hq6Var.getClass();
        throw exc;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Exception {
        message.getClass();
        int i = message.what;
        hq6 hq6Var = this.a;
        ArrayList arrayList = this.c;
        if (i == 0) {
            Object obj = message.obj;
            obj.getClass();
            this.g.add((Exception) obj);
            rn7 rn7VarR = ((hz6) hq6Var.x).R();
            if ((rn7VarR != null ? rn7VarR.l : 0) > 0) {
                arrayList.remove(pt1.z);
            } else if (!this.f) {
                hz6 hz6Var = (hz6) hq6Var.x;
                if (hz6Var.L == null) {
                    qj8.q(hz6Var.I, null, null, new gz6(hz6Var, null, 0), 3);
                }
            }
            if (this.d) {
                return;
            }
            this.d = true;
            a();
            return;
        }
        if (i == 1) {
            this.f = true;
            arrayList.retainAll(zk.z0(new pt1[]{pt1.x, pt1.A}));
            hz6 hz6Var2 = (hz6) hq6Var.x;
            if (hz6Var2.L != null) {
                return;
            }
            qj8.q(hz6Var2.I, null, null, new gz6(hz6Var2, null, 1), 3);
            return;
        }
        if (i != 2) {
            of7.n(pa3.g(i, "ErrorRecoveryHandler cannot handle message "));
            return;
        }
        Object obj2 = message.obj;
        obj2.getClass();
        nt1 nt1Var = (nt1) obj2;
        if (this.e) {
            this.e = false;
            if (nt1Var != nt1.z) {
                arrayList.remove(pt1.y);
            }
            a();
        }
    }
}
