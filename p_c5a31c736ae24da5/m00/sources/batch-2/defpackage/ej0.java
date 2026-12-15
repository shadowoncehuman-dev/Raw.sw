package defpackage;

import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ej0 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final /* synthetic */ lj0 a;
    public final /* synthetic */ fj0 b;

    public /* synthetic */ ej0(lj0 lj0Var, fj0 fj0Var) {
        this.a = lj0Var;
        this.b = fj0Var;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        ClipDescription primaryClipDescription;
        lj0 lj0Var = this.a;
        ReactApplicationContext reactApplicationContextF = lj0Var.getAppContext().b.f();
        if (reactApplicationContextF == null || !reactApplicationContextF.hasActiveReactInstance()) {
            return;
        }
        fj0 fj0Var = this.b;
        ClipboardManager clipboardManager = fj0Var.d;
        if (!fj0Var.a) {
            clipboardManager = null;
        }
        if (clipboardManager == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (fj0Var.b == yx.d(primaryClipDescription)) {
                return;
            } else {
                fj0Var.b = yx.d(primaryClipDescription);
            }
        }
        String str = mj0.a;
        ArrayList arrayListC0 = zk.c0(new jt0[]{(primaryClipDescription.hasMimeType("text/plain") || primaryClipDescription.hasMimeType("text/html")) ? jt0.y : null, primaryClipDescription.hasMimeType("text/html") ? jt0.z : null, primaryClipDescription.hasMimeType("image/*") ? jt0.A : null});
        ArrayList arrayList = new ArrayList(il0.j0(arrayListC0, 10));
        Iterator it = arrayListC0.iterator();
        while (it.hasNext()) {
            arrayList.add(((jt0) it.next()).x);
        }
        lj0Var.sendEvent("onClipboardChanged", vv.d(new Pair[]{new Pair("contentTypes", arrayList)}));
    }
}
