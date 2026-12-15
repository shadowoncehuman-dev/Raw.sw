package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z82 implements ReadableMap {
    public final ReadableMap x;
    public final ArrayList y;
    public final x82 z;

    public z82(ReadableMap readableMap, ArrayList arrayList) {
        readableMap.getClass();
        this.x = readableMap;
        this.y = arrayList;
        this.z = new x82(readableMap.getEntryIterator(), new y82(this, 1));
    }

    public final ReadableArray getArray(String str) {
        str.getClass();
        return this.x.getArray(str);
    }

    public final boolean getBoolean(String str) {
        str.getClass();
        return this.x.getBoolean(str);
    }

    public final double getDouble(String str) {
        str.getClass();
        return this.x.getDouble(str);
    }

    public final Dynamic getDynamic(String str) {
        str.getClass();
        return this.x.getDynamic(str);
    }

    public final Iterator getEntryIterator() {
        return this.z;
    }

    public final int getInt(String str) {
        str.getClass();
        return this.x.getInt(str);
    }

    public final long getLong(String str) {
        str.getClass();
        return this.x.getLong(str);
    }

    public final ReadableMap getMap(String str) {
        str.getClass();
        return this.x.getMap(str);
    }

    public final String getString(String str) {
        str.getClass();
        return this.x.getString(str);
    }

    public final ReadableType getType(String str) {
        str.getClass();
        return this.x.getType(str);
    }

    public final boolean hasKey(String str) {
        str.getClass();
        return this.x.hasKey(str);
    }

    public final boolean isNull(String str) {
        str.getClass();
        return this.x.isNull(str);
    }

    public final ReadableMapKeySetIterator keySetIterator() {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.x.keySetIterator();
        y82 y82Var = new y82(this, 0);
        readableMapKeySetIteratorKeySetIterator.getClass();
        n21 n21Var = new n21();
        n21Var.x = readableMapKeySetIteratorKeySetIterator;
        n21Var.y = y82Var;
        n21Var.t();
        return n21Var;
    }

    public final HashMap toHashMap() {
        return this.x.toHashMap();
    }
}
