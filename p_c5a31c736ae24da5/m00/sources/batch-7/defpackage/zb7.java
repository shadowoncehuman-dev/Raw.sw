package defpackage;

import com.facebook.react.modules.toast.ToastModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zb7 implements Runnable {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int C;
    public final /* synthetic */ ToastModule x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    public /* synthetic */ zb7(ToastModule toastModule, String str, int i, int i2, int i3, int i4) {
        this.x = toastModule;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = i3;
        this.C = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ToastModule.c(this.x, this.y, this.z, this.A, this.B, this.C);
    }
}
