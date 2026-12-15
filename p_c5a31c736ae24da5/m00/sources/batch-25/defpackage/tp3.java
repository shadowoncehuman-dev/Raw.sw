package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tp3 extends up3 {
    public static final /* synthetic */ int p = 0;
    public final my5 n;
    public final bp3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp3(fk6 fk6Var, my5 my5Var, bp3 bp3Var) {
        super(fk6Var, null);
        my5Var.getClass();
        this.n = my5Var;
        this.o = bp3Var;
    }

    public static rd5 v(rd5 rd5Var) {
        if (rd5Var.k() != 2) {
            return rd5Var;
        }
        Collection<rd5> collectionI = rd5Var.i();
        collectionI.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(collectionI, 10));
        for (rd5 rd5Var2 : collectionI) {
            rd5Var2.getClass();
            arrayList.add(v(rd5Var2));
        }
        return (rd5) gl0.R0(gl0.b1(gl0.e1(arrayList)));
    }

    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return null;
    }

    public final Set h(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return ir1.x;
    }

    public final Set i(pe1 pe1Var, di3 di3Var) {
        pe1Var.getClass();
        Set setE1 = gl0.e1(((m51) ((rp3) this).e.invoke()).a());
        bp3 bp3Var = this.o;
        tp3 tp3VarQ = oc8.q(bp3Var);
        Set setB = tp3VarQ != null ? tp3VarQ.b() : null;
        if (setB == null) {
            setB = ir1.x;
        }
        setE1.addAll(setB);
        if (this.n.a.isEnum()) {
            setE1.addAll(hl0.T(new vi4[]{vy6.c, vy6.a}));
        }
        fk6 fk6Var = ((rp3) this).b;
        ((uo4) ((ua3) fk6Var.x).x).getClass();
        bp3Var.getClass();
        fk6Var.getClass();
        setE1.addAll(new ArrayList());
        return setE1;
    }

    public final void j(vi4 vi4Var, ArrayList arrayList) {
        vi4Var.getClass();
        fk6 fk6Var = ((rp3) this).b;
        ((uo4) ((ua3) fk6Var.x).x).getClass();
        this.o.getClass();
        vi4Var.getClass();
        fk6Var.getClass();
    }

    public final m51 k() {
        return new mh0(this.n, di3.D);
    }

    public final void m(LinkedHashSet linkedHashSet, vi4 vi4Var) {
        vi4Var.getClass();
        bp3 bp3Var = this.o;
        tp3 tp3VarQ = oc8.q(bp3Var);
        Collection collectionF1 = tp3VarQ == null ? ir1.x : gl0.f1(tp3VarQ.a(vi4Var, qo4.B));
        ua3 ua3Var = (ua3) ((rp3) this).b.x;
        linkedHashSet.addAll(to.C(ua3Var.f, this.o, vi4Var, ((ko4) ua3Var.u).d, linkedHashSet, collectionF1));
        if (this.n.a.isEnum()) {
            if (vi4Var.equals(vy6.c)) {
                linkedHashSet.add(hl0.x(bp3Var));
            } else if (vi4Var.equals(vy6.a)) {
                linkedHashSet.add(hl0.y(bp3Var));
            }
        }
    }

    @Override // defpackage.up3
    public final void n(vi4 vi4Var, ArrayList arrayList) {
        vi4 vi4Var2;
        ArrayList arrayList2;
        td5 td5VarW;
        vi4Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c1 c1Var = new c1(24, vi4Var);
        bp3 bp3Var = this.o;
        hj7.l(hl0.S(bp3Var), s9.H, new sp3(bp3Var, linkedHashSet, c1Var));
        boolean zIsEmpty = arrayList.isEmpty();
        fk6 fk6Var = ((rp3) this).b;
        if (zIsEmpty) {
            vi4Var2 = vi4Var;
            arrayList2 = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                rd5 rd5VarV = v((rd5) obj);
                Object arrayList3 = linkedHashMap.get(rd5VarV);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(rd5VarV, arrayList3);
                }
                ((List) arrayList3).add(obj);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                ua3 ua3Var = (ua3) fk6Var.x;
                ml0.n0(arrayList4, to.C(ua3Var.f, this.o, vi4Var2, ((ko4) ua3Var.u).d, arrayList2, collection));
            }
            arrayList2.addAll(arrayList4);
        } else {
            ua3 ua3Var2 = (ua3) fk6Var.x;
            vi4Var2 = vi4Var;
            arrayList2 = arrayList;
            arrayList2.addAll(to.C(ua3Var2.f, this.o, vi4Var2, ((ko4) ua3Var2.u).d, arrayList2, linkedHashSet));
        }
        if (this.n.a.isEnum() && vi4Var2.equals(vy6.b) && (td5VarW = hl0.w(bp3Var)) != null) {
            arrayList2.add(td5VarW);
        }
    }

    public final Set o(pe1 pe1Var) {
        pe1Var.getClass();
        Set setE1 = gl0.e1(((m51) ((rp3) this).e.invoke()).f());
        di3 di3Var = di3.E;
        bp3 bp3Var = this.o;
        hj7.l(hl0.S(bp3Var), s9.H, new sp3(bp3Var, setE1, di3Var));
        if (this.n.a.isEnum()) {
            setE1.add(vy6.b);
        }
        return setE1;
    }

    public final f51 q() {
        return this.o;
    }
}
