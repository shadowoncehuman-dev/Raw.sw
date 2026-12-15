package defpackage;

import android.view.View;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r90 implements Function2 {
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public /* synthetic */ r90(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (i) {
            case 0:
                View view = (View) obj;
                view.getClass();
                ((gl2) obj4).g(view, obj3, obj2);
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return Boolean.valueOf(t73.d((f51) obj, (db0) obj4) && t73.d((f51) obj2, (db0) obj3));
            default:
                Object obj5 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                String str = (String) obj5;
                Iterator it = ((ru4) obj4).j.iterator();
                while (it.hasNext()) {
                    ((jv1) it.next()).a((iv1) obj3, str);
                }
                return Unit.INSTANCE;
        }
    }
}
