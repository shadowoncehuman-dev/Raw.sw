package defpackage;

import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.Date;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ou3 extends i47 implements Function1 {
    public final /* synthetic */ boolean x;
    public final /* synthetic */ ru3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou3(boolean z, ru3 ru3Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.x = z;
        this.y = ru3Var;
    }

    public final rt0 create(rt0 rt0Var) {
        return new ou3(this.x, this.y, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((ou3) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        byte[] bArrG;
        ru3 ru3Var = this.y;
        UpdatesDatabase updatesDatabase = ru3Var.d;
        tn2.C(obj);
        if (this.x) {
            on7 on7VarY = updatesDatabase.y();
            rn7 rn7Var = ru3Var.h;
            rn7Var.getClass();
            on7VarY.b(rn7Var);
        }
        for (ql qlVar : ru3Var.k) {
            nl nlVarW = updatesDatabase.w();
            rn7 rn7Var2 = ru3Var.h;
            rn7Var2.getClass();
            if (!nlVarW.a(rn7Var2, qlVar, qlVar.m)) {
                try {
                    z47 z47Var = tp7.a;
                    bArrG = tp7.g(new File(ru3Var.e, qlVar.i));
                } catch (Exception unused) {
                    bArrG = null;
                }
                qlVar.h = new Date();
                qlVar.j = bArrG;
                ru3Var.l.add(qlVar);
            }
        }
        nl nlVarW2 = updatesDatabase.w();
        List list = ru3Var.l;
        rn7 rn7Var3 = ru3Var.h;
        rn7Var3.getClass();
        nlVarW2.getClass();
        list.getClass();
        e66 e66Var = nlVarW2.a;
        e66Var.c();
        try {
            nlVarW2.c(list, rn7Var3);
            e66Var.u();
            e66Var.h();
            on7 on7VarY2 = updatesDatabase.y();
            rn7 rn7Var4 = ru3Var.h;
            rn7Var4.getClass();
            on7VarY2.getClass();
            e66 e66Var2 = on7VarY2.a;
            e66Var2.c();
            try {
                on7VarY2.f(rn7Var4);
                e66Var2.u();
                return Unit.INSTANCE;
            } finally {
                e66Var2.h();
            }
        } catch (Throwable th) {
            e66Var.h();
            throw th;
        }
    }
}
