package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class di2 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ gi2 y;

    public /* synthetic */ di2(gi2 gi2Var, int i) {
        this.x = i;
        this.y = gi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        gi2 gi2Var = this.y;
        switch (i) {
            case 0:
                Handler handler = gi2Var.b;
                if (!gi2Var.g.get()) {
                    if (gi2Var.a()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jU = gi2Var.u();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        handler.removeCallbacks(gi2Var.h);
                        handler.postDelayed(this, Math.max(0L, jU - jCurrentTimeMillis2));
                        for (ph2 ph2Var : gi2Var.f) {
                            ByteBuffer byteBuffer = gi2Var.m;
                            if (byteBuffer != null) {
                                gi2 gi2Var2 = ph2Var.y;
                                if (gi2Var2.n()) {
                                    Bitmap bitmap = ph2Var.C;
                                    if (bitmap == null || bitmap.isRecycled()) {
                                        ph2Var.C = Bitmap.createBitmap(gi2Var2.b().width() / gi2Var2.i(), gi2Var2.b().height() / gi2Var2.i(), Bitmap.Config.ARGB_8888);
                                    }
                                    byteBuffer.rewind();
                                    if (byteBuffer.remaining() < ph2Var.C.getByteCount()) {
                                        Log.e("ph2", "onRender:Buffer not large enough for pixels");
                                    } else {
                                        ph2Var.C.copyPixelsFromBuffer(byteBuffer);
                                        ph2Var.D.post(ph2Var.E);
                                    }
                                }
                            }
                        }
                    } else {
                        gi2Var.v();
                    }
                    break;
                }
                break;
            case 1:
                if (gi2Var.f.size() == 0) {
                    gi2Var.v();
                }
                break;
            case 2:
                gi2Var.l();
                break;
            case 3:
                gi2Var.m();
                break;
            default:
                gi2Var.e = 0;
                gi2Var.d = -1;
                gi2Var.q = false;
                break;
        }
    }
}
