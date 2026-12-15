package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p56 extends xf0 {
    public final int b;

    public p56(int i) {
        this.b = i;
    }

    @Override // defpackage.xf0
    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        if (this.a) {
            int i = this.b;
            for (int size = arrayList.size() - 1; i < size; size--) {
                Collections.swap(arrayList, i, size);
                i++;
            }
        }
    }
}
