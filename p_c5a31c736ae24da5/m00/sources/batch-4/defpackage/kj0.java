package defpackage;

import android.content.ClipboardManager;
import android.util.Log;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kj0 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ lj0 y;

    public /* synthetic */ kj0(lj0 lj0Var, int i) {
        this.x = i;
        this.y = lj0Var;
    }

    public final Object invoke() {
        int i = this.x;
        Unit unit = null;
        lj0 lj0Var = this.y;
        switch (i) {
            case 0:
                fj0 fj0Var = lj0Var.b;
                if (fj0Var != null) {
                    fj0Var.a = false;
                    return Unit.INSTANCE;
                }
                t73.J("clipboardEventEmitter");
                throw null;
            case 1:
                fj0 fj0Var2 = lj0Var.b;
                if (fj0Var2 != null) {
                    fj0Var2.a = true;
                    return Unit.INSTANCE;
                }
                t73.J("clipboardEventEmitter");
                throw null;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                fj0 fj0Var3 = new fj0(lj0Var);
                lj0Var.b = fj0Var3;
                ClipboardManager clipboardManager = fj0Var3.d;
                if (clipboardManager != null) {
                    clipboardManager.addPrimaryClipChangedListener(fj0Var3.c);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    Log.e(mj0.a, "'CLIPBOARD_SERVICE' unavailable. Events won't be received");
                }
                return Unit.INSTANCE;
            default:
                fj0 fj0Var4 = lj0Var.b;
                if (fj0Var4 == null) {
                    t73.J("clipboardEventEmitter");
                    throw null;
                }
                ClipboardManager clipboardManager2 = fj0Var4.d;
                if (clipboardManager2 != null) {
                    clipboardManager2.removePrimaryClipChangedListener(fj0Var4.c);
                }
                return Unit.INSTANCE;
        }
    }
}
