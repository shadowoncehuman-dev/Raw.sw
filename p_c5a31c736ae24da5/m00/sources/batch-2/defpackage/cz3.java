package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cz3 implements sz3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AtomicBoolean c;

    public /* synthetic */ cz3(String str, AtomicBoolean atomicBoolean, int i) {
        this.a = i;
        this.b = str;
        this.c = atomicBoolean;
    }

    @Override // defpackage.sz3
    public final void onResult(Object obj) {
        int i = this.a;
        AtomicBoolean atomicBoolean = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                HashMap map = ez3.a;
                map.remove(str);
                atomicBoolean.set(true);
                if (map.size() == 0) {
                    ez3.j();
                }
                break;
            default:
                HashMap map2 = ez3.a;
                map2.remove(str);
                atomicBoolean.set(true);
                if (map2.size() == 0) {
                    ez3.j();
                }
                break;
        }
    }
}
