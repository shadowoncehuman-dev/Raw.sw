package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.canhub.cropper.CropImageActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gx0 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ CropImageActivity x;

    public /* synthetic */ gx0(CropImageActivity cropImageActivity) {
        this.x = cropImageActivity;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        int i2 = CropImageActivity.d0;
        if (i == 4 && keyEvent.getAction() == 1) {
            CropImageActivity cropImageActivity = this.x;
            cropImageActivity.v();
            cropImageActivity.finish();
        }
        return true;
    }
}
