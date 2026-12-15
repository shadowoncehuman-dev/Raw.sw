package defpackage;

import expo.modules.appmetrics.storage.MetricsDatabase;
import expo.modules.crypto.CryptoModule;
import expo.modules.crypto.a;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fy0 extends i47 implements Function1 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(Object obj, Serializable serializable, Serializable serializable2, Object obj2, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.A = obj;
        this.z = serializable;
        this.B = serializable2;
        this.C = obj2;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Object obj = this.C;
        Object obj2 = this.B;
        Object obj3 = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new fy0((CryptoModule) this.A, (yx5) obj3, (yx5) obj2, (yx5) obj, rt0Var, 0);
            case NotificationsService.ERROR_CODE /* 1 */:
                return new fy0((yx5) obj3, (c41) obj2, (wx5) obj, rt0Var, 1);
            case 2:
                return new fy0((c41) obj3, (fv0) obj2, (Function2) obj, rt0Var, 2);
            default:
                return new fy0((sk6) this.A, (String) obj3, (String) obj2, (ex3) obj, rt0Var, 3);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
            case 2:
                break;
        }
        return ((fy0) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:104:? */
    /* JADX WARN: Code duplicated, block: B:109:? */
    /* JADX WARN: Code duplicated, block: B:26:0x0094 */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 */
    public final Object invokeSuspend(Object obj) {
        yx5 yx5Var;
        wx5 wx5Var;
        b21 b21Var;
        Object obj2;
        Object objY;
        int i = this.x;
        Object obj3 = this.C;
        Object obj4 = this.B;
        ov0 ov0Var = ov0.x;
        Object obj5 = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                CryptoModule cryptoModule = (CryptoModule) this.A;
                qh1 qh1Var = (qh1) ((yx5) obj5).x;
                String str = (String) ((yx5) obj4).x;
                a aVar = (a) ((yx5) obj3).x;
                this.y = 1;
                Object objDigestStringAsync = cryptoModule.digestStringAsync(qh1Var, str, aVar, this);
                return objDigestStringAsync == ov0Var ? ov0Var : objDigestStringAsync;
            case NotificationsService.ERROR_CODE /* 1 */:
                wx5 wx5Var2 = (wx5) obj3;
                yx5 yx5Var2 = (yx5) obj5;
                c41 c41Var = (c41) obj4;
                int i3 = this.y;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            yx5Var = (yx5) ((Serializable) this.A);
                            tn2.C(obj);
                        } else {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    a66.m("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                wx5Var2 = (wx5) ((Serializable) this.A);
                                tn2.C(obj);
                                wx5Var2.x = ((Number) obj).intValue();
                                return Unit.INSTANCE;
                            }
                            wx5Var = (wx5) ((Serializable) this.A);
                            tn2.C(obj);
                        }
                        wx5Var.x = ((Number) obj).intValue();
                        return Unit.INSTANCE;
                    }
                    tn2.C(obj);
                    this.A = yx5Var2;
                    this.y = 1;
                    obj = c41Var.h(this);
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                    yx5Var = yx5Var2;
                    yx5Var.x = obj;
                    mq6 mq6VarF = c41Var.f();
                    this.A = wx5Var2;
                    this.y = 2;
                    obj = mq6VarF.a();
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                    wx5Var = wx5Var2;
                    wx5Var.x = ((Number) obj).intValue();
                    return Unit.INSTANCE;
                } catch (sv0 unused) {
                    Object obj6 = yx5Var2.x;
                    this.A = wx5Var2;
                    this.y = 3;
                    obj = c41Var.i(obj6, true, this);
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                }
            case 2:
                c41 c41Var2 = (c41) obj5;
                int i4 = this.y;
                if (i4 != 0) {
                    if (i4 == 1) {
                        tn2.C(obj);
                    } else if (i4 == 2) {
                        b21Var = (b21) this.A;
                        tn2.C(obj);
                        obj2 = b21Var.b;
                        if ((obj2 != null ? obj2.hashCode() : 0) != b21Var.c) {
                            if (!t73.d(b21Var.b, obj)) {
                                this.A = obj;
                                this.y = 3;
                                if (c41Var2.i(obj, true, this) == ov0Var) {
                                    return ov0Var;
                                }
                            }
                            return obj;
                        }
                        a66.m("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    } else {
                        if (i4 == 3) {
                            Object obj7 = this.A;
                            tn2.C(obj);
                            return obj7;
                        }
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                tn2.C(obj);
                this.y = 1;
                obj = c41.e(c41Var2, true, this);
                if (obj == ov0Var) {
                    return ov0Var;
                }
                b21Var = (b21) obj;
                ii iiVar = new ii((Function2) obj3, b21Var, null, 15);
                this.A = b21Var;
                this.y = 2;
                obj = qj8.F((fv0) obj4, iiVar, this);
                if (obj == ov0Var) {
                    return ov0Var;
                }
                obj2 = b21Var.b;
                if ((obj2 != null ? obj2.hashCode() : 0) != b21Var.c) {
                    a66.m("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    return null;
                }
                if (!t73.d(b21Var.b, obj)) {
                    this.A = obj;
                    this.y = 3;
                    if (c41Var2.i(obj, true, this) == ov0Var) {
                        return ov0Var;
                    }
                }
                return obj;
            default:
                String str2 = (String) obj5;
                MetricsDatabase metricsDatabase = ((sk6) this.A).b;
                int i5 = this.y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        tn2.C(obj);
                    } else if (i5 == 2) {
                        tn2.C(obj);
                        uw3 uw3VarX = metricsDatabase.x();
                        ArrayList arrayListH = sk6.h(str2, hl0.S((ex3) obj3));
                        this.y = 3;
                        objY = g07.y(this, uw3VarX.a, new sw0(uw3VarX, 3, arrayListH), false, true);
                        if (objY != ov0Var) {
                            objY = Unit.INSTANCE;
                        }
                        if (objY == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (i5 != 3) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj);
                    }
                    return Unit.INSTANCE;
                }
                tn2.C(obj);
                vw0 vw0VarW = metricsDatabase.w();
                this.y = 1;
                obj = g07.y(this, vw0VarW.a, new tw0(str2, 0), true, false);
                if (obj == ov0Var) {
                    return ov0Var;
                }
                if (obj == null) {
                    vw0 vw0VarW2 = metricsDatabase.w();
                    ww0 ww0Var = new ww0(str2, (String) obj4, eb7.c());
                    this.y = 2;
                    Object objY2 = g07.y(this, vw0VarW2.a, new sw0(vw0VarW2, 0, ww0Var), false, true);
                    if (objY2 != ov0Var) {
                        objY2 = Unit.INSTANCE;
                    }
                    if (objY2 == ov0Var) {
                        return ov0Var;
                    }
                    uw3 uw3VarX2 = metricsDatabase.x();
                    ArrayList arrayListH2 = sk6.h(str2, hl0.S((ex3) obj3));
                    this.y = 3;
                    objY = g07.y(this, uw3VarX2.a, new sw0(uw3VarX2, 3, arrayListH2), false, true);
                    if (objY != ov0Var) {
                        objY = Unit.INSTANCE;
                    }
                    if (objY == ov0Var) {
                        return ov0Var;
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(Object obj, Object obj2, Object obj3, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = obj;
        this.B = obj2;
        this.C = obj3;
    }
}
