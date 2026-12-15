package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class cn7 {
    public static final Set a;
    public static final HashMap b;
    public static final HashMap c;
    public static final LinkedHashSet d;

    static {
        bn7[] bn7VarArrValues = bn7.values();
        ArrayList arrayList = new ArrayList(bn7VarArrValues.length);
        for (bn7 bn7Var : bn7VarArrValues) {
            arrayList.add(bn7Var.y);
        }
        a = gl0.f1(arrayList);
        an7[] an7VarArrValues = an7.values();
        ArrayList arrayList2 = new ArrayList(an7VarArrValues.length);
        for (an7 an7Var : an7VarArrValues) {
            arrayList2.add(an7Var.x);
        }
        gl0.f1(arrayList2);
        b = new HashMap();
        c = new HashMap();
        x14.T(new Pair[]{new Pair(an7.UBYTEARRAY, vi4.e("ubyteArrayOf")), new Pair(an7.USHORTARRAY, vi4.e("ushortArrayOf")), new Pair(an7.UINTARRAY, vi4.e("uintArrayOf")), new Pair(an7.ULONGARRAY, vi4.e("ulongArrayOf"))});
        bn7[] bn7VarArrValues2 = bn7.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (bn7 bn7Var2 : bn7VarArrValues2) {
            linkedHashSet.add(bn7Var2.z.f());
        }
        d = linkedHashSet;
        for (bn7 bn7Var3 : bn7.values()) {
            HashMap map = b;
            uh0 uh0Var = bn7Var3.z;
            uh0 uh0Var2 = bn7Var3.x;
            map.put(uh0Var, uh0Var2);
            c.put(uh0Var2, bn7Var3.z);
        }
    }

    public static final boolean a(vn3 vn3Var) {
        li0 li0VarA;
        if (oi7.m(vn3Var) || (li0VarA = vn3Var.L().a()) == null) {
            return false;
        }
        f51 f51VarH = li0VarA.h();
        return (f51VarH instanceof oz4) && t73.d(((pz4) ((oz4) f51VarH)).C, vy6.l) && a.contains(li0VarA.getName());
    }
}
