package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g24 extends d3 {
    public final /* synthetic */ int x = 1;
    public final Object y;

    public g24(List list) {
        list.getClass();
        this.y = list;
    }

    @Override // defpackage.d3
    public final int a() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return ((Matcher) ((n21) obj).x).groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.d3, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case BinaryTag.BOOLEAN /* 0 */:
                String strGroup = ((Matcher) ((n21) obj).x).group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(gl0.r0(i, this));
        }
    }

    @Override // defpackage.d3, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.d3, java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.x) {
            case 1:
                return new s56(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.d3, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.d3, java.util.List
    public ListIterator listIterator() {
        switch (this.x) {
            case 1:
                return new s56(this, 0);
            default:
                return super.listIterator();
        }
    }

    public g24(n21 n21Var) {
        this.y = n21Var;
    }

    @Override // defpackage.d3, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.x) {
            case 1:
                return new s56(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
