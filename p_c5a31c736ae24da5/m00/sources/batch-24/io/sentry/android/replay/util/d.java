package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Paint;
import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends go3 implements pj2 {
    public static final d y;
    public static final d z;
    public final /* synthetic */ int x;

    static {
        int i = 0;
        y = new d(i, 0);
        z = new d(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i, int i2) {
        super(i);
        this.x = i2;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            default:
                return new Paint();
        }
    }
}
