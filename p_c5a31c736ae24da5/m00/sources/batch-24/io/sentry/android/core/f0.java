package io.sentry.android.core;

import android.view.View;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends CopyOnWriteArrayList {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ f0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                e0 e0Var = (e0) obj;
                boolean zAdd = super.add(e0Var);
                if (Boolean.FALSE.equals(((g0) this.y).y.A)) {
                    e0Var.e();
                } else if (Boolean.TRUE.equals(((g0) this.y).y.A)) {
                    e0Var.i();
                }
                return zAdd;
            default:
                io.sentry.android.replay.e eVar = (io.sentry.android.replay.e) obj;
                io.sentry.android.replay.y yVar = (io.sentry.android.replay.y) this.y;
                io.sentry.util.a aVar = yVar.y;
                aVar.e();
                try {
                    for (View view : yVar.A) {
                        if (eVar != null) {
                            eVar.e(view, true);
                        }
                    }
                    j93.e(aVar, null);
                    return super.add(eVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j93.e(aVar, th);
                        throw th2;
                    }
                }
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.x) {
            case 1:
                if (obj == null ? true : obj instanceof io.sentry.android.replay.e) {
                    return super.contains((io.sentry.android.replay.e) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.x) {
            case 1:
                if (obj == null ? true : obj instanceof io.sentry.android.replay.e) {
                    return super.indexOf((io.sentry.android.replay.e) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.x) {
            case 1:
                if (obj == null ? true : obj instanceof io.sentry.android.replay.e) {
                    return super.lastIndexOf((io.sentry.android.replay.e) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean remove(Object obj) {
        switch (this.x) {
            case 1:
                if (obj == null ? true : obj instanceof io.sentry.android.replay.e) {
                    return super.remove((io.sentry.android.replay.e) obj);
                }
                return false;
            default:
                return super.remove(obj);
        }
    }
}
