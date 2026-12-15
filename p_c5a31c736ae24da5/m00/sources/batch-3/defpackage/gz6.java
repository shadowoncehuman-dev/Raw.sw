package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gz6 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ hz6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz6(hz6 hz6Var, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = hz6Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        hz6 hz6Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new gz6(hz6Var, rt0Var, 0);
            default:
                return new gz6(hz6Var, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return ((gz6) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        hz6 hz6Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                tn2.C(obj);
                rn7 rn7VarR = hz6Var.R();
                if (rn7VarR == null) {
                    return Unit.INSTANCE;
                }
                on7 on7VarY = hz6Var.C.y();
                on7VarY.getClass();
                rn7VarR.m++;
                UUID uuid = rn7VarR.a;
                e66 e66Var = on7VarY.a;
                e66Var.b();
                ml mlVar = on7VarY.k;
                aj2 aj2VarA = mlVar.a();
                on7VarY.c.getClass();
                aj2VarA.X(bu0.j(uuid), 1);
                try {
                    e66Var.c();
                    try {
                        aj2VarA.i();
                        e66Var.u();
                        e66Var.h();
                        mlVar.d(aj2VarA);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        e66Var.h();
                        throw th;
                    }
                } catch (Throwable th2) {
                    mlVar.d(aj2VarA);
                    throw th2;
                }
            default:
                tn2.C(obj);
                rn7 rn7VarR2 = hz6Var.R();
                if (rn7VarR2 == null) {
                    return Unit.INSTANCE;
                }
                on7 on7VarY2 = hz6Var.C.y();
                on7VarY2.getClass();
                rn7VarR2.l++;
                UUID uuid2 = rn7VarR2.a;
                e66 e66Var2 = on7VarY2.a;
                e66Var2.b();
                ml mlVar2 = on7VarY2.j;
                aj2 aj2VarA2 = mlVar2.a();
                on7VarY2.c.getClass();
                aj2VarA2.X(bu0.j(uuid2), 1);
                try {
                    e66Var2.c();
                    try {
                        aj2VarA2.i();
                        e66Var2.u();
                        e66Var2.h();
                        mlVar2.d(aj2VarA2);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        e66Var2.h();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    mlVar2.d(aj2VarA2);
                    throw th4;
                }
        }
    }
}
