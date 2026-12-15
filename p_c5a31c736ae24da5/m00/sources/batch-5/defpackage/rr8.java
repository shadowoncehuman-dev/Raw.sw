package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rr8 {
    public final String a;
    public final boolean b;
    public final ui8 c;
    public final BitSet d;
    public final BitSet e;
    public final ok f;
    public final ok g;
    public final /* synthetic */ ua8 h;

    public rr8(ua8 ua8Var, String str, ui8 ui8Var, BitSet bitSet, BitSet bitSet2, ok okVar, ok okVar2) {
        this.h = ua8Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = okVar;
        this.g = new ok(0);
        for (Integer num : (kk) okVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) okVar2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = ui8Var;
    }

    public final void a(oa8 oa8Var) {
        int iP;
        switch (oa8Var.g) {
            case 0:
                iP = ((lf8) oa8Var.i).p();
                break;
            default:
                iP = ((sf8) oa8Var.i).p();
                break;
        }
        boolean z = true;
        if (oa8Var.c != null) {
            this.e.set(iP, true);
        }
        Boolean bool = oa8Var.d;
        if (bool != null) {
            this.d.set(iP, bool.booleanValue());
        }
        if (oa8Var.e != null) {
            Integer numValueOf = Integer.valueOf(iP);
            ok okVar = this.f;
            Long l = (Long) okVar.get(numValueOf);
            long jLongValue = oa8Var.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                okVar.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (oa8Var.f != null) {
            Integer numValueOf2 = Integer.valueOf(iP);
            ok okVar2 = this.g;
            List arrayList = (List) okVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                okVar2.put(numValueOf2, arrayList);
            }
            boolean zU = false;
            switch (oa8Var.g) {
                case 0:
                    z = false;
                    break;
            }
            if (z) {
                arrayList.clear();
            }
            up8.a();
            ni8 ni8Var = (ni8) ((ko8) this.h).y;
            qb8 qb8Var = ni8Var.A;
            wf8 wf8Var = xf8.F0;
            String str = this.a;
            if (qb8Var.q1(str, wf8Var)) {
                switch (oa8Var.g) {
                    case 0:
                        zU = ((lf8) oa8Var.i).u();
                        break;
                }
                if (zU) {
                    arrayList.clear();
                }
            }
            up8.a();
            boolean zQ1 = ni8Var.A.q1(str, wf8Var);
            Long l2 = oa8Var.f;
            if (!zQ1) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l2.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public final oh8 b(int i) {
        ArrayList arrayList;
        List list;
        nh8 nh8VarV = oh8.v();
        nh8VarV.b();
        ((oh8) ((xl8) nh8VarV).y).w(i);
        nh8VarV.b();
        ((oh8) ((xl8) nh8VarV).y).z(this.b);
        ui8 ui8Var = this.c;
        if (ui8Var != null) {
            nh8VarV.b();
            ((oh8) ((xl8) nh8VarV).y).y(ui8Var);
        }
        ti8 ti8VarW = ui8.w();
        ArrayList arrayListO1 = dh8.O1(this.d);
        ti8VarW.b();
        ((ui8) ((xl8) ti8VarW).y).A(arrayListO1);
        ArrayList arrayListO2 = dh8.O1(this.e);
        ti8VarW.b();
        ((ui8) ((xl8) ti8VarW).y).y(arrayListO2);
        ok okVar = this.f;
        if (okVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(okVar.z);
            for (Integer num : (kk) okVar.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) okVar.get(num);
                if (l != null) {
                    wh8 wh8VarS = xh8.s();
                    wh8VarS.b();
                    ((xh8) ((xl8) wh8VarS).y).t(iIntValue);
                    long jLongValue = l.longValue();
                    wh8VarS.b();
                    ((xh8) ((xl8) wh8VarS).y).u(jLongValue);
                    arrayList2.add((xh8) wh8VarS.d());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            ti8VarW.b();
            ((ui8) ((xl8) ti8VarW).y).C(arrayList);
        }
        ok okVar2 = this.g;
        if (okVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(okVar2.z);
            for (Integer num2 : (kk) okVar2.keySet()) {
                wi8 wi8VarT = xi8.t();
                int iIntValue2 = num2.intValue();
                wi8VarT.b();
                ((xi8) ((xl8) wi8VarT).y).u(iIntValue2);
                List list2 = (List) okVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    wi8VarT.b();
                    ((xi8) ((xl8) wi8VarT).y).v(list2);
                }
                arrayList3.add((xi8) wi8VarT.d());
            }
            list = arrayList3;
        }
        ti8VarW.b();
        ((ui8) ((xl8) ti8VarW).y).E(list);
        nh8VarV.b();
        ((oh8) ((xl8) nh8VarV).y).x((ui8) ti8VarW.d());
        return (oh8) nh8VarV.d();
    }

    public rr8(ua8 ua8Var, String str) {
        this.h = ua8Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new ok(0);
        this.g = new ok(0);
    }
}
