package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq1 implements mn7 {
    public final Object a;
    public final Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public final Object i;
    public final Object j;

    public aq1(wx1 wx1Var, rx1 rx1Var, j57 j57Var, int i, int i2, int i3, int i4) {
        this.a = wx1Var;
        this.c = rx1Var;
        this.d = j57Var;
        this.e = new hb7();
        this.f = j57Var.a(wx1Var.u, new lt3(1, this));
        this.g = new y17(this, i);
        this.h = new z17(this, i2);
        this.i = new a27(this, i3);
        this.j = new b27(this, i4);
        x17 x17Var = new x17(this);
        this.b = x17Var;
        wx1Var.n.a(x17Var);
    }

    @Override // defpackage.mn7
    public ko8 a() {
        return (yp1) this.a;
    }

    @Override // defpackage.mn7
    public List b() {
        return (List) ((z47) this.j).getValue();
    }

    @Override // defpackage.mn7
    public boolean c() {
        return false;
    }

    @Override // defpackage.mn7
    public rn7 d() {
        return (rn7) ((z47) this.i).getValue();
    }

    public xw7 e() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.i;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.j;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(y14.Q(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            f47 f47Var = ((em) entry.getValue()).c;
            if (f47Var == null) {
                p70.s("Required value was null.");
                return null;
            }
            linkedHashMap3.put(key, f47Var);
        }
        LinkedHashMap linkedHashMapW = x14.W(linkedHashMap, linkedHashMap3);
        Iterator it = linkedHashMapW.entrySet().iterator();
        while (it.hasNext()) {
            tw twVar = (tw) ((Map.Entry) it.next()).getValue();
            twVar.getClass();
            twVar.g = rh5.x;
            ((hd) twVar).d = (lh7) this.b;
            ((hd) twVar).c = true;
        }
        return new xw7(new l82(8, this), yh7.q((nh3) this.a), (LinkedHashMap) this.e, (String) this.c, (Function1) this.f, (jm4) this.h, (Function1) this.g, gl0.b1(linkedHashMapW.values()));
    }

    public LinkedHashMap f() {
        return (LinkedHashMap) this.i;
    }

    public LinkedHashMap g() {
        return (LinkedHashMap) this.e;
    }

    public View h(Context context, mh mhVar, Throwable th) {
        nh3 nh3Var = (nh3) this.a;
        Log.e("ExpoModulesCore", "Couldn't create view of type " + nh3Var, th);
        lx3 lx3VarF = mhVar.f();
        if (lx3VarF != null) {
            lx3VarF.b(ix3.D, String.valueOf(th.getMessage()), th);
        }
        if (ViewGroup.class.isAssignableFrom(yh7.q(nh3Var))) {
            context.getClass();
            return new gt1(context);
        }
        context.getClass();
        return new cu1(context);
    }

    public aq1(nh3 nh3Var, lh7 lh7Var, ih7 ih7Var) {
        nh3Var.getClass();
        this.a = nh3Var;
        this.b = lh7Var;
        this.d = ih7Var;
        String strJ = nh3Var.j();
        this.c = strJ == null ? yh7.q(nh3Var).getSimpleName() : strJ;
        this.e = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public aq1(yp1 yp1Var, UUID uuid, String str, Date date, String str2, JSONArray jSONArray, Uri uri, Map map) {
        this.a = yp1Var;
        this.b = uuid;
        this.c = str;
        this.e = date;
        this.d = str2;
        this.f = jSONArray;
        this.g = uri;
        this.h = map;
        this.i = new z47(new zp1(this, 0));
        this.j = new z47(new zp1(this, 1));
    }
}
