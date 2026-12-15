package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gn2 implements Handler.Callback {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ gn2(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                hn2 hn2Var = (hn2) this.y;
                int i = message.what;
                if (i == 1) {
                    hn2Var.b((fn2) message.obj);
                    return true;
                }
                if (i == 2) {
                    hn2Var.d.k((fn2) message.obj);
                }
                return false;
            case NotificationsService.ERROR_CODE /* 1 */:
                if (message.what == 0) {
                    j7 j7Var = (j7) this.y;
                    if (message.obj == null) {
                        synchronized (j7Var.a) {
                            try {
                                throw null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    q80.b();
                }
                return false;
            case 2:
                int i2 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i2);
                }
                yo8 yo8Var = (yo8) this.y;
                synchronized (yo8Var) {
                    try {
                        vq8 vq8Var = (vq8) yo8Var.B.get(i2);
                        if (vq8Var != null) {
                            yo8Var.B.remove(i2);
                            yo8Var.c();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (vq8Var.e) {
                                    case NotificationsService.SUCCESS_CODE /* 0 */:
                                        if (!data.getBoolean("ack", false)) {
                                            vq8Var.b(new lr8("Invalid response to one way request", null));
                                        } else {
                                            vq8Var.c(null);
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle("data");
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        vq8Var.c(bundle);
                                        break;
                                }
                            } else {
                                vq8Var.b(new lr8("Not supported by GmsCore", null));
                            }
                        } else {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return true;
            default:
                int i3 = message.what;
                if (i3 == 0) {
                    yp8 yp8Var = (yp8) this.y;
                    synchronized (yp8Var.a) {
                        try {
                            qm8 qm8Var = (qm8) message.obj;
                            sn8 sn8Var = (sn8) yp8Var.a.get(qm8Var);
                            if (sn8Var != null && sn8Var.x.isEmpty()) {
                                if (sn8Var.z) {
                                    qm8 qm8Var2 = sn8Var.B;
                                    yp8 yp8Var2 = sn8Var.D;
                                    yp8Var2.c.removeMessages(1, qm8Var2);
                                    yp8Var2.d.x(yp8Var2.b, sn8Var);
                                    sn8Var.z = false;
                                    sn8Var.y = 2;
                                }
                                yp8Var.a.remove(qm8Var);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return true;
                }
                if (i3 != 1) {
                    return false;
                }
                yp8 yp8Var3 = (yp8) this.y;
                synchronized (yp8Var3.a) {
                    try {
                        qm8 qm8Var3 = (qm8) message.obj;
                        sn8 sn8Var2 = (sn8) yp8Var3.a.get(qm8Var3);
                        if (sn8Var2 != null && sn8Var2.y == 3) {
                            String strValueOf = String.valueOf(qm8Var3);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(strValueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName2 = sn8Var2.C;
                            if (componentName2 == null) {
                                qm8Var3.getClass();
                            } else {
                                componentName = componentName2;
                            }
                            if (componentName == null) {
                                String str = qm8Var3.b;
                                lq7.l(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            sn8Var2.onServiceDisconnected(componentName);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return true;
        }
    }
}
