package defpackage;

import java.io.Serializable;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ni extends i47 implements fk2 {
    public /* synthetic */ qw0 A;
    public /* synthetic */ dw0 B;
    public final /* synthetic */ wi C;
    public int x;
    public /* synthetic */ String y;
    public /* synthetic */ ew0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(wi wiVar, rt0 rt0Var) {
        super(5, rt0Var);
        this.C = wiVar;
    }

    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        ni niVar = new ni(this.C, (rt0) serializable);
        niVar.y = (String) obj;
        niVar.z = (ew0) obj2;
        niVar.A = (qw0) obj3;
        niVar.B = (dw0) obj4;
        return niVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String str = this.y;
        ew0 ew0Var = this.z;
        qw0 qw0Var = this.A;
        dw0 dw0Var = this.B;
        int i = this.x;
        if (i == 0) {
            tn2.C(obj);
            wi wiVar = this.C;
            sk6 sk6VarD = wiVar.d();
            String str2 = wiVar.c().D;
            this.y = null;
            this.z = null;
            this.A = null;
            this.B = null;
            this.x = 1;
            Object objC = qx4.c(sk6VarD, str2, str, ew0Var, qw0Var, dw0Var, this);
            ov0 ov0Var = ov0.x;
            if (objC == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        return Unit.INSTANCE;
    }
}
