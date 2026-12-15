package defpackage;

import expo.modules.webview.DomWebView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uk1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ DomWebView y;
    public final /* synthetic */ boolean z;

    public /* synthetic */ uk1(DomWebView domWebView, boolean z, int i) {
        this.x = i;
        this.y = domWebView;
        this.z = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                this.y.getWebView().setHorizontalScrollBarEnabled(this.z);
                break;
            default:
                this.y.getWebView().setVerticalScrollBarEnabled(this.z);
                break;
        }
    }
}
