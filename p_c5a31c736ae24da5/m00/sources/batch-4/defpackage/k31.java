package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k31 extends i47 implements Function1 {
    public Object A;
    public Iterator B;
    public int C;
    public int D;
    public final /* synthetic */ c41 E;
    public final /* synthetic */ fk6 F;
    public Object x;
    public Serializable y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k31(c41 c41Var, fk6 fk6Var, rt0 rt0Var) {
        super(1, rt0Var);
        this.E = c41Var;
        this.F = fk6Var;
    }

    public final rt0 create(rt0 rt0Var) {
        return new k31(this.E, this.F, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((k31) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:40:0x00fe */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd */
    /* JADX WARN: Code duplicated, block: B:51:? */
    public final Object invokeSuspend(Object obj) throws Throwable {
        li4 ni4Var;
        vx5 vx5Var;
        yx5 yx5Var;
        yx5 yx5Var2;
        li4 li4Var;
        Iterator it;
        li4 li4Var2;
        vx5 vx5Var2;
        yx5 yx5Var3;
        j31 j31Var;
        yx5 yx5Var4;
        vx5 vx5Var3;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        int i = this.D;
        fk6 fk6Var = this.F;
        c41 c41Var = this.E;
        ov0 ov0Var = ov0.x;
        if (i == 0) {
            tn2.C(obj);
            ni4Var = new ni4();
            vx5Var = new vx5();
            yx5Var = new yx5();
            this.x = ni4Var;
            this.y = vx5Var;
            this.z = yx5Var;
            this.A = yx5Var;
            this.D = 1;
            obj = c41.e(c41Var, true, this);
            if (obj != ov0Var) {
                yx5Var2 = yx5Var;
            }
            return ov0Var;
        }
        if (i == 1) {
            yx5Var = (yx5) this.A;
            yx5Var2 = (yx5) this.z;
            vx5Var = (vx5) this.y;
            ni4Var = (li4) this.x;
            tn2.C(obj);
        } else {
            if (i == 2) {
                it = this.B;
                j31Var = (j31) this.A;
                yx5Var3 = (yx5) this.z;
                vx5Var2 = (vx5) this.y;
                li4Var2 = (li4) this.x;
                tn2.C(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.x = li4Var2;
                    this.y = vx5Var2;
                    this.z = yx5Var3;
                    this.A = j31Var;
                    this.B = it;
                    this.D = 2;
                    if (function2.invoke(j31Var, this) == ov0Var) {
                        return ov0Var;
                    }
                }
                yx5Var2 = yx5Var3;
                vx5Var = vx5Var2;
                li4Var = li4Var2;
                fk6Var.z = null;
                this.x = vx5Var;
                this.y = yx5Var2;
                this.z = li4Var;
                this.A = null;
                this.B = null;
                this.D = 3;
                if (li4Var.e(this) != ov0Var) {
                    yx5Var4 = yx5Var2;
                    vx5Var3 = vx5Var;
                    try {
                        vx5Var3.x = true;
                        li4Var.i(null);
                        obj2 = yx5Var4.x;
                        if (obj2 != null) {
                            iHashCode = obj2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        mq6 mq6VarF = c41Var.f();
                        this.x = obj2;
                        this.y = null;
                        this.z = null;
                        this.C = iHashCode;
                        this.D = 4;
                        numA = mq6VarF.a();
                        if (numA != ov0Var) {
                            obj = numA;
                            obj3 = obj2;
                        }
                    } catch (Throwable th) {
                        li4Var.i(null);
                        throw th;
                    }
                }
                return ov0Var;
            }
            if (i == 3) {
                li4Var = (li4) this.z;
                yx5Var4 = (yx5) this.y;
                vx5Var3 = (vx5) this.x;
                tn2.C(obj);
                try {
                    vx5Var3.x = true;
                    li4Var.i(null);
                    obj2 = yx5Var4.x;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    mq6 mq6VarF2 = c41Var.f();
                    this.x = obj2;
                    this.y = null;
                    this.z = null;
                    this.C = iHashCode;
                    this.D = 4;
                    numA = mq6VarF2.a();
                    if (numA != ov0Var) {
                        obj = numA;
                        obj3 = obj2;
                    }
                    return ov0Var;
                } catch (Throwable th2) {
                    li4Var.i(null);
                    throw th2;
                }
            }
            if (i != 4) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iHashCode = this.C;
            obj3 = this.x;
            tn2.C(obj);
        }
        return new b21(iHashCode, ((Number) obj).intValue(), obj3);
        yx5Var.x = ((b21) obj).b;
        j31 j31Var2 = new j31(ni4Var, vx5Var, yx5Var2, c41Var);
        List list = (List) fk6Var.z;
        if (list != null) {
            it = list.iterator();
            li4Var2 = ni4Var;
            vx5Var2 = vx5Var;
            yx5Var3 = yx5Var2;
            j31Var = j31Var2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.x = li4Var2;
                this.y = vx5Var2;
                this.z = yx5Var3;
                this.A = j31Var;
                this.B = it;
                this.D = 2;
                if (function2.invoke(j31Var, this) == ov0Var) {
                    return ov0Var;
                }
            }
            yx5Var2 = yx5Var3;
            vx5Var = vx5Var2;
            li4Var = li4Var2;
        } else {
            li4Var = ni4Var;
        }
        fk6Var.z = null;
        this.x = vx5Var;
        this.y = yx5Var2;
        this.z = li4Var;
        this.A = null;
        this.B = null;
        this.D = 3;
        if (li4Var.e(this) != ov0Var) {
            yx5Var4 = yx5Var2;
            vx5Var3 = vx5Var;
            try {
                vx5Var3.x = true;
                li4Var.i(null);
                obj2 = yx5Var4.x;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                mq6 mq6VarF3 = c41Var.f();
                this.x = obj2;
                this.y = null;
                this.z = null;
                this.C = iHashCode;
                this.D = 4;
                numA = mq6VarF3.a();
                if (numA != ov0Var) {
                    obj = numA;
                    obj3 = obj2;
                    return new b21(iHashCode, ((Number) obj).intValue(), obj3);
                }
            } catch (Throwable th3) {
                li4Var.i(null);
                throw th3;
            }
        }
        return ov0Var;
    }
}
