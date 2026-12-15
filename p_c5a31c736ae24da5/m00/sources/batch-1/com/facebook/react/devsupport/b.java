package com.facebook.react.devsupport;

import com.facebook.imageutils.JfifUtil;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate y;
    public final /* synthetic */ Serializable z;

    public /* synthetic */ b(Exception exc, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.z = exc;
        this.y = webSocketDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Serializable serializable = this.z;
        CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                String message = ((Exception) serializable).getMessage();
                if (message == null) {
                    message = "<Unknown error>";
                }
                webSocketDelegate.didFailWithError(null, message);
                webSocketDelegate.close();
                break;
            default:
                webSocketDelegate.didReceiveMessage((String) serializable);
                break;
        }
    }

    public /* synthetic */ b(String str, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.y = webSocketDelegate;
        this.z = str;
    }
}
