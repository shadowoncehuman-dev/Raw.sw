package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w00 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int x = 1;
    public final Object y;

    public w00(x00 x00Var) {
        this.y = new WeakReference(x00Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((x00) weakReference.get()).g(true);
                }
                break;
            default:
                ((f92) obj).L0.g(true);
                break;
        }
    }

    public w00(f92 f92Var) {
        this.y = f92Var;
    }
}
