package defpackage;

import com.facebook.yoga.YogaNative;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ka2 {
    public final /* synthetic */ int a;
    public long b;

    public /* synthetic */ ka2(int i) {
        this.a = i;
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                long j = this.b;
                if (j != 0) {
                    this.b = 0L;
                    YogaNative.jni_YGConfigFreeJNI(j);
                }
                break;
            default:
                super.finalize();
                break;
        }
    }
}
