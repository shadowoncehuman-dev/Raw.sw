package defpackage;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c04 extends ko8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c04(int i) {
        super(5);
        this.z = i;
    }

    public final o85 h1() {
        switch (this.z) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new b04(this);
            default:
                return new br6(this);
        }
    }
}
