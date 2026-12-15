package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nu4 extends rb {
    public final pj4 e;
    public final JavaOnlyMap f;

    public nu4(ReadableMap readableMap, pj4 pj4Var) {
        this.e = pj4Var;
        this.f = JavaOnlyMap.Companion.deepClone(readableMap);
    }

    public final String c() {
        return "ObjectAnimatedNode[" + ((rb) this).d + "]: mConfig: " + this.f;
    }

    public final void e(String str, JavaOnlyMap javaOnlyMap) {
        str.getClass();
        javaOnlyMap.getClass();
        JavaOnlyMap javaOnlyMap2 = this.f;
        ReadableType type = javaOnlyMap2.getType("value");
        if (type == ReadableType.Map) {
            javaOnlyMap.putMap(str, g(javaOnlyMap2.getMap("value")));
        } else if (type == ReadableType.Array) {
            javaOnlyMap.putArray(str, f(javaOnlyMap2.getArray("value")));
        } else {
            p70.s("Invalid value type for ObjectAnimatedNode");
        }
    }

    public final JavaOnlyArray f(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            switch (mu4.a[readableArray.getType(i).ordinal()]) {
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i));
                    break;
                case 4:
                    javaOnlyArray.pushString(readableArray.getString(i));
                    break;
                case 5:
                    ReadableMap map = readableArray.getMap(i);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        rb rbVarI = this.e.i(map.getInt("nodeTag"));
                        if (rbVarI == null) {
                            p70.s("Mapped value node does not exist");
                            return null;
                        }
                        if (rbVarI instanceof mr7) {
                            mr7 mr7Var = (mr7) rbVarI;
                            Object objE = mr7Var.e();
                            if (objE instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) objE).intValue());
                            } else if (objE instanceof String) {
                                javaOnlyArray.pushString((String) objE);
                            } else {
                                javaOnlyArray.pushDouble(mr7Var.f());
                            }
                        } else if (rbVarI instanceof ol0) {
                            javaOnlyArray.pushInt(((ol0) rbVarI).e());
                        }
                    } else {
                        javaOnlyArray.pushMap(g(readableArray.getMap(i)));
                    }
                    break;
                case 6:
                    javaOnlyArray.pushArray(f(readableArray.getArray(i)));
                    break;
                default:
                    c82.b();
                    return null;
            }
        }
        return javaOnlyArray;
    }

    public final JavaOnlyMap g(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (mu4.a[readableMap.getType(strNextKey).ordinal()]) {
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    ReadableMap map = readableMap.getMap(strNextKey);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        rb rbVarI = this.e.i(map.getInt("nodeTag"));
                        if (rbVarI == null) {
                            p70.s("Mapped value node does not exist");
                            return null;
                        }
                        if (rbVarI instanceof mr7) {
                            mr7 mr7Var = (mr7) rbVarI;
                            Object objE = mr7Var.e();
                            if (objE instanceof Integer) {
                                javaOnlyMap.putInt(strNextKey, ((Number) objE).intValue());
                            } else if (!(objE instanceof String)) {
                                javaOnlyMap.putDouble(strNextKey, mr7Var.f());
                            } else {
                                javaOnlyMap.putString(strNextKey, (String) objE);
                            }
                        } else if (rbVarI instanceof ol0) {
                            javaOnlyMap.putInt(strNextKey, ((ol0) rbVarI).e());
                        }
                    } else {
                        javaOnlyMap.putMap(strNextKey, g(map));
                    }
                    break;
                case 6:
                    javaOnlyMap.putArray(strNextKey, f(readableMap.getArray(strNextKey)));
                    break;
                default:
                    c82.b();
                    return null;
            }
        }
        return javaOnlyMap;
    }
}
