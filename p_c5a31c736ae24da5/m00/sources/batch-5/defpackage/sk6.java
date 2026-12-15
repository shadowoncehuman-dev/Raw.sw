package defpackage;

import android.content.Context;
import expo.modules.appmetrics.storage.MetricsDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sk6 {
    public final Context a;
    public final MetricsDatabase b;

    public sk6(Context context) {
        this.a = context;
        this.b = MetricsDatabase.l.p(context);
    }

    public static ArrayList h(String str, List list) {
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ex3 ex3Var = (ex3) it.next();
            String strI = i(ex3Var.g);
            long j = ex3Var.a;
            String str2 = ex3Var.c;
            String str3 = ex3Var.d;
            String str4 = ex3Var.e;
            String str5 = ex3Var.f;
            int i = ex3Var.h;
            str.getClass();
            str2.getClass();
            str3.getClass();
            str5.getClass();
            arrayList.add(new ex3(j, str, str2, str3, str4, str5, strI, i));
        }
        return arrayList;
    }

    public static String i(String str) {
        Map mapJ = str != null ? hm5.J(str) : null;
        if (str != null && mapJ == null) {
            return str;
        }
        Map map = (Map) lo2.a.get();
        if (!map.isEmpty()) {
            mapJ = (mapJ == null || mapJ.isEmpty()) ? map : x14.W(map, mapJ);
        }
        if (mapJ == null) {
            return str;
        }
        rc3 rc3Var = sc3.d;
        ek3 ek3VarSerializer = ge3.Companion.serializer();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(mapJ.size()));
        for (Map.Entry entry : mapJ.entrySet()) {
            linkedHashMap.put(entry.getKey(), hm5.j0(entry.getValue()));
        }
        return rc3Var.d(ek3VarSerializer, new ge3(linkedHashMap));
    }

    public final Object a(List list, String str, tt0 tt0Var) {
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zd4 zd4Var = (zd4) it.next();
            String strI = i(zd4Var.i);
            long j = zd4Var.a;
            String str2 = zd4Var.c;
            String str3 = zd4Var.d;
            String str4 = zd4Var.e;
            double d = zd4Var.f;
            String str5 = zd4Var.g;
            String str6 = zd4Var.h;
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            arrayList.add(new zd4(j, str, str2, str3, str4, d, str5, str6, strI));
        }
        ce4 ce4VarY = this.b.y();
        Object objY = g07.y(tt0Var, ce4VarY.a, new sw0(ce4VarY, 4, arrayList), false, true);
        ov0 ov0Var = ov0.x;
        if (objY != ov0Var) {
            objY = Unit.INSTANCE;
        }
        return objY == ov0Var ? objY : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (r11 == r6) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(tt0 r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.ok6
            if (r0 == 0) goto L13
            r0 = r12
            ok6 r0 = (defpackage.ok6) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            ok6 r0 = new ok6
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 0
            expo.modules.appmetrics.storage.MetricsDatabase r11 = r11.b
            r4 = 2
            r5 = 1
            ov0 r6 = ov0.x
            if (r1 == 0) goto L3a
            if (r1 == r5) goto L34
            if (r1 != r4) goto L2e
            tn2.C(r12)
            goto L88
        L2e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r11)
            return r2
        L34:
            java.lang.String r1 = r0.x
            tn2.C(r12)
            goto L6b
        L3a:
            tn2.C(r12)
            db7 r12 = eb7.a
            java.util.Date r12 = new java.util.Date
            long r7 = java.lang.System.currentTimeMillis()
            r9 = 604800000(0x240c8400, double:2.988109026E-315)
            long r7 = r7 - r9
            r12.<init>(r7)
            java.lang.String r1 = eb7.b(r12)
            vw0 r12 = r11.w()
            r0.x = r1
            r0.A = r5
            e66 r12 = r12.a
            tw0 r7 = new tw0
            r7.<init>(r1, r5)
            java.lang.Object r12 = g07.y(r0, r12, r7, r3, r5)
            if (r12 != r6) goto L66
            goto L68
        L66:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
        L68:
            if (r12 != r6) goto L6b
            goto L87
        L6b:
            mk6 r11 = r11.z()
            r0.x = r2
            r0.A = r4
            e66 r11 = r11.a
            tw0 r12 = new tw0
            r2 = 11
            r12.<init>(r1, r2)
            java.lang.Object r11 = g07.y(r0, r11, r12, r3, r5)
            if (r11 != r6) goto L83
            goto L85
        L83:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L85:
            if (r11 != r6) goto L88
        L87:
            return r6
        L88:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk6.b(tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(tt0 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.pk6
            if (r0 == 0) goto L13
            r0 = r8
            pk6 r0 = (defpackage.pk6) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            pk6 r0 = new pk6
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.x
            int r1 = r0.z
            r2 = 0
            expo.modules.appmetrics.storage.MetricsDatabase r7 = r7.b
            r3 = 2
            r4 = 1
            ov0 r5 = ov0.x
            if (r1 == 0) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2d
            tn2.C(r8)
            goto L70
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r7)
            r7 = 0
            return r7
        L34:
            tn2.C(r8)
            goto L55
        L38:
            tn2.C(r8)
            mk6 r8 = r7.z()
            r0.z = r4
            e66 r8 = r8.a
            kj6 r1 = new kj6
            r6 = 3
            r1.<init>(r6)
            java.lang.Object r8 = g07.y(r0, r8, r1, r2, r4)
            if (r8 != r5) goto L50
            goto L52
        L50:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L52:
            if (r8 != r5) goto L55
            goto L6f
        L55:
            vw0 r7 = r7.w()
            r0.z = r3
            e66 r7 = r7.a
            ul r8 = new ul
            r1 = 12
            r8.<init>(r1)
            java.lang.Object r7 = g07.y(r0, r7, r8, r2, r4)
            if (r7 != r5) goto L6b
            goto L6d
        L6b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        L6d:
            if (r7 != r5) goto L70
        L6f:
            return r5
        L70:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk6.c(tt0):java.lang.Object");
    }

    public final Object d(long j, ey eyVar) {
        Object objY = g07.y(eyVar, this.b.A().a, new tr2(j, 2), false, true);
        ov0 ov0Var = ov0.x;
        if (objY != ov0Var) {
            objY = Unit.INSTANCE;
        }
        return objY == ov0Var ? objY : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object e(String str, tt0 tt0Var) {
        qk6 qk6Var;
        if (tt0Var instanceof qk6) {
            qk6Var = (qk6) tt0Var;
            int i = qk6Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qk6Var.z = i - Integer.MIN_VALUE;
            } else {
                qk6Var = new qk6(this, tt0Var);
            }
        } else {
            qk6Var = new qk6(this, tt0Var);
        }
        Object objY = qk6Var.x;
        int i2 = qk6Var.z;
        if (i2 == 0) {
            tn2.C(objY);
            vw0 vw0VarW = this.b.w();
            qk6Var.z = 1;
            objY = g07.y(qk6Var, vw0VarW.a, new tw0(str, 0), true, false);
            ov0 ov0Var = ov0.x;
            if (objY == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objY);
        }
        ww0 ww0Var = (ww0) objY;
        if (ww0Var != null) {
            return ww0Var.c;
        }
        return null;
    }

    public final Object f(String str, tt0 tt0Var) {
        return g07.y(tt0Var, this.b.z().a, new tw0(str, 10), true, false);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:45:0x0108 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0106 -> B:46:0x0109). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object g(java.util.Set r11, tt0 r12) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk6.g(java.util.Set, tt0):java.lang.Object");
    }
}
