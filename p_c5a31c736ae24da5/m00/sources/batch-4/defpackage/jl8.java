package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jl8 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public jl8(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbL = bv0.l(j, "Pos: ", ", limit: ");
        sbL.append(j2);
        sbL.append(", len: ");
        sbL.append(i);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbL.toString()), indexOutOfBoundsException);
    }

    public jl8(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
