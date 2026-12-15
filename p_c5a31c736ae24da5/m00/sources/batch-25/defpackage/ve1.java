package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ve1 implements ue1 {
    public static final /* synthetic */ wj3[] Y;
    public final p30 A;
    public final p30 B;
    public final p30 C;
    public final p30 D;
    public final p30 E;
    public final p30 F;
    public final p30 G;
    public final p30 H;
    public final p30 I;
    public final p30 J;
    public final p30 K;
    public final p30 L;
    public final p30 M;
    public final p30 N;
    public final p30 O;
    public final p30 P;
    public final p30 Q;
    public final p30 R;
    public final p30 S;
    public final p30 T;
    public final p30 U;
    public final p30 V;
    public final p30 W;
    public final p30 X;
    public boolean a;
    public final p30 b = new p30(ni0.d, this);
    public final p30 c;
    public final p30 d;
    public final p30 e;
    public final p30 f;
    public final p30 g;
    public final p30 h;
    public final p30 i;
    public final p30 j;
    public final p30 k;
    public final p30 l;
    public final p30 m;
    public final p30 n;
    public final p30 o;
    public final p30 p;
    public final p30 q;
    public final p30 r;
    public final p30 s;
    public final p30 t;
    public final p30 u;
    public final p30 v;
    public final p30 w;
    public final p30 x;
    public final p30 y;
    public final p30 z;

    static {
        ji4 ji4Var = new ji4(ve1.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0);
        jz5 jz5Var = iz5.a;
        Y = new wj3[]{jz5Var.d(ji4Var), pa3.e(ve1.class, "withDefinedIn", "getWithDefinedIn()Z", 0, jz5Var), pa3.e(ve1.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0, jz5Var), pa3.e(ve1.class, "modifiers", "getModifiers()Ljava/util/Set;", 0, jz5Var), pa3.e(ve1.class, "startFromName", "getStartFromName()Z", 0, jz5Var), pa3.e(ve1.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0, jz5Var), pa3.e(ve1.class, "debugMode", "getDebugMode()Z", 0, jz5Var), pa3.e(ve1.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0, jz5Var), pa3.e(ve1.class, "verbose", "getVerbose()Z", 0, jz5Var), pa3.e(ve1.class, "unitReturnType", "getUnitReturnType()Z", 0, jz5Var), pa3.e(ve1.class, "withoutReturnType", "getWithoutReturnType()Z", 0, jz5Var), pa3.e(ve1.class, "enhancedTypes", "getEnhancedTypes()Z", 0, jz5Var), pa3.e(ve1.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0, jz5Var), pa3.e(ve1.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0, jz5Var), pa3.e(ve1.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0, jz5Var), pa3.e(ve1.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0, jz5Var), pa3.e(ve1.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0, jz5Var), pa3.e(ve1.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0, jz5Var), pa3.e(ve1.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0, jz5Var), pa3.e(ve1.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0, jz5Var), pa3.e(ve1.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0, jz5Var), pa3.e(ve1.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0, jz5Var), pa3.e(ve1.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0, jz5Var), pa3.e(ve1.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0, jz5Var), pa3.e(ve1.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0, jz5Var), pa3.e(ve1.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0, jz5Var), pa3.e(ve1.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0, jz5Var), pa3.e(ve1.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0, jz5Var), pa3.e(ve1.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0, jz5Var), pa3.e(ve1.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0, jz5Var), pa3.e(ve1.class, "receiverAfterName", "getReceiverAfterName()Z", 0, jz5Var), pa3.e(ve1.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0, jz5Var), pa3.e(ve1.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0, jz5Var), pa3.e(ve1.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0, jz5Var), pa3.e(ve1.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0, jz5Var), pa3.e(ve1.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0, jz5Var), pa3.e(ve1.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0, jz5Var), pa3.e(ve1.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0, jz5Var), pa3.e(ve1.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0, jz5Var), pa3.e(ve1.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0, jz5Var), pa3.e(ve1.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0, jz5Var), pa3.e(ve1.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0, jz5Var), pa3.e(ve1.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0, jz5Var), pa3.e(ve1.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0, jz5Var), pa3.e(ve1.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0, jz5Var), pa3.e(ve1.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0, jz5Var), pa3.e(ve1.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0, jz5Var), pa3.e(ve1.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0, jz5Var), pa3.e(ve1.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0, jz5Var), pa3.e(ve1.class, "informativeErrorType", "getInformativeErrorType()Z", 0, jz5Var)};
    }

    public ve1() {
        Boolean bool = Boolean.TRUE;
        this.c = new p30(bool, this);
        this.d = new p30(bool, this);
        this.e = new p30(te1.y, this);
        Boolean bool2 = Boolean.FALSE;
        this.f = new p30(bool2, this);
        this.g = new p30(bool2, this);
        this.h = new p30(bool2, this);
        this.i = new p30(bool2, this);
        this.j = new p30(bool2, this);
        this.k = new p30(bool, this);
        this.l = new p30(bool2, this);
        this.m = new p30(bool2, this);
        this.n = new p30(bool2, this);
        this.o = new p30(bool, this);
        this.p = new p30(bool, this);
        this.q = new p30(bool2, this);
        this.r = new p30(bool2, this);
        this.s = new p30(bool2, this);
        this.t = new p30(bool2, this);
        this.u = new p30(bool2, this);
        this.v = new p30(null, this);
        this.w = new p30(bool2, this);
        this.x = new p30(bool2, this);
        this.y = new p30(qc.P, this);
        this.z = new p30(qc.Q, this);
        this.A = new p30(bool, this);
        this.B = new p30(vy4.y, this);
        this.C = new p30(qe1.a, this);
        this.D = new p30(u16.x, this);
        this.E = new p30(q05.x, this);
        this.F = new p30(bool2, this);
        this.G = new p30(bool2, this);
        this.H = new p30(md5.x, this);
        this.I = new p30(bool2, this);
        this.J = new p30(bool2, this);
        this.K = new p30(ir1.x, this);
        this.L = new p30(hw1.a, this);
        this.M = new p30(null, this);
        this.N = new p30(lc.NO_ARGUMENTS, this);
        this.O = new p30(bool2, this);
        this.P = new p30(bool, this);
        this.Q = new p30(bool, this);
        this.R = new p30(bool2, this);
        this.S = new p30(bool2, this);
        this.T = new p30(bool, this);
        this.U = new p30(bool, this);
        this.V = new p30(bool2, this);
        this.W = new p30(bool2, this);
        this.X = new p30(bool, this);
    }

    @Override // defpackage.ue1
    public final void a() {
        this.F.c(Y[30], Boolean.TRUE);
    }

    @Override // defpackage.ue1
    public final void b() {
        this.h.c(Y[6], Boolean.TRUE);
    }

    @Override // defpackage.ue1
    public final void c() {
        this.G.c(Y[31], Boolean.TRUE);
    }

    @Override // defpackage.ue1
    public final void d(Set set) {
        set.getClass();
        this.e.c(Y[3], set);
    }

    @Override // defpackage.ue1
    public final void e(LinkedHashSet linkedHashSet) {
        this.L.c(Y[36], linkedHashSet);
    }

    @Override // defpackage.ue1
    public final void f() {
        this.w.c(Y[21], Boolean.TRUE);
    }

    @Override // defpackage.ue1
    public final void g(q05 q05Var) {
        this.E.c(Y[29], q05Var);
    }

    @Override // defpackage.ue1
    public final void h(ni0 ni0Var) {
        this.b.c(Y[0], ni0Var);
    }

    @Override // defpackage.ue1
    public final void i() {
        this.f.c(Y[4], Boolean.TRUE);
    }

    @Override // defpackage.ue1
    public final void j() {
        this.c.c(Y[1], Boolean.FALSE);
    }

    @Override // defpackage.ue1
    public final Set k() {
        wj3 wj3Var = Y[36];
        p30 p30Var = this.L;
        p30Var.getClass();
        wj3Var.getClass();
        return (Set) ((bv4) p30Var).a;
    }

    @Override // defpackage.ue1
    public final void l() {
        this.D.c(Y[28], u16.y);
    }

    @Override // defpackage.ue1
    public final void m() {
        this.x.c(Y[22], Boolean.TRUE);
    }

    public final lc n() {
        wj3 wj3Var = Y[38];
        p30 p30Var = this.N;
        p30Var.getClass();
        wj3Var.getClass();
        return (lc) ((bv4) p30Var).a;
    }

    public final boolean o() {
        wj3 wj3Var = Y[6];
        p30 p30Var = this.h;
        p30Var.getClass();
        wj3Var.getClass();
        return ((Boolean) ((bv4) p30Var).a).booleanValue();
    }
}
