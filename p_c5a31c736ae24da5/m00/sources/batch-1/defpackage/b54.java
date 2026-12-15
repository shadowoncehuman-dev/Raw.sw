package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b54 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final c74 e;

    public b54(Context context, c74 c74Var) {
        kw2 kw2Var;
        this.e = c74Var;
        MediaController mediaController = new MediaController(context, c74Var.y);
        this.a = mediaController;
        synchronized (c74Var.x) {
            kw2Var = c74Var.z;
        }
        if (kw2Var == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a54(this));
        }
    }

    public final void a() {
        kw2 kw2Var;
        ArrayList arrayList = this.c;
        c74 c74Var = this.e;
        synchronized (c74Var.x) {
            kw2Var = c74Var.z;
        }
        if (kw2Var == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
        } else if (it.next() != null) {
            q80.b();
        } else {
            this.d.put(null, new z44());
            throw null;
        }
    }
}
