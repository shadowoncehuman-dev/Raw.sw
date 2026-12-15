package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dc2 implements ub2 {
    public final i47 A;
    public final /* synthetic */ int x = 1;
    public final Object y;
    public final Object z;

    public dc2(ub2 ub2Var, fv0 fv0Var) {
        this.y = fv0Var;
        this.z = qj8.C(fv0Var);
        this.A = new mp6(4, null, ub2Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e */
    /* JADX WARN: Code duplicated, block: B:35:0x0085 */
    /* JADX WARN: Code duplicated, block: B:40:? */
    @Override // defpackage.ub2
    public final Object d(Object obj, rt0 rt0Var) {
        cc2 cc2Var;
        ub2 ub2Var;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        i47 i47Var = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (rt0Var instanceof cc2) {
                    cc2Var = (cc2) rt0Var;
                    int i2 = cc2Var.B;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        cc2Var.B = i2 - Integer.MIN_VALUE;
                    } else {
                        cc2Var = new cc2(this, rt0Var);
                    }
                } else {
                    cc2Var = new cc2(this, rt0Var);
                }
                Object objInvoke = cc2Var.z;
                int i3 = cc2Var.B;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            obj = cc2Var.y;
                            this = cc2Var.x;
                            tn2.C(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ((vx5) this.y).x = true;
                                ub2Var = (ub2) this.z;
                                cc2Var.x = null;
                                cc2Var.y = null;
                                cc2Var.B = 3;
                                if (ub2Var.d(obj, cc2Var) == ov0Var) {
                                    return ov0Var;
                                }
                            }
                        } else if (i3 != 3) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    tn2.C(objInvoke);
                } else {
                    tn2.C(objInvoke);
                    if (((vx5) obj3).x) {
                        cc2Var.B = 1;
                        if (((ub2) obj2).d(obj, cc2Var) == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        cc2Var.x = this;
                        cc2Var.y = obj;
                        cc2Var.B = 2;
                        objInvoke = ((li) i47Var).invoke(obj, cc2Var);
                        if (objInvoke == ov0Var) {
                            return ov0Var;
                        }
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ((vx5) this.y).x = true;
                            ub2Var = (ub2) this.z;
                            cc2Var.x = null;
                            cc2Var.y = null;
                            cc2Var.B = 3;
                            if (ub2Var.d(obj, cc2Var) == ov0Var) {
                                return ov0Var;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                Object objM0 = hm5.m0((fv0) obj3, obj, obj2, (mp6) i47Var, rt0Var);
                return objM0 == ov0Var ? objM0 : Unit.INSTANCE;
        }
    }

    public dc2(vx5 vx5Var, ub2 ub2Var, li liVar) {
        this.y = vx5Var;
        this.z = ub2Var;
        this.A = liVar;
    }
}
