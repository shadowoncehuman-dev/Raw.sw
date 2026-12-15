package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cj1 implements Closeable {
    public final /* synthetic */ ej1 A;
    public final String x;
    public final long y;
    public final ArrayList z;

    public cj1(ej1 ej1Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.A = ej1Var;
        this.x = str;
        this.y = j;
        this.z = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            rq7.c((at6) it.next());
        }
    }
}
