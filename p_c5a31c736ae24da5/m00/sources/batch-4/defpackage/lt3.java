package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lt3 implements Handler.Callback {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ lt3(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                pt3 pt3Var = (pt3) obj;
                nt3 nt3Var = pt3Var.c;
                nt3Var.getClass();
                for (ot3 ot3Var : pt3Var.d) {
                    if (!ot3Var.d && ot3Var.c) {
                        ua2 ua2VarG = ot3Var.b.g();
                        ot3Var.b = new b40(4);
                        ot3Var.c = false;
                        nt3Var.i(ot3Var.a, ua2VarG);
                    }
                    p57 p57Var = pt3Var.b;
                    p57Var.getClass();
                    if (p57Var.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                aq1 aq1Var = (aq1) obj;
                int i2 = message.what;
                if (i2 == 1) {
                    ((y17) aq1Var.g).a();
                } else if (i2 == 2) {
                    ((z17) aq1Var.h).a();
                } else if (i2 == 3) {
                    ((a27) aq1Var.i).a();
                } else {
                    if (i2 != 4) {
                        return false;
                    }
                    ((b27) aq1Var.j).a();
                }
                return true;
        }
    }
}
