package defpackage;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t05 implements Map {
    public static final t05 y = new t05(Collections.EMPTY_MAP);
    public final Map x;

    public t05(Map map) {
        u05 e51Var;
        u05 l80Var;
        Objects.requireNonNull(map, "Map must not be null");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            vj8.c(str);
            Object value = entry.getValue();
            if (value instanceof y83) {
                l80Var = (y83) value;
            } else {
                boolean z = value instanceof Integer;
                t05 t05Var = y;
                if (z) {
                    e51Var = new p63(((Integer) value).longValue(), t05Var);
                } else if (value instanceof Long) {
                    e51Var = new p63(((Long) value).longValue(), t05Var);
                } else if (value instanceof String) {
                    l80Var = c17.b((String) value);
                } else if (value instanceof Boolean) {
                    l80Var = ((Boolean) value).booleanValue() ? m30.z : m30.A;
                } else if (value instanceof byte[]) {
                    l80Var = new l80((byte[]) value, t05Var);
                } else {
                    if (!(value instanceof BigDecimal)) {
                        q80.f(bv0.n("Can't map value for parameter '", str, "': "), value.getClass());
                        throw null;
                    }
                    e51Var = new e51(((BigDecimal) value).multiply(e51.z).longValue(), t05Var);
                }
                l80Var = e51Var;
            }
            if (!l80Var.a().x.isEmpty()) {
                p70.s(dr0.j("Parameter value for '", str, "' must be bare item (no parameters)"));
                throw null;
            }
            linkedHashMap.put((String) entry.getKey(), l80Var);
        }
        this.x = Collections.unmodifiableMap(linkedHashMap);
    }

    public final void a(StringBuilder sb) {
        for (Map.Entry entry : this.x.entrySet()) {
            sb.append(';');
            sb.append((String) entry.getKey());
            if (!((y83) entry.getValue()).get().equals(Boolean.TRUE)) {
                sb.append('=');
                ((y83) entry.getValue()).l(sb);
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        this.x.clear();
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        return (y83) this.x.compute((String) obj, biFunction);
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        return (y83) this.x.computeIfAbsent((String) obj, function);
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        return (y83) this.x.computeIfPresent((String) obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.x.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.x.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.x.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.x.equals(obj);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        this.x.forEach(biConsumer);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return (y83) this.x.get(obj);
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        return (y83) this.x.getOrDefault(obj, (y83) obj2);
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
    public final Set keySet() {
        return this.x.keySet();
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return (y83) this.x.merge((String) obj, (y83) obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return (y83) this.x.put((String) obj, (y83) obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.x.putAll(map);
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        return (y83) this.x.putIfAbsent((String) obj, (y83) obj2);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return (y83) this.x.remove(obj);
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        return (y83) this.x.replace((String) obj, (y83) obj2);
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        this.x.replaceAll(biFunction);
    }

    @Override // java.util.Map
    public final int size() {
        return this.x.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.x.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        return this.x.remove(obj, obj2);
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        return this.x.replace((String) obj, (y83) obj2, (y83) obj3);
    }
}
