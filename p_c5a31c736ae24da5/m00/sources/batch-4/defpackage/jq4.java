package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jq4 implements Handler.Callback, ServiceConnection {
    public final Context x;
    public final Handler y;
    public final HashMap z = new HashMap();
    public HashSet A = new HashSet();

    public jq4(Context context) {
        this.x = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.y = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(iq4 iq4Var) {
        boolean z;
        ArrayDeque arrayDeque = iq4Var.d;
        ComponentName componentName = iq4Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (iq4Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.x;
            boolean zBindService = context.bindService(component, this, 33);
            iq4Var.b = zBindService;
            if (zBindService) {
                iq4Var.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = iq4Var.b;
        }
        if (!z || iq4Var.c == null) {
            b(iq4Var);
            return;
        }
        while (true) {
            gq4 gq4Var = (gq4) arrayDeque.peek();
            if (gq4Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + gq4Var);
                }
                gq4Var.a(iq4Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(iq4Var);
    }

    public final void b(iq4 iq4Var) {
        ComponentName componentName = iq4Var.a;
        ArrayDeque arrayDeque = iq4Var.d;
        Handler handler = this.y;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = iq4Var.e;
        int i2 = i + 1;
        iq4Var.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + iq4Var.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        qw2 qw2Var = null;
        if (i == 0) {
            gq4 gq4Var = (gq4) message.obj;
            String string = Settings.Secure.getString(this.x.getContentResolver(), "enabled_notification_listeners");
            synchronized (kq4.c) {
                try {
                    if (string != null && !string.equals(kq4.d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        kq4.e = hashSet2;
                        kq4.d = string;
                    }
                    hashSet = kq4.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!hashSet.equals(this.A)) {
                this.A = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.x.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.z.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.z.put(componentName2, new iq4(componentName2));
                    }
                }
                Iterator it = this.z.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        iq4 iq4Var = (iq4) entry.getValue();
                        if (iq4Var.b) {
                            this.x.unbindService(this);
                            iq4Var.b = false;
                        }
                        iq4Var.c = null;
                        it.remove();
                    }
                }
            }
            for (iq4 iq4Var2 : this.z.values()) {
                iq4Var2.d.add(gq4Var);
                a(iq4Var2);
            }
        } else if (i == 1) {
            hq4 hq4Var = (hq4) message.obj;
            ComponentName componentName3 = hq4Var.a;
            IBinder iBinder = hq4Var.b;
            iq4 iq4Var3 = (iq4) this.z.get(componentName3);
            if (iq4Var3 != null) {
                int i2 = pw2.g;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(qw2.e);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof qw2)) {
                        ow2 ow2Var = new ow2();
                        ow2Var.g = iBinder;
                        qw2Var = ow2Var;
                    } else {
                        qw2Var = (qw2) iInterfaceQueryLocalInterface;
                    }
                }
                iq4Var3.c = qw2Var;
                iq4Var3.e = 0;
                a(iq4Var3);
                return true;
            }
        } else if (i == 2) {
            iq4 iq4Var4 = (iq4) this.z.get((ComponentName) message.obj);
            if (iq4Var4 != null) {
                if (iq4Var4.b) {
                    this.x.unbindService(this);
                    iq4Var4.b = false;
                }
                iq4Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            iq4 iq4Var5 = (iq4) this.z.get((ComponentName) message.obj);
            if (iq4Var5 != null) {
                a(iq4Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.y.obtainMessage(1, new hq4(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.y.obtainMessage(2, componentName).sendToTarget();
    }
}
