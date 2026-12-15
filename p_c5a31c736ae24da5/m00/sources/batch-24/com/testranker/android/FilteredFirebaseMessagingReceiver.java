package com.testranker.android;

import android.content.Context;
import android.content.Intent;
import defpackage.qr5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilteredFirebaseMessagingReceiver extends qr5 {
    @Override // defpackage.qr5, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (ej2.x(intent)) {
            return;
        }
        super.onReceive(context, intent);
    }
}
