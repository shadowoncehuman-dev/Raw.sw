package io.github.expo.kolibri;

import defpackage.lk2;
import defpackage.yk2;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Function;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(k = BinaryTag.LONG, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final /* synthetic */ class NativeObject$Companion$destroyer$1 implements Cleaner.PointerFree, lk2 {
    final /* synthetic */ NativeObject.Companion $tmp0;

    public NativeObject$Companion$destroyer$1(NativeObject.Companion companion) {
        this.$tmp0 = companion;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Cleaner.PointerFree) && (obj instanceof lk2)) {
            return t73.d(getFunctionDelegate(), ((lk2) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // io.github.expo.kolibri.Cleaner.PointerFree
    public final void free(long j) {
        this.$tmp0.nativeDestroy(j);
    }

    @Override // defpackage.lk2
    public final Function getFunctionDelegate() {
        return new yk2(1, this.$tmp0, NativeObject.Companion.class, "nativeDestroy", "nativeDestroy(J)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
