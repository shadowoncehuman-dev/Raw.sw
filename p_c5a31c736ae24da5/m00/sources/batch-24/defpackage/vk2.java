package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class vk2 extends i51 implements tk2 {
    public List C;
    public List D;
    public vn3 E;
    public List F;
    public so3 G;
    public so3 H;
    public ze4 I;
    public bf1 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Collection V;
    public volatile t4 W;
    public final tk2 X;
    public final int Y;
    public tk2 Z;
    public Map a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk2(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        super(f51Var, cdVar, vi4Var, dt6Var);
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
        if (dt6Var == null) {
            u0(4);
            throw null;
        }
        this.J = cf1.i;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = true;
        this.U = false;
        this.V = null;
        this.W = null;
        this.Z = null;
        this.a0 = null;
        this.X = tk2Var == null ? this : tk2Var;
        this.Y = i;
    }

    public static ArrayList n1(tk2 tk2Var, List list, ji7 ji7Var, boolean z, boolean z2, boolean[] zArr) {
        if (list == null) {
            u0(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bs7 bs7Var = (bs7) it.next();
            vn3 type = bs7Var.getType();
            fs7 fs7Var = fs7.A;
            vn3 vn3VarH = ji7Var.h(type, fs7Var);
            vn3 vn3Var = bs7Var.H;
            vn3 vn3VarH2 = vn3Var == null ? null : ji7Var.h(vn3Var, fs7Var);
            if (vn3VarH == null) {
                return null;
            }
            if ((vn3VarH != bs7Var.getType() || vn3Var != vn3VarH2) && zArr != null) {
                zArr[0] = true;
            }
            o4 o4Var = bs7Var instanceof as7 ? new o4(13, (List) ((as7) bs7Var).J.getValue()) : null;
            bs7 bs7Var2 = z ? null : bs7Var;
            int i = bs7Var.D;
            cd annotations = bs7Var.getAnnotations();
            vi4 name = bs7Var.getName();
            boolean zK1 = bs7Var.k1();
            boolean z3 = bs7Var.F;
            boolean z4 = bs7Var.G;
            dt6 dt6VarE = z2 ? bs7Var.e() : dt6.l;
            annotations.getClass();
            name.getClass();
            dt6VarE.getClass();
            arrayList.add(o4Var == null ? new bs7(tk2Var, bs7Var2, i, annotations, name, vn3VarH, zK1, z3, z4, vn3VarH2, dt6VarE) : new as7(tk2Var, bs7Var2, i, annotations, name, vn3VarH, zK1, z3, z4, vn3VarH2, dt6VarE, o4Var));
        }
        return arrayList;
    }

    public static /* synthetic */ void u0(int i) {
        String str;
        int i2;
        switch (i) {
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i2 = 2;
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case BinaryTag.INT /* 2 */:
                objArr[0] = "name";
                break;
            case BinaryTag.LONG /* 3 */:
                objArr[0] = "kind";
                break;
            case BinaryTag.FLOAT /* 4 */:
                objArr[0] = "source";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "typeParameters";
                break;
            case BinaryTag.MAP /* 7 */:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[0] = "visibility";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[1] = "initialize";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[2] = "initialize";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case BinaryTag.BYTE_ARRAY /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.z94
    public final boolean A() {
        return this.P;
    }

    public boolean E() {
        return this.O;
    }

    public Object H(j51 j51Var, Object obj) {
        return j51Var.H(this, obj);
    }

    @Override // defpackage.db0
    public final List K() {
        List list = this.D;
        if (list != null) {
            return list;
        }
        u0(19);
        throw null;
    }

    @Override // defpackage.tk2
    public final tk2 P() {
        return this.Z;
    }

    @Override // defpackage.db0
    public final so3 Q() {
        return this.H;
    }

    @Override // defpackage.db0
    public final so3 U() {
        return this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [tk2] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.i51, defpackage.g51, defpackage.f51
    public tk2 a() {
        tk2 tk2Var = this.X;
        ?? A = this;
        if (tk2Var != this) {
            A = tk2Var.a();
        }
        if (A != 0) {
            return A;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.db0
    public final List a0() {
        List list = this.F;
        if (list != null) {
            return list;
        }
        u0(13);
        throw null;
    }

    @Override // defpackage.j27
    public tk2 d(ji7 ji7Var) {
        if (ji7Var == null) {
            u0(22);
            throw null;
        }
        if (ji7Var.a.e()) {
            return this;
        }
        uk2 uk2VarP1 = p1(ji7Var);
        uk2VarP1.B = a();
        uk2VarP1.L = true;
        uk2VarP1.T = true;
        return uk2VarP1.U.m1(uk2VarP1);
    }

    @Override // defpackage.tk2
    public final boolean f0() {
        return this.Q;
    }

    public void g0(Collection collection) {
        if (collection == null) {
            u0(17);
            throw null;
        }
        this.V = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((tk2) it.next()).j0()) {
                this.R = true;
                return;
            }
        }
    }

    @Override // defpackage.db0
    public vn3 getReturnType() {
        return this.E;
    }

    @Override // defpackage.db0
    public final List getTypeParameters() {
        List list = this.C;
        if (list != null) {
            return list;
        }
        p70.r(this, "typeParameters == null for ");
        return null;
    }

    @Override // defpackage.k51
    public final bf1 getVisibility() {
        bf1 bf1Var = this.J;
        if (bf1Var != null) {
            return bf1Var;
        }
        u0(16);
        throw null;
    }

    public Collection i() {
        t4 t4Var = this.W;
        if (t4Var != null) {
            this.V = (Collection) t4Var.invoke();
            this.W = null;
        }
        Collection collection = this.V;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        u0(14);
        throw null;
    }

    public boolean isExternal() {
        return this.M;
    }

    @Override // defpackage.tk2
    public final boolean isInfix() {
        if (this.L) {
            return true;
        }
        Iterator it = a().i().iterator();
        while (it.hasNext()) {
            if (((tk2) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.N;
    }

    @Override // defpackage.tk2
    public final boolean isOperator() {
        if (this.K) {
            return true;
        }
        Iterator it = a().i().iterator();
        while (it.hasNext()) {
            if (((tk2) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.S;
    }

    @Override // defpackage.tk2
    public final boolean j0() {
        return this.R;
    }

    public final tk2 j1(f51 f51Var, ze4 ze4Var, bf1 bf1Var) {
        tk2 tk2VarBuild = l0().K(f51Var).C(ze4Var).u(bf1Var).f(2).v().build();
        if (tk2VarBuild != null) {
            return tk2VarBuild;
        }
        u0(26);
        throw null;
    }

    @Override // defpackage.fb0
    public final int k() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        u0(21);
        throw null;
    }

    @Override // defpackage.fb0
    /* JADX INFO: renamed from: k1, reason: from bridge method before code generation */
    public wp6 X(f51 f51Var, ze4 ze4Var, bf1 bf1Var) {
        return (wp6) j1(f51Var, ze4Var, bf1Var);
    }

    public sk2 l0() {
        return p1(ji7.b);
    }

    public abstract vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var);

    @Override // defpackage.z94
    public final boolean m0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0221 */
    /* JADX WARN: Code duplicated, block: B:106:0x0226 */
    /* JADX WARN: Code duplicated, block: B:114:0x0247 */
    /* JADX WARN: Code duplicated, block: B:116:0x024b */
    /* JADX WARN: Code duplicated, block: B:118:0x024e */
    /* JADX WARN: Code duplicated, block: B:120:0x0256 */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:131:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:49:0x0113 */
    /* JADX WARN: Code duplicated, block: B:50:0x0115 */
    /* JADX WARN: Code duplicated, block: B:52:0x011e */
    /* JADX WARN: Code duplicated, block: B:55:0x0125 */
    /* JADX WARN: Code duplicated, block: B:58:0x012c */
    /* JADX WARN: Code duplicated, block: B:60:0x0132 */
    /* JADX WARN: Code duplicated, block: B:61:0x0134 */
    /* JADX WARN: Code duplicated, block: B:63:0x013f */
    /* JADX WARN: Code duplicated, block: B:72:0x0164 */
    /* JADX WARN: Code duplicated, block: B:73:0x0166 */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac */
    /* JADX WARN: Code duplicated, block: B:82:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8 */
    /* JADX WARN: Code duplicated, block: B:92:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:97:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:98:0x0217 */
    public vk2 m1(uk2 uk2Var) {
        cd annotations;
        char c;
        so3 so3Var;
        so3 so3Var2;
        so3 so3Var3;
        so3 so3Var4;
        ArrayList arrayListN1;
        vn3 vn3VarH;
        char c2;
        boolean z;
        Boolean bool;
        boolean zBooleanValue;
        LinkedHashMap linkedHashMap;
        Map map;
        tk2 tk2Var;
        t4 t4Var;
        so3 so3VarK1;
        char c3;
        vn3 vn3VarH2;
        char c4;
        fs7 fs7Var = fs7.A;
        boolean[] zArr = new boolean[1];
        char c5 = 0;
        if (uk2Var.P != null) {
            annotations = getAnnotations();
            cd cdVar = uk2Var.P;
            annotations.getClass();
            cdVar.getClass();
            if (annotations.isEmpty()) {
                annotations = cdVar;
            } else if (!cdVar.isEmpty()) {
                annotations = new ed(new cd[]{annotations, cdVar});
            }
        } else {
            annotations = getAnnotations();
        }
        cd cdVar2 = annotations;
        f51 f51Var = uk2Var.y;
        tk2 tk2Var2 = uk2Var.B;
        int i = uk2Var.C;
        vi4 vi4Var = uk2Var.I;
        dt6 dt6VarE = uk2Var.L ? ((i51) (tk2Var2 != null ? tk2Var2 : a())).e() : dt6.l;
        if (dt6VarE == null) {
            u0(27);
            throw null;
        }
        vk2 vk2VarL1 = l1(i, cdVar2, f51Var, tk2Var2, vi4Var, dt6VarE);
        List typeParameters = uk2Var.O;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = (zArr[0] ? 1 : 0) | (!typeParameters.isEmpty() ? 1 : 0);
        ArrayList arrayList = new ArrayList(typeParameters.size());
        ji7 ji7VarH = vv.H(typeParameters, uk2Var.x, vk2VarL1, arrayList, zArr);
        if (ji7VarH != null) {
            ArrayList arrayList2 = new ArrayList();
            if (uk2Var.E.isEmpty()) {
                c = c5;
                so3Var = uk2Var.F;
                if (so3Var != null) {
                    vn3VarH2 = ji7VarH.h(so3Var.getType(), fs7Var);
                    if (vn3VarH2 != null) {
                        uk2Var.F.j1();
                        so3 so3Var5 = new so3(vk2VarL1, new n02(vk2VarL1, vn3VarH2), uk2Var.F.getAnnotations());
                        boolean z2 = zArr[c];
                        if (vn3VarH2 != uk2Var.F.getType()) {
                            c4 = 1;
                        } else {
                            c4 = c;
                        }
                        zArr[c] = c4 | (z2 ? 1 : 0);
                        so3Var2 = so3Var5;
                    }
                } else {
                    so3Var2 = null;
                }
                so3Var3 = uk2Var.G;
                if (so3Var3 != null) {
                    so3VarK1 = so3Var3.k1(ji7VarH);
                    if (so3VarK1 != null) {
                        boolean z3 = zArr[c];
                        if (so3VarK1 != uk2Var.G) {
                            c3 = 1;
                        } else {
                            c3 = c;
                        }
                        zArr[c] = (z3 ? 1 : 0) | c3;
                        so3Var4 = so3VarK1;
                    }
                } else {
                    so3Var4 = null;
                }
                arrayListN1 = n1(vk2VarL1, uk2Var.D, ji7VarH, uk2Var.M, uk2Var.L, zArr);
                if (arrayListN1 != null) {
                    boolean z4 = zArr[c5];
                    if (vn3VarH != uk2Var.H) {
                        c2 = 1;
                    } else {
                        c2 = c5;
                    }
                    z = (z4 ? 1 : 0) | c2;
                    zArr[c5] = z;
                    if (z != 0) {
                    }
                    vk2VarL1.o1(so3Var2, so3Var4, arrayList2, arrayList, arrayListN1, vn3VarH, uk2Var.z, uk2Var.A);
                    vk2VarL1.K = this.K;
                    vk2VarL1.L = this.L;
                    vk2VarL1.M = this.M;
                    vk2VarL1.N = this.N;
                    vk2VarL1.O = this.O;
                    vk2VarL1.S = this.S;
                    vk2VarL1.P = this.P;
                    vk2VarL1.r1(this.T);
                    vk2VarL1.Q = uk2Var.N;
                    vk2VarL1.R = uk2Var.Q;
                    bool = uk2Var.S;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.U;
                    }
                    vk2VarL1.s1(zBooleanValue);
                    if (uk2Var.R.isEmpty()) {
                        linkedHashMap = uk2Var.R;
                        map = this.a0;
                        if (map != null) {
                            for (Map.Entry entry : map.entrySet()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            vk2VarL1.a0 = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            vk2VarL1.a0 = linkedHashMap;
                        }
                    } else {
                        linkedHashMap = uk2Var.R;
                        map = this.a0;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            vk2VarL1.a0 = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            vk2VarL1.a0 = linkedHashMap;
                        }
                    }
                    if (uk2Var.K) {
                        tk2Var = this.Z;
                        if (tk2Var == null) {
                            tk2Var = this;
                        }
                        vk2VarL1.Z = tk2Var.d(ji7VarH);
                    } else {
                        tk2Var = this.Z;
                        if (tk2Var == null) {
                            tk2Var = this;
                        }
                        vk2VarL1.Z = tk2Var.d(ji7VarH);
                    }
                    if (uk2Var.J) {
                        if (uk2Var.x.e()) {
                            t4Var = this.W;
                            if (t4Var != null) {
                                vk2VarL1.W = t4Var;
                                return vk2VarL1;
                            }
                            vk2VarL1.g0(i());
                            return vk2VarL1;
                        }
                        vk2VarL1.W = new t4(this, 8, ji7VarH);
                    }
                    return vk2VarL1;
                }
            } else {
                int i2 = 0;
                for (so3 so3Var6 : uk2Var.E) {
                    vn3 vn3VarH3 = ji7VarH.h(so3Var6.getType(), fs7Var);
                    if (vn3VarH3 != null) {
                        char c6 = c5;
                        int i3 = i2 + 1;
                        arrayList2.add(hl0.t(vk2VarL1, vn3VarH3, ((kt0) so3Var6.j1()).h1(), so3Var6.getAnnotations(), i2));
                        zArr[c6] = (zArr[c6] ? 1 : 0) | (vn3VarH3 != so3Var6.getType() ? (char) 1 : c6);
                        c5 = c6;
                        i2 = i3;
                    }
                }
                c = c5;
                so3Var = uk2Var.F;
                if (so3Var != null) {
                    vn3VarH2 = ji7VarH.h(so3Var.getType(), fs7Var);
                    if (vn3VarH2 != null) {
                        uk2Var.F.j1();
                        so3 so3Var7 = new so3(vk2VarL1, new n02(vk2VarL1, vn3VarH2), uk2Var.F.getAnnotations());
                        boolean z5 = zArr[c];
                        if (vn3VarH2 != uk2Var.F.getType()) {
                            c4 = 1;
                        } else {
                            c4 = c;
                        }
                        zArr[c] = c4 | (z5 ? 1 : 0);
                        so3Var2 = so3Var7;
                    }
                } else {
                    so3Var2 = null;
                }
                so3Var3 = uk2Var.G;
                if (so3Var3 != null) {
                    so3VarK1 = so3Var3.k1(ji7VarH);
                    if (so3VarK1 != null) {
                        boolean z6 = zArr[c];
                        if (so3VarK1 != uk2Var.G) {
                            c3 = 1;
                        } else {
                            c3 = c;
                        }
                        zArr[c] = (z6 ? 1 : 0) | c3;
                        so3Var4 = so3VarK1;
                    }
                } else {
                    so3Var4 = null;
                }
                arrayListN1 = n1(vk2VarL1, uk2Var.D, ji7VarH, uk2Var.M, uk2Var.L, zArr);
                if (arrayListN1 != null && (vn3VarH = ji7VarH.h(uk2Var.H, fs7.B)) != null) {
                    boolean z7 = zArr[c5];
                    if (vn3VarH != uk2Var.H) {
                        c2 = 1;
                    } else {
                        c2 = c5;
                    }
                    z = (z7 ? 1 : 0) | c2;
                    zArr[c5] = z;
                    if (z != 0 && uk2Var.T) {
                        return this;
                    }
                    vk2VarL1.o1(so3Var2, so3Var4, arrayList2, arrayList, arrayListN1, vn3VarH, uk2Var.z, uk2Var.A);
                    vk2VarL1.K = this.K;
                    vk2VarL1.L = this.L;
                    vk2VarL1.M = this.M;
                    vk2VarL1.N = this.N;
                    vk2VarL1.O = this.O;
                    vk2VarL1.S = this.S;
                    vk2VarL1.P = this.P;
                    vk2VarL1.r1(this.T);
                    vk2VarL1.Q = uk2Var.N;
                    vk2VarL1.R = uk2Var.Q;
                    bool = uk2Var.S;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.U;
                    }
                    vk2VarL1.s1(zBooleanValue);
                    if (uk2Var.R.isEmpty() || this.a0 != null) {
                        linkedHashMap = uk2Var.R;
                        map = this.a0;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            vk2VarL1.a0 = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            vk2VarL1.a0 = linkedHashMap;
                        }
                    }
                    if (uk2Var.K || this.Z != null) {
                        tk2Var = this.Z;
                        if (tk2Var == null) {
                            tk2Var = this;
                        }
                        vk2VarL1.Z = tk2Var.d(ji7VarH);
                    }
                    if (uk2Var.J && !a().i().isEmpty()) {
                        if (uk2Var.x.e()) {
                            t4Var = this.W;
                            if (t4Var != null) {
                                vk2VarL1.W = t4Var;
                                return vk2VarL1;
                            }
                            vk2VarL1.g0(i());
                            return vk2VarL1;
                        }
                        vk2VarL1.W = new t4(this, 8, ji7VarH);
                    }
                    return vk2VarL1;
                }
            }
        }
        return null;
    }

    public Object n(qf1 qf1Var) {
        Map map = this.a0;
        if (map == null) {
            return null;
        }
        return map.get(qf1Var);
    }

    public void o1(so3 so3Var, so3 so3Var2, List list, List list2, List list3, vn3 vn3Var, ze4 ze4Var, bf1 bf1Var) {
        if (list == null) {
            u0(5);
            throw null;
        }
        if (list2 == null) {
            u0(6);
            throw null;
        }
        if (list3 == null) {
            u0(7);
            throw null;
        }
        if (bf1Var == null) {
            u0(8);
            throw null;
        }
        this.C = gl0.b1(list2);
        this.D = gl0.b1(list3);
        this.E = vn3Var;
        this.I = ze4Var;
        this.J = bf1Var;
        this.G = so3Var;
        this.H = so3Var2;
        this.F = list;
        for (int i = 0; i < list2.size(); i++) {
            ai7 ai7Var = (ai7) list2.get(i);
            if (ai7Var.getIndex() != i) {
                StringBuilder sb = new StringBuilder();
                sb.append(ai7Var);
                int index = ai7Var.getIndex();
                sb.append(" index is ");
                sb.append(index);
                sb.append(" but position is ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            }
        }
        for (int i2 = 0; i2 < list3.size(); i2++) {
            bs7 bs7Var = (bs7) list3.get(i2);
            if (bs7Var.D != i2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(bs7Var);
                int i3 = bs7Var.D;
                sb2.append("index is ");
                sb2.append(i3);
                sb2.append(" but position is ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    @Override // defpackage.z94
    public final ze4 p() {
        ze4 ze4Var = this.I;
        if (ze4Var != null) {
            return ze4Var;
        }
        u0(15);
        throw null;
    }

    public final uk2 p1(ji7 ji7Var) {
        if (ji7Var != null) {
            return new uk2(this, ji7Var.a, h(), p(), getVisibility(), k(), K(), a0(), this.G, getReturnType());
        }
        u0(24);
        throw null;
    }

    public final void q1(qf1 qf1Var, Object obj) {
        if (this.a0 == null) {
            this.a0 = new LinkedHashMap();
        }
        this.a0.put(qf1Var, obj);
    }

    public void r1(boolean z) {
        this.T = z;
    }

    public void s1(boolean z) {
        this.U = z;
    }

    public final void t1(bq6 bq6Var) {
        if (bq6Var != null) {
            this.E = bq6Var;
        } else {
            u0(11);
            throw null;
        }
    }

    public boolean w() {
        return this.U;
    }
}
