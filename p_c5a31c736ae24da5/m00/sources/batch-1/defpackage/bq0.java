package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bq0 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public final x84 a;
    public final kk6 b;
    public final m55 c;
    public final m55 d;
    public final Bundle e;
    public final Bundle f;
    public final i75 g;
    public final e33 h;
    public final e33 i;
    public final MediaSession.Token j;
    public final e33 k;

    static {
        String str = sq7.a;
        l = Integer.toString(0, 36);
        m = Integer.toString(1, 36);
        n = Integer.toString(2, 36);
        o = Integer.toString(9, 36);
        p = Integer.toString(14, 36);
        q = Integer.toString(13, 36);
        r = Integer.toString(3, 36);
        s = Integer.toString(4, 36);
        t = Integer.toString(5, 36);
        u = Integer.toString(6, 36);
        v = Integer.toString(11, 36);
        w = Integer.toString(7, 36);
        x = Integer.toString(8, 36);
        Integer.toString(10, 36);
        y = Integer.toString(12, 36);
    }

    public bq0(x84 x84Var, e33 e33Var, e33 e33Var2, e33 e33Var3, kk6 kk6Var, m55 m55Var, m55 m55Var2, Bundle bundle, Bundle bundle2, i75 i75Var, MediaSession.Token token) {
        this.a = x84Var;
        this.h = e33Var;
        this.i = e33Var2;
        this.k = e33Var3;
        this.b = kk6Var;
        this.c = m55Var;
        this.d = m55Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = i75Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1009001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        e33 e33Var = this.h;
        boolean zIsEmpty = e33Var.isEmpty();
        String str = o;
        if (!zIsEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(e33Var.size());
            Iterator it = e33Var.iterator();
            while (it.hasNext()) {
                arrayList.add(((lm0) it.next()).k());
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        e33 e33Var2 = this.i;
        if (!e33Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(e33Var2.size());
                Iterator it2 = e33Var2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((lm0) it2.next()).k());
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                g06 g06VarG = lm0.g(e33Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(g06VarG.A);
                c33 c33VarM = g06VarG.m(0);
                while (c33VarM.hasNext()) {
                    arrayList3.add(((lm0) c33VarM.next()).k());
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        e33 e33Var3 = this.k;
        if (!e33Var3.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(e33Var3.size());
            Iterator it3 = e33Var3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((lm0) it3.next()).k());
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        kk6 kk6Var = this.b;
        kk6Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        em7 em7VarH = kk6Var.a.h();
        while (em7VarH.hasNext()) {
            arrayList5.add(((jk6) em7VarH.next()).a());
        }
        bundle2.putParcelableArrayList(kk6.b, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        m55 m55Var = this.c;
        bundle.putBundle(str2, m55Var.b());
        String str3 = t;
        m55 m55Var2 = this.d;
        bundle.putBundle(str3, m55Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(ml6.B(m55Var, m55Var2), false, false).f(i));
        bundle.putInt(x, 8);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
