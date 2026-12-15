package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kh3 implements pj2 {
    public final /* synthetic */ int x;
    public final mh3 y;

    public /* synthetic */ kh3(mh3 mh3Var, int i) {
        this.x = i;
        this.y = mh3Var;
    }

    public final Object invoke() {
        int i;
        int iS;
        Type[] lowerBounds;
        int i2 = this.x;
        ej3 ej3Var = ej3.z;
        Type type = null;
        int i3 = 0;
        z = false;
        boolean z = false;
        mh3 mh3Var = this.y;
        switch (i2) {
            case 0:
                return uq7.d(mh3Var.r());
            case 1:
                fb0 fb0VarR = mh3Var.r();
                ArrayList arrayList = new ArrayList();
                if (mh3Var.u()) {
                    i = 0;
                } else {
                    so3 so3VarG = uq7.g(fb0VarR);
                    if (so3VarG != null) {
                        arrayList.add(new hj3(mh3Var, 0, ej3.x, new lh3(so3VarG, 0)));
                        i = 1;
                    } else {
                        i = 0;
                    }
                    so3 so3VarU = fb0VarR.U();
                    if (so3VarU != null) {
                        arrayList.add(new hj3(mh3Var, i, ej3.y, new lh3(so3VarU, 1)));
                        i++;
                    }
                }
                int size = fb0VarR.K().size();
                while (i3 < size) {
                    arrayList.add(new hj3(mh3Var, i, ej3Var, new kp(i3, 1, fb0VarR)));
                    i3++;
                    i++;
                }
                if (mh3Var.t() && (fb0VarR instanceof ca3) && arrayList.size() > 1) {
                    ll0.l0(new y94(9), arrayList);
                }
                arrayList.trimToSize();
                return arrayList;
            case 2:
                vn3 returnType = mh3Var.r().getReturnType();
                returnType.getClass();
                return new hk3(returnType, new kh3(mh3Var, 6));
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                List<ai7> typeParameters = mh3Var.r().getTypeParameters();
                typeParameters.getClass();
                ArrayList arrayList2 = new ArrayList(il0.j0(typeParameters, 10));
                for (ai7 ai7Var : typeParameters) {
                    ai7Var.getClass();
                    arrayList2.add(new ik3(mh3Var, ai7Var));
                }
                return arrayList2;
            case 4:
                List<hj3> parameters = mh3Var.getParameters();
                int size2 = (mh3Var.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) mh3Var.C.getValue()).booleanValue()) {
                    iS = 0;
                    for (hj3 hj3Var : parameters) {
                        iS += hj3Var.z == ej3Var ? mh3Var.s(hj3Var) : 0;
                    }
                } else if (parameters.isEmpty()) {
                    iS = 0;
                } else {
                    Iterator it = parameters.iterator();
                    iS = 0;
                    while (it.hasNext()) {
                        if (((hj3) it.next()).z == ej3Var && (iS = iS + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                int i4 = (iS + 31) / 32;
                Object[] objArr = new Object[size2 + i4 + 1];
                for (hj3 hj3Var2 : parameters) {
                    boolean zG = hj3Var2.g();
                    int i5 = hj3Var2.y;
                    if (zG) {
                        hk3 hk3VarD = hj3Var2.d();
                        nf2 nf2Var = uq7.a;
                        vn3 vn3Var = hk3VarD.x;
                        if (vn3Var != null) {
                            int i6 = a53.a;
                            li0 li0VarA = vn3Var.L().a();
                            if (li0VarA != null ? a53.b(li0VarA) : false) {
                            }
                        }
                        hk3 hk3VarD2 = hj3Var2.d();
                        gz5 gz5Var = hk3VarD2.y;
                        Type typeJ = gz5Var != null ? (Type) gz5Var.invoke() : null;
                        if (typeJ == null) {
                            typeJ = gz5Var != null ? (Type) gz5Var.invoke() : null;
                            if (typeJ == null) {
                                typeJ = hj7.j(hk3VarD2, false);
                            }
                        }
                        objArr[i5] = uq7.e(typeJ);
                    }
                    if (hj3Var2.n()) {
                        objArr[i5] = mh3.n(hj3Var2.d());
                    }
                }
                for (int i7 = 0; i7 < i4; i7++) {
                    objArr[size2 + i7] = 0;
                }
                return objArr;
            case 5:
                List parameters2 = mh3Var.getParameters();
                if (!parameters2.isEmpty()) {
                    Iterator it2 = parameters2.iterator();
                    while (it2.hasNext()) {
                        hk3 hk3VarD3 = ((hj3) it2.next()).d();
                        nf2 nf2Var2 = uq7.a;
                        vn3 vn3Var2 = hk3VarD3.x;
                        if (vn3Var2 != null && a53.f(vn3Var2)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                if (mh3Var.isSuspend()) {
                    Object objK0 = gl0.K0(mh3Var.o().a());
                    ParameterizedType parameterizedType = objK0 instanceof ParameterizedType ? (ParameterizedType) objK0 : null;
                    if (t73.d(parameterizedType != null ? parameterizedType.getRawType() : null, rt0.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        actualTypeArguments.getClass();
                        Object objP0 = zk.p0(actualTypeArguments);
                        WildcardType wildcardType = objP0 instanceof WildcardType ? (WildcardType) objP0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) zk.d0(lowerBounds);
                        }
                    }
                }
                return type == null ? mh3Var.o().getReturnType() : type;
        }
    }
}
