package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import defpackage.df1;
import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.b0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ df1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(df1 df1Var, int i) {
        super(0);
        this.x = i;
        this.y = df1Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        df1 df1Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                Matrix matrix = new Matrix();
                b0 b0Var = (b0) df1Var.c;
                matrix.preScale(b0Var.c, b0Var.d);
                return matrix;
            default:
                return new Canvas((Bitmap) df1Var.g);
        }
    }
}
