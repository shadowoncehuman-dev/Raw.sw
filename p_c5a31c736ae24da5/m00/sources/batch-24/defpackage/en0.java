package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class en0 implements rt0 {
    public static final en0 y = new en0(0);
    public static final en0 z = new en0(1);
    public final /* synthetic */ int x;

    public /* synthetic */ en0(int i) {
        this.x = i;
    }

    @Override // defpackage.rt0
    public final fv0 getContext() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return ar1.x;
        }
    }

    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
