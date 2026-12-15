package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d27 extends rb {
    public final pj4 e;
    public final k14 f;

    public d27(ReadableMap readableMap, pj4 pj4Var) {
        this.e = pj4Var;
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        k14 k14Var = new k14();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            k14Var.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.f = k14Var.b();
    }

    @Override // defpackage.rb
    public final String c() {
        return "StyleAnimatedNode[" + this.d + "] mPropMapping: " + this.f;
    }
}
