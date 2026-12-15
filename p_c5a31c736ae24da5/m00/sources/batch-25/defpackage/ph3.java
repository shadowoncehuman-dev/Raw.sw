package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ph3 implements pj2 {
    public final /* synthetic */ int x;
    public final rh3 y;

    public /* synthetic */ ph3(rh3 rh3Var, int i) {
        this.x = i;
        this.y = rh3Var;
    }

    public final Object invoke() {
        pm3 pm3Var;
        int i = this.x;
        rh3 rh3Var = this.y;
        switch (i) {
            case 0:
                if4 if4VarB = rh3Var.b();
                nf1 nf1Var = if4VarB instanceof nf1 ? (nf1) if4VarB : null;
                if (nf1Var != null) {
                    ke5 ke5Var = nf1Var.B;
                    wi4 wi4Var = (wi4) nf1Var.I.b;
                    ke5Var.getClass();
                    wi4Var.getClass();
                    jm3 jm3Var = new jm3();
                    yf5 yf5Var = ke5Var.c0;
                    yf5Var.getClass();
                    ki7 ki7Var = new ki7(yf5Var);
                    et7 et7Var = et7.b;
                    fg5 fg5Var = ke5Var.e0;
                    fg5Var.getClass();
                    bo0 bo0Var = new bo0(wi4Var, ki7Var, l70.f(fg5Var), null, dr1.x);
                    List list = ke5Var.D;
                    list.getClass();
                    bo0 bo0VarQ = bo0Var.Q(list);
                    List list2 = (List) bo0VarQ.D;
                    ki7 ki7Var2 = (ki7) bo0VarQ.y;
                    jm3Var.a = ke5Var.A;
                    int i2 = ke5Var.B;
                    wi4 wi4Var2 = (wi4) bo0VarQ.x;
                    jm3Var.b = hj7.p(wi4Var2, i2);
                    List<xf5> list3 = ke5Var.D;
                    list3.getClass();
                    for (xf5 xf5Var : list3) {
                        xf5Var.getClass();
                        jm3Var.c.add(xq7.T(xf5Var, bo0VarQ));
                    }
                    Iterator it = l70.J(ke5Var, ki7Var2).iterator();
                    while (it.hasNext()) {
                        jm3Var.d.add(xq7.S((sf5) it.next(), bo0VarQ));
                    }
                    List<ne5> list4 = ke5Var.M;
                    list4.getClass();
                    for (ne5 ne5Var : list4) {
                        ne5Var.getClass();
                        nm3 nm3Var = new nm3(ne5Var.A);
                        List<ag5> list5 = ne5Var.B;
                        list5.getClass();
                        for (ag5 ag5Var : list5) {
                            ag5Var.getClass();
                            nm3Var.b.add(xq7.U(ag5Var, bo0VarQ));
                        }
                        List<Integer> list6 = ne5Var.C;
                        list6.getClass();
                        for (Integer num : list6) {
                            num.getClass();
                            nm3Var.c.add(xq7.N(num.intValue(), bo0VarQ));
                        }
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((fg3) ((nd4) it2.next())).getClass();
                            rm3 rm3Var = uf3.a;
                            rm3Var.getClass();
                            List<he5> list7 = ne5Var.E;
                            list7.getClass();
                            for (he5 he5Var : list7) {
                                he5Var.getClass();
                                nm3Var.d.add(hj7.H(he5Var, wi4Var2));
                            }
                            q02 q02Var = bh3.a;
                            eg3 eg3VarA = bh3.a(ne5Var, wi4Var2, ki7Var2);
                            if (eg3VarA != null) {
                                String str = eg3VarA.e;
                                String str2 = eg3VarA.f;
                                str.getClass();
                                str2.getClass();
                            }
                        }
                        jm3Var.h.add(nm3Var);
                    }
                    List list8 = ke5Var.N;
                    list8.getClass();
                    List list9 = ke5Var.O;
                    list9.getClass();
                    List<uf5> list10 = ke5Var.P;
                    list10.getClass();
                    Iterator it3 = list8.iterator();
                    while (it3.hasNext()) {
                        af5 af5Var = (af5) it3.next();
                        tm3 tm3Var = new tm3(af5Var.A, wi4Var2.getString(af5Var.C));
                        List list11 = af5Var.F;
                        list11.getClass();
                        bo0 bo0VarQ2 = bo0VarQ.Q(list11);
                        ki7 ki7Var3 = (ki7) bo0VarQ2.y;
                        List<xf5> list12 = af5Var.F;
                        list12.getClass();
                        for (xf5 xf5Var2 : list12) {
                            xf5Var2.getClass();
                            tm3Var.b.add(xq7.T(xf5Var2, bo0VarQ2));
                        }
                        int i3 = 4;
                        sf5 sf5VarW = l70.w(af5Var, ki7Var3);
                        if (sf5VarW != null) {
                            xq7.S(sf5VarW, bo0VarQ2);
                        }
                        Iterator it4 = l70.c(af5Var, ki7Var3).iterator();
                        while (it4.hasNext()) {
                            tm3Var.d.add(xq7.S((sf5) it4.next(), bo0VarQ2));
                        }
                        List<ag5> list13 = af5Var.M;
                        list13.getClass();
                        for (ag5 ag5Var2 : list13) {
                            ag5Var2.getClass();
                            tm3Var.e.add(xq7.U(ag5Var2, bo0VarQ2));
                        }
                        xq7.S(l70.C(af5Var, ki7Var3), bo0VarQ2);
                        if ((af5Var.z & 256) == 256) {
                            pe5 pe5Var = af5Var.P;
                            pe5Var.getClass();
                            int i4 = 1;
                            ArrayList arrayList = new ArrayList(1);
                            Iterator it5 = pe5Var.y.iterator();
                            while (it5.hasNext()) {
                                int i5 = i4;
                                te5 te5Var = (te5) it5.next();
                                if ((te5Var.y & 1) == i5) {
                                    re5 re5Var = te5Var.z;
                                    if (re5Var != null) {
                                        int iOrdinal = re5Var.ordinal();
                                        Iterator it6 = it3;
                                        if (iOrdinal == 0) {
                                            pm3Var = pm3.x;
                                        } else if (iOrdinal == i5) {
                                            pm3Var = pm3.y;
                                        } else if (iOrdinal == 2) {
                                            pm3Var = pm3.z;
                                        } else {
                                            c82.b();
                                        }
                                        if ((te5Var.y & 4) == i3) {
                                            se5 se5Var = te5Var.C;
                                            if (se5Var != null) {
                                                int iOrdinal2 = se5Var.ordinal();
                                                if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 2) {
                                                    c82.b();
                                                }
                                            } else {
                                                p70.s("Required value was null.");
                                            }
                                        }
                                        om3 om3Var = new om3(pm3Var);
                                        te5Var.A.getClass();
                                        for (Iterator it7 = r2.iterator(); it7.hasNext(); it7 = it7) {
                                            ye5 ye5Var = (ye5) it7.next();
                                            ye5Var.getClass();
                                            om3Var.a.add(xq7.Q(ye5Var, bo0VarQ2));
                                        }
                                        if ((te5Var.y & 2) == 2) {
                                            ye5 ye5Var2 = te5Var.B;
                                            ye5Var2.getClass();
                                            xq7.Q(ye5Var2, bo0VarQ2);
                                        }
                                        arrayList.add(om3Var);
                                        it3 = it6;
                                        i4 = 1;
                                    } else {
                                        p70.s("Required value was null.");
                                    }
                                } else {
                                    i4 = i5;
                                }
                                i3 = 4;
                            }
                        }
                        List list14 = list2;
                        Iterator it8 = it3;
                        List<Integer> list15 = af5Var.O;
                        list15.getClass();
                        for (Integer num2 : list15) {
                            num2.getClass();
                            tm3Var.f.add(xq7.N(num2.intValue(), bo0VarQ2));
                        }
                        Iterator it9 = ((List) bo0VarQ2.D).iterator();
                        while (it9.hasNext()) {
                            ((fg3) ((nd4) it9.next())).getClass();
                            wi4 wi4Var3 = (wi4) bo0VarQ2.x;
                            rm3 rm3Var2 = xf3.a;
                            rm3Var2.getClass();
                            List<he5> list16 = af5Var.R;
                            list16.getClass();
                            for (he5 he5Var2 : list16) {
                                he5Var2.getClass();
                                tm3Var.g.add(hj7.H(he5Var2, wi4Var3));
                            }
                            List<he5> list17 = af5Var.S;
                            list17.getClass();
                            for (he5 he5Var3 : list17) {
                                he5Var3.getClass();
                                tm3Var.c.add(hj7.H(he5Var3, wi4Var3));
                            }
                            q02 q02Var2 = bh3.a;
                            eg3 eg3VarC = bh3.c(af5Var, wi4Var3, ki7Var3);
                            if (eg3VarC != null) {
                                String str3 = eg3VarC.e;
                                String str4 = eg3VarC.f;
                                str3.getClass();
                                str4.getClass();
                            }
                            wl2 wl2Var = ah3.c;
                            wl2Var.getClass();
                            Integer num3 = (Integer) x78.o(af5Var, wl2Var);
                            if (num3 != null) {
                                wi4Var3.getString(num3.intValue());
                            }
                        }
                        jm3Var.e.add(tm3Var);
                        list2 = list14;
                        it3 = it8;
                    }
                    List list18 = list2;
                    Iterator it10 = list9.iterator();
                    while (it10.hasNext()) {
                        jm3Var.f.add(xq7.R((if5) it10.next(), bo0VarQ));
                    }
                    for (uf5 uf5Var : list10) {
                        xm3 xm3Var = new xm3(uf5Var.A, wi4Var2.getString(uf5Var.B));
                        List list19 = uf5Var.C;
                        list19.getClass();
                        bo0 bo0VarQ3 = bo0VarQ.Q(list19);
                        ki7 ki7Var4 = (ki7) bo0VarQ3.y;
                        List<xf5> list20 = uf5Var.C;
                        list20.getClass();
                        for (xf5 xf5Var3 : list20) {
                            xf5Var3.getClass();
                            xm3Var.b.add(xq7.T(xf5Var3, bo0VarQ3));
                        }
                        xq7.S(l70.O(uf5Var, ki7Var4), bo0VarQ3);
                        xq7.S(l70.j(uf5Var, ki7Var4), bo0VarQ3);
                        List<he5> list21 = uf5Var.H;
                        list21.getClass();
                        for (he5 he5Var4 : list21) {
                            he5Var4.getClass();
                            xm3Var.c.add(hj7.H(he5Var4, (wi4) bo0VarQ3.x));
                        }
                        List<Integer> list22 = uf5Var.I;
                        list22.getClass();
                        for (Integer num4 : list22) {
                            num4.getClass();
                            xm3Var.d.add(xq7.N(num4.intValue(), bo0VarQ3));
                        }
                        Iterator it11 = ((List) bo0VarQ3.D).iterator();
                        while (it11.hasNext()) {
                            ((nd4) it11.next()).getClass();
                        }
                        jm3Var.g.add(xm3Var);
                    }
                    if ((ke5Var.z & 4) == 4) {
                        wi4Var2.getString(ke5Var.C);
                    }
                    List<Integer> list23 = ke5Var.H;
                    list23.getClass();
                    for (Integer num5 : list23) {
                        num5.getClass();
                        jm3Var.i.add(wi4Var2.getString(num5.intValue()));
                    }
                    for (ve5 ve5Var : ke5Var.Q) {
                        if ((ve5Var.z & 1) != 1) {
                            throw new e43("No name for EnumEntry", null);
                        }
                        jm3Var.j.add(wi4Var2.getString(ve5Var.A));
                        d74 d74Var = new d74(wi4Var2.getString(ve5Var.A));
                        Iterator it12 = list18.iterator();
                        while (it12.hasNext()) {
                            ((fg3) ((nd4) it12.next())).getClass();
                            for (he5 he5Var5 : ve5Var.B) {
                                ArrayList arrayList2 = (ArrayList) d74Var.z;
                                he5Var5.getClass();
                                arrayList2.add(hj7.H(he5Var5, wi4Var2));
                            }
                        }
                        jm3Var.k.add(d74Var);
                    }
                    sf5 sf5VarD = null;
                    List<Integer> list24 = ke5Var.R;
                    list24.getClass();
                    for (Integer num6 : list24) {
                        num6.getClass();
                        jm3Var.l.add(hj7.p(wi4Var2, num6.intValue()));
                    }
                    if ((ke5Var.z & 8) == 8) {
                        wi4Var2.getString(ke5Var.T);
                    }
                    int i6 = ke5Var.z;
                    sf5 sf5VarB = (i6 & 16) == 16 ? ke5Var.U : (i6 & 32) == 32 ? ki7Var2.b(ke5Var.V) : null;
                    if (sf5VarB != null) {
                        sf5VarD = sf5VarB;
                    } else if ((ke5Var.z & 8) == 8) {
                        List list25 = ke5Var.O;
                        list25.getClass();
                        Iterator it13 = list25.iterator();
                        boolean z = false;
                        Object obj = null;
                        while (true) {
                            if (it13.hasNext()) {
                                Object next = it13.next();
                                if5 if5Var = (if5) next;
                                if5Var.getClass();
                                if (l70.x(if5Var, ki7Var2) == null && wi4Var2.getString(if5Var.C).equals(wi4Var2.getString(ke5Var.T))) {
                                    if (!z) {
                                        obj = next;
                                        z = true;
                                    }
                                }
                            } else if (!z) {
                            }
                            obj = null;
                        }
                        if5 if5Var2 = (if5) obj;
                        if (if5Var2 != null) {
                            sf5VarD = l70.D(if5Var2, ki7Var2);
                        }
                    }
                    if (sf5VarD != null) {
                        xq7.S(sf5VarD, bo0VarQ);
                    }
                    Iterator it14 = l70.b(ke5Var, ki7Var2).iterator();
                    while (it14.hasNext()) {
                        jm3Var.n.add(xq7.S((sf5) it14.next(), bo0VarQ));
                    }
                    List<Integer> list26 = ke5Var.d0;
                    list26.getClass();
                    for (Integer num7 : list26) {
                        num7.getClass();
                        jm3Var.o.add(xq7.N(num7.intValue(), bo0VarQ));
                    }
                    Iterator it15 = list18.iterator();
                    while (it15.hasNext()) {
                        ((fg3) ((nd4) it15.next())).getClass();
                        rm3 rm3Var3 = sf3.b;
                        rm3Var3.getClass();
                        sf3 sf3Var = (sf3) bj2.w(jm3Var.p, rm3Var3);
                        List<he5> list27 = ke5Var.b0;
                        list27.getClass();
                        for (he5 he5Var6 : list27) {
                            he5Var6.getClass();
                            jm3Var.m.add(hj7.H(he5Var6, wi4Var2));
                        }
                        wl2 wl2Var2 = ah3.k;
                        wl2Var2.getClass();
                        Integer num8 = (Integer) x78.o(ke5Var, wl2Var2);
                        if (num8 != null) {
                            wi4Var2.getString(num8.intValue());
                        }
                        for (if5 if5Var3 : (List) ke5Var.k(ah3.j)) {
                            ArrayList arrayList3 = sf3Var.a;
                            if5Var3.getClass();
                            arrayList3.add(xq7.R(if5Var3, bo0VarQ));
                        }
                        wl2 wl2Var3 = ah3.i;
                        wl2Var3.getClass();
                        Integer num9 = (Integer) x78.o(ke5Var, wl2Var3);
                        if (num9 != null) {
                            wi4Var2.getString(num9.intValue());
                        }
                        wl2 wl2Var4 = ah3.l;
                        wl2Var4.getClass();
                    }
                    return jm3Var;
                }
                return null;
            case 1:
                Collection collectionA = rh3Var.a();
                gz5 gz5Var = rh3Var.k;
                wj3 wj3Var = rh3.o[11];
                Object objInvoke = gz5Var.invoke();
                objInvoke.getClass();
                return gl0.N0(collectionA, (Collection) objInvoke);
            case 2:
                gz5 gz5Var2 = rh3Var.j;
                wj3[] wj3VarArr = rh3.o;
                wj3 wj3Var2 = wj3VarArr[10];
                Object objInvoke2 = gz5Var2.invoke();
                objInvoke2.getClass();
                gz5 gz5Var3 = rh3Var.l;
                wj3 wj3Var3 = wj3VarArr[12];
                Object objInvoke3 = gz5Var3.invoke();
                objInvoke3.getClass();
                return gl0.N0((Collection) objInvoke2, (Collection) objInvoke3);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                Collection collectionA2 = rh3Var.a();
                gz5 gz5Var4 = rh3Var.j;
                wj3 wj3Var4 = rh3.o[10];
                Object objInvoke4 = gz5Var4.invoke();
                objInvoke4.getClass();
                return gl0.N0(collectionA2, (Collection) objInvoke4);
            default:
                gz5 gz5Var5 = rh3Var.m;
                wj3[] wj3VarArr2 = rh3.o;
                wj3 wj3Var5 = wj3VarArr2[13];
                Object objInvoke5 = gz5Var5.invoke();
                objInvoke5.getClass();
                gz5 gz5Var6 = rh3Var.n;
                wj3 wj3Var6 = wj3VarArr2[14];
                Object objInvoke6 = gz5Var6.invoke();
                objInvoke6.getClass();
                return gl0.N0((Collection) objInvoke5, (Collection) objInvoke6);
        }
    }
}
