package defpackage;

import android.os.Bundle;
import android.os.Trace;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import expo.modules.kotlin.jni.worklets.WorkletNativeRuntime;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tu0 extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu0(Object obj, long j, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.y = j;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                return new tu0((wu0) obj2, this.y, rt0Var, 0);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new tu0((FileSystemFileHandle) obj2, this.y, rt0Var, 1);
            default:
                return new tu0((File) obj2, this.y, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                break;
        }
        return ((tu0) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Class<java.lang.Long>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r10v109 */
    /* JADX WARN: Type inference failed for: r10v110 */
    /* JADX WARN: Type inference failed for: r10v132, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v161, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v168 */
    /* JADX WARN: Type inference failed for: r10v169 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.os.BaseBundle, android.os.Bundle, java.lang.Object] */
    public final Object invokeSuspend(Object obj) {
        ?? Equals;
        jo7 jo7Var;
        ?? r10;
        ?? r0;
        Long lValueOf;
        String string;
        String string2;
        String string3;
        Long lValueOf2;
        Long l;
        String string4;
        String str;
        String string5;
        String str2;
        String str3;
        JSONArray jSONArray;
        ArrayList arrayList;
        switch (this.x) {
            case 0:
                tn2.C(obj);
                i68 i68Var = (i68) ((wu0) this.z).getAppContext().c.getValue();
                long j = this.y;
                synchronized (i68Var) {
                    if (i68Var.a != null) {
                        su0.a.b(ix3.C, "⚠️ JSI interop was already installed", null);
                    } else {
                        Trace.beginSection(xq7.V("[ExpoModulesCore] ".concat(i68Var + ".install on runtime " + j)));
                        try {
                            new WorkletNativeRuntime(j);
                            JSIContext jSIContextA = new WorkletRuntimeInstaller(i68Var).a(j);
                            jSIContextA.getClass();
                            i68Var.a = jSIContextA;
                            i68Var.d().installModuleClasses();
                            su0.a.b(ix3.B, "✅ JSI interop was installed", null);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                tn2.C(obj);
                return ((FileSystemFileHandle) this.z).E0(this.y);
            default:
                String str4 = "stacktrace";
                String str5 = "assetId";
                tn2.C(obj);
                g35 g35Var = new g35((File) this.z);
                long jMax = Long.max(new Date(new Date().getTime() - this.y).getTime(), new Date().getTime() - 86400000);
                Iterable iterableC = 0 == g35Var.b() ? dr1.x : g35Var.c();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : iterableC) {
                    if (g36.e(jMax, (String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                ?? r1 = str4;
                ?? r3 = str5;
                while (it.hasNext()) {
                    String str6 = (String) it.next();
                    Iterator it2 = it;
                    ArrayList arrayList4 = arrayList3;
                    ?? r2 = Long.class;
                    ?? r19 = r1;
                    str6.getClass();
                    ?? r20 = r3;
                    try {
                        ?? jSONObject = new JSONObject(str6);
                        Equals = r2.equals(String.class);
                        try {
                            if (Equals != 0) {
                                Object string6 = jSONObject.getString("timestamp");
                                if (string6 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                                lValueOf = (Long) string6;
                            } else if (r2.equals(Double.class)) {
                                lValueOf = (Long) Double.valueOf(jSONObject.getDouble("timestamp"));
                            } else if (r2.equals(Integer.class)) {
                                lValueOf = (Long) Integer.valueOf(jSONObject.getInt("timestamp"));
                            } else if (r2.equals(r2)) {
                                lValueOf = Long.valueOf(jSONObject.getLong("timestamp"));
                            } else if (r2.equals(Boolean.class)) {
                                lValueOf = (Long) Boolean.valueOf(jSONObject.getBoolean("timestamp"));
                            } else if (r2.equals(JSONArray.class)) {
                                Object jSONArray2 = jSONObject.getJSONArray("timestamp");
                                if (jSONArray2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                                lValueOf = (Long) jSONArray2;
                            } else if (r2.equals(JSONObject.class)) {
                                Object jSONObject2 = jSONObject.getJSONObject("timestamp");
                                if (jSONObject2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                                lValueOf = (Long) jSONObject2;
                            } else {
                                Object obj3 = jSONObject.get("timestamp");
                                if (obj3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                }
                                lValueOf = (Long) obj3;
                            }
                            long jLongValue = lValueOf.longValue();
                            if (String.class.equals(String.class)) {
                                string = jSONObject.getString("message");
                                if (string == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (String.class.equals(Double.class)) {
                                string = (String) Double.valueOf(jSONObject.getDouble("message"));
                            } else if (String.class.equals(Integer.class)) {
                                string = (String) Integer.valueOf(jSONObject.getInt("message"));
                            } else if (String.class.equals(r2)) {
                                string = (String) Long.valueOf(jSONObject.getLong("message"));
                            } else if (String.class.equals(Boolean.class)) {
                                string = (String) Boolean.valueOf(jSONObject.getBoolean("message"));
                            } else if (String.class.equals(JSONArray.class)) {
                                Object jSONArray3 = jSONObject.getJSONArray("message");
                                if (jSONArray3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) jSONArray3;
                            } else if (String.class.equals(JSONObject.class)) {
                                Object jSONObject3 = jSONObject.getJSONObject("message");
                                if (jSONObject3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) jSONObject3;
                            } else {
                                Object obj4 = jSONObject.get("message");
                                if (obj4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string = (String) obj4;
                            }
                            String str7 = string;
                            if (String.class.equals(String.class)) {
                                string2 = jSONObject.getString("code");
                                if (string2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (String.class.equals(Double.class)) {
                                string2 = (String) Double.valueOf(jSONObject.getDouble("code"));
                            } else if (String.class.equals(Integer.class)) {
                                string2 = (String) Integer.valueOf(jSONObject.getInt("code"));
                            } else if (String.class.equals(r2)) {
                                string2 = (String) Long.valueOf(jSONObject.getLong("code"));
                            } else if (String.class.equals(Boolean.class)) {
                                string2 = (String) Boolean.valueOf(jSONObject.getBoolean("code"));
                            } else if (String.class.equals(JSONArray.class)) {
                                Object jSONArray4 = jSONObject.getJSONArray("code");
                                if (jSONArray4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) jSONArray4;
                            } else if (String.class.equals(JSONObject.class)) {
                                Object jSONObject4 = jSONObject.getJSONObject("code");
                                if (jSONObject4 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) jSONObject4;
                            } else {
                                Object obj5 = jSONObject.get("code");
                                if (obj5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string2 = (String) obj5;
                            }
                            String str8 = string2;
                            if (String.class.equals(String.class)) {
                                string3 = jSONObject.getString("level");
                                if (string3 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else if (String.class.equals(Double.class)) {
                                string3 = (String) Double.valueOf(jSONObject.getDouble("level"));
                            } else if (String.class.equals(Integer.class)) {
                                string3 = (String) Integer.valueOf(jSONObject.getInt("level"));
                            } else if (String.class.equals(r2)) {
                                string3 = (String) Long.valueOf(jSONObject.getLong("level"));
                            } else if (String.class.equals(Boolean.class)) {
                                string3 = (String) Boolean.valueOf(jSONObject.getBoolean("level"));
                            } else if (String.class.equals(JSONArray.class)) {
                                Object jSONArray5 = jSONObject.getJSONArray("level");
                                if (jSONArray5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) jSONArray5;
                            } else if (String.class.equals(JSONObject.class)) {
                                Object jSONObject5 = jSONObject.getJSONObject("level");
                                if (jSONObject5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) jSONObject5;
                            } else {
                                Object obj6 = jSONObject.get("level");
                                if (obj6 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                string3 = (String) obj6;
                            }
                            String str9 = string3;
                            try {
                                if (jSONObject.has("duration")) {
                                    if (r2.equals(String.class)) {
                                        Object string7 = jSONObject.getString("duration");
                                        if (string7 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                        }
                                        lValueOf2 = (Long) string7;
                                    } else if (r2.equals(Double.class)) {
                                        lValueOf2 = (Long) Double.valueOf(jSONObject.getDouble("duration"));
                                    } else if (r2.equals(Integer.class)) {
                                        lValueOf2 = (Long) Integer.valueOf(jSONObject.getInt("duration"));
                                    } else if (r2.equals(r2)) {
                                        lValueOf2 = Long.valueOf(jSONObject.getLong("duration"));
                                    } else if (r2.equals(Boolean.class)) {
                                        lValueOf2 = (Long) Boolean.valueOf(jSONObject.getBoolean("duration"));
                                    } else if (r2.equals(JSONArray.class)) {
                                        Object jSONArray6 = jSONObject.getJSONArray("duration");
                                        if (jSONArray6 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                        }
                                        lValueOf2 = (Long) jSONArray6;
                                    } else if (r2.equals(JSONObject.class)) {
                                        Object jSONObject6 = jSONObject.getJSONObject("duration");
                                        if (jSONObject6 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                        }
                                        lValueOf2 = (Long) jSONObject6;
                                    } else {
                                        Object obj7 = jSONObject.get("duration");
                                        if (obj7 == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                        }
                                        lValueOf2 = (Long) obj7;
                                    }
                                    l = lValueOf2;
                                } else {
                                    l = null;
                                }
                                Equals = jSONObject.has("updateId");
                                try {
                                    if (Equals == 0) {
                                        str = null;
                                    } else {
                                        if (String.class.equals(String.class)) {
                                            string4 = jSONObject.getString("updateId");
                                            if (string4 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else if (String.class.equals(Double.class)) {
                                            string4 = (String) Double.valueOf(jSONObject.getDouble("updateId"));
                                        } else if (String.class.equals(Integer.class)) {
                                            string4 = (String) Integer.valueOf(jSONObject.getInt("updateId"));
                                        } else if (String.class.equals(r2)) {
                                            string4 = (String) Long.valueOf(jSONObject.getLong("updateId"));
                                        } else if (String.class.equals(Boolean.class)) {
                                            string4 = (String) Boolean.valueOf(jSONObject.getBoolean("updateId"));
                                        } else if (String.class.equals(JSONArray.class)) {
                                            Object jSONArray7 = jSONObject.getJSONArray("updateId");
                                            if (jSONArray7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONArray7;
                                        } else if (String.class.equals(JSONObject.class)) {
                                            Object jSONObject7 = jSONObject.getJSONObject("updateId");
                                            if (jSONObject7 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) jSONObject7;
                                        } else {
                                            Object obj8 = jSONObject.get("updateId");
                                            if (obj8 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                            }
                                            string4 = (String) obj8;
                                        }
                                        str = string4;
                                    }
                                    Equals = r20;
                                    try {
                                        if (jSONObject.has(Equals)) {
                                            if (String.class.equals(String.class)) {
                                                string5 = jSONObject.getString(Equals);
                                                if (string5 == null) {
                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                }
                                            } else {
                                                if (String.class.equals(Double.class)) {
                                                    str2 = (String) Double.valueOf(jSONObject.getDouble(Equals));
                                                } else if (String.class.equals(Integer.class)) {
                                                    str2 = (String) Integer.valueOf(jSONObject.getInt(Equals));
                                                } else if (String.class.equals(r2)) {
                                                    str2 = (String) Long.valueOf(jSONObject.getLong(Equals));
                                                } else if (String.class.equals(Boolean.class)) {
                                                    str2 = (String) Boolean.valueOf(jSONObject.getBoolean(Equals));
                                                } else if (String.class.equals(JSONArray.class)) {
                                                    Object jSONArray8 = jSONObject.getJSONArray(Equals);
                                                    if (jSONArray8 == null) {
                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                    }
                                                    string5 = (String) jSONArray8;
                                                } else if (String.class.equals(JSONObject.class)) {
                                                    Object jSONObject8 = jSONObject.getJSONObject(Equals);
                                                    if (jSONObject8 == null) {
                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                    }
                                                    string5 = (String) jSONObject8;
                                                } else {
                                                    Object obj9 = jSONObject.get(Equals);
                                                    if (obj9 == null) {
                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                    }
                                                    string5 = (String) obj9;
                                                }
                                                str3 = str2;
                                            }
                                            str2 = string5;
                                            str3 = str2;
                                        } else {
                                            str3 = null;
                                        }
                                        if (!jSONObject.has(r19)) {
                                            jSONArray = null;
                                        } else if (JSONArray.class.equals(String.class)) {
                                            Object string8 = jSONObject.getString(r19);
                                            if (string8 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) string8;
                                        } else if (JSONArray.class.equals(Double.class)) {
                                            jSONArray = (JSONArray) Double.valueOf(jSONObject.getDouble(r19));
                                        } else if (JSONArray.class.equals(Integer.class)) {
                                            jSONArray = (JSONArray) Integer.valueOf(jSONObject.getInt(r19));
                                        } else if (JSONArray.class.equals(r2)) {
                                            jSONArray = (JSONArray) Long.valueOf(jSONObject.getLong(r19));
                                        } else if (JSONArray.class.equals(Boolean.class)) {
                                            jSONArray = (JSONArray) Boolean.valueOf(jSONObject.getBoolean(r19));
                                        } else if (JSONArray.class.equals(JSONArray.class)) {
                                            jSONArray = jSONObject.getJSONArray(r19);
                                            if (jSONArray == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                        } else if (JSONArray.class.equals(JSONObject.class)) {
                                            Object jSONObject9 = jSONObject.getJSONObject(r19);
                                            if (jSONObject9 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) jSONObject9;
                                        } else {
                                            Object obj10 = jSONObject.get(r19);
                                            if (obj10 == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                                            }
                                            jSONArray = (JSONArray) obj10;
                                        }
                                        if (jSONArray != null) {
                                            int length = jSONArray.length();
                                            ArrayList arrayList5 = new ArrayList(length);
                                            for (int i = 0; i < length; i++) {
                                                arrayList5.add(jSONArray.getString(i));
                                            }
                                            arrayList = arrayList5;
                                        } else {
                                            arrayList = null;
                                        }
                                        r0 = r19;
                                        jo7Var = new jo7(jLongValue, str7, str8, str9, l, str, str3, arrayList);
                                        r10 = Equals;
                                    } catch (Exception unused) {
                                        r2 = r19;
                                        jo7Var = null;
                                        r0 = r2;
                                        r10 = Equals;
                                    }
                                } catch (Exception unused2) {
                                    r2 = "null cannot be cast to non-null type kotlin.Long";
                                    jo7Var = null;
                                    r0 = r2;
                                    r10 = Equals;
                                }
                            } catch (Exception unused3) {
                                Equals = r20;
                            }
                        } catch (Exception unused4) {
                        }
                    } catch (Exception unused5) {
                        r2 = r19;
                        Equals = r20;
                    }
                    if (jo7Var != null) {
                        arrayList4.add(jo7Var);
                    }
                    it = it2;
                    r1 = r0;
                    arrayList3 = arrayList4;
                    r3 = r10;
                }
                ArrayList<jo7> arrayList6 = arrayList3;
                ?? r4 = r1;
                ?? r11 = r3;
                ArrayList arrayList7 = new ArrayList(il0.j0(arrayList6, 10));
                for (jo7 jo7Var2 : arrayList6) {
                    ?? bundle = new Bundle();
                    bundle.putLong("timestamp", jo7Var2.a);
                    bundle.putString("message", jo7Var2.b);
                    bundle.putString("code", jo7Var2.c);
                    bundle.putString("level", jo7Var2.d);
                    String str10 = jo7Var2.f;
                    if (str10 != null) {
                        bundle.putString("updateId", str10);
                    }
                    String str11 = jo7Var2.g;
                    if (str11 != null) {
                        bundle.putString(r11, str11);
                    }
                    List list = jo7Var2.h;
                    if (list != null) {
                        bundle.putStringArray(r4, (String[]) list.toArray(new String[0]));
                    }
                    arrayList7.add(bundle);
                }
                return arrayList7;
        }
    }
}
