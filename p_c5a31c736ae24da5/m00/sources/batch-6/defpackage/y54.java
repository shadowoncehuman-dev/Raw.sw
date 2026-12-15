package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y54 {
    public static final y54 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public final String a;
    public final u54 b;
    public final t54 c;
    public final d64 d;
    public final q54 e;
    public final v54 f;

    static {
        o54 o54Var = new o54();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        List list = Collections.EMPTY_LIST;
        g06 g06Var2 = g06.B;
        s54 s54Var = new s54();
        g = new y54("", new q54(o54Var), null, new t54(s54Var), d64.K, v54.d);
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
        m = Integer.toString(5, 36);
    }

    public y54(String str, q54 q54Var, u54 u54Var, t54 t54Var, d64 d64Var, v54 v54Var) {
        this.a = str;
        this.b = u54Var;
        this.c = t54Var;
        this.d = d64Var;
        this.e = q54Var;
        this.f = v54Var;
    }

    public static y54 a(Bundle bundle) {
        t54 t54Var;
        q54 q54Var;
        v54 v54Var;
        Map mapA;
        r54 r54Var;
        n54 n54Var;
        g06 g06VarG;
        g06 g06VarL;
        u54 u54Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            t54Var = t54.f;
        } else {
            s54 s54Var = new s54();
            String str = t54.g;
            t54 t54Var2 = t54.f;
            s54Var.a = bundle2.getLong(str, t54Var2.a);
            s54Var.b = bundle2.getLong(t54.h, t54Var2.b);
            s54Var.c = bundle2.getLong(t54.i, t54Var2.c);
            s54Var.d = bundle2.getFloat(t54.j, t54Var2.d);
            s54Var.e = bundle2.getFloat(t54.k, t54Var2.e);
            t54Var = new t54(s54Var);
        }
        t54 t54Var3 = t54Var;
        Bundle bundle3 = bundle.getBundle(j);
        d64 d64VarB = bundle3 == null ? d64.K : d64.b(bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            q54Var = q54.r;
        } else {
            o54 o54Var = new o54();
            String str2 = p54.j;
            p54 p54Var = p54.i;
            long j2 = p54Var.a;
            long j3 = p54Var.d;
            long j4 = p54Var.b;
            long jO = sq7.O(bundle4.getLong(str2, j2));
            boolean z = true;
            t78.g(jO >= 0);
            o54Var.a = jO;
            long jO2 = sq7.O(bundle4.getLong(p54.k, p54Var.c));
            t78.g(jO2 == Long.MIN_VALUE || jO2 >= 0);
            o54Var.b = jO2;
            o54Var.c = bundle4.getBoolean(p54.l, p54Var.e);
            o54Var.d = bundle4.getBoolean(p54.m, p54Var.f);
            o54Var.e = bundle4.getBoolean(p54.n, p54Var.g);
            o54Var.f = bundle4.getBoolean(p54.q, p54Var.h);
            long j5 = bundle4.getLong(p54.o, j4);
            if (j5 != j4) {
                t78.g(j5 >= 0);
                o54Var.a = j5;
            }
            long j6 = bundle4.getLong(p54.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z = false;
                }
                t78.g(z);
                o54Var.b = j6;
            }
            q54Var = new q54(o54Var);
        }
        q54 q54Var2 = q54Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            v54Var = v54.d;
        } else {
            n21 n21Var = new n21();
            n21Var.x = (Uri) bundle5.getParcelable(v54.e);
            n21Var.z = bundle5.getString(v54.f);
            n21Var.y = sq7.n(bundle5.getBundle(v54.g));
            v54Var = new v54(n21Var);
        }
        v54 v54Var2 = v54Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            u54Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(u54.k);
            if (bundle7 == null) {
                r54Var = null;
            } else {
                String string2 = bundle7.getString(r54.i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(r54.j);
                String str3 = r54.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapA = l06.D;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                map.put(str4, string3);
                            }
                        }
                    }
                    mapA = i33.a(map);
                }
                boolean z2 = bundle7.getBoolean(r54.l, false);
                boolean z3 = bundle7.getBoolean(r54.m, false);
                boolean z4 = bundle7.getBoolean(r54.n, false);
                String str5 = r54.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                e33 e33VarK = e33.k(arrayList);
                byte[] byteArray = bundle7.getByteArray(r54.p);
                jj2 jj2Var = new jj2(uuidFromString);
                jj2Var.e = uri;
                jj2Var.f = i33.a(mapA);
                jj2Var.a = z2;
                jj2Var.c = z4;
                jj2Var.b = z3;
                jj2Var.g = e33.k(e33VarK);
                jj2Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                r54Var = new r54(jj2Var);
            }
            Bundle bundle10 = bundle6.getBundle(u54.l);
            if (bundle10 == null) {
                n54Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(n54.b);
                uri2.getClass();
                k66 k66Var = new k66();
                k66Var.x = uri2;
                n54Var = new n54(k66Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(u54.m);
            if (parcelableArrayList == null) {
                c33 c33Var = e33.y;
                g06VarG = g06.B;
            } else {
                b33 b33VarJ = e33.j();
                int i2 = 0;
                while (i2 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i2);
                    bundle11.getClass();
                    b33VarJ.c(new r07(bundle11.getInt(r07.A, 0), bundle11.getInt(r07.B, 0), bundle11.getInt(r07.C, 0)));
                    i2++;
                    parcelableArrayList = parcelableArrayList;
                }
                g06VarG = b33VarJ.g();
            }
            g06 g06Var = g06VarG;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(u54.o);
            if (parcelableArrayList2 == null) {
                c33 c33Var2 = e33.y;
                g06VarL = g06.B;
            } else {
                g06VarL = l70.l(new du3(21), parcelableArrayList2);
            }
            g06 g06Var2 = g06VarL;
            long j7 = bundle6.getLong(u54.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(u54.i);
            uri3.getClass();
            u54Var = new u54(uri3, bundle6.getString(u54.j), r54Var, n54Var, g06Var, bundle6.getString(u54.n), g06Var2, j7);
        }
        return new y54(string, q54Var2, u54Var, t54Var3, d64VarB, v54Var2);
    }

    public static y54 b(Uri uri) {
        o54 o54Var = new o54();
        jj2 jj2Var = new jj2();
        List list = Collections.EMPTY_LIST;
        g06 g06Var = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        t78.s(((Uri) jj2Var.e) == null || ((UUID) jj2Var.d) != null);
        return new y54("", new q54(o54Var), new u54(uri, null, ((UUID) jj2Var.d) != null ? new r54(jj2Var) : null, null, list, null, g06Var, -9223372036854775807L), new t54(s54Var), d64.K, v54Var);
    }

    public final Bundle c(boolean z) {
        u54 u54Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        t54 t54Var = t54.f;
        t54 t54Var2 = this.c;
        if (!t54Var2.equals(t54Var)) {
            bundle.putBundle(i, t54Var2.b());
        }
        d64 d64Var = d64.K;
        d64 d64Var2 = this.d;
        if (!d64Var2.equals(d64Var)) {
            bundle.putBundle(j, d64Var2.c());
        }
        p54 p54Var = p54.i;
        q54 q54Var = this.e;
        if (!q54Var.equals(p54Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = ((p54) q54Var).a;
            if (j2 != p54Var.a) {
                bundle2.putLong(p54.j, j2);
            }
            long j3 = ((p54) q54Var).c;
            if (j3 != p54Var.c) {
                bundle2.putLong(p54.k, j3);
            }
            long j4 = ((p54) q54Var).b;
            if (j4 != p54Var.b) {
                bundle2.putLong(p54.o, j4);
            }
            long j5 = ((p54) q54Var).d;
            if (j5 != p54Var.d) {
                bundle2.putLong(p54.p, j5);
            }
            boolean z2 = ((p54) q54Var).e;
            if (z2 != p54Var.e) {
                bundle2.putBoolean(p54.l, z2);
            }
            boolean z3 = ((p54) q54Var).f;
            if (z3 != p54Var.f) {
                bundle2.putBoolean(p54.m, z3);
            }
            boolean z4 = ((p54) q54Var).g;
            if (z4 != p54Var.g) {
                bundle2.putBoolean(p54.n, z4);
            }
            boolean z5 = ((p54) q54Var).h;
            if (z5 != p54Var.h) {
                bundle2.putBoolean(p54.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        v54 v54Var = v54.d;
        v54 v54Var2 = this.f;
        if (!v54Var2.equals(v54Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = v54Var2.a;
            if (uri != null) {
                bundle3.putParcelable(v54.e, uri);
            }
            String str2 = v54Var2.b;
            if (str2 != null) {
                bundle3.putString(v54.f, str2);
            }
            Bundle bundle4 = v54Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(v54.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (u54Var = this.b) != null) {
            e33 e33Var = u54Var.g;
            List list = u54Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(u54.i, u54Var.a);
            String str3 = u54Var.b;
            if (str3 != null) {
                bundle5.putString(u54.j, str3);
            }
            r54 r54Var = u54Var.c;
            if (r54Var != null) {
                String str4 = u54.k;
                e33 e33Var2 = r54Var.g;
                i33 i33Var = r54Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(r54.i, r54Var.a.toString());
                Uri uri2 = r54Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(r54.j, uri2);
                }
                if (!i33Var.isEmpty()) {
                    String str5 = r54.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : i33Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = r54Var.d;
                if (z6) {
                    bundle6.putBoolean(r54.l, z6);
                }
                boolean z7 = r54Var.e;
                if (z7) {
                    bundle6.putBoolean(r54.m, z7);
                }
                boolean z8 = r54Var.f;
                if (z8) {
                    bundle6.putBoolean(r54.n, z8);
                }
                if (!e33Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(r54.o, new ArrayList<>(e33Var2));
                }
                byte[] bArr = r54Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(r54.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            n54 n54Var = u54Var.d;
            if (n54Var != null) {
                String str6 = u54.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(n54.b, n54Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(u54.m, l70.M(list, new du3(19)));
            }
            String str7 = u54Var.f;
            if (str7 != null) {
                bundle5.putString(u54.n, str7);
            }
            if (!e33Var.isEmpty()) {
                bundle5.putParcelableArrayList(u54.o, l70.M(e33Var, new du3(20)));
            }
            long j6 = u54Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(u54.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y54)) {
            return false;
        }
        y54 y54Var = (y54) obj;
        return Objects.equals(this.a, y54Var.a) && this.e.equals(y54Var.e) && Objects.equals(this.b, y54Var.b) && Objects.equals(this.c, y54Var.c) && Objects.equals(this.d, y54Var.d) && Objects.equals(this.f, y54Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        u54 u54Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (u54Var != null ? u54Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
