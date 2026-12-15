package defpackage;

import android.view.ViewGroup;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cl implements dj6 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ cl(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dj6
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return new a3((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case BinaryTag.INT /* 2 */:
                return new cs3(this);
            case BinaryTag.LONG /* 3 */:
                return q40.w((Function2) obj);
            case BinaryTag.FLOAT /* 4 */:
                return (Iterator) obj;
            case BinaryTag.DOUBLE /* 5 */:
                return new lj6(0, obj);
            case BinaryTag.LIST /* 6 */:
                return new bs3((String) obj);
            default:
                return new a3(7, (ViewGroup) obj);
        }
    }
}
