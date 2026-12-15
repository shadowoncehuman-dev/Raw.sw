package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i01 extends i47 implements Function2 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ e66 C;
    public final /* synthetic */ Function1 D;
    public be7 x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i01(rt0 rt0Var, e66 e66Var, Function1 function1, boolean z, boolean z2) {
        super(2, rt0Var);
        this.A = z;
        this.B = z2;
        this.C = e66Var;
        this.D = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        i01 i01Var = new i01(rt0Var, this.C, this.D, this.A, this.B);
        i01Var.z = obj;
        return i01Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((i01) create((ce7) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c */
    /* JADX WARN: Code duplicated, block: B:37:0x009e */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2 */
    public final Object invokeSuspend(Object obj) {
        be7 be7Var;
        ce7 ce7Var;
        be7 be7Var2;
        ce7 ce7Var2;
        ce7 ce7Var3;
        Boolean boolB;
        Object obj2;
        int i = this.y;
        Function1 function1 = this.D;
        e66 e66Var = this.C;
        boolean z = this.B;
        ov0 ov0Var = ov0.x;
        if (i == 0) {
            tn2.C(obj);
            ce7 ce7Var4 = (ce7) this.z;
            if (!this.A) {
                ce7Var4.getClass();
                return function1.invoke(((ul5) ce7Var4).d());
            }
            be7Var = z ? be7.x : be7.y;
            if (z) {
                be7 be7Var3 = be7Var;
                ce7Var = ce7Var4;
                be7Var2 = be7Var3;
                h01 h01Var = new h01((rt0) null, function1);
                this.z = ce7Var;
                this.x = null;
                this.y = 3;
                obj = ce7Var.a(be7Var2, h01Var, this);
                if (obj != ov0Var) {
                    if (z) {
                        return obj;
                    }
                    this.z = obj;
                    this.y = 4;
                    boolB = ce7Var.b(this);
                    if (boolB != ov0Var) {
                        Object obj3 = obj;
                        obj = boolB;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            t83 t83VarJ = e66Var.j();
                            t83VarJ.b.f(t83VarJ.e, t83VarJ.f);
                        }
                        return obj2;
                    }
                }
            } else {
                this.z = ce7Var4;
                this.x = be7Var;
                this.y = 1;
                Boolean boolB2 = ce7Var4.b(this);
                if (boolB2 != ov0Var) {
                    ce7Var2 = ce7Var4;
                    obj = boolB2;
                }
            }
            return ov0Var;
        }
        if (i == 1) {
            be7Var = this.x;
            ce7Var2 = (ce7) this.z;
            tn2.C(obj);
        } else {
            if (i == 2) {
                be7Var = this.x;
                ce7Var3 = (ce7) this.z;
                tn2.C(obj);
                be7Var2 = be7Var;
                ce7Var = ce7Var3;
                h01 h01Var2 = new h01((rt0) null, function1);
                this.z = ce7Var;
                this.x = null;
                this.y = 3;
                obj = ce7Var.a(be7Var2, h01Var2, this);
                if (obj != ov0Var) {
                    if (z) {
                        return obj;
                    }
                    this.z = obj;
                    this.y = 4;
                    boolB = ce7Var.b(this);
                    if (boolB != ov0Var) {
                        Object obj4 = obj;
                        obj = boolB;
                        obj2 = obj4;
                    }
                }
                return ov0Var;
            }
            if (i == 3) {
                ce7Var = (ce7) this.z;
                tn2.C(obj);
                if (z) {
                    return obj;
                }
                this.z = obj;
                this.y = 4;
                boolB = ce7Var.b(this);
                if (boolB != ov0Var) {
                    Object obj5 = obj;
                    obj = boolB;
                    obj2 = obj5;
                }
                return ov0Var;
            }
            if (i != 4) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.z;
            tn2.C(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            t83 t83VarJ2 = e66Var.j();
            t83VarJ2.b.f(t83VarJ2.e, t83VarJ2.f);
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            be7Var2 = be7Var;
            ce7Var = ce7Var2;
            h01 h01Var3 = new h01((rt0) null, function1);
            this.z = ce7Var;
            this.x = null;
            this.y = 3;
            obj = ce7Var.a(be7Var2, h01Var3, this);
            if (obj != ov0Var) {
                if (z) {
                    return obj;
                }
                this.z = obj;
                this.y = 4;
                boolB = ce7Var.b(this);
                if (boolB != ov0Var) {
                    Object obj6 = obj;
                    obj = boolB;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        t83 t83VarJ3 = e66Var.j();
                        t83VarJ3.b.f(t83VarJ3.e, t83VarJ3.f);
                    }
                    return obj2;
                }
            }
        } else {
            t83 t83VarJ4 = e66Var.j();
            this.z = ce7Var2;
            this.x = be7Var;
            this.y = 2;
            if (t83VarJ4.a(this) != ov0Var) {
                ce7Var3 = ce7Var2;
                be7Var2 = be7Var;
                ce7Var = ce7Var3;
                h01 h01Var4 = new h01((rt0) null, function1);
                this.z = ce7Var;
                this.x = null;
                this.y = 3;
                obj = ce7Var.a(be7Var2, h01Var4, this);
                if (obj != ov0Var) {
                    if (z) {
                        return obj;
                    }
                    this.z = obj;
                    this.y = 4;
                    boolB = ce7Var.b(this);
                    if (boolB != ov0Var) {
                        Object obj7 = obj;
                        obj = boolB;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            t83 t83VarJ5 = e66Var.j();
                            t83VarJ5.b.f(t83VarJ5.e, t83VarJ5.f);
                        }
                        return obj2;
                    }
                }
            }
        }
        return ov0Var;
    }
}
