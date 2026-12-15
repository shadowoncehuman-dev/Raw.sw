package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uf0 extends t78 {
    public final Context A;
    public final bo7 B;
    public final UpdatesDatabase C;
    public final ax5 D;
    public final bo0 E;
    public final zu4 F;
    public final rn7 G;
    public final kr1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf0(Context context, bo7 bo7Var, UpdatesDatabase updatesDatabase, ax5 ax5Var, bo0 bo0Var, zu4 zu4Var, rn7 rn7Var, kr1 kr1Var) {
        super(16);
        context.getClass();
        updatesDatabase.getClass();
        ax5Var.getClass();
        this.A = context;
        this.B = bo7Var;
        this.C = updatesDatabase;
        this.D = ax5Var;
        this.E = bo0Var;
        this.F = zu4Var;
        this.G = rn7Var;
        this.H = kr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object O(cj2 cj2Var, rt0 rt0Var) {
        tf0 tf0Var;
        cj2 cj2Var2;
        Exception e;
        rn7 rn7VarD;
        if (rt0Var instanceof tf0) {
            tf0Var = (tf0) rt0Var;
            int i = tf0Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                tf0Var.B = i - Integer.MIN_VALUE;
            } else {
                tf0Var = new tf0(this, (tt0) rt0Var);
            }
        } else {
            tf0Var = new tf0(this, (tt0) rt0Var);
        }
        Object objQ = tf0Var.z;
        int i2 = tf0Var.B;
        try {
            try {
                if (i2 == 0) {
                    tn2.C(objQ);
                    cj2Var.t(new ap7());
                    Context context = this.A;
                    bo7 bo7Var = this.B;
                    aq1 aq1VarU = pb6.u(context, bo7Var);
                    rn7VarD = aq1VarU != null ? aq1VarU.d() : null;
                    JSONObject jSONObjectT = ml6.t(this.C, bo7Var, this.G, rn7VarD);
                    tf0Var.x = cj2Var;
                    tf0Var.y = rn7VarD;
                    tf0Var.B = 1;
                    objQ = Q(jSONObjectT, tf0Var);
                    Object obj = ov0.x;
                    if (objQ == obj) {
                        return obj;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rn7 rn7Var = tf0Var.y;
                    cj2Var2 = tf0Var.x;
                    try {
                        tn2.C(objQ);
                        rn7VarD = rn7Var;
                        cj2Var = cj2Var2;
                    } catch (Exception e2) {
                        e = e2;
                        cj2Var2.t(new ep7(qs5.A(e)));
                        this.H.invoke(new tx2(e));
                        cj2Var2.s();
                    }
                }
                R((sn7) objQ, cj2Var, rn7VarD);
            } catch (Exception e3) {
                cj2Var2 = cj2Var;
                e = e3;
            }
            return Unit.INSTANCE;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object Q(JSONObject jSONObject, tt0 tt0Var) {
        sf0 sf0Var;
        if (tt0Var instanceof sf0) {
            sf0Var = (sf0) tt0Var;
            int i = sf0Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                sf0Var.z = i - Integer.MIN_VALUE;
            } else {
                sf0Var = new sf0(this, tt0Var);
            }
        } else {
            sf0Var = new sf0(this, tt0Var);
        }
        Object obj = sf0Var.x;
        int i2 = sf0Var.z;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    tn2.C(obj);
                    return obj;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
            bo0 bo0Var = this.E;
            sf0Var.z = 1;
            Object objX = bo0Var.x(jSONObject, sf0Var);
            ov0 ov0Var = ov0.x;
            return objX == ov0Var ? ov0Var : objX;
        } catch (CancellationException e) {
            ax5.d(this.D, "Download cancelled for remote update check");
            throw e;
        }
    }

    public final void R(sn7 sn7Var, cj2 cj2Var, rn7 rn7Var) {
        boolean z;
        UUID uuid;
        rn7 rn7VarE;
        tn7 tn7Var = sn7Var.c;
        q46 q46Var = sn7Var.a;
        ko8 ko8Var = tn7Var != null ? tn7Var.d : null;
        un7 un7Var = sn7Var.b;
        mn7 mn7Var = un7Var != null ? un7Var.d : null;
        zu3 zu3Var = zu3.y;
        zu4 zu4Var = this.F;
        rn7 rn7Var2 = this.G;
        kr1 kr1Var = this.H;
        if (ko8Var != null) {
            if (ko8Var instanceof pn7) {
                cj2Var.t(new bp7());
                kr1Var.invoke(new ux2(zu3Var));
                cj2Var.s();
                return;
            }
            if (!(ko8Var instanceof qn7)) {
                c82.b();
                return;
            }
            boolean z2 = this.B.g;
            zu3 zu3Var2 = zu3.C;
            if (!z2) {
                cj2Var.t(new bp7());
                kr1Var.invoke(new ux2(zu3Var2));
                cj2Var.s();
                return;
            }
            if (rn7Var == null) {
                cj2Var.t(new bp7());
                kr1Var.invoke(new ux2(zu3Var2));
                cj2Var.s();
                return;
            }
            qn7 qn7Var = (qn7) ko8Var;
            Date date = qn7Var.z;
            if (zu4Var.n(qn7Var, rn7Var, rn7Var2, q46Var != null ? q46Var.a() : null)) {
                cj2Var.t(new cp7(date));
                kr1Var.invoke(new vx2());
                cj2Var.s();
                return;
            } else {
                cj2Var.t(new bp7());
                kr1Var.invoke(new ux2(zu3.B));
                cj2Var.s();
                return;
            }
        }
        if (mn7Var == null) {
            cj2Var.t(new bp7());
            kr1Var.invoke(new ux2(zu3Var));
            cj2Var.s();
            return;
        }
        if (rn7Var2 == null) {
            cj2Var.t(new dp7((JSONObject) mn7Var.a().y));
            kr1Var.invoke(new wx2(mn7Var));
            cj2Var.s();
            return;
        }
        boolean z3 = false;
        if (zu4Var.m(mn7Var.d(), rn7Var2, q46Var != null ? q46Var.a() : null)) {
            rn7 rn7VarD = mn7Var.d();
            if (rn7VarD == null || (rn7VarE = this.C.y().e((uuid = rn7VarD.a))) == null) {
                z = false;
                z3 = true;
            } else {
                int i = rn7VarE.m;
                z3 = i == 0;
                ax5.d(this.D, "Stored update found: ID = " + uuid + ", failureCount = " + i);
                z = z3 ^ true;
            }
        } else {
            z = false;
        }
        if (z3) {
            cj2Var.t(new dp7((JSONObject) mn7Var.a().y));
            kr1Var.invoke(new wx2(mn7Var));
            cj2Var.s();
        } else {
            zu3 zu3Var3 = z ? zu3.A : zu3.z;
            cj2Var.t(new bp7());
            kr1Var.invoke(new ux2(zu3Var3));
            cj2Var.s();
        }
    }

    public final String y() {
        return "timer-check-for-update";
    }
}
