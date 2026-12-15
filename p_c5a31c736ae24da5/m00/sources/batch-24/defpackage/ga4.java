package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ga4 extends ha4 {
    public static final ga4 d = new ga4("must be a member function", 0);
    public static final ga4 e = new ga4("must be a member or an extension function", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ga4(String str, int i) {
        super(str, 0);
        this.c = i;
    }

    @Override // defpackage.rf0
    public final boolean a(qa3 qa3Var) {
        switch (this.c) {
            case BinaryTag.BOOLEAN /* 0 */:
                return qa3Var.H != null;
            default:
                return (qa3Var.H == null && qa3Var.G == null) ? false : true;
        }
    }
}
