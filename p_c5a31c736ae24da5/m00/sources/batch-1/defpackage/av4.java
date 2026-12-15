package defpackage;

import expo.modules.observe.ObservabilityBackgroundWorker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class av4 extends tt0 {
    public /* synthetic */ Object x;
    public final /* synthetic */ ObservabilityBackgroundWorker y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av4(ObservabilityBackgroundWorker observabilityBackgroundWorker, tt0 tt0Var) {
        super(tt0Var);
        this.y = observabilityBackgroundWorker;
    }

    public final Object invokeSuspend(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(this);
    }
}
