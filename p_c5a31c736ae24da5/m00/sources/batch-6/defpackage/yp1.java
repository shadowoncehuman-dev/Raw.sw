package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yp1 extends ko8 {
    public String h1() throws JSONException {
        JSONObject jSONObject = (JSONObject) ((ko8) this).y;
        if (String.class.equals(String.class)) {
            String string = jSONObject.getString("createdAt");
            if (string != null) {
                return string;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(Double.class)) {
            return (String) Double.valueOf(jSONObject.getDouble("createdAt"));
        }
        if (String.class.equals(Integer.class)) {
            return (String) Integer.valueOf(jSONObject.getInt("createdAt"));
        }
        if (String.class.equals(Long.class)) {
            return (String) Long.valueOf(jSONObject.getLong("createdAt"));
        }
        if (String.class.equals(Boolean.class)) {
            return (String) Boolean.valueOf(jSONObject.getBoolean("createdAt"));
        }
        if (String.class.equals(JSONArray.class)) {
            Object jSONArray = jSONObject.getJSONArray("createdAt");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(JSONObject.class)) {
            Object jSONObject2 = jSONObject.getJSONObject("createdAt");
            if (jSONObject2 != null) {
                return (String) jSONObject2;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        Object obj = jSONObject.get("createdAt");
        if (obj != null) {
            return (String) obj;
        }
        of7.p("null cannot be cast to non-null type kotlin.String");
        return null;
    }

    public String i1() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectJ1 = j1();
        if (jSONObjectJ1 != null) {
            if (!jSONObjectJ1.has("eas")) {
                jSONObject = null;
            } else if (JSONObject.class.equals(String.class)) {
                Object string = jSONObjectJ1.getString("eas");
                if (string == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject = (JSONObject) string;
            } else if (JSONObject.class.equals(Double.class)) {
                jSONObject = (JSONObject) Double.valueOf(jSONObjectJ1.getDouble("eas"));
            } else if (JSONObject.class.equals(Integer.class)) {
                jSONObject = (JSONObject) Integer.valueOf(jSONObjectJ1.getInt("eas"));
            } else if (JSONObject.class.equals(Long.class)) {
                jSONObject = (JSONObject) Long.valueOf(jSONObjectJ1.getLong("eas"));
            } else if (JSONObject.class.equals(Boolean.class)) {
                jSONObject = (JSONObject) Boolean.valueOf(jSONObjectJ1.getBoolean("eas"));
            } else if (JSONObject.class.equals(JSONArray.class)) {
                Object jSONArray = jSONObjectJ1.getJSONArray("eas");
                if (jSONArray == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject = (JSONObject) jSONArray;
            } else if (JSONObject.class.equals(JSONObject.class)) {
                jSONObject = jSONObjectJ1.getJSONObject("eas");
                if (jSONObject == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
            } else {
                Object obj = jSONObjectJ1.get("eas");
                if (obj != null) {
                    jSONObject = (JSONObject) obj;
                } else {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                }
            }
            if (jSONObject != null && jSONObject.has("projectId")) {
                if (String.class.equals(String.class)) {
                    String string2 = jSONObject.getString("projectId");
                    if (string2 != null) {
                        return string2;
                    }
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                if (String.class.equals(Double.class)) {
                    return (String) Double.valueOf(jSONObject.getDouble("projectId"));
                }
                if (String.class.equals(Integer.class)) {
                    return (String) Integer.valueOf(jSONObject.getInt("projectId"));
                }
                if (String.class.equals(Long.class)) {
                    return (String) Long.valueOf(jSONObject.getLong("projectId"));
                }
                if (String.class.equals(Boolean.class)) {
                    return (String) Boolean.valueOf(jSONObject.getBoolean("projectId"));
                }
                if (String.class.equals(JSONArray.class)) {
                    Object jSONArray2 = jSONObject.getJSONArray("projectId");
                    if (jSONArray2 != null) {
                        return (String) jSONArray2;
                    }
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                if (String.class.equals(JSONObject.class)) {
                    Object jSONObject2 = jSONObject.getJSONObject("projectId");
                    if (jSONObject2 != null) {
                        return (String) jSONObject2;
                    }
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                Object obj2 = jSONObject.get("projectId");
                if (obj2 != null) {
                    return (String) obj2;
                }
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
        }
        return null;
    }

    public JSONObject j1() throws JSONException {
        JSONObject jSONObject = (JSONObject) ((ko8) this).y;
        if (!jSONObject.has("extra")) {
            return null;
        }
        if (JSONObject.class.equals(String.class)) {
            Object string = jSONObject.getString("extra");
            if (string != null) {
                return (JSONObject) string;
            }
            of7.p("null cannot be cast to non-null type org.json.JSONObject");
            return null;
        }
        if (JSONObject.class.equals(Double.class)) {
            return (JSONObject) Double.valueOf(jSONObject.getDouble("extra"));
        }
        if (JSONObject.class.equals(Integer.class)) {
            return (JSONObject) Integer.valueOf(jSONObject.getInt("extra"));
        }
        if (JSONObject.class.equals(Long.class)) {
            return (JSONObject) Long.valueOf(jSONObject.getLong("extra"));
        }
        if (JSONObject.class.equals(Boolean.class)) {
            return (JSONObject) Boolean.valueOf(jSONObject.getBoolean("extra"));
        }
        if (JSONObject.class.equals(JSONArray.class)) {
            Object jSONArray = jSONObject.getJSONArray("extra");
            if (jSONArray != null) {
                return (JSONObject) jSONArray;
            }
            of7.p("null cannot be cast to non-null type org.json.JSONObject");
            return null;
        }
        if (JSONObject.class.equals(JSONObject.class)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            of7.p("null cannot be cast to non-null type org.json.JSONObject");
            return null;
        }
        Object obj = jSONObject.get("extra");
        if (obj != null) {
            return (JSONObject) obj;
        }
        of7.p("null cannot be cast to non-null type org.json.JSONObject");
        return null;
    }

    public String k1() throws JSONException {
        JSONObject jSONObject = (JSONObject) ((ko8) this).y;
        if (String.class.equals(String.class)) {
            String string = jSONObject.getString("id");
            if (string != null) {
                return string;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(Double.class)) {
            return (String) Double.valueOf(jSONObject.getDouble("id"));
        }
        if (String.class.equals(Integer.class)) {
            return (String) Integer.valueOf(jSONObject.getInt("id"));
        }
        if (String.class.equals(Long.class)) {
            return (String) Long.valueOf(jSONObject.getLong("id"));
        }
        if (String.class.equals(Boolean.class)) {
            return (String) Boolean.valueOf(jSONObject.getBoolean("id"));
        }
        if (String.class.equals(JSONArray.class)) {
            Object jSONArray = jSONObject.getJSONArray("id");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(JSONObject.class)) {
            Object jSONObject2 = jSONObject.getJSONObject("id");
            if (jSONObject2 != null) {
                return (String) jSONObject2;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        Object obj = jSONObject.get("id");
        if (obj != null) {
            return (String) obj;
        }
        of7.p("null cannot be cast to non-null type kotlin.String");
        return null;
    }

    public String l1() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = (JSONObject) ((ko8) this).y;
        if (JSONObject.class.equals(String.class)) {
            Object string = jSONObject2.getString("extra");
            if (string == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) string;
        } else if (JSONObject.class.equals(Double.class)) {
            jSONObject = (JSONObject) Double.valueOf(jSONObject2.getDouble("extra"));
        } else if (JSONObject.class.equals(Integer.class)) {
            jSONObject = (JSONObject) Integer.valueOf(jSONObject2.getInt("extra"));
        } else if (JSONObject.class.equals(Long.class)) {
            jSONObject = (JSONObject) Long.valueOf(jSONObject2.getLong("extra"));
        } else if (JSONObject.class.equals(Boolean.class)) {
            jSONObject = (JSONObject) Boolean.valueOf(jSONObject2.getBoolean("extra"));
        } else if (JSONObject.class.equals(JSONArray.class)) {
            Object jSONArray = jSONObject2.getJSONArray("extra");
            if (jSONArray == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) jSONArray;
        } else if (JSONObject.class.equals(JSONObject.class)) {
            jSONObject = jSONObject2.getJSONObject("extra");
            if (jSONObject == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
        } else {
            Object obj = jSONObject2.get("extra");
            if (obj == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) obj;
        }
        if (String.class.equals(String.class)) {
            String string2 = jSONObject.getString("scopeKey");
            if (string2 != null) {
                return string2;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(Double.class)) {
            return (String) Double.valueOf(jSONObject.getDouble("scopeKey"));
        }
        if (String.class.equals(Integer.class)) {
            return (String) Integer.valueOf(jSONObject.getInt("scopeKey"));
        }
        if (String.class.equals(Long.class)) {
            return (String) Long.valueOf(jSONObject.getLong("scopeKey"));
        }
        if (String.class.equals(Boolean.class)) {
            return (String) Boolean.valueOf(jSONObject.getBoolean("scopeKey"));
        }
        if (String.class.equals(JSONArray.class)) {
            Object jSONArray2 = jSONObject.getJSONArray("scopeKey");
            if (jSONArray2 != null) {
                return (String) jSONArray2;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        if (String.class.equals(JSONObject.class)) {
            Object jSONObject3 = jSONObject.getJSONObject("scopeKey");
            if (jSONObject3 != null) {
                return (String) jSONObject3;
            }
            of7.p("null cannot be cast to non-null type kotlin.String");
            return null;
        }
        Object obj2 = jSONObject.get("scopeKey");
        if (obj2 != null) {
            return (String) obj2;
        }
        of7.p("null cannot be cast to non-null type kotlin.String");
        return null;
    }
}
