package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.w43;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ProfileInstallerInitializer implements w43 {
    @Override // defpackage.w43
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new ec(this, context.getApplicationContext()));
        return new ph4(3);
    }

    @Override // defpackage.w43
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
