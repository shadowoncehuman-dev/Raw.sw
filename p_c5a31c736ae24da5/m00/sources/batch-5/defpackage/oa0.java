package defpackage;

import android.content.Context;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oa0 {
    public static final oa0 a = new oa0();
    public static final List b = hl0.T(new String[]{"authorization", "cookie", "proxy-authorization"});

    public static na0 a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("varyHeaders");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        int length = jSONArrayOptJSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArrayOptJSONArray.getString(i));
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("varyValues");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObjectOptJSONObject.optString(next, ""));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("identityValues");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            linkedHashMap2.put(next2, jSONObjectOptJSONObject2.optString(next2, ""));
        }
        String string = jSONObject.getString("storageKey");
        string.getClass();
        return new na0(string, arrayList, linkedHashMap, linkedHashMap2, jSONObject.optBoolean("allowsAuthorizedReuse", false), jSONObject.optBoolean("cacheable", true));
    }

    public static LinkedHashMap b(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : b) {
            if (linkedHashMap.containsKey((String) obj)) {
                arrayList.add(obj);
            }
        }
        int iQ = y14.Q(il0.j0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
        for (Object obj2 : arrayList) {
            String str = (String) linkedHashMap.get((String) obj2);
            if (str == null) {
                str = "";
            }
            linkedHashMap2.put(obj2, str);
        }
        return linkedHashMap2;
    }

    public static File c(Context context, String str) {
        return new File(new File(context.getCacheDir(), "ExpoVideoCacheVariants"), j(str).concat(".variants"));
    }

    public static List d(Context context, String str) {
        File fileC = c(context, str);
        if (fileC.exists()) {
            try {
                JSONArray jSONArray = new JSONArray(k82.N(fileC, qf0.a));
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    jSONObject.getClass();
                    arrayList.add(a(jSONObject));
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return dr1.x;
    }

    public static na0 e(List list, LinkedHashMap linkedHashMap) {
        boolean zContainsKey = linkedHashMap.containsKey("authorization");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            na0 na0Var = (na0) it.next();
            List list2 = na0Var.b;
            LinkedHashMap linkedHashMap2 = na0Var.d;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = (String) it2.next();
                        String str2 = (String) linkedHashMap.get(str);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = (String) na0Var.c.get(str);
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(str3)) {
                            continue;
                        }
                    }
                }
            }
            if (!linkedHashMap2.isEmpty()) {
                Iterator it3 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Map.Entry entry = (Map.Entry) it3.next();
                        String str4 = (String) entry.getKey();
                        String str5 = (String) entry.getValue();
                        String str6 = (String) linkedHashMap.get(str4);
                        if (str6 == null) {
                            str6 = "";
                        }
                        if (str6.equals(str5)) {
                            continue;
                        }
                    }
                }
            }
            boolean zContainsKey2 = linkedHashMap2.containsKey("authorization");
            if (!zContainsKey || zContainsKey2 || na0Var.e) {
                return na0Var;
            }
        }
        return null;
    }

    public static LinkedHashMap f(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        return linkedHashMap;
    }

    public static String g(LinkedHashMap linkedHashMap, ArrayList arrayList, boolean z) {
        List list = b;
        ArrayList arrayListN0 = gl0.N0(list, arrayList);
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayListN0, 10));
        Iterator it = arrayListN0.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList2.add(lowerCase);
        }
        List listV0 = gl0.V0(gl0.b1(gl0.e1(arrayList2)));
        if (!z && arrayList.isEmpty()) {
            if (list.isEmpty()) {
                return "";
            }
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    return "";
                }
            } while (!linkedHashMap.containsKey((String) it2.next()));
        }
        return j(gl0.H0(listV0, ";", null, null, new i1(2, linkedHashMap), 30));
    }

    public static List h(Context context, String str, List list) throws JSONException {
        if (!list.isEmpty()) {
            try {
                gu7 gu7Var = gu7.a;
                HashSet hashSetH = ((pp6) gu7.c().C).h();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    na0 na0Var = (na0) obj;
                    if (hashSetH.contains(na0Var.a.length() == 0 ? str : bv0.i(str, "#", na0Var.a))) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() != list.size()) {
                    if (arrayList.isEmpty()) {
                        c(context, str).delete();
                        return arrayList;
                    }
                    i(context, str, arrayList);
                }
                return arrayList;
            } catch (IllegalStateException | rl7 unused) {
            }
        }
        return list;
    }

    public static void i(Context context, String str, ArrayList arrayList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            na0 na0Var = (na0) it.next();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : na0Var.c.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : na0Var.d.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), (String) entry2.getValue());
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = na0Var.b.iterator();
            while (it2.hasNext()) {
                jSONArray2.put((String) it2.next());
            }
            JSONObject jSONObjectPut = new JSONObject().put("storageKey", na0Var.a).put("varyHeaders", jSONArray2).put("varyValues", jSONObject).put("identityValues", jSONObject2).put("allowsAuthorizedReuse", na0Var.e).put("cacheable", na0Var.f);
            jSONObjectPut.getClass();
            jSONArray.put(jSONObjectPut);
        }
        File fileC = c(context, str);
        File parentFile = fileC.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String string = jSONArray.toString();
        string.getClass();
        k82.P(fileC, string);
    }

    public static String j(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(qf0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return zk.j0(bArrDigest, "", new ul(5), 30);
    }

    public final synchronized String k(String str, Map map, Context context) {
        str.getClass();
        return l(str, map, context).a;
    }

    public final synchronized ma0 l(String str, Map map, Context context) {
        boolean zContains;
        str.getClass();
        LinkedHashMap linkedHashMapF = f(map);
        List listH = h(context, str, d(context, str));
        if (listH.isEmpty()) {
            try {
                gu7 gu7Var = gu7.a;
                zContains = ((pp6) gu7.c().C).h().contains(str);
            } catch (IllegalStateException | rl7 unused) {
                zContains = false;
            }
            if (zContains && b(linkedHashMapF).isEmpty()) {
                return new ma0("", true, true);
            }
        }
        na0 na0VarE = e(listH, linkedHashMapF);
        if (na0VarE != null) {
            String str2 = na0VarE.a;
            boolean z = na0VarE.f;
            return new ma0(str2, z, z);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            ml0.n0(arrayList, ((na0) it.next()).b);
        }
        return new ma0(g(linkedHashMapF, arrayList, !listH.isEmpty()), false, true);
    }
}
