package defpackage;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y25 implements c73, p25, ar3 {
    public final Context a;
    public uj7 b;
    public boolean c;
    public w25 d;
    public String[] e;
    public final LinkedList f;
    public u25 g;
    public SharedPreferences h;

    public y25(Context context) {
        context.getClass();
        this.a = context;
        this.f = new LinkedList();
    }

    public final List c() {
        return hl0.S(p25.class);
    }

    public final void d(uf4 uf4Var) {
        HashMap map = uf4Var.a;
        uj7 uj7Var = (uj7) map.get(uj7.class);
        if (uj7Var == null) {
            a66.m("Couldn't find implementation for ActivityProvider.");
            return;
        }
        this.b = uj7Var;
        ((uj7) map.get(uj7.class)).b(this);
        SharedPreferences sharedPreferences = this.a.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0);
        sharedPreferences.getClass();
        this.h = sharedPreferences;
    }

    public final void f(String[] strArr) {
        SharedPreferences sharedPreferences = this.h;
        if (sharedPreferences == null) {
            t73.J("mAskedPermissionsCache");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : strArr) {
            editorEdit.putBoolean(str, true);
        }
        editorEdit.commit();
    }

    public final void g(u25 u25Var, String[] strArr) {
        strArr.getClass();
        u25Var.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        f(strArr2);
        uj7 uj7Var = this.b;
        ComponentCallbacks2 currentActivity = uj7Var != null ? uj7Var.a.getCurrentActivity() : null;
        if (currentActivity instanceof n25) {
            synchronized (this) {
                try {
                    if (this.g != null) {
                        this.f.add(new Pair(strArr2, u25Var));
                    } else {
                        this.g = u25Var;
                        ((qm5) ((n25) currentActivity)).t(strArr2, 13, new k84(6, this));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = -1;
        }
        u25Var.a(k(strArr2, iArr));
    }

    public final void h(u25 u25Var, String... strArr) {
        if (strArr.length == 0) {
            u25Var.a(new LinkedHashMap());
            return;
        }
        if (!zk.R("android.permission.WRITE_SETTINGS", strArr)) {
            g(new w25(u25Var, this), strArr);
            return;
        }
        ArrayList arrayListY0 = zk.y0(strArr);
        arrayListY0.remove("android.permission.WRITE_SETTINGS");
        String[] strArr2 = (String[]) arrayListY0.toArray(new String[0]);
        w25 w25Var = new w25(this, u25Var);
        Context context = this.a;
        if (Settings.System.canWrite(context.getApplicationContext())) {
            if (strArr2.length == 0) {
                w25Var.a(new LinkedHashMap());
                return;
            } else {
                g(new w25(w25Var, this), strArr2);
                return;
            }
        }
        if (this.d != null) {
            a66.m("Another permissions request is in progress. Await the old request and then try again.");
            return;
        }
        this.d = w25Var;
        this.e = strArr2;
        f(new String[]{"android.permission.WRITE_SETTINGS"});
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        this.c = true;
        context.startActivity(intent);
    }

    public final t25 i(int i, String str) {
        int i2;
        boolean z = true;
        if (i == 0) {
            i2 = 1;
        } else {
            SharedPreferences sharedPreferences = this.h;
            if (sharedPreferences == null) {
                t73.J("mAskedPermissionsCache");
                throw null;
            }
            i2 = sharedPreferences.getBoolean(str, false) ? 3 : 2;
        }
        if (i2 == 3) {
            SharedPreferences sharedPreferences2 = this.h;
            if (sharedPreferences2 == null) {
                t73.J("mAskedPermissionsCache");
                throw null;
            }
            if (sharedPreferences2.getBoolean("blocked:" + str, false)) {
                z = false;
            }
        }
        return new t25(i2, z);
    }

    public final void j(u25 u25Var, String... strArr) {
        int iN;
        boolean zCanWrite;
        Activity currentActivity;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            boolean zD = t73.d(str, "android.permission.WRITE_SETTINGS");
            Context context = this.a;
            if (zD) {
                zCanWrite = Settings.System.canWrite(context.getApplicationContext());
            } else {
                uj7 uj7Var = this.b;
                if (uj7Var == null || (currentActivity = uj7Var.a.getCurrentActivity()) == null || !(currentActivity instanceof n25)) {
                    str.getClass();
                    iN = lq7.n(context, str);
                } else {
                    iN = lq7.n(currentActivity, str);
                }
                zCanWrite = iN == 0;
            }
            arrayList.add(Integer.valueOf(zCanWrite ? 0 : -1));
        }
        u25Var.a(k(strArr, gl0.a1(arrayList)));
    }

    public final HashMap k(String[] strArr, int[] iArr) {
        HashMap map = new HashMap();
        iArr.getClass();
        strArr.getClass();
        int iMin = Math.min(iArr.length, strArr.length);
        ArrayList<Pair> arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int i2 = iArr[i];
            arrayList.add(new Pair(Integer.valueOf(i2), strArr[i]));
        }
        for (Pair pair : arrayList) {
            int iIntValue = ((Number) pair.x).intValue();
            String str = (String) pair.y;
            map.put(str, i(iIntValue, str));
        }
        return map;
    }

    public final void onHostResume() {
        if (this.c) {
            this.c = false;
            w25 w25Var = this.d;
            w25Var.getClass();
            String[] strArr = this.e;
            strArr.getClass();
            this.d = null;
            this.e = null;
            if (strArr.length == 0) {
                w25Var.a(new LinkedHashMap());
            } else {
                g(w25Var, strArr);
            }
        }
    }

    public final void onHostDestroy() {
    }

    public final void onHostPause() {
    }
}
