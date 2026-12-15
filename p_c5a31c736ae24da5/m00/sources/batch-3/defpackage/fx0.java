package defpackage;

import android.net.Uri;
import com.canhub.cropper.CropImageActivity;
import com.canhub.cropper.CropImageView;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fx0 implements i7 {
    public final /* synthetic */ int x;
    public final /* synthetic */ CropImageActivity y;

    public /* synthetic */ fx0(CropImageActivity cropImageActivity, int i) {
        this.x = i;
        this.y = cropImageActivity;
    }

    public final void h(Object obj) {
        int i = this.x;
        CropImageActivity cropImageActivity = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Uri uri = (Uri) obj;
                int i2 = CropImageActivity.d0;
                if (uri != null) {
                    cropImageActivity.W = uri;
                    CropImageView cropImageView = cropImageActivity.Y;
                    if (cropImageView != null) {
                        cropImageView.setImageUriAsync(uri);
                    }
                } else {
                    cropImageActivity.v();
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = CropImageActivity.d0;
                if (!zBooleanValue) {
                    cropImageActivity.v();
                } else {
                    Uri uri2 = cropImageActivity.a0;
                    if (uri2 != null) {
                        cropImageActivity.W = uri2;
                        CropImageView cropImageView2 = cropImageActivity.Y;
                        if (cropImageView2 != null) {
                            cropImageView2.setImageUriAsync(uri2);
                        }
                    } else {
                        cropImageActivity.v();
                    }
                }
                break;
        }
    }
}
