package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ur4 implements ek3 {
    public static final ur4 a = new ur4();
    public static final rj6 b;

    static {
        pj6[] pj6VarArr = new pj6[0];
        if (m17.s0("expo.modules.observe.OTAnyValue")) {
            p70.s("Blank serial names are prohibited");
        } else {
            ci0 ci0Var = new ci0("expo.modules.observe.OTAnyValue");
            b = new rj6("expo.modules.observe.OTAnyValue", w17.r, ci0Var.b.size(), zk.x0(pj6VarArr), ci0Var);
        }
    }

    public final void a(sr1 sr1Var, Object obj) {
        ge3 ge3Var;
        tr4 tr4Var = (tr4) obj;
        tr4Var.getClass();
        sd3 sd3Var = sr1Var instanceof sd3 ? (sd3) sr1Var : null;
        if (sd3Var == null) {
            x61.e(iz5.a.b(sr1Var.getClass()), ").", "OTAnyValue is only serializable to JSON (got ");
            return;
        }
        if (tr4Var instanceof sr4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            me3 me3VarB = od3.b(((sr4) tr4Var).a);
            me3VarB.getClass();
            ge3Var = new ge3(linkedHashMap);
        } else if (tr4Var instanceof qr4) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            me3 me3VarB2 = od3.b(String.valueOf(((qr4) tr4Var).a));
            me3VarB2.getClass();
            ge3Var = new ge3(linkedHashMap2);
        } else if (tr4Var instanceof pr4) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            me3 me3VarA = od3.a(Double.valueOf(((pr4) tr4Var).a));
            me3VarA.getClass();
            ge3Var = new ge3(linkedHashMap3);
        } else if (tr4Var instanceof nr4) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            Boolean boolValueOf = Boolean.valueOf(((nr4) tr4Var).a);
            x43 x43Var = od3.a;
            ge3Var = new ge3(linkedHashMap4);
        } else if (tr4Var instanceof mr4) {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            ge3Var = new ge3(linkedHashMap5);
        } else {
            if (!(tr4Var instanceof rr4)) {
                c82.b();
                return;
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
            sc3 sc3VarC = sd3Var.c();
            ek3 ek3VarSerializer = js4.Companion.serializer();
            ek3VarSerializer.getClass();
            ge3Var = new ge3(linkedHashMap7);
        }
        sd3Var.B(ge3Var);
    }

    public final Object c(d61 d61Var) {
        boolean zBooleanValue;
        Long lF;
        id3 id3Var = d61Var instanceof id3 ? (id3) d61Var : null;
        if (id3Var == null) {
            x61.e(iz5.a.b(d61Var.getClass()), ").", "OTAnyValue is only deserializable from JSON (got ");
            return null;
        }
        ge3 ge3VarD = od3.d(id3Var.k());
        md3 md3Var = (md3) ge3VarD.get("stringValue");
        if (md3Var != null) {
            me3 me3VarE = od3.e(md3Var);
            String strA = me3VarE instanceof ce3 ? null : me3VarE.a();
            if (strA == null) {
                strA = "";
            }
            return new sr4(strA);
        }
        md3 md3Var2 = (md3) ge3VarD.get("intValue");
        if (md3Var2 != null) {
            me3 me3VarE2 = od3.e(md3Var2);
            String strA2 = me3VarE2 instanceof ce3 ? null : me3VarE2.a();
            if ((strA2 != null && (lF = t17.Z(strA2)) != null) || (lF = od3.f(od3.e(md3Var2))) != null) {
                return new qr4(lF.longValue());
            }
            c82.q(md3Var2, "OTAnyValue.intValue could not be parsed as Long: ");
            return null;
        }
        md3 md3Var3 = (md3) ge3VarD.get("doubleValue");
        if (md3Var3 != null) {
            Double dW = s17.W(od3.e(md3Var3).a());
            if (dW != null) {
                return new pr4(dW.doubleValue());
            }
            c82.q(md3Var3, "OTAnyValue.doubleValue not a number: ");
            return null;
        }
        md3 md3Var4 = (md3) ge3VarD.get("boolValue");
        if (md3Var4 != null) {
            Boolean boolB = e17.b(od3.e(md3Var4).a());
            if (boolB != null) {
                zBooleanValue = boolB.booleanValue();
            } else {
                me3 me3VarE3 = od3.e(md3Var4);
                Boolean boolB2 = e17.b(me3VarE3.a());
                if (boolB2 == null) {
                    throw new IllegalStateException(me3VarE3 + " does not represent a Boolean");
                }
                zBooleanValue = boolB2.booleanValue();
            }
            return new nr4(zBooleanValue);
        }
        md3 md3Var5 = (md3) ge3VarD.get("arrayValue");
        if (md3Var5 != null) {
            md3 md3Var6 = (md3) od3.d(md3Var5).get("values");
            if (md3Var6 == null) {
                a66.m("OTAnyValue.arrayValue is missing `values`");
                return null;
            }
            vc3 vc3Var = md3Var6 instanceof vc3 ? (vc3) md3Var6 : null;
            if (vc3Var == null) {
                od3.c(md3Var6, "JsonArray");
                throw null;
            }
            ArrayList arrayList = new ArrayList(il0.j0(vc3Var, 10));
            Iterator it = vc3Var.x.iterator();
            while (it.hasNext()) {
                arrayList.add((tr4) id3Var.c().a(a, (md3) it.next()));
            }
            return new mr4(arrayList);
        }
        md3 md3Var7 = (md3) ge3VarD.get("kvlistValue");
        if (md3Var7 == null) {
            c82.q(ge3VarD, "OTAnyValue has no recognized variant: ");
            return null;
        }
        md3 md3Var8 = (md3) od3.d(md3Var7).get("values");
        if (md3Var8 == null) {
            a66.m("OTAnyValue.kvlistValue is missing `values`");
            return null;
        }
        vc3 vc3Var2 = md3Var8 instanceof vc3 ? (vc3) md3Var8 : null;
        if (vc3Var2 == null) {
            od3.c(md3Var8, "JsonArray");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(vc3Var2, 10));
        Iterator it2 = vc3Var2.x.iterator();
        while (it2.hasNext()) {
            arrayList2.add((js4) id3Var.c().a(js4.Companion.serializer(), (md3) it2.next()));
        }
        return new rr4(arrayList2);
    }

    public final pj6 d() {
        return b;
    }
}
