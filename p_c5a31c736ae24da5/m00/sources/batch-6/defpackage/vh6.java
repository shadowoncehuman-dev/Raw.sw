package defpackage;

import android.content.SharedPreferences;
import expo.modules.securestore.SecureStoreOptions;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vh6 extends tt0 {
    public String A;
    public SharedPreferences B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ wh6 E;
    public int F;
    public String x;
    public String y;
    public SecureStoreOptions z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh6(wh6 wh6Var, tt0 tt0Var) {
        super(tt0Var);
        this.E = wh6Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.l(null, null, null, false, this);
    }
}
