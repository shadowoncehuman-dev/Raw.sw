package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import com.canhub.cropper.CropImageActivity;
import com.razorpay.OpinionatedSoln;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hx0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ hx0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                d70 d70Var = (d70) obj;
                int i3 = CropImageActivity.d0;
                d70Var.invoke(i == 0 ? ix0.x : ix0.y);
                break;
            default:
                OpinionatedSoln.b((Activity) obj, dialogInterface, i);
                break;
        }
    }
}
