package defpackage;

import java.util.ArrayList;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class xn {
    public static final /* synthetic */ wj3[] a;
    public static final t58 b;
    public static final s58 c;

    static {
        ji4 ji4Var = new ji4(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1);
        jz5 jz5Var = iz5.a;
        a = new wj3[]{jz5Var.d(ji4Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1, jz5Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jz5Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1, jz5Var), pa3.e(xn.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1, jz5Var), pa3.e(xn.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1, jz5Var), pa3.e(xn.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1, jz5Var), pa3.e(xn.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1, jz5Var), pa3.e(xn.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1, jz5Var), pa3.e(xn.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1, jz5Var), pa3.e(xn.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1, jz5Var), pa3.e(xn.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1, jz5Var), pa3.e(xn.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jz5Var), pa3.e(xn.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jz5Var), pa3.e(xn.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jz5Var), pa3.e(xn.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1, jz5Var), pa3.e(xn.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1, jz5Var), pa3.e(xn.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1, jz5Var), pa3.e(xn.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1, jz5Var), pa3.e(xn.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1, jz5Var), pa3.e(xn.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1, jz5Var), pa3.e(xn.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1, jz5Var), pa3.e(xn.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1, jz5Var), pa3.e(xn.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1, jz5Var), pa3.e(xn.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1, jz5Var)};
        va2 va2Var = ya2.c;
        va2Var.getClass();
        a5 a5Var = new a5(va2Var, 1);
        na2 na2Var = na2.y;
        if (a5Var.b != 1 || a5Var.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var, " was passed"));
            return;
        }
        a5 a5Var2 = new a5(va2Var, 1);
        int i = oa2.y;
        if (a5Var2.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var2, " was passed"));
            return;
        }
        qs5.k(new a5(va2Var, 1));
        a5 a5Var3 = new a5(va2Var, 1);
        ra2 ra2Var = ra2.y;
        if (a5Var3.b != 1 || a5Var3.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var3, " was passed"));
            return;
        }
        a5 a5Var4 = new a5(va2Var, 1);
        int i2 = qa2.y;
        if (a5Var4.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var4, " was passed"));
            return;
        }
        a5 a5Var5 = new a5(va2Var, 1);
        int i3 = ta2.y;
        if (a5Var5.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var5, " was passed"));
            return;
        }
        a5 a5Var6 = new a5(va2Var, 1);
        int i4 = jn.z;
        if (a5Var6.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var6, " was passed"));
            return;
        }
        qs5.C(pn.y);
        qs5.Q(vn.y);
        ln lnVar = ln.y;
        wa2 wa2Var = ya2.f;
        wa2Var.getClass();
        ts1 ts1Var = vh0.B;
        ArrayList arrayList = new ArrayList(il0.j0(ts1Var, 10));
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            arrayList.add(((vh0) a3Var.next()).x);
        }
        b = new t58(lnVar, wa2Var, ts1Var, arrayList);
        va2 va2Var2 = ya2.g;
        va2Var2.getClass();
        a5 a5Var7 = new a5(va2Var2, 1);
        na2 na2Var2 = na2.y;
        if (a5Var7.b != 1 || a5Var7.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var7, " was passed"));
            return;
        }
        va2 va2Var3 = ya2.h;
        va2Var3.getClass();
        a5 a5Var8 = new a5(va2Var3, 1);
        if (a5Var8.b != 1 || a5Var8.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var8, " was passed"));
            return;
        }
        va2 va2Var4 = ya2.i;
        va2Var4.getClass();
        a5 a5Var9 = new a5(va2Var4, 1);
        if (a5Var9.b != 1 || a5Var9.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var9, " was passed"));
            return;
        }
        va2 va2Var5 = ya2.j;
        va2Var5.getClass();
        a5 a5Var10 = new a5(va2Var5, 1);
        if (a5Var10.b != 1 || a5Var10.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var10, " was passed"));
            return;
        }
        va2 va2Var6 = ya2.k;
        va2Var6.getClass();
        c = new s58(na2Var2, new a5(va2Var6, 1));
        va2 va2Var7 = ya2.l;
        va2Var7.getClass();
        a5 a5Var11 = new a5(va2Var7, 1);
        if (a5Var11.b != 1 || a5Var11.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var11, " was passed"));
            return;
        }
        va2 va2Var8 = ya2.m;
        va2Var8.getClass();
        a5 a5Var12 = new a5(va2Var8, 1);
        if (a5Var12.b != 1 || a5Var12.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var12, " was passed"));
            return;
        }
        qs5.Q(wn.y);
        va2 va2Var9 = ya2.n;
        va2Var9.getClass();
        a5 a5Var13 = new a5(va2Var9, 1);
        int i5 = oa2.y;
        if (a5Var13.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var13, " was passed"));
            return;
        }
        va2 va2Var10 = ya2.o;
        va2Var10.getClass();
        a5 a5Var14 = new a5(va2Var10, 1);
        if (a5Var14.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var14, " was passed"));
            return;
        }
        qs5.B(mn.y);
        qs5.Q(rn.y);
        qs5.C(qn.y);
        va2 va2Var11 = ya2.q;
        va2Var11.getClass();
        qs5.k(new a5(va2Var11, 1));
        va2 va2Var12 = ya2.r;
        va2Var12.getClass();
        qs5.k(new a5(va2Var12, 1));
        va2 va2Var13 = ya2.s;
        va2Var13.getClass();
        qs5.k(new a5(va2Var13, 1));
        va2 va2Var14 = ya2.t;
        va2Var14.getClass();
        qs5.k(new a5(va2Var14, 1));
        va2 va2Var15 = ya2.u;
        va2Var15.getClass();
        qs5.k(new a5(va2Var15, 1));
        va2 va2Var16 = ya2.v;
        va2Var16.getClass();
        qs5.k(new a5(va2Var16, 1));
        va2 va2Var17 = ya2.w;
        va2Var17.getClass();
        qs5.k(new a5(va2Var17, 1));
        va2 va2Var18 = ya2.x;
        va2Var18.getClass();
        qs5.k(new a5(va2Var18, 1));
        qs5.Q(sn.y);
        qs5.C(nn.y);
        qs5.B(kn.y);
        va2 va2Var19 = ya2.y;
        va2Var19.getClass();
        a5 a5Var15 = new a5(va2Var19, 1);
        ra2 ra2Var2 = ra2.y;
        if (a5Var15.b != 1 || a5Var15.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var15, " was passed"));
            return;
        }
        va2 va2Var20 = ya2.B;
        va2Var20.getClass();
        a5 a5Var16 = new a5(va2Var20, 1);
        if (a5Var16.b != 1 || a5Var16.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var16, " was passed"));
            return;
        }
        va2 va2Var21 = ya2.C;
        va2Var21.getClass();
        a5 a5Var17 = new a5(va2Var21, 1);
        if (a5Var17.b != 1 || a5Var17.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var17, " was passed"));
            return;
        }
        va2 va2Var22 = ya2.D;
        va2Var22.getClass();
        a5 a5Var18 = new a5(va2Var22, 1);
        if (a5Var18.b != 1 || a5Var18.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var18, " was passed"));
            return;
        }
        va2 va2Var23 = ya2.E;
        va2Var23.getClass();
        a5 a5Var19 = new a5(va2Var23, 1);
        if (a5Var19.b != 1 || a5Var19.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var19, " was passed"));
            return;
        }
        va2 va2Var24 = ya2.F;
        va2Var24.getClass();
        a5 a5Var20 = new a5(va2Var24, 1);
        if (a5Var20.b != 1 || a5Var20.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var20, " was passed"));
            return;
        }
        va2 va2Var25 = ya2.G;
        va2Var25.getClass();
        a5 a5Var21 = new a5(va2Var25, 1);
        if (a5Var21.b != 1 || a5Var21.c != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var21, " was passed"));
            return;
        }
        qs5.Q(tn.y);
        qs5.C(on.y);
        va2 va2Var26 = ya2.K;
        va2Var26.getClass();
        a5 a5Var22 = new a5(va2Var26, 1);
        int i6 = qa2.y;
        if (a5Var22.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var22, " was passed"));
            return;
        }
        va2 va2Var27 = ya2.L;
        va2Var27.getClass();
        a5 a5Var23 = new a5(va2Var27, 1);
        if (a5Var23.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var23, " was passed"));
            return;
        }
        va2 va2Var28 = ya2.M;
        va2Var28.getClass();
        a5 a5Var24 = new a5(va2Var28, 1);
        if (a5Var24.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var24, " was passed"));
            return;
        }
        int i7 = sa2.y;
        va2 va2Var29 = ya2.a;
        int i8 = va2Var29.a + 1;
        int i9 = va2Var29.b;
        a5 a5Var25 = new a5(i8, i9, 1);
        int i10 = sa2.y;
        if (i9 != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var25, " was passed"));
            return;
        }
        va2 va2Var30 = ya2.b;
        int i11 = va2Var30.a + 1;
        int i12 = va2Var30.b;
        a5 a5Var26 = new a5(i11, i12, 1);
        int i13 = sa2.y;
        if (i12 != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var26, " was passed"));
            return;
        }
        int i14 = jn.z;
        qs5.Q(un.y);
        va2 va2Var31 = ya2.H;
        va2Var31.getClass();
        a5 a5Var27 = new a5(va2Var31, 1);
        int i15 = ta2.y;
        if (a5Var27.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var27, " was passed"));
            return;
        }
        va2 va2Var32 = ya2.I;
        va2Var32.getClass();
        a5 a5Var28 = new a5(va2Var32, 1);
        int i16 = ta2.y;
        if (a5Var28.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var28, " was passed"));
            return;
        }
        va2 va2Var33 = ya2.J;
        va2Var33.getClass();
        a5 a5Var29 = new a5(va2Var33, 1);
        int i17 = ta2.y;
        if (a5Var29.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var29, " was passed"));
            return;
        }
        int i18 = jn.z;
        va2 va2Var34 = ya2.N;
        va2Var34.getClass();
        a5 a5Var30 = new a5(va2Var34, 1);
        if (a5Var30.b != 1) {
            p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var30, " was passed"));
            return;
        }
        int i19 = jn.z;
        va2 va2Var35 = ya2.O;
        va2Var35.getClass();
        a5 a5Var31 = new a5(va2Var35, 1);
        if (a5Var31.b == 1) {
            return;
        }
        p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var31, " was passed"));
    }

    public static final vh0 a(jm3 jm3Var) {
        wj3 wj3Var = a[9];
        t58 t58Var = b;
        t58Var.getClass();
        wj3Var.getClass();
        return (vh0) ((Enum) ((EnumEntries) t58Var.A).get(((x63) ((xa2) t58Var.z).c(((Number) ((ji4) t58Var.y).get(jm3Var)).intValue())).a()));
    }
}
