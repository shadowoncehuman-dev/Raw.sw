package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hj8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ yo8 y;

    public /* synthetic */ hj8(yo8 yo8Var, int i) {
        this.x = i;
        this.y = yo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                yo8 yo8Var = this.y;
                synchronized (yo8Var) {
                    if (yo8Var.x == 1) {
                        yo8Var.a("Timed out while binding");
                    }
                    break;
                }
                return;
            default:
                this.y.a("Service disconnected");
                return;
        }
        while (true) {
            yo8 yo8Var2 = this.y;
            synchronized (yo8Var2) {
                try {
                    if (yo8Var2.x != 2) {
                        return;
                    }
                    if (yo8Var2.A.isEmpty()) {
                        yo8Var2.c();
                        return;
                    }
                    vq8 vq8Var = (vq8) yo8Var2.A.poll();
                    yo8Var2.B.put(vq8Var.a, vq8Var);
                    ((ScheduledExecutorService) yo8Var2.C.c).schedule(new e98(yo8Var2, vq8Var, 19, false), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(vq8Var)));
                    }
                    mr8 mr8Var = yo8Var2.C;
                    Messenger messenger = yo8Var2.y;
                    int i = vq8Var.c;
                    Context context = (Context) mr8Var.b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = vq8Var.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", vq8Var.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", vq8Var.d);
                    messageObtain.setData(bundle);
                    try {
                        ca7 ca7Var = yo8Var2.z;
                        Messenger messenger2 = (Messenger) ca7Var.x;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            he8 he8Var = (he8) ca7Var.y;
                            if (he8Var == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = he8Var.x;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        yo8Var2.a(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
