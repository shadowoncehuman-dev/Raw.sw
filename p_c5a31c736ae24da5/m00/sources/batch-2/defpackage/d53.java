package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d53 extends InputConnectionWrapper {
    public final /* synthetic */ js a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d53(InputConnection inputConnection, js jsVar) {
        super(inputConnection, false);
        this.a = jsVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        no2 no2Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            no2Var = new no2(new f53(inputContentInfo));
        }
        if (this.a.l(no2Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
