package defpackage;

import android.content.DialogInterface;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bq5 implements DialogInterface.OnShowListener {
    public final /* synthetic */ EventDispatcher a;
    public final /* synthetic */ z97 b;
    public final /* synthetic */ hq5 c;

    public /* synthetic */ bq5(EventDispatcher eventDispatcher, z97 z97Var, hq5 hq5Var) {
        this.a = eventDispatcher;
        this.b = z97Var;
        this.c = hq5Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ReactModalHostManager.a(this.a, this.b, this.c, dialogInterface);
    }
}
