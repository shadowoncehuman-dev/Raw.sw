package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wn4 {
    public static wn4 f;
    public int a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public wn4(Context context) {
        Executor executorR = vv.r();
        this.c = executorR;
        this.d = new CopyOnWriteArrayList();
        this.e = new Object();
        this.a = 0;
        executorR.execute(new j03(this, 20, context));
    }

    public static synchronized wn4 b(Context context) {
        try {
            if (f == null) {
                f = new wn4(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public z98 a() {
        Intent intent = (Intent) this.c;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.b);
        ((vo4) this.d).getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = (Bundle) this.e;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.a);
        String strA = nz0.a();
        if (!TextUtils.isEmpty(strA)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", strA);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        return new z98(11, intent);
    }

    public int c() {
        int i;
        synchronized (this.e) {
            i = this.a;
        }
        return i;
    }

    public void d(int i) {
        CopyOnWriteArrayList<vn4> copyOnWriteArrayList = (CopyOnWriteArrayList) this.d;
        for (vn4 vn4Var : copyOnWriteArrayList) {
            if (vn4Var.a.get() == null) {
                copyOnWriteArrayList.remove(vn4Var);
            }
        }
        synchronized (this.e) {
            try {
                if (this.b && this.a == i) {
                    return;
                }
                this.b = true;
                this.a = i;
                for (vn4 vn4Var2 : (CopyOnWriteArrayList) this.d) {
                    vn4Var2.b.execute(new lt1(27, vn4Var2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wn4() {
        this.c = new Intent("android.intent.action.VIEW");
        this.d = new vo4(19);
        this.a = 0;
        this.b = true;
    }
}
