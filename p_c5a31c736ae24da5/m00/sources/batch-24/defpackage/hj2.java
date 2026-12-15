package defpackage;

import android.graphics.DashPathEffect;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.g;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hj2 extends LinkedHashMap {
    public final /* synthetic */ int x;

    public /* synthetic */ hj2() {
        this.x = 3;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.x) {
            case 1:
                if (obj instanceof Float) {
                    return super.containsKey((Float) obj);
                }
                return false;
            case BinaryTag.INT /* 2 */:
                if (obj instanceof Float) {
                    return super.containsKey((Float) obj);
                }
                return false;
            case BinaryTag.LONG /* 3 */:
                if (obj instanceof g) {
                    return super.containsKey((g) obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.x) {
            case 1:
                if (obj instanceof DashPathEffect) {
                    return super.containsValue((DashPathEffect) obj);
                }
                return false;
            case BinaryTag.INT /* 2 */:
                if (obj instanceof DashPathEffect) {
                    return super.containsValue((DashPathEffect) obj);
                }
                return false;
            case BinaryTag.LONG /* 3 */:
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        switch (this.x) {
            case 1:
                if (obj instanceof Float) {
                    return (DashPathEffect) super.get((Float) obj);
                }
                return null;
            case BinaryTag.INT /* 2 */:
                if (obj instanceof Float) {
                    return (DashPathEffect) super.get((Float) obj);
                }
                return null;
            case BinaryTag.LONG /* 3 */:
                if ((obj instanceof g) && super.get((g) obj) != null) {
                    q80.b();
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        switch (this.x) {
            case 1:
                return !(obj instanceof Float) ? obj2 : (DashPathEffect) super.getOrDefault((Float) obj, (DashPathEffect) obj2);
            case BinaryTag.INT /* 2 */:
                return !(obj instanceof Float) ? obj2 : (DashPathEffect) super.getOrDefault((Float) obj, (DashPathEffect) obj2);
            case BinaryTag.LONG /* 3 */:
                if (!(obj instanceof g)) {
                    return obj2;
                }
                g gVar = (g) obj;
                if (obj2 != null || super.getOrDefault(gVar, null) != null) {
                    q80.b();
                }
                return null;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        switch (this.x) {
            case 1:
                if (obj instanceof Float) {
                    return (DashPathEffect) super.remove((Float) obj);
                }
                return null;
            case BinaryTag.INT /* 2 */:
                if (obj instanceof Float) {
                    return (DashPathEffect) super.remove((Float) obj);
                }
                return null;
            case BinaryTag.LONG /* 3 */:
                if ((obj instanceof g) && super.remove((g) obj) != null) {
                    q80.b();
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return size() > 4;
            case 1:
                return super.size() > 4;
            case BinaryTag.INT /* 2 */:
                return super.size() > 4;
            case BinaryTag.LONG /* 3 */:
                return super.size() > 32;
            default:
                return size() > 50;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj2(int i, float f, boolean z, int i2) {
        super(i, f, z);
        this.x = i2;
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.x) {
            case 1:
                if ((obj instanceof Float) && (obj2 instanceof DashPathEffect)) {
                    return super.remove((Float) obj, (DashPathEffect) obj2);
                }
                return false;
            case BinaryTag.INT /* 2 */:
                if ((obj instanceof Float) && (obj2 instanceof DashPathEffect)) {
                    return super.remove((Float) obj, (DashPathEffect) obj2);
                }
                return false;
            case BinaryTag.LONG /* 3 */:
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }
}
