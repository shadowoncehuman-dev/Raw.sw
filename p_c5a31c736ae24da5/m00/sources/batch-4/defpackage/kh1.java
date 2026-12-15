package defpackage;

import android.content.DialogInterface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.dialog.DialogModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kh1 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public final Callback x;
    public boolean y;
    public final /* synthetic */ DialogModule z;

    public kh1(DialogModule dialogModule, Callback callback) {
        this.z = dialogModule;
        this.x = callback;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.getClass();
        if (this.y || !DialogModule.access$getReactApplicationContext(this.z).hasActiveReactInstance()) {
            return;
        }
        this.x.invoke(new Object[]{"buttonClicked", Integer.valueOf(i)});
        this.y = true;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.y || !DialogModule.access$getReactApplicationContext(this.z).hasActiveReactInstance()) {
            return;
        }
        this.x.invoke(new Object[]{"dismissed"});
        this.y = true;
    }
}
