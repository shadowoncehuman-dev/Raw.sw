package defpackage;

import android.graphics.drawable.Drawable;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class q24 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ MaterialButton y;
    public final /* synthetic */ Drawable z;

    public /* synthetic */ q24(MaterialButton materialButton, Drawable drawable, int i) {
        this.x = i;
        this.y = materialButton;
        this.z = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Drawable drawable = this.z;
        MaterialButton materialButton = this.y;
        switch (i) {
            case 0:
                int[] iArr = MaterialButton.n0;
                materialButton.setIcon(drawable);
                break;
            default:
                int[] iArr2 = MaterialButton.n0;
                materialButton.setIcon(drawable);
                break;
        }
    }
}
