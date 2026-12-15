package io.sentry.android.core;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q2 implements Comparator {
    public final /* synthetic */ int x;

    public /* synthetic */ q2(int i) {
        this.x = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                io.sentry.o1 o1Var = (io.sentry.o1) obj;
                io.sentry.o1 o1Var2 = (io.sentry.o1) obj2;
                if (o1Var == o1Var2) {
                    return 0;
                }
                int iA = o1Var.v().a(o1Var2.v());
                return iA != 0 ? iA : o1Var.s().y.a().compareTo(o1Var2.s().y.a());
            case 1:
                io.sentry.android.core.anr.a aVar = (io.sentry.android.core.anr.a) obj;
                io.sentry.android.core.anr.a aVar2 = (io.sentry.android.core.anr.a) obj2;
                return Float.compare((aVar.b + 1.0f) * aVar.f * aVar.a, (aVar2.b + 1.0f) * aVar2.f * aVar2.a);
            default:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
        }
    }
}
