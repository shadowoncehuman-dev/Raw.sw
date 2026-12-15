package defpackage;

import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ldl0;", "Lm61;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class dl0 extends m61 {
    public dl0(lh7 lh7Var, lh7 lh7Var2, String str, CodedException codedException) {
        super("Cannot cast '" + str + "' to '" + lh7Var2 + "' required by the collection of type: '" + lh7Var + "'.", codedException);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dl0(lh7 lh7Var, lh7 lh7Var2, ReadableType readableType, CodedException codedException) {
        this(lh7Var, lh7Var2, readableType.name(), codedException);
        lh7Var.getClass();
        lh7Var2.getClass();
        readableType.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dl0(lh7 lh7Var, lh7 lh7Var2, nh3 nh3Var, CodedException codedException) {
        this(lh7Var, lh7Var2, nh3Var.toString(), codedException);
        lh7Var.getClass();
        lh7Var2.getClass();
        nh3Var.getClass();
    }
}
