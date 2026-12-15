package defpackage;

import expo.modules.appmetrics.storage.SessionSharedObject;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wk6 extends tt0 {
    public int A;
    public List x;
    public /* synthetic */ Object y;
    public final /* synthetic */ SessionSharedObject z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk6(SessionSharedObject sessionSharedObject, tt0 tt0Var) {
        super(tt0Var);
        this.z = sessionSharedObject;
    }

    public final Object invokeSuspend(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.D0(null, this);
    }
}
