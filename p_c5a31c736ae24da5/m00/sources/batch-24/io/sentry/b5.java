package io.sentry;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ io.sentry.internal.debugmeta.c b;

    public /* synthetic */ b5(io.sentry.internal.debugmeta.c cVar, int i) {
        this.a = i;
        this.b = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        io.sentry.internal.debugmeta.c cVar = this.b;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return Integer.valueOf(cVar.C().length);
            case 1:
                return cVar.C();
            case BinaryTag.INT /* 2 */:
                return Integer.valueOf(cVar.C().length);
            case BinaryTag.LONG /* 3 */:
                return cVar.C();
            case BinaryTag.FLOAT /* 4 */:
                return Integer.valueOf(cVar.C().length);
            case BinaryTag.DOUBLE /* 5 */:
                return cVar.C();
            case BinaryTag.LIST /* 6 */:
                return Integer.valueOf(cVar.C().length);
            case BinaryTag.MAP /* 7 */:
                return Integer.valueOf(cVar.C().length);
            case 8:
                return cVar.C();
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return Integer.valueOf(cVar.C().length);
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return cVar.C();
            case 11:
                return Integer.valueOf(cVar.C().length);
            case 12:
                return cVar.C();
            case 13:
                return Integer.valueOf(cVar.C().length);
            case 14:
                return cVar.C();
            case 15:
                return cVar.C();
            case 16:
                return Integer.valueOf(cVar.C().length);
            case 17:
                return cVar.C();
            case 18:
                return Integer.valueOf(cVar.C().length);
            default:
                return cVar.C();
        }
    }
}
