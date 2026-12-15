package defpackage;

import android.media.AudioManager;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ho implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ho(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        yn ynVar;
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                oo ooVar = (oo) obj;
                ooVar.getClass();
                if (i == -3 || i == -2) {
                    if (i != -2 && ((ynVar = ooVar.d) == null || ynVar.a != 1)) {
                        ooVar.b(4);
                    } else {
                        ey1 ey1Var = ooVar.c;
                        if (ey1Var != null) {
                            p57 p57Var = ey1Var.E;
                            p57Var.getClass();
                            o57 o57VarB = p57.b();
                            o57VarB.a = p57Var.a.obtainMessage(33, 0, 0);
                            o57VarB.b();
                        }
                        ooVar.b(3);
                    }
                } else if (i == -1) {
                    ey1 ey1Var2 = ooVar.c;
                    if (ey1Var2 != null) {
                        p57 p57Var2 = ey1Var2.E;
                        p57Var2.getClass();
                        o57 o57VarB2 = p57.b();
                        o57VarB2.a = p57Var2.a.obtainMessage(33, -1, 0);
                        o57VarB2.b();
                    }
                    ooVar.a();
                    ooVar.b(1);
                } else if (i == 1) {
                    ooVar.b(2);
                    ey1 ey1Var3 = ooVar.c;
                    if (ey1Var3 != null) {
                        p57 p57Var3 = ey1Var3.E;
                        p57Var3.getClass();
                        o57 o57VarB3 = p57.b();
                        o57VarB3.a = p57Var3.a.obtainMessage(33, 1, 0);
                        o57VarB3.b();
                    }
                } else {
                    bv0.t("Unknown focus change type: ", i, "AudioFocusManager");
                }
                break;
            default:
                bq bqVar = (bq) obj;
                qj8.q(bqVar.getAppContext().h, null, null, new z7(i, bqVar, null), 3);
                break;
        }
    }
}
