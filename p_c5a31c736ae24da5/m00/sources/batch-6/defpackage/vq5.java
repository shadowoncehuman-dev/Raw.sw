package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vq5 implements ActivityEventListener {
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (i == 99900 && i2 == -1) {
            Uri data = intent.getData();
            SparseArray sparseArray = yq5.f;
            ((Promise) sparseArray.get(99900)).resolve(data.toString());
            sparseArray.remove(99900);
        }
    }

    public final void onNewIntent(Intent intent) {
    }
}
