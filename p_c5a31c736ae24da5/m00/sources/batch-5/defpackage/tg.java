package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tg implements Runnable {
    public final Object A;
    public final /* synthetic */ int x;
    public final int y;
    public final Object z;

    public tg(SystemForegroundService systemForegroundService, int i, Notification notification) {
        this.x = 3;
        this.A = systemForegroundService;
        this.y = i;
        this.z = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.z;
        int i2 = this.y;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                ((TextView) obj).setTypeface((Typeface) obj2, i2);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((BottomSheetBehavior) obj2).V(i2, (View) obj, false);
                break;
            case 2:
                ((g57) obj).a(i2, (Intent) obj2);
                break;
            default:
                ((SystemForegroundService) obj2).B.notify(i2, (Notification) obj);
                break;
        }
    }

    public /* synthetic */ tg(Object obj, Object obj2, int i, int i2) {
        this.x = i2;
        this.z = obj;
        this.A = obj2;
        this.y = i;
    }

    public tg(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.x = 1;
        this.A = bottomSheetBehavior;
        this.z = view;
        this.y = i;
    }
}
