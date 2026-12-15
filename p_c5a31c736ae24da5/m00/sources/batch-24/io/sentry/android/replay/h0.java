package io.sentry.android.replay;

import android.view.View;
import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(View view, int i) {
        super(1);
        this.x = i;
        this.y = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        View view = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(t73.d(weakReference.get(), view));
            default:
                WeakReference weakReference2 = (WeakReference) obj;
                weakReference2.getClass();
                return Boolean.valueOf(t73.d(weakReference2.get(), view));
        }
    }
}
