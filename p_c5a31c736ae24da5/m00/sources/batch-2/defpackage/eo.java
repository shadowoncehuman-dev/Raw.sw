package defpackage;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eo extends AudioDeviceCallback {
    public final /* synthetic */ xf7 a;

    public eo(xf7 xf7Var) {
        this.a = xf7Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        xf7 xf7Var = this.a;
        xf7Var.e(co.b((Context) xf7Var.b, (yn) xf7Var.j, (AudioDeviceInfo) xf7Var.i));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        xf7 xf7Var = this.a;
        if (sq7.m((AudioDeviceInfo) xf7Var.i, audioDeviceInfoArr)) {
            xf7Var.i = null;
        }
        xf7Var.e(co.b((Context) xf7Var.b, (yn) xf7Var.j, (AudioDeviceInfo) xf7Var.i));
    }
}
