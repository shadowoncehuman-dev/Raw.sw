package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.View;
import com.facebook.react.fabric.ViewTransitionSnapshotManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class oy7 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Bitmap c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ViewTransitionSnapshotManager f;
    public final /* synthetic */ int g;
    public final /* synthetic */ View h;

    public /* synthetic */ oy7(int i, int i2, Bitmap bitmap, int i3, int i4, ViewTransitionSnapshotManager viewTransitionSnapshotManager, int i5, View view) {
        this.a = i;
        this.b = i2;
        this.c = bitmap;
        this.d = i3;
        this.e = i4;
        this.f = viewTransitionSnapshotManager;
        this.g = i5;
        this.h = view;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        ViewTransitionSnapshotManager.d(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, i);
    }
}
