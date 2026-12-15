package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@xj6
public final class ge3 extends md3 implements Map<String, md3>, ni3 {
    public static final fe3 Companion = new fe3();
    public final Map x;

    public ge3(Map map) {
        map.getClass();
        this.x = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 compute(String str, BiFunction<? super String, ? super md3, ? extends md3> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 computeIfAbsent(String str, Function<? super String, ? extends md3> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 computeIfPresent(String str, BiFunction<? super String, ? super md3, ? extends md3> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.x.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof md3)) {
            return false;
        }
        return this.x.containsValue((md3) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, md3>> entrySet() {
        return this.x.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return t73.d(this.x, obj);
    }

    @Override // java.util.Map
    public final md3 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (md3) this.x.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.x.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.x.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.x.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 merge(String str, md3 md3Var, BiFunction<? super md3, ? super md3, ? extends md3> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 put(String str, md3 md3Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends md3> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 putIfAbsent(String str, md3 md3Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final md3 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ md3 replace(String str, md3 md3Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super md3, ? extends md3> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.x.size();
    }

    public final String toString() {
        return gl0.H0(this.x.entrySet(), ",", "{", "}", new w53(7), 24);
    }

    @Override // java.util.Map
    public final Collection<md3> values() {
        return this.x.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, md3 md3Var, md3 md3Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
