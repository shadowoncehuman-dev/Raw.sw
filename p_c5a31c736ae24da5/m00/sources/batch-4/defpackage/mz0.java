package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mz0 implements ServiceConnection {
    public final d68 A = new d68(11);
    public final d68 B = new d68(11);
    public Context x;
    public final ReactApplicationContext y;
    public String z;

    public mz0(ReactApplicationContext reactApplicationContext) {
        this.y = reactApplicationContext;
    }

    public final void a() {
        if (this.z != null) {
            this.y.unbindService(this);
        }
        this.z = null;
        d68 d68Var = this.A;
        d68Var.z = null;
        ((LinkedList) d68Var.y).clear();
        d68 d68Var2 = this.B;
        d68Var2.z = null;
        ((LinkedList) d68Var2.y).clear();
    }

    public final void b(String str) {
        String str2 = this.z;
        if (str2 != null && !str2.equals(str)) {
            a();
        }
        if (str.equals(this.z)) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.y;
        this.x = reactApplicationContext.getApplicationContext();
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        reactApplicationContext.bindService(intent, this, 33);
        this.z = str;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        componentName.getClass();
        String packageName = componentName.getPackageName();
        packageName.getClass();
        if (t73.d(packageName, this.z)) {
            a();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        yv2 yv2Var;
        if (this.x == null) {
            a66.m("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = xv2.g;
        if (iBinder == null) {
            yv2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(yv2.b);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof yv2)) {
                wv2 wv2Var = new wv2();
                wv2Var.g = iBinder;
                yv2Var = wv2Var;
            } else {
                yv2Var = (yv2) iInterfaceQueryLocalInterface;
            }
        }
        oz0 oz0Var = new oz0(yv2Var, componentName);
        componentName.getClass();
        String packageName = componentName.getPackageName();
        packageName.getClass();
        if (packageName.equals(this.z)) {
            d68 d68Var = this.A;
            d68Var.z = oz0Var;
            LinkedList linkedList = (LinkedList) d68Var.y;
            for (cs0 cs0Var = (cs0) linkedList.poll(); cs0Var != null; cs0Var = (cs0) linkedList.poll()) {
                cs0Var.apply(d68Var.z);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        String packageName = componentName.getPackageName();
        packageName.getClass();
        if (t73.d(packageName, this.z)) {
            a();
        }
    }
}
