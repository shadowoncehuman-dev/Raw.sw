package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ji2 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;

    public /* synthetic */ ji2(Function1 function1, Bitmap bitmap, int i, int i2, long j, long j2, long j3) {
        this.a = function1;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = j3;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        FrameTimingsObserver.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, i);
    }
}
