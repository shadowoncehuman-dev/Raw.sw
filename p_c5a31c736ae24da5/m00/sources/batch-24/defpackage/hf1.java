package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hf1 implements pj2 {
    public final /* synthetic */ int x;
    public final nf1 y;

    public /* synthetic */ hf1(nf1 nf1Var, int i) {
        this.x = i;
        this.y = nf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x039a */
    /* JADX WARN: Code duplicated, block: B:170:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.ArrayList] */
    @Override // defpackage.pj2
    public final Object invoke() {
        Object next;
        ne5 ne5Var;
        bf1 bf1Var;
        Object z43Var;
        u56 u56VarD;
        ?? arrayList;
        int i = this.x;
        nf1 nf1Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                nf1 nf1Var2 = this.y;
                wh0 wh0Var = nf1Var2.H;
                if (!wh0Var.a()) {
                    List list = nf1Var2.B.M;
                    list.getClass();
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            next = null;
                        }
                        ne5Var = (ne5) next;
                        if (ne5Var != null) {
                            return ((ea4) nf1Var2.I.i).d(ne5Var, true);
                        }
                        return null;
                    } while (ya2.n.d(((ne5) next).A).booleanValue());
                    ne5Var = (ne5) next;
                    if (ne5Var != null) {
                        return ((ea4) nf1Var2.I.i).d(ne5Var, true);
                    }
                    return null;
                }
                ke1 ke1Var = new ke1(nf1Var2, null, pr2.y, true, 1, dt6.l);
                List list2 = Collections.EMPTY_LIST;
                int i2 = ye1.a;
                if (wh0Var == wh0.z || wh0Var.a()) {
                    bf1Var = cf1.a;
                    if (bf1Var == null) {
                        ye1.a(49);
                        throw null;
                    }
                } else if (ye1.p(nf1Var2)) {
                    bf1Var = cf1.a;
                    if (bf1Var == null) {
                        ye1.a(51);
                        throw null;
                    }
                } else if (ye1.k(nf1Var2)) {
                    bf1Var = cf1.j;
                    if (bf1Var == null) {
                        ye1.a(52);
                        throw null;
                    }
                } else {
                    bf1Var = cf1.e;
                    if (bf1Var == null) {
                        ye1.a(53);
                        throw null;
                    }
                }
                ke1Var.x1(list2, bf1Var);
                ke1Var.E = nf1Var2.Z();
                return ke1Var;
            case 1:
                yh yhVar = nf1Var.I;
                List list3 = nf1Var.B.M;
                list3.getClass();
                ArrayList<ne5> arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    if (ya2.n.d(((ne5) obj).A).booleanValue()) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
                for (ne5 ne5Var2 : arrayList2) {
                    ea4 ea4Var = (ea4) yhVar.i;
                    ne5Var2.getClass();
                    arrayList3.add(ea4Var.d(ne5Var2, false));
                }
                return gl0.N0(gl0.N0(arrayList3, hl0.U(nf1Var.i0())), ((s8) ((df1) yhVar.a).n).f(nf1Var));
            case BinaryTag.INT /* 2 */:
                ke5 ke5Var = nf1Var.B;
                if ((ke5Var.z & 4) != 4) {
                    return null;
                }
                li0 li0VarE = nf1Var.w0().e(yh7.u((wi4) nf1Var.I.b, ke5Var.C), qo4.D);
                if (li0VarE instanceof if4) {
                    return (if4) li0VarE;
                }
                return null;
            case BinaryTag.LONG /* 3 */:
                ze4 ze4Var = nf1Var.F;
                ze4 ze4Var2 = ze4.z;
                if (ze4Var == ze4Var2) {
                    List<Integer> list4 = nf1Var.B.R;
                    list4.getClass();
                    if (!list4.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Integer num : list4) {
                            yh yhVar2 = nf1Var.I;
                            df1 df1Var = (df1) yhVar2.a;
                            wi4 wi4Var = (wi4) yhVar2.b;
                            num.getClass();
                            uh0 uh0VarN = yh7.n(wi4Var, num.intValue());
                            sh0 sh0Var = (sh0) df1Var.t;
                            Set set = sh0.c;
                            if4 if4VarA = sh0Var.a(uh0VarN, null);
                            if (if4VarA != null) {
                                arrayList4.add(if4VarA);
                            }
                        }
                        return arrayList4;
                    }
                    if (ze4Var == ze4Var2) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        f51 f51Var = nf1Var.N;
                        if (f51Var instanceof oz4) {
                            lq7.q(nf1Var, linkedHashSet, ((oz4) f51Var).I(), false);
                        }
                        lq7.q(nf1Var, linkedHashSet, nf1Var.S(), true);
                        return gl0.W0(linkedHashSet, new y94(3));
                    }
                }
                return dr1.x;
            case BinaryTag.FLOAT /* 4 */:
                nf1 nf1Var3 = this.y;
                if (!nf1Var3.isInline() && !nf1Var3.t0()) {
                    return null;
                }
                ke5 ke5Var2 = nf1Var3.B;
                yh yhVar3 = nf1Var3.I;
                wi4 wi4Var2 = (wi4) yhVar3.b;
                ki7 ki7Var = (ki7) yhVar3.d;
                oc7 oc7Var = (oc7) yhVar3.h;
                d70 d70Var = new d70(1, nf1Var3, nf1.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0, 4);
                ke5Var2.getClass();
                wi4Var2.getClass();
                if (ke5Var2.W.size() > 0) {
                    List<Integer> list5 = ke5Var2.W;
                    list5.getClass();
                    ArrayList arrayList5 = new ArrayList(il0.j0(list5, 10));
                    for (Integer num2 : list5) {
                        num2.getClass();
                        arrayList5.add(vi4.d(wi4Var2.getString(num2.intValue())));
                    }
                    Pair pair = new Pair(Integer.valueOf(ke5Var2.Z.size()), Integer.valueOf(ke5Var2.Y.size()));
                    if (pair.equals(new Pair(Integer.valueOf(arrayList5.size()), 0))) {
                        List<Integer> list6 = ke5Var2.Z;
                        list6.getClass();
                        arrayList = new ArrayList(il0.j0(list6, 10));
                        for (Integer num3 : list6) {
                            num3.getClass();
                            arrayList.add(ki7Var.b(num3.intValue()));
                        }
                    } else {
                        if (!pair.equals(new Pair(0, Integer.valueOf(arrayList5.size())))) {
                            x61.e(vi4.d(wi4Var2.getString(ke5Var2.B)), " has illegal multi-field value class representation", "class ");
                            return null;
                        }
                        arrayList = ke5Var2.Y;
                    }
                    ArrayList arrayList6 = new ArrayList(il0.j0(arrayList, 10));
                    for (sf5 sf5Var : arrayList) {
                        sf5Var.getClass();
                        arrayList6.add(oc7Var.d(sf5Var, true));
                    }
                    z43Var = new jh4(gl0.h1(arrayList5, arrayList6));
                } else if ((ke5Var2.z & 8) == 8) {
                    vi4 vi4VarD = vi4.d(wi4Var2.getString(ke5Var2.T));
                    int i3 = ke5Var2.z;
                    sf5 sf5VarB = (i3 & 16) == 16 ? ke5Var2.U : (i3 & 32) == 32 ? ki7Var.b(ke5Var2.V) : null;
                    if ((sf5VarB == null || (u56VarD = oc7Var.d(sf5VarB, true)) == null) && (u56VarD = (u56) d70Var.invoke(vi4VarD)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + vi4.d(wi4Var2.getString(ke5Var2.B)) + " with property " + vi4VarD).toString());
                    }
                    z43Var = new z43(vi4VarD, u56VarD);
                } else {
                    z43Var = null;
                }
                if (z43Var != null) {
                    return z43Var;
                }
                if (nf1Var3.C.a(1, 5, 1)) {
                    return null;
                }
                jh0 jh0VarI0 = nf1Var3.i0();
                if (jh0VarI0 == null) {
                    c82.q(nf1Var3, "Inline class has no primary constructor: ");
                    return null;
                }
                List listK = jh0VarI0.K();
                listK.getClass();
                vi4 name = ((bs7) gl0.B0(listK)).getName();
                name.getClass();
                bq6 bq6VarX0 = nf1Var3.x0(name);
                if (bq6VarX0 != null) {
                    return new z43(name, bq6VarX0);
                }
                c82.q(nf1Var3, "Value class has no underlying property: ");
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                return gl0.b1(((kc) ((df1) nf1Var.I.a).e).u(nf1Var.R));
            default:
                return ua1.g(nf1Var);
        }
    }
}
