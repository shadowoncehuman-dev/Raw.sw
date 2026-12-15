package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qa3 extends wp6 implements ca3 {
    public static final qf1 d0 = new qf1();
    public static final qf1 e0 = new qf1();
    public int b0;
    public final boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(f51 f51Var, wp6 wp6Var, cd cdVar, vi4 vi4Var, int i, dt6 dt6Var, boolean z) {
        super(f51Var, wp6Var, cdVar, vi4Var, i, dt6Var);
        if (f51Var == null) {
            u0(0);
            throw null;
        }
        if (cdVar == null) {
            u0(1);
            throw null;
        }
        if (vi4Var == null) {
            u0(2);
            throw null;
        }
        if (i == 0) {
            u0(3);
            throw null;
        }
        this.b0 = 0;
        this.c0 = z;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static qa3 y1(f51 f51Var, zo3 zo3Var, vi4 vi4Var, s76 s76Var, boolean z) {
        if (f51Var == null) {
            u0(5);
            throw null;
        }
        if (vi4Var != null) {
            return new qa3(f51Var, null, zo3Var, vi4Var, 1, s76Var, z);
        }
        u0(7);
        throw null;
    }

    public final vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        if (f51Var == null) {
            u0(14);
            throw null;
        }
        if (i == 0) {
            u0(15);
            throw null;
        }
        if (cdVar == null) {
            u0(16);
            throw null;
        }
        wp6 wp6Var = (wp6) tk2Var;
        if (vi4Var == null) {
            vi4Var = getName();
        }
        qa3 qa3Var = new qa3(f51Var, wp6Var, cdVar, vi4Var, i, dt6Var, this.c0);
        int i2 = this.b0;
        boolean z = false;
        if (i2 != 1) {
            if (i2 == 2) {
                z = true;
            } else if (i2 != 3) {
                if (i2 != 4) {
                    throw null;
                }
                z = true;
            }
        }
        qa3Var.z1(z, pa3.b(i2));
        return qa3Var;
    }

    public final ca3 s0(vn3 vn3Var, ArrayList arrayList, vn3 vn3Var2, Pair pair) {
        ArrayList arrayListJ = oc8.j(arrayList, K(), this);
        so3 so3VarZ = vn3Var == null ? null : hl0.z(this, vn3Var, pr2.y);
        uk2 uk2VarP1 = p1(ji7.b);
        uk2VarP1.D = arrayListJ;
        uk2VarP1.H = vn3Var2;
        uk2VarP1.F = so3VarZ;
        uk2VarP1.M = true;
        uk2VarP1.L = true;
        qa3 qa3Var = (qa3) uk2VarP1.U.m1(uk2VarP1);
        if (pair != null) {
            qa3Var.q1((qf1) pair.x, pair.y);
        }
        if (qa3Var != null) {
            return qa3Var;
        }
        u0(21);
        throw null;
    }

    public final boolean w() {
        return pa3.b(this.b0);
    }

    public final wp6 x1(so3 so3Var, so3 so3Var2, List list, List list2, List list3, vn3 vn3Var, ze4 ze4Var, bf1 bf1Var, Map map) {
        wf0 wf0Var;
        if (list == null) {
            u0(9);
            throw null;
        }
        if (list2 == null) {
            u0(10);
            throw null;
        }
        if (list3 == null) {
            u0(11);
            throw null;
        }
        if (bf1Var == null) {
            u0(12);
            throw null;
        }
        super.x1(so3Var, so3Var2, list, list2, list3, vn3Var, ze4Var, bf1Var, map);
        for (ag0 ag0Var : wx4.a) {
            wz5 wz5Var = ag0Var.b;
            vi4 vi4Var = ag0Var.a;
            if (vi4Var == null || t73.d(getName(), vi4Var)) {
                if (wz5Var != null) {
                    String strB = getName().b();
                    strB.getClass();
                    if (!wz5Var.b(strB)) {
                        continue;
                    }
                }
                Collection collection = ag0Var.c;
                if (collection == null || collection.contains(getName())) {
                    for (rf0 rf0Var : ag0Var.e) {
                        if (rf0Var.b(this) != null) {
                            wf0Var = new wf0(false);
                            ((vk2) this).K = ((xf0) wf0Var).a;
                            return this;
                        }
                    }
                    wf0Var = ((String) ag0Var.d.invoke(this)) != null ? new wf0(false) : wf0.c;
                    ((vk2) this).K = ((xf0) wf0Var).a;
                    return this;
                }
            }
        }
        wf0Var = wf0.b;
        ((vk2) this).K = ((xf0) wf0Var).a;
        return this;
    }

    public final void z1(boolean z, boolean z2) {
        int i;
        if (z) {
            i = z2 ? 4 : 2;
        } else {
            i = z2 ? 3 : 1;
        }
        this.b0 = i;
    }
}
