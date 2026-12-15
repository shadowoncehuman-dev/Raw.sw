package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zd5 extends rb {
    public final pj4 e;
    public final LinkedHashMap g;
    public UIManager i;
    public int f = -1;
    public final JavaOnlyMap h = new JavaOnlyMap();

    public zd5(ReadableMap readableMap, pj4 pj4Var) {
        this.e = pj4Var;
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        this.g = new LinkedHashMap();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.g.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
    }

    public final String c() {
        StringBuilder sbN = dr0.n(((rb) this).d, "PropsAnimatedNode[", this.f, "] connectedViewTag: ", " propNodeMapping: ");
        sbN.append(this.g);
        sbN.append(" propMap: ");
        sbN.append(this.h);
        return sbN.toString();
    }

    public final void e() {
        double dF;
        if (this.f == -1) {
            return;
        }
        Iterator it = this.g.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            JavaOnlyMap javaOnlyMap = this.h;
            if (!zHasNext) {
                UIManager uIManager = this.i;
                if (uIManager != null) {
                    uIManager.synchronouslyUpdateViewOnUIThread(this.f, javaOnlyMap);
                    return;
                }
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            rb rbVarI = this.e.i(((Number) entry.getValue()).intValue());
            if (rbVarI != null) {
                if (rbVarI instanceof d27) {
                    d27 d27Var = (d27) rbVarI;
                    javaOnlyMap.getClass();
                    Object it2 = ((l14) d27Var.f.entrySet()).iterator();
                    while (((j14) it2).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((h14) it2).next();
                        String str2 = (String) entry2.getKey();
                        rb rbVarI2 = d27Var.e.i(((Number) entry2.getValue()).intValue());
                        if (rbVarI2 == null) {
                            p70.s("Mapped style node does not exist");
                            return;
                        }
                        if (rbVarI2 instanceof ie7) {
                            ie7 ie7Var = (ie7) rbVarI2;
                            List list = ie7Var.f;
                            int size = list.size();
                            ArrayList arrayList = new ArrayList(size);
                            for (int i = 0; i < size; i++) {
                                he7 he7Var = (he7) list.get(i);
                                if (he7Var instanceof fe7) {
                                    rb rbVarI3 = ie7Var.e.i(((fe7) he7Var).b);
                                    if (rbVarI3 == null) {
                                        p70.s("Mapped style node does not exist");
                                        return;
                                    } else {
                                        if (!(rbVarI3 instanceof mr7)) {
                                            p70.s(pa3.i("Unsupported type of node used as a transform child node ", rbVarI3.getClass()));
                                            return;
                                        }
                                        dF = ((mr7) rbVarI3).f();
                                    }
                                } else {
                                    he7Var.getClass();
                                    dF = ((ge7) he7Var).b;
                                }
                                arrayList.add(JavaOnlyMap.Companion.of(new Object[]{he7Var.a, Double.valueOf(dF)}));
                            }
                            javaOnlyMap.putArray("transform", JavaOnlyArray.Companion.from(arrayList));
                        } else if (rbVarI2 instanceof mr7) {
                            mr7 mr7Var = (mr7) rbVarI2;
                            Object objE = mr7Var.e();
                            if (objE instanceof Integer) {
                                javaOnlyMap.putInt(str2, ((Number) objE).intValue());
                            } else if (objE instanceof String) {
                                javaOnlyMap.putString(str2, (String) objE);
                            } else {
                                javaOnlyMap.putDouble(str2, mr7Var.f());
                            }
                        } else if (rbVarI2 instanceof ol0) {
                            javaOnlyMap.putInt(str2, ((ol0) rbVarI2).e());
                        } else {
                            if (!(rbVarI2 instanceof nu4)) {
                                p70.s(pa3.i("Unsupported type of node used in property node ", rbVarI2.getClass()));
                                return;
                            }
                            ((nu4) rbVarI2).e(str2, javaOnlyMap);
                        }
                    }
                } else if (rbVarI instanceof mr7) {
                    mr7 mr7Var2 = (mr7) rbVarI;
                    Object objE2 = mr7Var2.e();
                    if (objE2 instanceof Integer) {
                        javaOnlyMap.putInt(str, ((Number) objE2).intValue());
                    } else if (objE2 instanceof String) {
                        javaOnlyMap.putString(str, (String) objE2);
                    } else {
                        javaOnlyMap.putDouble(str, mr7Var2.f());
                    }
                } else if (rbVarI instanceof ol0) {
                    javaOnlyMap.putInt(str, ((ol0) rbVarI).e());
                } else {
                    if (!(rbVarI instanceof nu4)) {
                        p70.s(pa3.i("Unsupported type of node used in property node ", rbVarI.getClass()));
                        return;
                    }
                    ((nu4) rbVarI).e(str, javaOnlyMap);
                }
            }
        }
    }
}
