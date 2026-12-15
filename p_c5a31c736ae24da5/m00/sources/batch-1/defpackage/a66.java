package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import com.facebook.imageutils.TiffUtil;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class a66 implements z76, bs0, kk2, f97, yn0 {
    public final /* synthetic */ int x;
    public static final a66 y = new a66(23);
    public static final a66 z = new a66(24);
    public static final a66 A = new a66(25);
    public static final a66 B = new a66(26);
    public static final a66 C = new a66(27);

    public /* synthetic */ a66(int i) {
        this.x = i;
    }

    public static /* synthetic */ void a() {
        throw new IndexOutOfBoundsException();
    }

    public static /* synthetic */ void b(Object obj, Object obj2, Object obj3, String str) {
        throw new rn3(str + obj + obj2 + obj3 + ')');
    }

    public static /* synthetic */ void c(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void f(String str) throws va6 {
        throw new va6(str);
    }

    public static /* synthetic */ void g(String str, double d) {
        throw new IllegalArgumentException((str + d + ((Object) ".")).toString());
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void i() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) throws IOException {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void k(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void m(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void n(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static void o(hq6 hq6Var) {
        ViewGroup viewGroupI0 = ((ba5) hq6Var.x).I0();
        viewGroupI0.animate().setDuration(wu6.c).alpha(0.0f).setInterpolator(new AccelerateInterpolator()).withEndAction(new wp5(hq6Var, 10, viewGroupI0)).start();
    }

    @Override // defpackage.bs0
    public void accept(Object obj) {
        ((pc6) obj).b.a();
    }

    @Override // defpackage.z76, defpackage.kk2
    public Object apply(Object obj) {
        g06 g06VarG;
        g06 g06VarL;
        int i = 0;
        switch (this.x) {
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        n21 n21VarA = pu.a();
                        n21VarA.G(cursorRawQuery.getString(1));
                        n21VarA.z = kb5.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        n21VarA.y = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(n21VarA.q());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            case 13:
                return e33.o(Integer.valueOf(((sg0) obj).x));
            case 19:
                Bundle bundle = (Bundle) obj;
                ue2 ue2Var = ue2.Q;
                te2 te2Var = new te2();
                if (bundle != null) {
                    ClassLoader classLoader = l70.class.getClassLoader();
                    String str = sq7.a;
                    bundle.setClassLoader(classLoader);
                }
                String string2 = bundle.getString(ue2.R);
                String str2 = ue2Var.a;
                if (string2 == null) {
                    string2 = str2;
                }
                te2Var.a = string2;
                String string3 = bundle.getString(ue2.S);
                String str3 = ue2Var.b;
                if (string3 == null) {
                    string3 = str3;
                }
                te2Var.b = string3;
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(ue2.w0);
                if (parcelableArrayList == null) {
                    g06VarG = g06.B;
                } else {
                    b33 b33VarJ = e33.j();
                    for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                        Bundle bundle2 = (Bundle) parcelableArrayList.get(i2);
                        bundle2.getClass();
                        String string4 = bundle2.getString(fo3.c);
                        String string5 = bundle2.getString(fo3.d);
                        string5.getClass();
                        b33VarJ.c(new fo3(string4, string5));
                    }
                    g06VarG = b33VarJ.g();
                }
                te2Var.c = e33.k(g06VarG);
                String string6 = bundle.getString(ue2.T);
                String str4 = ue2Var.d;
                if (string6 == null) {
                    string6 = str4;
                }
                te2Var.d = string6;
                te2Var.e = bundle.getInt(ue2.U, ue2Var.e);
                te2Var.f = bundle.getInt(ue2.V, ue2Var.f);
                te2Var.g = bundle.getInt(ue2.x0, ue2Var.g);
                te2Var.h = bundle.getInt(ue2.W, ue2Var.h);
                te2Var.i = bundle.getInt(ue2.X, ue2Var.i);
                String string7 = bundle.getString(ue2.Y);
                String str5 = ue2Var.k;
                if (string7 == null) {
                    string7 = str5;
                }
                te2Var.j = string7;
                String string8 = bundle.getString(ue2.Z);
                String str6 = ue2Var.m;
                if (string8 == null) {
                    string8 = str6;
                }
                te2Var.l = je4.p(string8);
                String string9 = bundle.getString(ue2.a0);
                String str7 = ue2Var.n;
                if (string9 == null) {
                    string9 = str7;
                }
                te2Var.m = je4.p(string9);
                te2Var.n = bundle.getInt(ue2.b0, ue2Var.o);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle.getByteArray(ue2.c0 + "_" + Integer.toString(i, 36));
                    if (byteArray == null) {
                        te2Var.p = arrayList2;
                        te2Var.q = (rm1) bundle.getParcelable(ue2.d0);
                        te2Var.r = bundle.getLong(ue2.e0, ue2Var.s);
                        te2Var.t = bundle.getInt(ue2.f0, ue2Var.u);
                        te2Var.u = bundle.getInt(ue2.g0, ue2Var.v);
                        te2Var.v = bundle.getInt(ue2.z0, ue2Var.w);
                        te2Var.w = bundle.getInt(ue2.A0, ue2Var.x);
                        te2Var.x = bundle.getFloat(ue2.h0, ue2Var.y);
                        te2Var.y = bundle.getInt(ue2.i0, ue2Var.z);
                        te2Var.z = bundle.getFloat(ue2.j0, ue2Var.A);
                        te2Var.A = bundle.getByteArray(ue2.k0);
                        te2Var.B = bundle.getInt(ue2.l0, ue2Var.C);
                        te2Var.D = bundle.getInt(ue2.y0, ue2Var.E);
                        Bundle bundle3 = bundle.getBundle(ue2.m0);
                        if (bundle3 != null) {
                            te2Var.C = new sl0(bundle3.getInt(sl0.i, -1), bundle3.getInt(sl0.j, -1), bundle3.getInt(sl0.k, -1), bundle3.getByteArray(sl0.l), bundle3.getInt(sl0.m, -1), bundle3.getInt(sl0.n, -1));
                        }
                        te2Var.E = bundle.getInt(ue2.n0, ue2Var.F);
                        te2Var.F = bundle.getInt(ue2.o0, ue2Var.G);
                        te2Var.G = bundle.getInt(ue2.p0, ue2Var.H);
                        te2Var.H = bundle.getInt(ue2.q0, ue2Var.I);
                        te2Var.I = bundle.getInt(ue2.r0, ue2Var.J);
                        te2Var.J = bundle.getInt(ue2.s0, ue2Var.K);
                        te2Var.L = bundle.getInt(ue2.u0, ue2Var.M);
                        te2Var.M = bundle.getInt(ue2.v0, ue2Var.N);
                        te2Var.N = bundle.getInt(ue2.t0, ue2Var.O);
                        return new ue2(te2Var);
                    }
                    arrayList2.add(byteArray);
                    i++;
                }
                break;
            case 20:
                return Integer.valueOf(((md7) obj).c);
            case 21:
                Bundle bundle4 = (Bundle) obj;
                Bundle bundle5 = bundle4.getBundle(rd7.c);
                bundle5.getClass();
                ArrayList parcelableArrayList2 = bundle5.getParcelableArrayList(md7.f);
                if (parcelableArrayList2 == null) {
                    c33 c33Var = e33.y;
                    g06VarL = g06.B;
                } else {
                    g06VarL = l70.l(new a66(19), parcelableArrayList2);
                }
                md7 md7Var = new md7(bundle5.getString(md7.g, ""), (ue2[]) g06VarL.toArray(new ue2[0]));
                int[] intArray = bundle4.getIntArray(rd7.d);
                intArray.getClass();
                return new rd7(md7Var, ml6.a(intArray));
            default:
                yd7 yd7Var = (yd7) obj;
                yd7Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putBundle(yd7.f, yd7Var.b.c());
                bundle6.putIntArray(yd7.g, yd7Var.d);
                bundle6.putBooleanArray(yd7.h, yd7Var.e);
                bundle6.putBoolean(yd7.i, yd7Var.c);
                return bundle6;
        }
    }

    @Override // defpackage.yn0
    public Object d(sa6 sa6Var) {
        return TransportRegistrar.c(sa6Var);
    }
}
