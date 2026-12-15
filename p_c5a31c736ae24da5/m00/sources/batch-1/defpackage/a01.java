package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a01 extends i47 implements Function2 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ e66 B;
    public final /* synthetic */ i1 C;
    public be7 x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(boolean z, e66 e66Var, rt0 rt0Var, i1 i1Var) {
        super(2, rt0Var);
        this.A = z;
        this.B = e66Var;
        this.C = i1Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        a01 a01Var = new a01(this.A, this.B, rt0Var, this.C);
        a01Var.z = obj;
        return a01Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a01) create((ce7) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f */
    /* JADX WARN: Code duplicated, block: B:34:0x009a */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5 */
    public final Object invokeSuspend(Object obj) {
        be7 be7Var;
        ce7 ce7Var;
        be7 be7Var2;
        ce7 ce7Var2;
        ce7 ce7Var3;
        Boolean boolB;
        Object obj2;
        int i = this.y;
        i1 i1Var = this.C;
        e66 e66Var = this.B;
        ov0 ov0Var = ov0.x;
        if (i == 0) {
            tn2.C(obj);
            ce7 ce7Var4 = (ce7) this.z;
            if (!this.A) {
                ce7Var4.getClass();
                return i1Var.invoke(((ul5) ce7Var4).d());
            }
            this.z = ce7Var4;
            be7Var = be7.y;
            this.x = be7Var;
            this.y = 1;
            Boolean boolB2 = ce7Var4.b(this);
            if (boolB2 != ov0Var) {
                ce7Var = ce7Var4;
                obj = boolB2;
            }
            return ov0Var;
        }
        if (i == 1) {
            be7Var = this.x;
            ce7Var = (ce7) this.z;
            tn2.C(obj);
        } else {
            if (i == 2) {
                be7Var = this.x;
                ce7Var3 = (ce7) this.z;
                tn2.C(obj);
                be7Var2 = be7Var;
                ce7Var2 = ce7Var3;
                li liVar = new li(null, i1Var);
                this.z = ce7Var2;
                this.x = null;
                this.y = 3;
                obj = ce7Var2.a(be7Var2, liVar, this);
                if (obj != ov0Var) {
                    this.z = obj;
                    this.y = 4;
                    boolB = ce7Var2.b(this);
                    if (boolB != ov0Var) {
                        Object obj3 = obj;
                        obj = boolB;
                        obj2 = obj3;
                    }
                }
                return ov0Var;
            }
            if (i == 3) {
                ce7Var2 = (ce7) this.z;
                tn2.C(obj);
                this.z = obj;
                this.y = 4;
                boolB = ce7Var2.b(this);
                if (boolB != ov0Var) {
                    Object obj4 = obj;
                    obj = boolB;
                    obj2 = obj4;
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
            t83 t83VarJ = e66Var.j();
            t83VarJ.b.f(t83VarJ.e, t83VarJ.f);
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            be7Var2 = be7Var;
            ce7Var2 = ce7Var;
            li liVar2 = new li(null, i1Var);
            this.z = ce7Var2;
            this.x = null;
            this.y = 3;
            obj = ce7Var2.a(be7Var2, liVar2, this);
            if (obj != ov0Var) {
                this.z = obj;
                this.y = 4;
                boolB = ce7Var2.b(this);
                if (boolB != ov0Var) {
                    Object obj5 = obj;
                    obj = boolB;
                    obj2 = obj5;
                    if (!((Boolean) obj).booleanValue()) {
                        t83 t83VarJ2 = e66Var.j();
                        t83VarJ2.b.f(t83VarJ2.e, t83VarJ2.f);
                    }
                    return obj2;
                }
            }
        } else {
            t83 t83VarJ3 = e66Var.j();
            this.z = ce7Var;
            this.x = be7Var;
            this.y = 2;
            if (t83VarJ3.a(this) != ov0Var) {
                ce7Var3 = ce7Var;
                be7Var2 = be7Var;
                ce7Var2 = ce7Var3;
                li liVar3 = new li(null, i1Var);
                this.z = ce7Var2;
                this.x = null;
                this.y = 3;
                obj = ce7Var2.a(be7Var2, liVar3, this);
                if (obj != ov0Var) {
                    this.z = obj;
                    this.y = 4;
                    boolB = ce7Var2.b(this);
                    if (boolB != ov0Var) {
                        Object obj6 = obj;
                        obj = boolB;
                        obj2 = obj6;
                        if (!((Boolean) obj).booleanValue()) {
                            t83 t83VarJ4 = e66Var.j();
                            t83VarJ4.b.f(t83VarJ4.e, t83VarJ4.f);
                        }
                        return obj2;
                    }
                }
            }
        }
        return ov0Var;
    }
}
