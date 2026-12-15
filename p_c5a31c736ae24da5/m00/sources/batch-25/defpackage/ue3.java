package defpackage;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ue3 extends w2 {
    public final ge3 f;
    public final pj6 g;
    public int h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue3(sc3 sc3Var, ge3 ge3Var, String str, pj6 pj6Var) {
        super(sc3Var, str);
        sc3Var.getClass();
        ge3Var.getClass();
        this.f = ge3Var;
        this.g = pj6Var;
    }

    @Override // defpackage.w2
    public md3 D(String str) {
        str.getClass();
        return (md3) x14.S(R(), str);
    }

    @Override // defpackage.w2
    public String P(pj6 pj6Var, int i) {
        pj6Var.getClass();
        sc3 sc3Var = this.c;
        vv.A(sc3Var, pj6Var);
        String strE = pj6Var.e(i);
        if (this.e.f && !R().x.keySet().contains(strE)) {
            xe1 xe1Var = sc3Var.c;
            to4 to4Var = vv.c;
            kh khVar = new kh(pj6Var, 7, sc3Var);
            xe1Var.getClass();
            ConcurrentHashMap concurrentHashMap = xe1Var.a;
            Map map = (Map) concurrentHashMap.get(pj6Var);
            Object obj = null;
            Object objInvoke = map != null ? map.get(to4Var) : null;
            if (objInvoke == null) {
                objInvoke = null;
            }
            if (objInvoke == null) {
                objInvoke = khVar.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(pj6Var);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(pj6Var, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(to4Var, objInvoke);
            }
            Map map2 = (Map) objInvoke;
            for (Object obj2 : R().x.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strE;
    }

    @Override // defpackage.w2
    /* JADX INFO: renamed from: W, reason: from bridge method before code generation */
    public ge3 R() {
        return this.f;
    }

    @Override // defpackage.w2
    public void a(pj6 pj6Var) {
        Set setG;
        pj6Var.getClass();
        sc3 sc3Var = this.c;
        if (vv.v(sc3Var, pj6Var) || (pj6Var.k() instanceof b85)) {
            return;
        }
        vv.A(sc3Var, pj6Var);
        if (this.e.f) {
            Set setF = q23.f(pj6Var);
            xe1 xe1Var = sc3Var.c;
            to4 to4Var = vv.c;
            xe1Var.getClass();
            Map map = (Map) xe1Var.a.get(pj6Var);
            Object obj = map != null ? map.get(to4Var) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = ir1.x;
            }
            setG = ml6.G(setF, setKeySet);
        } else {
            setG = q23.f(pj6Var);
        }
        for (String str : R().x.keySet()) {
            if (!setG.contains(str) && !t73.d(str, this.d)) {
                StringBuilder sbN = bv0.n("Encountered an unknown key '", str, "' at element: ");
                sbN.append(T());
                sbN.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                sbN.append((Object) pb6.K(-1, R().toString()));
                throw pb6.d(-1, sbN.toString());
            }
        }
    }

    @Override // defpackage.w2
    public final ho0 b(pj6 pj6Var) {
        pj6Var.getClass();
        pj6 pj6Var2 = this.g;
        if (pj6Var != pj6Var2) {
            return super.b(pj6Var);
        }
        md3 md3VarE = E();
        String strA = pj6Var2.a();
        if (md3VarE instanceof ge3) {
            String str = this.d;
            return new ue3(this.c, (ge3) md3VarE, str, pj6Var2);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        jz5 jz5Var = iz5.a;
        sb.append(jz5Var.b(ge3.class).j());
        sb.append(", but had ");
        sb.append(jz5Var.b(md3VarE.getClass()).j());
        sb.append(" as the serialized body of ");
        sb.append(strA);
        sb.append(" at element: ");
        sb.append(T());
        throw pb6.c(-1, md3VarE.toString(), sb.toString());
    }

    public int h(pj6 pj6Var) {
        pj6Var.getClass();
        while (this.h < pj6Var.d()) {
            int i = this.h;
            this.h = i + 1;
            String strQ = Q(pj6Var, i);
            int i2 = this.h - 1;
            this.i = false;
            if (!R().containsKey(strQ)) {
                boolean z = (this.c.a.c || pj6Var.h(i2) || !pj6Var.g(i2).isNullable()) ? false : true;
                this.i = z;
                if (!z) {
                    continue;
                }
            }
            this.e.getClass();
            return i2;
        }
        return -1;
    }

    @Override // defpackage.w2
    public final boolean u() {
        return !this.i && super.u();
    }

    public /* synthetic */ ue3(sc3 sc3Var, ge3 ge3Var, String str, int i) {
        this(sc3Var, ge3Var, (i & 4) != 0 ? null : str, (pj6) null);
    }
}
