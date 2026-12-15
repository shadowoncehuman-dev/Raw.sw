package defpackage;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tj5 {
    public final SparseArray a = new SparseArray();
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final LinkedHashMap d = new LinkedHashMap();

    public final synchronized boolean a(int i, int i2, int i3, lj5 lj5Var) {
        boolean z;
        mm2 mm2Var = (mm2) this.a.get(i);
        if (mm2Var != null) {
            d(mm2Var);
            mm2Var.m = i3;
            mm2Var.g = lj5Var;
            i(i2, mm2Var);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final synchronized void b(lj5 lj5Var, int i) {
        Map map = (Map) this.d.get(Integer.valueOf(i));
        if (map == null) {
            return;
        }
        map.remove(lj5Var);
        if (map.isEmpty()) {
            this.d.remove(Integer.valueOf(i));
        }
    }

    public final synchronized void c(lj5 lj5Var, int i) {
        mm2 mm2Var = (mm2) this.a.get(i);
        if (mm2Var != null) {
            if (!t73.d(mm2Var.g, lj5Var)) {
            } else {
                d(mm2Var);
            }
        }
    }

    public final synchronized void d(mm2 mm2Var) {
        try {
            Integer num = (Integer) this.b.get(mm2Var.d);
            if (num != null) {
                this.b.remove(mm2Var.d);
                ArrayList arrayList = (ArrayList) this.c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(mm2Var);
                    }
                    if (arrayList.size() == 0) {
                        this.c.remove(num.intValue());
                    }
                }
            }
            if (mm2Var.f != null) {
                UiThreadUtil.runOnUiThread(new jm2(1, mm2Var));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(int i) {
        mm2 mm2Var = (mm2) this.a.get(i);
        if (mm2Var != null) {
            d(mm2Var);
            this.a.remove(i);
        }
    }

    public final synchronized mm2 f(int i) {
        return (mm2) this.a.get(i);
    }

    public final synchronized ArrayList g(View view) {
        ArrayList arrayList;
        int id = view.getId();
        synchronized (this) {
            arrayList = (ArrayList) this.c.get(id);
        }
        return arrayList;
        return arrayList;
    }

    public final void h(mm2 mm2Var) {
        boolean z;
        synchronized (this) {
            this.a.put(mm2Var.d, mm2Var);
            Map map = (Map) this.d.get(Integer.valueOf(mm2Var.d));
            z = false;
            if (map != null && (!map.isEmpty())) {
                z = true;
            }
        }
        if (z) {
            kh khVar = new kh(this, 10, mm2Var);
            if (UiThreadUtil.isOnUiThread()) {
                khVar.invoke();
            } else {
                UiThreadUtil.runOnUiThread(new h35(6, khVar));
            }
        }
    }

    public final synchronized void i(int i, mm2 mm2Var) {
        try {
            if (this.b.get(mm2Var.d) != null) {
                throw new IllegalStateException(("Handler " + mm2Var + " already attached").toString());
            }
            this.b.put(mm2Var.d, Integer.valueOf(i));
            Object obj = this.c.get(i);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(mm2Var);
                this.c.put(i, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(mm2Var);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
