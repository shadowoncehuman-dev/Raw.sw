package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ha4 implements rf0 {
    public final /* synthetic */ int a;
    public final String b;

    public /* synthetic */ ha4(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.rf0
    public final String b(qa3 qa3Var) {
        switch (this.a) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return pb6.E(this, qa3Var);
    }

    @Override // defpackage.rf0
    public final String getDescription() {
        int i = this.a;
        return this.b;
    }
}
