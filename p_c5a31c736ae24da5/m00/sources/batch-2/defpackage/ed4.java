package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ed4 {
    public static id4 a(ik6 ik6Var) {
        Object z46Var;
        dd4 dd4Var;
        String str = ik6Var.l;
        String str2 = ik6Var.k;
        String str3 = ik6Var.j;
        Map map = null;
        if (str3 == null && str2 == null && str == null) {
            dd4Var = null;
        } else {
            if (str != null) {
                try {
                    z46Var = (Map) sc3.d.b(vl8.a(g17.a), str);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                map = (Map) (z46Var instanceof z46 ? null : z46Var);
            }
            dd4Var = new dd4(str3, map, str2);
        }
        String str4 = ik6Var.f;
        String str5 = ik6Var.g;
        String str6 = str5 == null ? "" : str5;
        String str7 = ik6Var.h;
        String str8 = ik6Var.i;
        String str9 = ik6Var.m;
        String str10 = ik6Var.n;
        String str11 = ik6Var.o;
        String str12 = ik6Var.p;
        String str13 = ik6Var.q;
        String str14 = ik6Var.r;
        String str15 = str14 == null ? "" : str14;
        String str16 = ik6Var.s;
        return new id4(str4, str6, str7, str8, str9, dd4Var, ik6Var.u, str10, str11, str12, str13, str15, str16 == null ? "" : str16, ik6Var.t, ik6Var.e);
    }

    public final ek3 serializer() {
        return ad4.a;
    }
}
