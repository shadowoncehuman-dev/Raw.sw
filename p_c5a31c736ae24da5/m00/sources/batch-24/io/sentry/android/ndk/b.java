package io.sentry.android.ndk;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.ndk.NativeScope;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ String A;
    public final /* synthetic */ int x;
    public final /* synthetic */ c y;
    public final /* synthetic */ String z;

    public /* synthetic */ b(c cVar, String str, String str2, int i) {
        this.x = i;
        this.y = cVar;
        this.z = str;
        this.A = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        String str = this.A;
        String str2 = this.z;
        c cVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                cVar.b.getClass();
                NativeScope.nativeSetExtra(str2, str);
                break;
            default:
                cVar.b.getClass();
                NativeScope.nativeSetTag(str2, str);
                break;
        }
    }
}
