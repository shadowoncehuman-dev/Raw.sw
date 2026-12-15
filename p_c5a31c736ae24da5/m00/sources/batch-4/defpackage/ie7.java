package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ie7 extends rb {
    public final pj4 e;
    public final List f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [ge7, he7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [fe7, he7, java.lang.Object] */
    public ie7(ReadableMap readableMap, pj4 pj4Var) {
        List list;
        ?? ge7Var;
        this.e = pj4Var;
        ReadableArray array = readableMap.getArray("transforms");
        if (array == null) {
            list = dr1.x;
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                ReadableMap map = array.getMap(i);
                if (map == null) {
                    a66.m("Required value was null.");
                    throw null;
                }
                String string = map.getString("property");
                if (t73.d(map.getString("type"), "animated")) {
                    ge7Var = new fe7();
                    ((he7) ge7Var).a = string;
                    ((fe7) ge7Var).b = map.getInt("nodeTag");
                } else {
                    ge7Var = new ge7();
                    ((he7) ge7Var).a = string;
                    ((ge7) ge7Var).b = map.getDouble("value");
                }
                arrayList.add(ge7Var);
            }
            list = arrayList;
        }
        this.f = list;
    }

    public final String c() {
        return "TransformAnimatedNode[" + ((rb) this).d + "]: transformConfigs: " + this.f;
    }
}
