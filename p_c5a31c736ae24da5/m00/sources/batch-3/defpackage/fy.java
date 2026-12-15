package defpackage;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fy {
    public static final ni4 k = new ni4();
    public static final ni4 l = new ni4();
    public static final ni4 m = new ni4();
    public final Context a;
    public final sk6 b;
    public final String c;
    public final String d;
    public final pj2 e;
    public final pj2 f;
    public final r57 g;
    public rj1 h;
    public rj1 i;
    public rj1 j;

    public fy(Context context, sk6 sk6Var, String str, String str2) {
        zx zxVar = new zx(context, 0);
        u7 u7Var = new u7(4);
        this.a = context;
        this.b = sk6Var;
        this.c = str;
        this.d = str2;
        this.e = zxVar;
        this.f = u7Var;
        this.g = new r57(context, str, str2);
        rj1 rj1Var = rj1.c;
        this.h = rj1Var;
        this.i = rj1Var;
        this.j = rj1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (r10 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(tt0 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof ay
            if (r0 == 0) goto L13
            r0 = r11
            ay r0 = (ay) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ay r0 = new ay
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            sk6 r2 = r10.b
            r3 = 2
            r4 = 1
            ov0 r5 = ov0.x
            if (r1 == 0) goto L37
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2c
            tn2.C(r11)
            goto L7f
        L2c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r10)
            r10 = 0
            return r10
        L33:
            tn2.C(r11)
            goto L43
        L37:
            tn2.C(r11)
            r0.z = r4
            java.lang.Object r11 = r2.b(r0)
            if (r11 != r5) goto L43
            goto L7e
        L43:
            android.content.Context r10 = r10.a
            java.lang.String r11 = "eas_observe"
            r10.deleteDatabase(r11)
            r0.z = r3
            db7 r10 = eb7.a
            java.util.Date r10 = new java.util.Date
            long r6 = java.lang.System.currentTimeMillis()
            r8 = 604800000(0x240c8400, double:2.988109026E-315)
            long r6 = r6 - r8
            r10.<init>(r6)
            java.lang.String r10 = eb7.b(r10)
            expo.modules.appmetrics.storage.MetricsDatabase r11 = r2.b
            uw3 r11 = r11.x()
            e66 r11 = r11.a
            tw0 r1 = new tw0
            r2 = 4
            r1.<init>(r10, r2)
            r10 = 0
            java.lang.Object r10 = g07.y(r0, r11, r1, r10, r4)
            if (r10 != r5) goto L75
            goto L77
        L75:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        L77:
            if (r10 != r5) goto L7a
            goto L7c
        L7a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        L7c:
            if (r10 != r5) goto L7f
        L7e:
            return r5
        L7f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.a(tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0286 */
    /* JADX WARN: Code duplicated, block: B:103:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:107:0x02b3 */
    /* JADX WARN: Code duplicated, block: B:113:0x02db */
    /* JADX WARN: Code duplicated, block: B:115:0x02fd */
    /* JADX WARN: Code duplicated, block: B:118:0x0325 */
    /* JADX WARN: Code duplicated, block: B:120:0x033c */
    /* JADX WARN: Code duplicated, block: B:122:0x0347 */
    /* JADX WARN: Code duplicated, block: B:126:0x0361 */
    /* JADX WARN: Code duplicated, block: B:128:0x0385 */
    /* JADX WARN: Code duplicated, block: B:135:0x03c6 */
    /* JADX WARN: Code duplicated, block: B:137:0x03e0 */
    /* JADX WARN: Code duplicated, block: B:142:0x041a */
    /* JADX WARN: Code duplicated, block: B:144:0x0426 */
    /* JADX WARN: Code duplicated, block: B:145:0x0450 */
    /* JADX WARN: Code duplicated, block: B:147:0x0456 */
    /* JADX WARN: Code duplicated, block: B:149:0x045d */
    /* JADX WARN: Code duplicated, block: B:150:0x0463 */
    /* JADX WARN: Code duplicated, block: B:152:0x0469 */
    /* JADX WARN: Code duplicated, block: B:159:0x0478 */
    /* JADX WARN: Code duplicated, block: B:164:0x0499 */
    /* JADX WARN: Code duplicated, block: B:167:0x04a1 */
    /* JADX WARN: Code duplicated, block: B:218:0x034a */
    /* JADX WARN: Code duplicated, block: B:220:? */
    /* JADX WARN: Code duplicated, block: B:79:0x01df */
    /* JADX WARN: Code duplicated, block: B:80:0x01e4 */
    /* JADX WARN: Code duplicated, block: B:82:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:84:0x020b */
    /* JADX WARN: Code duplicated, block: B:85:0x020d */
    /* JADX WARN: Code duplicated, block: B:88:0x021b */
    /* JADX WARN: Code duplicated, block: B:89:0x021d */
    /* JADX WARN: Code duplicated, block: B:8:0x001c */
    /* JADX WARN: Code duplicated, block: B:92:0x0234 */
    /* JADX WARN: Code duplicated, block: B:94:0x0245 */
    /* JADX WARN: Code duplicated, block: B:95:0x0252 */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.LinkedHashMap, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0361 -> B:127:0x0380). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x03ab -> B:208:0x03ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object b(tt0 r33) {
        /*
            Method dump skipped, instruction units count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.b(tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b3 */
    /* JADX WARN: Code duplicated, block: B:103:0x02cc */
    /* JADX WARN: Code duplicated, block: B:107:0x02dc */
    /* JADX WARN: Code duplicated, block: B:112:0x02fe */
    /* JADX WARN: Code duplicated, block: B:114:0x0318 */
    /* JADX WARN: Code duplicated, block: B:117:0x033e */
    /* JADX WARN: Code duplicated, block: B:119:0x0357 */
    /* JADX WARN: Code duplicated, block: B:121:0x0362 */
    /* JADX WARN: Code duplicated, block: B:126:0x0376 */
    /* JADX WARN: Code duplicated, block: B:217:0x0365 */
    /* JADX WARN: Code duplicated, block: B:79:0x0207 */
    /* JADX WARN: Code duplicated, block: B:80:0x020c */
    /* JADX WARN: Code duplicated, block: B:82:0x020f */
    /* JADX WARN: Code duplicated, block: B:84:0x0234 */
    /* JADX WARN: Code duplicated, block: B:85:0x0236 */
    /* JADX WARN: Code duplicated, block: B:88:0x0244 */
    /* JADX WARN: Code duplicated, block: B:89:0x0247 */
    /* JADX WARN: Code duplicated, block: B:8:0x001c */
    /* JADX WARN: Code duplicated, block: B:92:0x025e */
    /* JADX WARN: Code duplicated, block: B:94:0x0271 */
    /* JADX WARN: Code duplicated, block: B:95:0x027e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [li4] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [li4] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [li4] */
    /* JADX WARN: Type inference failed for: r4v18, types: [li4] */
    /* JADX WARN: Type inference failed for: r4v19, types: [li4] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x038c -> B:77:0x01f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:135:0x03bb -> B:136:0x03be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object c(tt0 r33) {
        /*
            Method dump skipped, instruction units count: 1320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.c(tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0235 */
    /* JADX WARN: Code duplicated, block: B:106:0x0245 */
    /* JADX WARN: Code duplicated, block: B:110:0x0267 */
    /* JADX WARN: Code duplicated, block: B:112:0x0281 */
    /* JADX WARN: Code duplicated, block: B:113:0x028b */
    /* JADX WARN: Code duplicated, block: B:116:0x02b6 */
    /* JADX WARN: Code duplicated, block: B:119:0x02cb */
    /* JADX WARN: Code duplicated, block: B:123:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:125:0x02ff */
    /* JADX WARN: Code duplicated, block: B:126:0x0301 */
    /* JADX WARN: Code duplicated, block: B:213:0x02ce */
    /* JADX WARN: Code duplicated, block: B:73:0x0167 */
    /* JADX WARN: Code duplicated, block: B:74:0x016c */
    /* JADX WARN: Code duplicated, block: B:76:0x016f */
    /* JADX WARN: Code duplicated, block: B:78:0x0175 */
    /* JADX WARN: Code duplicated, block: B:7:0x001b */
    /* JADX WARN: Code duplicated, block: B:80:0x0199 */
    /* JADX WARN: Code duplicated, block: B:81:0x019b */
    /* JADX WARN: Code duplicated, block: B:84:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:87:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:91:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:94:0x01ee */
    /* JADX WARN: Code duplicated, block: B:99:0x021a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x006f: MOVE (r6 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:112), block:B:21:0x006f */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v5, types: [li4] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0306 -> B:71:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:179:0x042d -> B:71:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x04a0 -> B:193:0x04a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object d(tt0 r27) {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.d(tt0):java.lang.Object");
    }

    public final rj1 e(rj1 rj1Var, qj1 qj1Var) {
        long jNextDouble;
        yd3 yd3Var = sj1.a;
        long jLongValue = ((Number) this.f.invoke()).longValue();
        qj1Var.getClass();
        rj1Var.getClass();
        if ((qj1Var instanceof pj1) || (qj1Var instanceof mj1) || (qj1Var instanceof lj1) || (qj1Var instanceof nj1)) {
            return new rj1(rj1Var.a, 0);
        }
        if (!(qj1Var instanceof oj1)) {
            c82.b();
            return null;
        }
        int i = rj1Var.b;
        int i2 = i + 1;
        Long l2 = ((oj1) qj1Var).a;
        if (l2 != null) {
            jNextDouble = l2.longValue();
        } else if (i2 < 1) {
            jNextDouble = 0;
        } else {
            double dMin = Math.min((long) (Math.pow(2.0d, i) * 60000.0d), 900000L);
            y3 y3Var = pl5.x;
            jNextDouble = (long) (pl5.x.a().nextDouble() * dMin);
        }
        return new rj1(Long.valueOf(jLongValue + jNextDouble), i2);
    }

    public final boolean f(rj1 rj1Var, String str) {
        Long l2 = rj1Var.a;
        if (l2 == null) {
            return false;
        }
        long jLongValue = l2.longValue();
        long jLongValue2 = ((Number) this.f.invoke()).longValue();
        if (jLongValue <= jLongValue2) {
            return false;
        }
        Log.d("EasObserve", str + " dispatch suppressed by retry gate until " + jLongValue + " (now " + jLongValue2 + ")");
        return true;
    }

    public final boolean g() {
        Object z46Var;
        e35 e35Var;
        Object z46Var2;
        b35 b35Var;
        Object z46Var3;
        Double d;
        Boolean bool;
        Boolean bool2;
        Context context = this.a;
        e35 e35Var2 = null;
        String string = context.getSharedPreferences("dev.expo.observe", 0).getString("config", null);
        if (string == null) {
            e35Var = null;
        } else {
            try {
                rc3 rc3Var = sc3.d;
                rc3Var.getClass();
                z46Var = (e35) rc3Var.b(e35.Companion.serializer(), string);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            boolean z = z46Var instanceof z46;
            Object obj = z46Var;
            if (z) {
                obj = null;
            }
            e35Var = (e35) obj;
        }
        boolean zBooleanValue = (e35Var == null || (bool2 = e35Var.a) == null) ? true : bool2.booleanValue();
        boolean zBooleanValue2 = (e35Var == null || (bool = e35Var.b) == null) ? false : bool.booleanValue();
        String string2 = context.getSharedPreferences("dev.expo.observe", 0).getString("bundleDefaults", null);
        if (string2 == null) {
            b35Var = null;
        } else {
            try {
                rc3 rc3Var2 = sc3.d;
                rc3Var2.getClass();
                z46Var2 = (b35) rc3Var2.b(b35.Companion.serializer(), string2);
            } catch (Throwable th2) {
                z46Var2 = new z46(th2);
            }
            boolean z2 = z46Var2 instanceof z46;
            Object obj2 = z46Var2;
            if (z2) {
                obj2 = null;
            }
            b35Var = (b35) obj2;
        }
        boolean z3 = b35Var != null ? b35Var.b : false;
        if (!zBooleanValue) {
            return false;
        }
        String string3 = context.getSharedPreferences("dev.expo.observe", 0).getString("config", null);
        if (string3 != null) {
            try {
                rc3 rc3Var3 = sc3.d;
                rc3Var3.getClass();
                z46Var3 = (e35) rc3Var3.b(e35.Companion.serializer(), string3);
            } catch (Throwable th3) {
                z46Var3 = new z46(th3);
            }
            e35Var2 = (e35) (z46Var3 instanceof z46 ? null : z46Var3);
        }
        if (e35Var2 != null && (d = e35Var2.c) != null) {
            if (((Number) this.e.invoke()).doubleValue() >= j93.f(d.doubleValue())) {
                return false;
            }
        }
        return !z3 || zBooleanValue2;
    }
}
