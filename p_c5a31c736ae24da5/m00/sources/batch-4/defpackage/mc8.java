package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mc8 extends nm5 {
    public final /* synthetic */ ox b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc8(ox oxVar, Looper looper) {
        super(looper, 5);
        this.b = oxVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        ka8 ka8Var;
        ox oxVar = this.b;
        int i = oxVar.T.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (ka8Var = (ka8) message.obj) != null) {
                synchronized (ka8Var) {
                    ka8Var.a = null;
                }
                ox oxVar2 = ka8Var.c;
                synchronized (oxVar2.I) {
                    oxVar2.I.remove(ka8Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !oxVar.c()) {
            ka8 ka8Var2 = (ka8) message.obj;
            if (ka8Var2 != null) {
                synchronized (ka8Var2) {
                    ka8Var2.a = null;
                }
                ox oxVar3 = ka8Var2.c;
                synchronized (oxVar3.I) {
                    oxVar3.I.remove(ka8Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            oxVar.Q = new xp0(message.arg2, null, null);
            if (!oxVar.R && !TextUtils.isEmpty(oxVar.t()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(oxVar.t());
                    if (!oxVar.R) {
                        oxVar.y(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            xp0 xp0Var = oxVar.Q;
            if (xp0Var == null) {
                xp0Var = new xp0(8, null, null);
            }
            oxVar.G.x(xp0Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            xp0 xp0Var2 = oxVar.Q;
            if (xp0Var2 == null) {
                xp0Var2 = new xp0(8, null, null);
            }
            oxVar.G.x(xp0Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            oxVar.G.x(new xp0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            oxVar.y(5, null);
            lx lxVar = oxVar.L;
            if (lxVar != null) {
                lxVar.e(message.arg2);
            }
            System.currentTimeMillis();
            oxVar.x(5, 1, null);
            return;
        }
        if (i4 == 2 && !oxVar.isConnected()) {
            ka8 ka8Var3 = (ka8) message.obj;
            if (ka8Var3 != null) {
                synchronized (ka8Var3) {
                    ka8Var3.a = null;
                }
                ox oxVar4 = ka8Var3.c;
                synchronized (oxVar4.I) {
                    oxVar4.I.remove(ka8Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", dr0.m(new StringBuilder(String.valueOf(i5).length() + 34), "Don't know how to handle message: ", i5), new Exception());
            return;
        }
        ka8 ka8Var4 = (ka8) message.obj;
        synchronized (ka8Var4) {
            try {
                bool = ka8Var4.a;
                if (ka8Var4.b) {
                    String string = ka8Var4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            ox oxVar5 = ka8Var4.f;
            int i6 = ka8Var4.d;
            if (i6 != 0) {
                oxVar5.y(1, null);
                Bundle bundle = ka8Var4.e;
                ka8Var4.b(new xp0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!ka8Var4.a()) {
                oxVar5.y(1, null);
                ka8Var4.b(new xp0(8, null, null));
            }
        }
        synchronized (ka8Var4) {
            ka8Var4.b = true;
        }
        synchronized (ka8Var4) {
            ka8Var4.a = null;
        }
        ox oxVar6 = ka8Var4.c;
        synchronized (oxVar6.I) {
            oxVar6.I.remove(ka8Var4);
        }
    }
}
