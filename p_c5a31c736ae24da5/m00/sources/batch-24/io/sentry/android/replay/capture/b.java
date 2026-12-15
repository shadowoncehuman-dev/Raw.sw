package io.sentry.android.replay.capture;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public final /* synthetic */ int a;
    public final AtomicReference b;
    public final /* synthetic */ c c;
    public final /* synthetic */ c d;

    public b(c cVar, c cVar2, int i) {
        this.a = i;
        switch (i) {
            case BinaryTag.INT /* 2 */:
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(null);
                break;
            case BinaryTag.LONG /* 3 */:
                Boolean bool = Boolean.FALSE;
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(bool);
                break;
            case BinaryTag.FLOAT /* 4 */:
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(null);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(null);
                break;
            case BinaryTag.LIST /* 6 */:
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(null);
                break;
            default:
                this.c = cVar;
                this.d = cVar2;
                this.b = new AtomicReference(-1);
                break;
        }
    }

    public Object a(wj3 wj3Var, Object obj) {
        int i = this.a;
        AtomicReference atomicReference = this.b;
        wj3Var.getClass();
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
            case 1:
                break;
            case BinaryTag.INT /* 2 */:
                break;
            case BinaryTag.FLOAT /* 4 */:
                break;
            case BinaryTag.DOUBLE /* 5 */:
                break;
        }
        return atomicReference.get();
    }

    public b(Object obj, c cVar, c cVar2) {
        this.a = 0;
        this.c = cVar;
        this.d = cVar2;
        this.b = new AtomicReference(obj);
    }
}
