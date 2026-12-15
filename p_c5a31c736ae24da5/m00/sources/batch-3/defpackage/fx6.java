package defpackage;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fx6 {
    public final List a;
    public final List b;

    public fx6(List list, List list2) {
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public static fx6 a(fx6 fx6Var, List list) {
        List list2 = fx6Var.a;
        list.getClass();
        return new fx6(list2, list);
    }

    public static List b(List list, String str, Drawable drawable) {
        int i;
        ix6 ix6Var;
        String str2;
        ix6 ix6VarA;
        String str3 = str;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            ix6 ix6Var2 = (ix6) it.next();
            if (!ix6Var2.getItem().a.equals(str3)) {
                i = i2;
                ix6Var = ix6Var2;
                if (ix6Var instanceof hx6) {
                    hx6 hx6Var = (hx6) ix6Var;
                    fx6 fx6Var = hx6Var.b;
                    List list2 = fx6Var.b;
                    str2 = str;
                    List listB = b(list2, str2, drawable);
                    if (listB != list2) {
                        ix6VarA = hx6.a(hx6Var, null, a(fx6Var, listB), 5);
                    }
                } else {
                    str2 = str;
                }
                ix6VarA = ix6Var;
            } else if (drawable != ix6Var2.getItem().i) {
                ox6 item = ix6Var2.getItem();
                String str4 = item.a;
                String str5 = item.b;
                String str6 = item.c;
                String str7 = item.d;
                String str8 = item.e;
                boolean z = item.f;
                boolean z2 = item.g;
                qx6 qx6Var = item.h;
                Integer num = item.j;
                Integer num2 = item.k;
                Integer num3 = item.l;
                Integer num4 = item.m;
                int i4 = i2;
                String str9 = item.n;
                rx6 rx6Var = item.o;
                boolean z3 = item.p;
                qx6Var.getClass();
                rx6Var.getClass();
                ix6Var = ix6Var2;
                i = i4;
                ox6 ox6Var = new ox6(str4, str5, str6, str7, str8, z, z2, qx6Var, drawable, num, num2, num3, num4, str9, rx6Var, z3);
                if (ix6Var instanceof gx6) {
                    ix6VarA = new gx6(ox6Var);
                } else {
                    if (!(ix6Var instanceof hx6)) {
                        c82.b();
                        return null;
                    }
                    ix6VarA = hx6.a((hx6) ix6Var, ox6Var, null, 6);
                }
                str2 = str;
            } else {
                i = i2;
                ix6Var = ix6Var2;
                str2 = str;
                ix6VarA = ix6Var;
            }
            if (ix6VarA != ix6Var) {
                ArrayList arrayList = new ArrayList(list);
                arrayList.set(i, ix6VarA);
                return arrayList;
            }
            str3 = str2;
            i2 = i3;
        }
        return list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx6)) {
            return false;
        }
        fx6 fx6Var = (fx6) obj;
        return this.a.equals(fx6Var.a) && t73.d(this.b, fx6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuConfig(groups=" + this.a + ", children=" + this.b + ")";
    }
}
