package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wy implements Handler.Callback {
    public final /* synthetic */ int x;

    public /* synthetic */ wy(int i) {
        this.x = i;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.x) {
            case 0:
                int i = message.what;
                if (i == 0 || i == 1) {
                    message.obj.getClass();
                    q80.b();
                }
                return false;
            default:
                if (message.what != 1) {
                    return false;
                }
                ((p36) message.obj).recycle();
                return true;
        }
    }
}
