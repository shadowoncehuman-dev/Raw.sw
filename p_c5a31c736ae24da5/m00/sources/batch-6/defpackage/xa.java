package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xa extends ko8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa(int i, List list) {
        super(4, list);
        this.z = i;
    }

    public final tx k0() {
        switch (this.z) {
            case 0:
                return new tl0(0, (List) ((ko8) this).y);
            case 1:
                return new hp2(0, (List) ((ko8) this).y);
            case 2:
                return new tl0(1, (List) ((ko8) this).y);
            case 3:
                return new hp2(1, (List) ((ko8) this).y);
            case 4:
                return new hp2(2, (List) ((ko8) this).y);
            case 5:
                return new jm6((List) ((ko8) this).y);
            default:
                return new tl0(2, (List) ((ko8) this).y);
        }
    }
}
