package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import defpackage.df1;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.ReplayIntegration;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ df1 y;

    public /* synthetic */ d(df1 df1Var, int i) {
        this.x = i;
        this.y = df1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        df1 df1Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (!((Bitmap) df1Var.g).isRecycled()) {
                    synchronized (((Bitmap) df1Var.g)) {
                        if (!((Bitmap) df1Var.g).isRecycled()) {
                            ((Bitmap) df1Var.g).recycle();
                        }
                        break;
                    }
                }
                ((io.sentry.android.replay.util.f) df1Var.j).close();
                return;
            default:
                try {
                    ((ReplayIntegration) df1Var.a).I0((Bitmap) df1Var.g);
                    return;
                } finally {
                    df1Var.h();
                }
        }
    }
}
