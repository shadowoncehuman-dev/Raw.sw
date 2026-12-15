package defpackage;

import android.app.Notification;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bq4 extends ko8 {
    public Object A;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bq4(int i) {
        super(11);
        this.z = i;
    }

    @Override // defpackage.ko8
    public final String J0() {
        switch (this.z) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // defpackage.ko8
    public final void w0(wd7 wd7Var) {
        switch (this.z) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                new Notification.BigTextStyle((Notification.Builder) wd7Var.A).setBigContentTitle(null).bigText((CharSequence) this.A);
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) wd7Var.A).setBigContentTitle(null);
                Iterator it = ((ArrayList) this.A).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }
}
