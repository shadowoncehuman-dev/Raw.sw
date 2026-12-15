package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends t73 {
    public final /* synthetic */ CxxInspectorPackagerConnection.DelegateImpl d;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate e;

    public d(CxxInspectorPackagerConnection.DelegateImpl delegateImpl, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.d = delegateImpl;
        this.e = webSocketDelegate;
    }

    public final void A(bw5 bw5Var, Exception exc) {
        this.d.scheduleCallback(new b(exc, this.e), 0L);
    }

    public final void C(bw5 bw5Var, String str) {
        bw5Var.getClass();
        this.d.scheduleCallback(new b(str, this.e), 0L);
    }

    public final void D(bw5 bw5Var, m46 m46Var) {
        this.d.scheduleCallback(new c(this.e, 1), 0L);
    }

    public final void y(bw5 bw5Var, int i, String str) {
        bw5Var.getClass();
        this.d.scheduleCallback(new c(this.e, 0), 0L);
    }
}
