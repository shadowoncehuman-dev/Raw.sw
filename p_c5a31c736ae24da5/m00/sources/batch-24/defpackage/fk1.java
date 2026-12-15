package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fk1 implements ub2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public fk1(gk1 gk1Var, yx5 yx5Var, ub2 ub2Var) {
        this.x = 0;
        this.z = yx5Var;
        this.y = ub2Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:53:0x00da */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3 */
    @Override // defpackage.ub2
    public final Object d(Object obj, rt0 rt0Var) {
        ek1 ek1Var;
        fc2 fc2Var;
        hc2 hc2Var;
        Object obj2;
        ub2 ub2Var;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        boolean z = true;
        Object obj3 = this.y;
        Object obj4 = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                yx5 yx5Var = (yx5) obj4;
                if (rt0Var instanceof ek1) {
                    ek1Var = (ek1) rt0Var;
                    int i2 = ek1Var.z;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        ek1Var.z = i2 - Integer.MIN_VALUE;
                    } else {
                        ek1Var = new ek1(this, rt0Var);
                    }
                } else {
                    ek1Var = new ek1(this, rt0Var);
                }
                Object obj5 = ek1Var.x;
                int i3 = ek1Var.z;
                if (i3 == 0) {
                    tn2.C(obj5);
                    Object obj6 = yx5Var.x;
                    if (obj6 == sn2.b || !t73.d(obj6, obj)) {
                        yx5Var.x = obj;
                        ek1Var.z = 1;
                        if (((ub2) obj3).d(obj, ek1Var) == ov0Var) {
                            return ov0Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj5);
                }
                return Unit.INSTANCE;
            case 1:
                if (rt0Var instanceof fc2) {
                    fc2Var = (fc2) rt0Var;
                    int i4 = fc2Var.z;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        fc2Var.z = i4 - Integer.MIN_VALUE;
                    } else {
                        fc2Var = new fc2(this, rt0Var);
                    }
                } else {
                    fc2Var = new fc2(this, rt0Var);
                }
                Object objInvoke = fc2Var.y;
                int i5 = fc2Var.z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        obj = fc2Var.B;
                        this = fc2Var.x;
                        tn2.C(objInvoke);
                    } else {
                        if (i5 != 2) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        this = fc2Var.x;
                        tn2.C(objInvoke);
                    }
                    if (z) {
                        return Unit.INSTANCE;
                    }
                    throw new w0(this);
                }
                tn2.C(objInvoke);
                fc2Var.x = this;
                fc2Var.B = obj;
                fc2Var.z = 1;
                objInvoke = ((aq) obj4).invoke(obj, fc2Var);
                if (objInvoke == ov0Var) {
                    return ov0Var;
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    ub2 ub2Var2 = (ub2) this.y;
                    fc2Var.x = this;
                    fc2Var.B = null;
                    fc2Var.z = 2;
                    if (ub2Var2.d(obj, fc2Var) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                throw new w0(this);
            case BinaryTag.INT /* 2 */:
                if (rt0Var instanceof hc2) {
                    hc2Var = (hc2) rt0Var;
                    int i6 = hc2Var.y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        hc2Var.y = i6 - Integer.MIN_VALUE;
                    } else {
                        hc2Var = new hc2(this, rt0Var);
                    }
                } else {
                    hc2Var = new hc2(this, rt0Var);
                }
                Object obj7 = hc2Var.x;
                int i7 = hc2Var.y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ub2Var = hc2Var.B;
                        obj2 = hc2Var.A;
                        tn2.C(obj7);
                    } else {
                        if (i7 != 2) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tn2.C(obj7);
                    }
                    return Unit.INSTANCE;
                }
                tn2.C(obj7);
                ub2 ub2Var3 = (ub2) obj3;
                hc2Var.A = obj;
                hc2Var.B = ub2Var3;
                hc2Var.y = 1;
                if (((vw) obj4).invoke(obj, hc2Var) == ov0Var) {
                    return ov0Var;
                }
                obj2 = obj;
                ub2Var = ub2Var3;
                hc2Var.A = null;
                hc2Var.B = null;
                hc2Var.y = 2;
                if (ub2Var.d(obj2, hc2Var) == ov0Var) {
                    return ov0Var;
                }
                return Unit.INSTANCE;
            default:
                ((yw4) obj4).a((y58) obj3, (wr0) obj);
                return Unit.INSTANCE;
        }
    }

    public fk1(ub2 ub2Var, vw vwVar) {
        this.x = 2;
        this.y = ub2Var;
        this.z = vwVar;
    }

    public /* synthetic */ fk1(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }
}
