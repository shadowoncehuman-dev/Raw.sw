package defpackage;

import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zp1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ aq1 y;

    public /* synthetic */ zp1(aq1 aq1Var, int i) {
        this.x = i;
        this.y = aq1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object invoke() {
        JSONException e;
        ?? r5;
        String string;
        String string2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        int i = this.x;
        aq1 aq1Var = this.y;
        switch (i) {
            case 0:
                rn7 rn7Var = new rn7((UUID) aq1Var.b, (Date) aq1Var.e, (String) aq1Var.d, (String) aq1Var.c, (JSONObject) ((ko8) ((yp1) aq1Var.a)).y, (Uri) aq1Var.g, (Map) aq1Var.h);
                rn7Var.i = vn7.z;
                return rn7Var;
            default:
                ArrayList arrayList = new ArrayList();
                ql qlVar = new ql("bundle-" + ((UUID) aq1Var.b), "js");
                ?? r2 = 1;
                qlVar.m = true;
                qlVar.n = "index.android.bundle";
                arrayList.add(qlVar);
                JSONArray jSONArray3 = (JSONArray) aq1Var.f;
                if (jSONArray3 != null && jSONArray3.length() > 0) {
                    int length = jSONArray3.length();
                    int i2 = 0;
                    while (i2 < length) {
                        try {
                            JSONObject jSONObject = jSONArray3.getJSONObject(i2);
                            ql qlVar2 = new ql(jSONObject.getString("packagerHash"), jSONObject.getString("type"));
                            Class<JSONArray> cls = JSONArray.class;
                            try {
                                try {
                                    if (!jSONObject.has("resourcesFilename")) {
                                        string = null;
                                    } else if (String.class.equals(String.class)) {
                                        string = jSONObject.getString("resourcesFilename");
                                        if (string == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (String.class.equals(Double.class)) {
                                        string = (String) Double.valueOf(jSONObject.getDouble("resourcesFilename"));
                                    } else if (String.class.equals(Integer.class)) {
                                        string = (String) Integer.valueOf(jSONObject.getInt("resourcesFilename"));
                                    } else if (String.class.equals(Long.class)) {
                                        string = (String) Long.valueOf(jSONObject.getLong("resourcesFilename"));
                                    } else if (String.class.equals(Boolean.class)) {
                                        string = (String) Boolean.valueOf(jSONObject.getBoolean("resourcesFilename"));
                                    } else if (String.class.equals(cls)) {
                                        Object jSONArray4 = jSONObject.getJSONArray("resourcesFilename");
                                        if (jSONArray4 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string = (String) jSONArray4;
                                    } else if (String.class.equals(JSONObject.class)) {
                                        Object jSONObject2 = jSONObject.getJSONObject("resourcesFilename");
                                        if (jSONObject2 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string = (String) jSONObject2;
                                    } else {
                                        Object obj = jSONObject.get("resourcesFilename");
                                        if (obj == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string = (String) obj;
                                    }
                                    qlVar2.o = string;
                                    if (!jSONObject.has("resourcesFolder")) {
                                        string2 = null;
                                    } else if (String.class.equals(String.class)) {
                                        string2 = jSONObject.getString("resourcesFolder");
                                        if (string2 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                    } else if (String.class.equals(Double.class)) {
                                        string2 = (String) Double.valueOf(jSONObject.getDouble("resourcesFolder"));
                                    } else if (String.class.equals(Integer.class)) {
                                        string2 = (String) Integer.valueOf(jSONObject.getInt("resourcesFolder"));
                                    } else if (String.class.equals(Long.class)) {
                                        string2 = (String) Long.valueOf(jSONObject.getLong("resourcesFolder"));
                                    } else if (String.class.equals(Boolean.class)) {
                                        string2 = (String) Boolean.valueOf(jSONObject.getBoolean("resourcesFolder"));
                                    } else if (String.class.equals(cls)) {
                                        Object jSONArray5 = jSONObject.getJSONArray("resourcesFolder");
                                        if (jSONArray5 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string2 = (String) jSONArray5;
                                    } else if (String.class.equals(JSONObject.class)) {
                                        Object jSONObject3 = jSONObject.getJSONObject("resourcesFolder");
                                        if (jSONObject3 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string2 = (String) jSONObject3;
                                    } else {
                                        Object obj2 = jSONObject.get("resourcesFolder");
                                        if (obj2 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        string2 = (String) obj2;
                                    }
                                    qlVar2.p = string2;
                                    if (jSONObject.has("scales")) {
                                        if (cls.equals(String.class)) {
                                            Object string3 = jSONObject.getString("scales");
                                            if (string3 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) string3;
                                        } else if (cls.equals(Double.class)) {
                                            jSONArray = (JSONArray) Double.valueOf(jSONObject.getDouble("scales"));
                                        } else if (cls.equals(Integer.class)) {
                                            jSONArray = (JSONArray) Integer.valueOf(jSONObject.getInt("scales"));
                                        } else if (cls.equals(Long.class)) {
                                            jSONArray = (JSONArray) Long.valueOf(jSONObject.getLong("scales"));
                                        } else if (cls.equals(Boolean.class)) {
                                            jSONArray = (JSONArray) Boolean.valueOf(jSONObject.getBoolean("scales"));
                                        } else if (cls.equals(cls)) {
                                            jSONArray = jSONObject.getJSONArray("scales");
                                            if (jSONArray == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                        } else if (cls.equals(JSONObject.class)) {
                                            Object jSONObject4 = jSONObject.getJSONObject("scales");
                                            if (jSONObject4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) jSONObject4;
                                        } else {
                                            Object obj3 = jSONObject.get("scales");
                                            if (obj3 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) obj3;
                                        }
                                        jSONArray2 = jSONArray;
                                    } else {
                                        jSONArray2 = null;
                                    }
                                    if (jSONArray2 != null) {
                                        r5 = 1;
                                        r5 = 1;
                                        if (jSONArray2.length() > 1) {
                                            qlVar2.q = Float.valueOf((float) jSONObject.optDouble("scale"));
                                            int length2 = jSONArray2.length();
                                            Float[] fArr = new Float[length2];
                                            for (int i3 = 0; i3 < length2; i3++) {
                                                fArr[i3] = Float.valueOf(0.0f);
                                            }
                                            int length3 = jSONArray2.length();
                                            for (int i4 = 0; i4 < length3; i4++) {
                                                fArr[i4] = Float.valueOf((float) jSONArray2.getDouble(i4));
                                            }
                                            qlVar2.r = fArr;
                                        }
                                    } else {
                                        r5 = 1;
                                    }
                                    arrayList.add(qlVar2);
                                } catch (JSONException e2) {
                                    e = e2;
                                    r5 = cls;
                                    Log.e("aq1", "Could not read asset from manifest", e);
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                r5 = 1;
                                Log.e("aq1", "Could not read asset from manifest", e);
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            r5 = r2;
                        }
                        i2++;
                        r2 = r5;
                    }
                }
                return arrayList;
        }
    }
}
