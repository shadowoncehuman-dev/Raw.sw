package defpackage;

import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m78 extends YogaNodeJNIBase {
    public final void finalize() {
        long j = ((YogaNodeJNIBase) this).y;
        if (j != 0) {
            ((YogaNodeJNIBase) this).y = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
