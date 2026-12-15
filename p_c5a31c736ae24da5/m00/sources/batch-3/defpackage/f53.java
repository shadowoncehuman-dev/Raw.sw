package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f53 implements g53 {
    public final InputContentInfo x;

    public f53(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.x = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.g53
    public final Uri c() {
        return this.x.getContentUri();
    }

    @Override // defpackage.g53
    public final void d() {
        this.x.requestPermission();
    }

    @Override // defpackage.g53
    public final Uri f() {
        return this.x.getLinkUri();
    }

    @Override // defpackage.g53
    public final ClipDescription getDescription() {
        return this.x.getDescription();
    }

    @Override // defpackage.g53
    public final Object m() {
        return this.x;
    }

    public f53(Object obj) {
        this.x = (InputContentInfo) obj;
    }
}
