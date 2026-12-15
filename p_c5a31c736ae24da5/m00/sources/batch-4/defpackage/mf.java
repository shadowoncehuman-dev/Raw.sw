package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mf extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ mf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((nf) obj).j();
                break;
            case 1:
                if (!isInitialStickyBroadcast()) {
                    xf7 xf7Var = (xf7) obj;
                    xf7Var.e(co.c(context, intent, (yn) xf7Var.j, (AudioDeviceInfo) xf7Var.i));
                }
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                context.getClass();
                intent.getClass();
                mz mzVar = (mz) obj;
                switch (mzVar.g) {
                    case 0:
                        String action = intent.getAction();
                        if (action != null) {
                            fa2.m().a(nz.a, "Received ".concat(action));
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        mzVar.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case -54942926:
                                    if (action.equals("android.os.action.DISCHARGING")) {
                                        mzVar.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case 948344062:
                                    if (action.equals("android.os.action.CHARGING")) {
                                        mzVar.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                                case 1019184907:
                                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        mzVar.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 1:
                        if (intent.getAction() != null) {
                            fa2.m().a(oz.a, "Received " + intent.getAction());
                            String action2 = intent.getAction();
                            if (action2 != null) {
                                int iHashCode = action2.hashCode();
                                if (iHashCode != -1980154005) {
                                    if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                        mzVar.b(Boolean.FALSE);
                                    }
                                    break;
                                } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    mzVar.b(Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (intent.getAction() != null) {
                            fa2.m().a(o07.a, "Received " + intent.getAction());
                            String action3 = intent.getAction();
                            if (action3 != null) {
                                int iHashCode2 = action3.hashCode();
                                if (iHashCode2 != -1181163412) {
                                    if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                        mzVar.b(Boolean.TRUE);
                                    }
                                    break;
                                } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    mzVar.b(Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                        break;
                }
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                    ((b54) ((j18) ((x74) obj).k.z).y).a.dispatchMediaButtonEvent(keyEvent);
                }
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ((Executor) ((wn4) obj).c).execute(new j03(this, 21, context));
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                context.getClass();
                intent.getClass();
                if (intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2) != 2) {
                    ((wo) obj).invoke();
                }
                break;
            default:
                ni8 ni8Var = (ni8) obj;
                if (intent != null) {
                    String action4 = intent.getAction();
                    if (action4 != null) {
                        int iHashCode3 = action4.hashCode();
                        if (iHashCode3 != -1928239649) {
                            if (iHashCode3 == 1279883384 && action4.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                                yg8 yg8Var = ni8Var.C;
                                ni8.g(yg8Var);
                                yg8Var.L.b("[sgtm] App Receiver notified batches are available");
                                ii8 ii8Var = ni8Var.D;
                                ni8.g(ii8Var);
                                ii8Var.p1(new d97(17, this));
                            }
                            break;
                        } else if (action4.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                            mq8.a();
                            if (ni8Var.A.q1(null, xf8.Q0)) {
                                yg8 yg8Var2 = ni8Var.C;
                                ni8.g(yg8Var2);
                                yg8Var2.L.b("App receiver notified triggers are available");
                                ii8 ii8Var2 = ni8Var.D;
                                ni8.g(ii8Var2);
                                ii8Var2.p1(new d97(18, ni8Var));
                                break;
                            }
                        }
                        yg8 yg8Var3 = ni8Var.C;
                        ni8.g(yg8Var3);
                        yg8Var3.G.b("App receiver called with unknown action");
                    } else {
                        yg8 yg8Var4 = ni8Var.C;
                        ni8.g(yg8Var4);
                        yg8Var4.G.b("App receiver called with null action");
                    }
                } else {
                    yg8 yg8Var5 = ni8Var.C;
                    ni8.g(yg8Var5);
                    yg8Var5.G.b("App receiver called with null intent");
                }
                break;
        }
    }

    public /* synthetic */ mf(Object obj, boolean z, int i) {
        this.a = i;
        this.b = obj;
    }
}
