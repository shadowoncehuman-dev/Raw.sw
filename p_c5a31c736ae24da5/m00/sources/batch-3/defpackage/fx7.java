package defpackage;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fx7 implements pj2 {
    public final /* synthetic */ ArrayList x;
    public final /* synthetic */ int y;

    public /* synthetic */ fx7(int i, ArrayList arrayList) {
        this.x = arrayList;
        this.y = i;
    }

    public final Object invoke() {
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(this.y);
        }
        return Unit.INSTANCE;
    }
}
