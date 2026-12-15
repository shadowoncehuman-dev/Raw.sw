package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class mh3 implements jh3, jk3 {
    public final gz5 x = vj8.t(null, new kh3(this, 0));
    public final gz5 y = vj8.t(null, new kh3(this, 1));
    public final gz5 z = vj8.t(null, new kh3(this, 2));
    public final gz5 A = vj8.t(null, new kh3(this, 3));
    public final gz5 B = vj8.t(null, new kh3(this, 4));
    public final Lazy C = ej2.A(fq3.y, new kh3(this, 5));

    public static Object n(hk3 hk3Var) {
        Class clsQ = yh7.q(vl8.p(hk3Var));
        if (clsQ.isArray()) {
            Object objNewInstance = Array.newInstance(clsQ.getComponentType(), 0);
            objNewInstance.getClass();
            return objNewInstance;
        }
        throw new rn3("Cannot instantiate the default empty array of type " + clsQ.getSimpleName() + ", because it is not an array type");
    }

    @Override // defpackage.jh3
    public final Object call(Object... objArr) throws yy2 {
        objArr.getClass();
        try {
            return o().call(objArr);
        } catch (IllegalAccessException e) {
            throw new yy2(e);
        }
    }

    @Override // defpackage.jh3
    public final Object callBy(Map map) throws yy2 {
        Object objN;
        map.getClass();
        boolean z = false;
        if (t()) {
            List<hj3> parameters = getParameters();
            ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
            for (hj3 hj3Var : parameters) {
                if (map.containsKey(hj3Var)) {
                    objN = map.get(hj3Var);
                    if (objN == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + hj3Var + ')');
                    }
                } else if (hj3Var.g()) {
                    objN = null;
                } else {
                    if (!hj3Var.n()) {
                        c82.k(hj3Var, "No argument provided for a required parameter: ");
                        return null;
                    }
                    objN = n(hj3Var.d());
                }
                arrayList.add(objN);
            }
            sb0 sb0VarQ = q();
            if (sb0VarQ == null) {
                c82.s(r(), "This callable does not support a default call: ");
                return null;
            }
            try {
                return sb0VarQ.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e) {
                throw new yy2(e);
            }
        }
        List<hj3> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return o().call(isSuspend() ? new rt0[]{null} : new rt0[0]);
            } catch (IllegalAccessException e2) {
                throw new yy2(e2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.B.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.C.getValue()).booleanValue();
        int i = 0;
        for (hj3 hj3Var2 : parameters2) {
            int iS = zBooleanValue ? s(hj3Var2) : 1;
            if (map.containsKey(hj3Var2)) {
                objArr[hj3Var2.y] = map.get(hj3Var2);
            } else if (hj3Var2.g()) {
                if (zBooleanValue) {
                    int i2 = i + iS;
                    for (int i3 = i; i3 < i2; i3++) {
                        int i4 = (i3 / 32) + size;
                        Object obj = objArr[i4];
                        obj.getClass();
                        objArr[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                    }
                } else {
                    int i5 = (i / 32) + size;
                    Object obj2 = objArr[i5];
                    obj2.getClass();
                    objArr[i5] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i % 32)));
                }
                z = true;
            } else if (!hj3Var2.n()) {
                c82.k(hj3Var2, "No argument provided for a required parameter: ");
                return null;
            }
            if (hj3Var2.z == ej3.z) {
                i += iS;
            }
        }
        if (!z) {
            try {
                return o().call(Arrays.copyOf(objArr, size));
            } catch (IllegalAccessException e3) {
                throw new yy2(e3);
            }
        }
        sb0 sb0VarQ2 = q();
        if (sb0VarQ2 == null) {
            c82.s(r(), "This callable does not support a default call: ");
            return null;
        }
        try {
            return sb0VarQ2.call(objArr);
        } catch (IllegalAccessException e4) {
            throw new yy2(e4);
        }
    }

    @Override // defpackage.ih3
    public final List getAnnotations() {
        Object objInvoke = this.x.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.jh3
    public final List getParameters() {
        Object objInvoke = this.y.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.jh3
    public final fk3 getReturnType() {
        Object objInvoke = this.z.invoke();
        objInvoke.getClass();
        return (fk3) objInvoke;
    }

    @Override // defpackage.jh3
    public final List getTypeParameters() {
        Object objInvoke = this.A.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.jh3
    public final nk3 getVisibility() {
        bf1 visibility = r().getVisibility();
        visibility.getClass();
        nf2 nf2Var = uq7.a;
        if (visibility.equals(cf1.e)) {
            return nk3.x;
        }
        if (visibility.equals(cf1.c)) {
            return nk3.y;
        }
        if (visibility.equals(cf1.d)) {
            return nk3.z;
        }
        if (visibility.equals(cf1.a) || visibility.equals(cf1.b)) {
            return nk3.A;
        }
        return null;
    }

    @Override // defpackage.jh3
    public final boolean isAbstract() {
        return r().p() == ze4.B;
    }

    @Override // defpackage.jh3
    public final boolean isFinal() {
        return r().p() == ze4.y;
    }

    @Override // defpackage.jh3
    public final boolean isOpen() {
        return r().p() == ze4.A;
    }

    public abstract sb0 o();

    public abstract hi3 p();

    public abstract sb0 q();

    public abstract fb0 r();

    public final int s(hj3 hj3Var) {
        if (!((Boolean) this.C.getValue()).booleanValue()) {
            p70.s("Check if parametersNeedMFVCFlattening is true before");
            return 0;
        }
        hk3 hk3VarD = hj3Var.d();
        nf2 nf2Var = uq7.a;
        vn3 vn3Var = hk3VarD.x;
        if (vn3Var == null || !a53.f(vn3Var)) {
            return 1;
        }
        ArrayList arrayListS = x78.s(bj2.b(hj3Var.d().x));
        arrayListS.getClass();
        return arrayListS.size();
    }

    public final boolean t() {
        return t73.d(getName(), "<init>") && p().a().isAnnotation();
    }

    public abstract boolean u();
}
