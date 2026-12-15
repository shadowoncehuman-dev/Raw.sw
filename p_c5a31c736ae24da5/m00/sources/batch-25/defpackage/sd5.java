package defpackage;

import io.sentry.a2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sd5 {
    public f51 a;
    public ze4 b;
    public bf1 c;
    public int e;
    public final so3 h;
    public final vi4 i;
    public final vn3 j;
    public final /* synthetic */ td5 k;
    public rd5 d = null;
    public hi7 f = hi7.a;
    public boolean g = true;

    public sd5(td5 td5Var) {
        this.k = td5Var;
        this.a = td5Var.h();
        this.b = td5Var.p();
        this.c = td5Var.getVisibility();
        this.e = td5Var.k();
        this.h = td5Var.R;
        this.i = td5Var.getName();
        this.j = td5Var.getType();
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i == 1) {
            objArr[1] = "setOwner";
        } else if (i == 2) {
            objArr[1] = "setOriginal";
        } else if (i == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i == 5) {
            objArr[1] = "setReturnType";
        } else if (i == 7) {
            objArr[1] = "setModality";
        } else if (i == 9) {
            objArr[1] = "setVisibility";
        } else if (i == 11) {
            objArr[1] = "setKind";
        } else if (i == 19) {
            objArr[1] = "setName";
        } else if (i == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i == 16) {
            objArr[1] = "setSubstitution";
        } else if (i != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [ld5, tk2, yd5] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [ud5] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [yd5] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Throwable, td5] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20, types: [ld5, ud5] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v10, types: [k32] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [vn3] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r6v12, types: [k32] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r9v0, types: [db0, f51, rd5, td5] */
    public final td5 b() throws ii7 {
        so3 so3Var;
        so3 so3Var2;
        ?? ud5Var;
        ?? yd5Var;
        ji7 ji7Var;
        pj2 pj2Var;
        so3 so3Var3;
        vn3 vn3VarH;
        f51 f51Var = this.a;
        ze4 ze4Var = this.b;
        bf1 bf1Var = this.c;
        rd5 rd5Var = this.d;
        int i = this.e;
        vi4 vi4Var = this.i;
        td5 td5Var = this.k;
        ?? L1 = td5Var.l1(f51Var, ze4Var, bf1Var, rd5Var, i, vi4Var);
        List typeParameters = td5Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        ji7 ji7VarG = vv.G(typeParameters, this.f, L1, arrayList);
        vn3 vn3Var = this.j;
        fs7 fs7Var = fs7.B;
        vn3 vn3VarH2 = ji7VarG.h(vn3Var, fs7Var);
        so3 so3Var4 = null;
        if (vn3VarH2 != null) {
            fs7 fs7Var2 = fs7.A;
            vn3 vn3VarH3 = ji7VarG.h(vn3Var, fs7Var2);
            if (vn3VarH3 != null) {
                L1.p1(vn3VarH3);
            }
            so3 so3Var5 = this.h;
            if (so3Var5 != null) {
                so3 so3VarD = so3Var5.d(ji7VarG);
                if (so3VarD != null) {
                    so3Var = so3VarD;
                }
            } else {
                so3Var = null;
            }
            so3 so3Var6 = td5Var.S;
            if (so3Var6 == null || (vn3VarH = ji7VarG.h(so3Var6.getType(), fs7Var2)) == null) {
                so3Var2 = null;
            } else {
                so3Var6.j1();
                so3Var2 = new so3(L1, new n02(L1, vn3VarH), so3Var6.getAnnotations());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = td5Var.Q.iterator();
            while (it.hasNext()) {
                so3 so3Var7 = (so3) it.next();
                vn3 vn3VarH4 = ji7VarG.h(so3Var7.getType(), fs7Var2);
                if (vn3VarH4 == null) {
                    so3Var3 = so3Var4;
                } else {
                    vi4 vi4VarH1 = ((kt0) so3Var7.j1()).h1();
                    so3Var7.j1();
                    so3Var3 = new so3(L1, new kt0((db0) L1, vn3VarH4, vi4VarH1), so3Var7.getAnnotations());
                }
                if (so3Var3 != null) {
                    arrayList2.add(so3Var3);
                }
                it = it;
                so3Var4 = so3Var4;
            }
            ?? r19 = so3Var4;
            L1.q1(vn3VarH2, arrayList, so3Var, so3Var2, arrayList2);
            ud5 ud5Var2 = td5Var.U;
            ck4 ck4Var = dt6.l;
            if (ud5Var2 == null) {
                ud5Var = r19;
            } else {
                cd annotations = ud5Var2.getAnnotations();
                ze4 ze4Var2 = this.b;
                bf1 visibility = td5Var.U.getVisibility();
                if (this.e == 2 && cf1.e(cf1.f(visibility.a.l()))) {
                    visibility = cf1.h;
                }
                bf1 bf1Var2 = visibility;
                ud5 ud5Var3 = td5Var.U;
                boolean z = ud5Var3.C;
                boolean z2 = ud5Var3.D;
                boolean z3 = ud5Var3.G;
                int i2 = this.e;
                rd5 rd5Var2 = this.d;
                ud5Var = new ud5(L1, annotations, ze4Var2, bf1Var2, z, z2, z3, i2, rd5Var2 == null ? r19 : rd5Var2.b(), ck4Var);
            }
            if (ud5Var != 0) {
                ud5 ud5Var4 = td5Var.U;
                vn3 vn3Var2 = ud5Var4.K;
                ud5Var.J = td5.m1(ji7VarG, ud5Var4);
                ud5Var.m1(vn3Var2 != null ? ji7VarG.h(vn3Var2, fs7Var) : r19);
            }
            yd5 yd5Var2 = td5Var.V;
            if (yd5Var2 == null) {
                yd5Var = r19;
            } else {
                cd annotations2 = yd5Var2.getAnnotations();
                ze4 ze4Var3 = this.b;
                bf1 visibility2 = td5Var.V.getVisibility();
                if (this.e == 2 && cf1.e(cf1.f(visibility2.a.l()))) {
                    visibility2 = cf1.h;
                }
                bf1 bf1Var3 = visibility2;
                yd5 yd5Var3 = td5Var.V;
                boolean z4 = yd5Var3.C;
                boolean z5 = yd5Var3.D;
                boolean z6 = yd5Var3.G;
                int i3 = this.e;
                rd5 rd5Var3 = this.d;
                yd5Var = new yd5(L1, annotations2, ze4Var3, bf1Var3, z4, z5, z6, i3, rd5Var3 == null ? r19 : rd5Var3.c(), ck4Var);
            }
            if (yd5Var != 0) {
                ji7Var = ji7VarG;
                List listN1 = vk2.n1(yd5Var, td5Var.V.K(), ji7Var, false, false, null);
                if (listN1 == null) {
                    listN1 = Collections.singletonList(yd5.l1(yd5Var, af1.e(this.a).o(), ((bs7) td5Var.V.K().get(0)).getAnnotations()));
                }
                if (listN1.size() != 1) {
                    a2.f();
                    return r19;
                }
                yd5Var.J = td5.m1(ji7Var, td5Var.V);
                bs7 bs7Var = (bs7) listN1.get(0);
                if (bs7Var == null) {
                    yd5.u0(6);
                    throw r19;
                }
                yd5Var.K = bs7Var;
            } else {
                ji7Var = ji7VarG;
            }
            k32 k32Var = td5Var.W;
            ?? k32Var2 = k32Var == null ? r19 : new k32(k32Var.getAnnotations(), L1);
            k32 k32Var3 = td5Var.X;
            L1.n1(ud5Var, yd5Var, k32Var2, k32Var3 == null ? r19 : new k32(k32Var3.getAnnotations(), L1));
            if (this.g) {
                int i4 = as6.z;
                as6 as6VarG = qx4.g();
                Iterator it2 = td5Var.i().iterator();
                while (it2.hasNext()) {
                    as6VarG.add(((rd5) it2.next()).d(ji7Var));
                }
                L1.I = as6VarG;
            }
            if (td5Var.r() && (pj2Var = td5Var.F) != null) {
                L1.o1(td5Var.E, pj2Var);
            }
            return L1;
        }
        return null;
    }
}
