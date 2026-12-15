package io.sentry.featureflags;

import io.sentry.protocol.i;
import io.sentry.protocol.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements c {
    public volatile List x;
    public final io.sentry.util.a y = new io.sentry.util.a();
    public final int z;

    public b(int i, List list) {
        this.z = i;
        this.x = list;
    }

    @Override // io.sentry.featureflags.c
    public final void clear() {
        io.sentry.util.a aVar = this.y;
        aVar.e();
        try {
            this.x = Collections.EMPTY_LIST;
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.c
    /* JADX INFO: renamed from: clone, reason: from bridge method before code generation */
    public final c m1clone() {
        return new b(this.z, this.x);
    }

    @Override // io.sentry.featureflags.c
    public final void e(String str, Boolean bool) {
        if (str != null) {
            io.sentry.util.a aVar = this.y;
            aVar.e();
            try {
                List<a> list = this.x;
                ArrayList arrayList = new ArrayList(list.size() + 1);
                for (a aVar2 : list) {
                    if (!aVar2.a.equals(str)) {
                        arrayList.add(aVar2);
                    }
                }
                arrayList.add(new a(System.nanoTime(), str, bool.booleanValue()));
                if (arrayList.size() > this.z) {
                    arrayList.remove(0);
                }
                this.x = Collections.unmodifiableList(arrayList);
                aVar.close();
            } catch (Throwable th) {
                try {
                    aVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.featureflags.c
    public final j h() {
        List<a> list = this.x;
        ArrayList arrayList = new ArrayList(list.size());
        for (a aVar : list) {
            arrayList.add(new i(aVar.a, aVar.b));
        }
        return new j(arrayList);
    }
}
