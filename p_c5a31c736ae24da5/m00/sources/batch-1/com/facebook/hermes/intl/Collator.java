package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import defpackage.ak4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Collator {
    public final vw2 a;
    public final uw2 b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final tw2 f;
    public final uv3 g;
    public final uv3 h;
    public final j18 i;

    public Collator(List<String> list, Map<String, Object> map) {
        this.d = "default";
        j18 j18Var = new j18(25, false);
        j18Var.y = null;
        this.i = j18Var;
        this.a = (vw2) ve2.C(vw2.class, (String) ve2.b(map, "usage", 2, q23.d, "sort"));
        HashMap map2 = new HashMap();
        map2.put("localeMatcher", ve2.b(map, "localeMatcher", 2, q23.a, "best fit"));
        r93 r93Var = hl0.e;
        Object objB = ve2.b(map, "numeric", 1, r93Var, r93Var);
        map2.put("kn", objB instanceof r93 ? objB : String.valueOf(((Boolean) objB).booleanValue()));
        map2.put("kf", ve2.b(map, "caseFirst", 2, q23.c, r93Var));
        HashMap mapA0 = v05.a0(list, map2, Arrays.asList("co", "kf", "kn"));
        uv3 uv3Var = (uv3) mapA0.get("locale");
        this.g = uv3Var;
        uv3Var.a();
        this.h = new uv3(uv3Var.a);
        Object objB2 = hl0.b(mapA0, "co");
        this.d = (String) (objB2 instanceof q93 ? "default" : objB2);
        Object objB3 = hl0.b(mapA0, "kn");
        if (objB3 instanceof q93) {
            this.e = false;
        } else {
            this.e = Boolean.parseBoolean((String) objB3);
        }
        String strB = hl0.b(mapA0, "kf");
        this.f = (tw2) ve2.C(tw2.class, (String) (strB instanceof q93 ? "false" : strB));
        if (this.a == vw2.y) {
            uv3 uv3Var2 = this.g;
            uv3Var2.a();
            ml7 ml7Var = nl7.a;
            String str = ml7Var.containsKey("collation") ? (String) ml7Var.get("collation") : "collation";
            ArrayList arrayList = new ArrayList();
            String keywordValue = uv3Var2.a.getKeywordValue(str);
            if (keywordValue != null && !keywordValue.isEmpty()) {
                Collections.addAll(arrayList, keywordValue.split("-|_"));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(nl7.b((String) it.next()));
            }
            arrayList2.add(nl7.b("search"));
            this.g.c("co", arrayList2);
        }
        Object objB4 = ve2.b(map, "sensitivity", 2, q23.b, r93Var);
        if (!(objB4 instanceof r93)) {
            this.b = (uw2) ve2.C(uw2.class, (String) objB4);
        } else if (this.a == vw2.x) {
            this.b = uw2.A;
        } else {
            this.b = uw2.B;
        }
        this.c = ((Boolean) ve2.b(map, "ignorePunctuation", 1, r93Var, Boolean.FALSE)).booleanValue();
        j18 j18Var2 = this.i;
        uv3 uv3Var3 = this.g;
        uv3Var3.a();
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(uv3Var3.a);
        j18Var2.y = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        if (this.e) {
            ((RuleBasedCollator) j18Var2.y).setNumericCollation(true);
        }
        int iOrdinal = this.f.ordinal();
        RuleBasedCollator ruleBasedCollator2 = (RuleBasedCollator) j18Var2.y;
        if (iOrdinal == 0) {
            ruleBasedCollator2.setUpperCaseFirst(true);
        } else if (iOrdinal != 1) {
            ruleBasedCollator2.setCaseFirstDefault();
        } else {
            ruleBasedCollator2.setLowerCaseFirst(true);
        }
        int iOrdinal2 = this.b.ordinal();
        if (iOrdinal2 == 0) {
            ((RuleBasedCollator) j18Var2.y).setStrength(0);
        } else if (iOrdinal2 == 1) {
            ((RuleBasedCollator) j18Var2.y).setStrength(1);
        } else if (iOrdinal2 == 2) {
            ((RuleBasedCollator) j18Var2.y).setStrength(0);
            ((RuleBasedCollator) j18Var2.y).setCaseLevel(true);
        } else if (iOrdinal2 == 3) {
            ((RuleBasedCollator) j18Var2.y).setStrength(2);
        }
        if (this.c) {
            ((RuleBasedCollator) j18Var2.y).setAlternateHandlingShifted(true);
        }
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        return ((String) ve2.b(map, "localeMatcher", 2, q23.a, "best fit")).equals("best fit") ? Arrays.asList(ak4.f((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(ak4.u((String[]) list.toArray(new String[list.size()])));
    }

    public double compare(String str, String str2) {
        return ((RuleBasedCollator) this.i.y).compare(str, str2);
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uv3 uv3Var = this.h;
        uv3Var.a();
        linkedHashMap.put("locale", uv3Var.a.toLanguageTag().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.a.toString());
        uw2 uw2Var = this.b;
        uw2 uw2Var2 = uw2.B;
        if (uw2Var == uw2Var2) {
            j18 j18Var = this.i;
            RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) j18Var.y;
            if (ruleBasedCollator != null) {
                int strength = ruleBasedCollator.getStrength();
                if (strength == 0) {
                    uw2Var2 = ((RuleBasedCollator) j18Var.y).isCaseLevel() ? uw2.z : uw2.x;
                } else {
                    uw2Var2 = strength == 1 ? uw2.y : uw2.A;
                }
            }
            linkedHashMap.put("sensitivity", uw2Var2.toString());
        } else {
            linkedHashMap.put("sensitivity", uw2Var.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.c));
        linkedHashMap.put("collation", this.d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.e));
        linkedHashMap.put("caseFirst", this.f.toString());
        return linkedHashMap;
    }
}
