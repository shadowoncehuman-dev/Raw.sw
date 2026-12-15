package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ik extends AbstractSet {
    public final /* synthetic */ int x;
    public final /* synthetic */ Map y;

    public /* synthetic */ ik(int i, Map map) {
        this.x = i;
        this.y = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((qr6) map).e((Comparable) entry.getKey(), entry.getValue());
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((rr6) map).g((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((un8) map).c((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 1:
                ((qr6) map).clear();
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((rr6) map).clear();
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ((un8) map).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((qr6) map).get(entry.getKey());
                Object value = entry.getValue();
                if (obj2 != value) {
                    return obj2 != null && obj2.equals(value);
                }
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((rr6) map).get(entry2.getKey());
                Object value2 = entry2.getValue();
                if (obj3 != value2) {
                    return obj3 != null && obj3.equals(value2);
                }
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((un8) map).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 0:
                return new lk((ok) map);
            case 1:
                return new vr6((qr6) map, 0);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new vr6((rr6) map, 1);
            default:
                return new vr6((un8) map);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((qr6) map).remove(entry.getKey());
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((rr6) map).remove(entry2.getKey());
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((un8) map).remove(entry3.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.x;
        Map map = this.y;
        switch (i) {
            case 0:
                return ((np6) ((ok) map)).z;
            case 1:
                return ((qr6) map).size();
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return ((rr6) map).size();
            default:
                return ((un8) map).size();
        }
    }
}
