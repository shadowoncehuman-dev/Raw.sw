package com.razorpay;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class a implements Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ C$O0Oo$oo0o b;

    public /* synthetic */ a(C$O0Oo$oo0o c$O0Oo$oo0o, int i) {
        this.a = i;
        this.b = c$O0Oo$oo0o;
    }

    @Override // com.razorpay.Callback
    public final void run(ResponseObject responseObject) {
        int i = this.a;
        C$O0Oo$oo0o c$O0Oo$oo0o = this.b;
        switch (i) {
            case 0:
                c$O0Oo$oo0o.lambda$startPrefetch$2(responseObject);
                break;
            case 1:
                c$O0Oo$oo0o.lambda$startPrefetchForPublicPage$0(responseObject);
                break;
            default:
                c$O0Oo$oo0o.lambda$startPrefetch$4(responseObject);
                break;
        }
    }
}
