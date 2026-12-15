package defpackage;

import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gm0 extends i47 implements Function2 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm0(bn5 bn5Var, String[] strArr, int i, o25 o25Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 3;
        this.A = bn5Var;
        this.B = strArr;
        this.z = i;
        this.C = o25Var;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Serializable, java.lang.String[]] */
    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.C;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new gm0((sb2[]) this.A, this.z, (AtomicInteger) this.B, (g60) obj2, rt0Var, 0);
            case NotificationsService.ERROR_CODE /* 1 */:
                return new gm0((bn5) obj2, rt0Var);
            case 2:
                return new gm0((bn5) this.A, this.z, (String[]) this.B, (int[]) obj2, rt0Var, 2);
            default:
                return new gm0((bn5) this.A, (String[]) this.B, this.z, (o25) obj2, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
            case 2:
                break;
        }
        return ((gm0) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [gm0, rt0, tt0] */
    /* JADX WARN: Type inference failed for: r8v10, types: [li4] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [li4] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        int i;
        bn5 bn5Var;
        li4 li4Var;
        Iterator it;
        so7 so7Var;
        tm5 tm5Var;
        int i2 = this.x;
        Object obj2 = this.C;
        ov0 ov0Var = ov0.x;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                AtomicInteger atomicInteger = (AtomicInteger) this.B;
                g60 g60Var = (g60) obj2;
                int i3 = this.y;
                try {
                    if (i3 == 0) {
                        tn2.C(obj);
                        sb2[] sb2VarArr = (sb2[]) this.A;
                        int i4 = this.z;
                        sb2 sb2Var = sb2VarArr[i4];
                        fm0 fm0Var = new fm0(g60Var, i4);
                        this.y = 1;
                        if (sb2Var.b(fm0Var, this) == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (i3 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        x78.f(g60Var);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        x78.f(g60Var);
                    }
                    throw th2;
                }
            case NotificationsService.ERROR_CODE /* 1 */:
                int i5 = this.z;
                try {
                    try {
                        if (i5 != 0) {
                            if (i5 == 1) {
                                int i6 = this.y;
                                bn5 bn5Var2 = (bn5) this.B;
                                li4 li4Var2 = (li4) this.A;
                                tn2.C(obj);
                                i = i6;
                                bn5Var = bn5Var2;
                                li4Var = li4Var2;
                            } else {
                                if (i5 != 2) {
                                    a66.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                bn5Var = (bn5) this.B;
                                li4 li4Var3 = (li4) this.A;
                                tn2.C(obj);
                                this = li4Var3;
                            }
                            it = bn5Var.h.iterator();
                            while (it.hasNext()) {
                                ((dn5) it.next()).onDestroy(bn5Var.f);
                            }
                            so7Var = (so7) bn5Var.l.getValue();
                            tm5Var = bn5Var.g;
                            if (so7Var != null) {
                                try {
                                    tm5Var.onDestroy();
                                } catch (Exception e) {
                                    t78.b(Log.e(bn5.p, "Exception occurred during onDestroy with delayed app loading", e));
                                }
                                break;
                            } else {
                                tm5Var.onDestroy();
                            }
                            this.i(null);
                            return Unit.INSTANCE;
                        }
                        tn2.C(obj);
                        bn5 bn5Var3 = (bn5) obj2;
                        ni4 ni4Var = bn5Var3.n;
                        this.A = ni4Var;
                        this.B = bn5Var3;
                        this.y = 0;
                        this.z = 1;
                        if (ni4Var.e(this) == ov0Var) {
                            return ov0Var;
                        }
                        i = 0;
                        bn5Var = bn5Var3;
                        li4Var = ni4Var;
                        zm0 zm0Var = bn5Var.m;
                        this.A = li4Var;
                        this.B = bn5Var;
                        this.y = i;
                        this.z = 2;
                        if (zm0Var.m(this) == ov0Var) {
                            return ov0Var;
                        }
                        this = li4Var;
                        it = bn5Var.h.iterator();
                        while (it.hasNext()) {
                            ((dn5) it.next()).onDestroy(bn5Var.f);
                        }
                        so7Var = (so7) bn5Var.l.getValue();
                        tm5Var = bn5Var.g;
                        if (so7Var != null) {
                            try {
                                tm5Var.onDestroy();
                            } catch (Exception e2) {
                                t78.b(Log.e(bn5.p, "Exception occurred during onDestroy with delayed app loading", e2));
                            }
                            break;
                        } else {
                            tm5Var.onDestroy();
                        }
                        this.i(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        li4 li4Var4 = li4Var;
                        th = th3;
                        this = li4Var4;
                        this.i(null);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 2:
                bn5 bn5Var4 = (bn5) this.A;
                int i7 = this.y;
                if (i7 == 0) {
                    tn2.C(obj);
                    zm0 zm0Var2 = bn5Var4.m;
                    this.y = 1;
                    if (zm0Var2.m(this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i7 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                bn5Var4.g.onRequestPermissionsResult(this.z, (String[]) this.B, (int[]) obj2);
                return Unit.INSTANCE;
            default:
                bn5 bn5Var5 = (bn5) this.A;
                int i8 = this.y;
                if (i8 == 0) {
                    tn2.C(obj);
                    zm0 zm0Var3 = bn5Var5.m;
                    this.y = 1;
                    if (zm0Var3.m(this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i8 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                bn5Var5.g.requestPermissions((String[]) this.B, this.z, (o25) obj2);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm0(bn5 bn5Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 1;
        this.C = bn5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm0(Object obj, int i, Serializable serializable, Object obj2, rt0 rt0Var, int i2) {
        super(2, rt0Var);
        this.x = i2;
        this.A = obj;
        this.z = i;
        this.B = serializable;
        this.C = obj2;
    }
}
