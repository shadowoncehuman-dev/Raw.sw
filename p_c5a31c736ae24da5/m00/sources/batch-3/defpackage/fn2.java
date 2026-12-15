package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fn2 extends qz0 {
    public final Handler A;
    public final int B;
    public final long C;
    public Bitmap D;

    public fn2(Handler handler, int i, long j) {
        super(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.A = handler;
        this.B = i;
        this.C = j;
    }

    @Override // defpackage.h77
    public final void i(Object obj) {
        this.D = (Bitmap) obj;
        Handler handler = this.A;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.C);
    }

    @Override // defpackage.h77
    public final void m() {
        this.D = null;
    }
}
