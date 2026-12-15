package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gl4 implements Comparator {
    public static final gl4 y = new gl4(0);
    public static final gl4 z = new gl4(1);
    public final /* synthetic */ int x;

    public /* synthetic */ gl4(int i) {
        this.x = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                comparable4.getClass();
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return z;
            default:
                return y;
        }
    }
}
