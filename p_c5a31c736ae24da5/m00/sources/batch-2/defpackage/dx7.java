package defpackage;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dx7 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ArrayList y;

    public /* synthetic */ dx7(int i, ArrayList arrayList) {
        this.x = i;
        this.y = arrayList;
    }

    public final Object invoke() {
        int i = this.x;
        ArrayList arrayList = this.y;
        switch (i) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ViewManager) it.next()).invalidate();
                }
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ViewManager) it2.next()).trimMemory();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
