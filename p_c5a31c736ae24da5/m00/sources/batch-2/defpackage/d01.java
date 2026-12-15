package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d01 extends i47 implements Function2 {
    public /* synthetic */ Object A;
    public final /* synthetic */ e66 B;
    public final /* synthetic */ Function1 C;
    public final /* synthetic */ int x;
    public be7 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d01(int i, rt0 rt0Var, e66 e66Var, Function1 function1) {
        super(2, rt0Var);
        this.x = i;
        this.B = e66Var;
        this.C = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        switch (this.x) {
            case 0:
                d01 d01Var = new d01(0, rt0Var, this.B, this.C);
                d01Var.A = obj;
                return d01Var;
            default:
                d01 d01Var2 = new d01(1, rt0Var, this.B, this.C);
                d01Var2.A = obj;
                return d01Var2;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        ce7 ce7Var = (ce7) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((d01) create(ce7Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085 */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:62:0x0130 */
    /* JADX WARN: Code duplicated, block: B:65:0x0145 */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 */
    /* JADX WARN: Code duplicated, block: B:71:0x015c */
    public final Object invokeSuspend(Object obj) {
        be7 be7Var;
        ce7 ce7Var;
        be7 be7Var2;
        ce7 ce7Var2;
        Boolean boolB;
        Object obj2;
        be7 be7Var3;
        ce7 ce7Var3;
        be7 be7Var4;
        ce7 ce7Var4;
        Boolean boolB2;
        Object obj3;
        int i = this.x;
        be7 be7Var5 = be7.y;
        ov0 ov0Var = ov0.x;
        e66 e66Var = this.B;
        Function1 function1 = this.C;
        switch (i) {
            case 0:
                int i2 = this.z;
                if (i2 == 0) {
                    tn2.C(obj);
                    ce7 ce7Var5 = (ce7) this.A;
                    this.A = ce7Var5;
                    this.y = be7Var5;
                    this.z = 1;
                    Boolean boolB3 = ce7Var5.b(this);
                    if (boolB3 != ov0Var) {
                        be7Var = be7Var5;
                        ce7Var = ce7Var5;
                        obj = boolB3;
                    }
                    return ov0Var;
                }
                if (i2 == 1) {
                    be7 be7Var6 = this.y;
                    ce7 ce7Var6 = (ce7) this.A;
                    tn2.C(obj);
                    be7Var = be7Var6;
                    ce7Var = ce7Var6;
                } else {
                    if (i2 == 2) {
                        be7Var2 = this.y;
                        ce7Var = (ce7) this.A;
                        tn2.C(obj);
                        be7 be7Var7 = be7Var2;
                        ce7Var2 = ce7Var;
                        c01 c01Var = new c01(null, function1, 0);
                        this.A = ce7Var2;
                        this.y = null;
                        this.z = 3;
                        obj = ce7Var2.a(be7Var7, c01Var, this);
                        if (obj != ov0Var) {
                            this.A = obj;
                            this.z = 4;
                            boolB = ce7Var2.b(this);
                            if (boolB != ov0Var) {
                                Object obj4 = obj;
                                obj = boolB;
                                obj2 = obj4;
                            }
                        }
                        return ov0Var;
                    }
                    if (i2 == 3) {
                        ce7Var2 = (ce7) this.A;
                        tn2.C(obj);
                        this.A = obj;
                        this.z = 4;
                        boolB = ce7Var2.b(this);
                        if (boolB != ov0Var) {
                            Object obj5 = obj;
                            obj = boolB;
                            obj2 = obj5;
                        }
                        return ov0Var;
                    }
                    if (i2 != 4) {
                        if (i2 == 5) {
                            tn2.C(obj);
                            return obj;
                        }
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.A;
                    tn2.C(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    t83 t83VarJ = e66Var.j();
                    t83VarJ.b.f(t83VarJ.e, t83VarJ.f);
                }
                return obj2;
                be7Var2 = be7Var;
                if (((Boolean) obj).booleanValue()) {
                    be7 be7Var8 = be7Var2;
                    ce7Var2 = ce7Var;
                    c01 c01Var2 = new c01(null, function1, 0);
                    this.A = ce7Var2;
                    this.y = null;
                    this.z = 3;
                    obj = ce7Var2.a(be7Var8, c01Var2, this);
                    if (obj != ov0Var) {
                        this.A = obj;
                        this.z = 4;
                        boolB = ce7Var2.b(this);
                        if (boolB != ov0Var) {
                            Object obj6 = obj;
                            obj = boolB;
                            obj2 = obj6;
                            if (!((Boolean) obj).booleanValue()) {
                                t83 t83VarJ2 = e66Var.j();
                                t83VarJ2.b.f(t83VarJ2.e, t83VarJ2.f);
                            }
                            return obj2;
                        }
                    }
                } else {
                    t83 t83VarJ3 = e66Var.j();
                    this.A = ce7Var;
                    this.y = be7Var2;
                    this.z = 2;
                    if (t83VarJ3.a(this) != ov0Var) {
                        be7 be7Var9 = be7Var2;
                        ce7Var2 = ce7Var;
                        c01 c01Var3 = new c01(null, function1, 0);
                        this.A = ce7Var2;
                        this.y = null;
                        this.z = 3;
                        obj = ce7Var2.a(be7Var9, c01Var3, this);
                        if (obj != ov0Var) {
                            this.A = obj;
                            this.z = 4;
                            boolB = ce7Var2.b(this);
                            if (boolB != ov0Var) {
                                Object obj7 = obj;
                                obj = boolB;
                                obj2 = obj7;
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
            default:
                int i3 = this.z;
                if (i3 == 0) {
                    tn2.C(obj);
                    ce7 ce7Var7 = (ce7) this.A;
                    this.A = ce7Var7;
                    this.y = be7Var5;
                    this.z = 1;
                    Boolean boolB4 = ce7Var7.b(this);
                    if (boolB4 != ov0Var) {
                        be7Var3 = be7Var5;
                        ce7Var3 = ce7Var7;
                        obj = boolB4;
                    }
                    return ov0Var;
                }
                if (i3 == 1) {
                    be7 be7Var10 = this.y;
                    ce7 ce7Var8 = (ce7) this.A;
                    tn2.C(obj);
                    be7Var3 = be7Var10;
                    ce7Var3 = ce7Var8;
                } else {
                    if (i3 == 2) {
                        be7Var4 = this.y;
                        ce7Var3 = (ce7) this.A;
                        tn2.C(obj);
                        be7 be7Var11 = be7Var4;
                        ce7Var4 = ce7Var3;
                        c01 c01Var4 = new c01(null, function1, 1);
                        this.A = ce7Var4;
                        this.y = null;
                        this.z = 3;
                        obj = ce7Var4.a(be7Var11, c01Var4, this);
                        if (obj != ov0Var) {
                            this.A = obj;
                            this.z = 4;
                            boolB2 = ce7Var4.b(this);
                            if (boolB2 != ov0Var) {
                                Object obj8 = obj;
                                obj = boolB2;
                                obj3 = obj8;
                            }
                        }
                        return ov0Var;
                    }
                    if (i3 == 3) {
                        ce7Var4 = (ce7) this.A;
                        tn2.C(obj);
                        this.A = obj;
                        this.z = 4;
                        boolB2 = ce7Var4.b(this);
                        if (boolB2 != ov0Var) {
                            Object obj9 = obj;
                            obj = boolB2;
                            obj3 = obj9;
                        }
                        return ov0Var;
                    }
                    if (i3 != 4) {
                        if (i3 == 5) {
                            tn2.C(obj);
                            return obj;
                        }
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj3 = this.A;
                    tn2.C(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    t83 t83VarJ5 = e66Var.j();
                    t83VarJ5.b.f(t83VarJ5.e, t83VarJ5.f);
                }
                return obj3;
                be7Var4 = be7Var3;
                if (((Boolean) obj).booleanValue()) {
                    be7 be7Var12 = be7Var4;
                    ce7Var4 = ce7Var3;
                    c01 c01Var5 = new c01(null, function1, 1);
                    this.A = ce7Var4;
                    this.y = null;
                    this.z = 3;
                    obj = ce7Var4.a(be7Var12, c01Var5, this);
                    if (obj != ov0Var) {
                        this.A = obj;
                        this.z = 4;
                        boolB2 = ce7Var4.b(this);
                        if (boolB2 != ov0Var) {
                            Object obj10 = obj;
                            obj = boolB2;
                            obj3 = obj10;
                            if (!((Boolean) obj).booleanValue()) {
                                t83 t83VarJ6 = e66Var.j();
                                t83VarJ6.b.f(t83VarJ6.e, t83VarJ6.f);
                            }
                            return obj3;
                        }
                    }
                } else {
                    t83 t83VarJ7 = e66Var.j();
                    this.A = ce7Var3;
                    this.y = be7Var4;
                    this.z = 2;
                    if (t83VarJ7.a(this) != ov0Var) {
                        be7 be7Var13 = be7Var4;
                        ce7Var4 = ce7Var3;
                        c01 c01Var6 = new c01(null, function1, 1);
                        this.A = ce7Var4;
                        this.y = null;
                        this.z = 3;
                        obj = ce7Var4.a(be7Var13, c01Var6, this);
                        if (obj != ov0Var) {
                            this.A = obj;
                            this.z = 4;
                            boolB2 = ce7Var4.b(this);
                            if (boolB2 != ov0Var) {
                                Object obj11 = obj;
                                obj = boolB2;
                                obj3 = obj11;
                                if (!((Boolean) obj).booleanValue()) {
                                    t83 t83VarJ8 = e66Var.j();
                                    t83VarJ8.b.f(t83VarJ8.e, t83VarJ8.f);
                                }
                                return obj3;
                            }
                        }
                    }
                }
                return ov0Var;
        }
    }
}
