package io.sentry.android.core.internal.threaddump;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public final int a;
    public int b;
    public final Object c;

    public b(int i, int i2, Bitmap bitmap) {
        bitmap.getClass();
        this.c = bitmap;
        this.a = i;
        this.b = i2;
    }

    public a a() {
        int i = this.b;
        if (i < 0 || i >= this.a) {
            return null;
        }
        ArrayList arrayList = (ArrayList) this.c;
        this.b = i + 1;
        return (a) arrayList.get(i);
    }

    public b(ArrayList arrayList) {
        this.c = arrayList;
        this.a = arrayList.size();
    }
}
