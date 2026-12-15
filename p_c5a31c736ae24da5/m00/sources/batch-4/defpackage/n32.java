package defpackage;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ln32;", "Lexpo/modules/kotlin/exception/CodedException;", "expo-modules-core_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class n32 extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n32(String str) {
        super("Value for field '" + str + "' is required, got nil", null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n32(oj3 oj3Var) {
        this(oj3Var.toString());
        oj3Var.getClass();
    }
}
