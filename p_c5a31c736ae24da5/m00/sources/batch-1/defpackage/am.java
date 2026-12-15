package defpackage;

import android.content.res.AssetManager;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class am implements ef4 {
    public final /* synthetic */ int a;
    public final AssetManager b;

    public /* synthetic */ am(AssetManager assetManager, int i) {
        this.a = i;
        this.b = assetManager;
    }

    @Override // defpackage.ef4
    public final df4 a(r57 r57Var) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
        }
        return new bm(this.b, 0, this);
    }
}
