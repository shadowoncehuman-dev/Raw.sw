package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sn0 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ xf2 h;

    public sn0(xf2 xf2Var) {
        this.h = xf2Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        v7 v7Var = (v7) this.e.get(str);
        if ((v7Var != null ? v7Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                v7Var.a.h(v7Var.b.M(i2, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new h7(i2, intent));
        return true;
    }

    public final void b(int i, t78 t78Var, Object obj) {
        Bundle bundleExtra;
        IntentSender.SendIntentException e;
        int i2;
        xf2 xf2Var = this.h;
        j7 j7VarD = t78Var.D(xf2Var, obj);
        if (j7VarD != null) {
            new Handler(Looper.getMainLooper()).post(new th(this, i, j7VarD, 1));
            return;
        }
        Intent intentU = t78Var.u(xf2Var, obj);
        if (intentU.getExtras() != null) {
            Bundle extras = intentU.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentU.setExtrasClassLoader(xf2Var.getClassLoader());
            }
        }
        if (intentU.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentU.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentU.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentU.getAction())) {
            String[] stringArrayExtra = intentU.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            lq7.G(xf2Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentU.getAction())) {
            xf2Var.startActivityForResult(intentU, i, bundle);
            return;
        }
        v63 v63Var = (v63) intentU.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            v63Var.getClass();
            i2 = i;
            try {
                xf2Var.startIntentSenderForResult(v63Var.x, i2, v63Var.y, v63Var.z, v63Var.A, 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new th(this, i2, e, 2));
            }
        } catch (IntentSender.SendIntentException e3) {
            e = e3;
            i2 = i;
        }
    }

    public final x7 c(String str, t78 t78Var, i7 i7Var) {
        d(str);
        this.e.put(str, new v7(i7Var, t78Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            i7Var.h(obj);
        }
        Bundle bundle = this.g;
        h7 h7Var = (h7) to.r(str, bundle);
        if (h7Var != null) {
            bundle.remove(str);
            i7Var.h(t78Var.M(h7Var.x, h7Var.y));
        }
        return new x7(this, str, t78Var, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (rq0) ij6.S(new u7(0))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        a66.k("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbN = bv0.n("Dropping pending result for request ", str, ": ");
            sbN.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbN.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((h7) to.r(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        w7 w7Var = (w7) linkedHashMap2.get(str);
        if (w7Var != null) {
            ArrayList arrayList = w7Var.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w7Var.a.f((br3) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
