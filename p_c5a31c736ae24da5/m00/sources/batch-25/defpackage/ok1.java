package defpackage;

import expo.modules.webview.DomWebView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class ok1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ DomWebView y;
    public final /* synthetic */ String z;

    public /* synthetic */ ok1(DomWebView domWebView, String str, int i) {
        this.x = i;
        this.y = domWebView;
        this.z = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        String str = this.z;
        DomWebView domWebView = this.y;
        switch (i) {
            case 0:
                DomWebView.c(domWebView, str);
                break;
            default:
                DomWebView.d(domWebView, str);
                break;
        }
    }
}
