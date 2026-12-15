package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cd2 implements ds0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ds0
    public final void accept(Object obj) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                dd2 dd2Var = (dd2) obj;
                if (dd2Var == null) {
                    dd2Var = new dd2(-3);
                }
                ((ba5) this.b).R0(dd2Var);
                return;
            default:
                dd2 dd2Var2 = (dd2) obj;
                synchronized (ed2.c) {
                    try {
                        np6 np6Var = ed2.d;
                        ArrayList arrayList = (ArrayList) np6Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        np6Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((ds0) arrayList.get(i)).accept(dd2Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
