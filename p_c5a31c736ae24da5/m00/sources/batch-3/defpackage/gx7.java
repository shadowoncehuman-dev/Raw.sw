package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gx7 implements ComponentCallbacks2 {
    public final LinkedHashMap x;
    public final hx7 y;

    public gx7(List list) {
        int iQ = y14.Q(il0.j0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (Object obj : list) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.x = new LinkedHashMap(linkedHashMap);
        this.y = null;
    }

    public final synchronized ViewManager a(String str) {
        try {
            str.getClass();
            ViewManager viewManager = (ViewManager) this.x.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String strConcat = "RCT".concat(str);
            ViewManager viewManager2 = (ViewManager) this.x.get(strConcat);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.y == null) {
                throw new bz2("No ViewManager found for class ".concat(str));
            }
            ViewManager viewManagerB = b(str);
            if (viewManagerB != null) {
                return viewManagerB;
            }
            ViewManager viewManagerB2 = b(strConcat);
            if (viewManagerB2 != null) {
                return viewManagerB2;
            }
            throw new bz2("Can't find ViewManager '" + str + "' nor '" + strConcat + "' in ViewManagerRegistry, existing names are: " + ((r57) this.y).H());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ViewManager b(String str) {
        hx7 hx7Var = this.y;
        ViewManager viewManagerG = hx7Var != null ? ((r57) hx7Var).G(str) : null;
        if (viewManagerG != null) {
            this.x.put(str, viewManagerG);
        }
        return viewManagerG;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.x.values());
        }
        dx7 dx7Var = new dx7(1, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            dx7Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new ex7(1, dx7Var));
        }
    }

    public gx7(hx7 hx7Var) {
        this.x = new LinkedHashMap();
        this.y = hx7Var;
    }
}
