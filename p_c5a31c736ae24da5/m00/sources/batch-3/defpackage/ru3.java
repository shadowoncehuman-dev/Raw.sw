package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ru3 {
    public final Context a;
    public final bo7 b;
    public final ax5 c;
    public final UpdatesDatabase d;
    public final File e;
    public final nv0 f;
    public sn7 g;
    public rn7 h;
    public int i;
    public List j;
    public List k;
    public List l;
    public final pn6 m;
    public ConcurrentHashMap n;
    public Function1 o;
    public final kv5 p;

    public ru3(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, File file, to4 to4Var, nv0 nv0Var) {
        context.getClass();
        bo7Var.getClass();
        ax5Var.getClass();
        updatesDatabase.getClass();
        file.getClass();
        nv0Var.getClass();
        this.a = context;
        this.b = bo7Var;
        this.c = ax5Var;
        this.d = updatesDatabase;
        this.e = file;
        this.f = nv0Var;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.getClass();
        this.j = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        listSynchronizedList2.getClass();
        this.k = listSynchronizedList2;
        List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        listSynchronizedList3.getClass();
        this.l = listSynchronizedList3;
        pn6 pn6VarE = pb6.e(c60.x);
        this.m = pn6VarE;
        this.n = new ConcurrentHashMap();
        this.p = new kv5(pn6VarE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:45:0x0107 */
    /* JADX WARN: Code duplicated, block: B:47:0x010b */
    /* JADX WARN: Code duplicated, block: B:50:0x0116 */
    /* JADX WARN: Code duplicated, block: B:53:0x011c */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 */
    /* JADX WARN: Code duplicated, block: B:59:0x0128 */
    /* JADX WARN: Code duplicated, block: B:62:0x0136 */
    /* JADX WARN: Code duplicated, block: B:66:0x0142 */
    /* JADX WARN: Code duplicated, block: B:72:0x016a */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.Iterator, java.util.List, mn7] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List, mn7, rt0] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0161 -> B:71:0x0164). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:32:0x00e0
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object a(mn7 r17, boolean r18, tt0 r19) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru3.a(mn7, boolean, tt0):java.lang.Object");
    }

    public final ju3 b() {
        sn7 sn7Var = this.g;
        sn7Var.getClass();
        q46 q46Var = sn7Var.a;
        if (q46Var != null) {
            z47 z47Var = q46Var.e;
            int i = hj7.g;
            UpdatesDatabase updatesDatabase = this.d;
            updatesDatabase.getClass();
            bo7 bo7Var = this.b;
            bo7Var.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (((JSONObject) z47Var.getValue()) != null) {
                linkedHashMap.put(m93.A, String.valueOf((JSONObject) z47Var.getValue()));
            }
            if (q46Var.a() != null) {
                linkedHashMap.put(m93.B, String.valueOf(q46Var.a()));
            }
            if (!linkedHashMap.isEmpty()) {
                o93 o93VarX = updatesDatabase.x();
                o93VarX.getClass();
                String str = bo7Var.a;
                str.getClass();
                e66 e66Var = o93VarX.a;
                e66Var.c();
                try {
                    o93VarX.e(linkedHashMap, str);
                    e66Var.u();
                    e66Var.h();
                } catch (Throwable th) {
                    e66Var.h();
                    throw th;
                }
            }
        }
        sn7 sn7Var2 = this.g;
        sn7Var2.getClass();
        tn7 tn7Var = sn7Var2.c;
        ju3 ju3Var = new ju3(this.h, tn7Var != null ? tn7Var.d : null);
        this.g = null;
        this.h = null;
        this.i = 0;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.getClass();
        this.j = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        listSynchronizedList2.getClass();
        this.k = listSynchronizedList2;
        List listSynchronizedList3 = Collections.synchronizedList(new ArrayList());
        listSynchronizedList3.getClass();
        this.l = listSynchronizedList3;
        this.n = new ConcurrentHashMap();
        this.o = null;
        return ju3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Enum c(ql qlVar, fu3 fu3Var, tt0 tt0Var) {
        pu3 pu3Var;
        if (tt0Var instanceof pu3) {
            pu3Var = (pu3) tt0Var;
            int i = pu3Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu3Var.A = i - Integer.MIN_VALUE;
            } else {
                pu3Var = new pu3(this, tt0Var);
            }
        } else {
            pu3Var = new pu3(this, tt0Var);
        }
        Object obj = pu3Var.y;
        int i2 = pu3Var.A;
        if (i2 != 0) {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fu3 fu3Var2 = pu3Var.x;
            tn2.C(obj);
            return fu3Var2;
        }
        tn2.C(obj);
        int iOrdinal = fu3Var.ordinal();
        if (iOrdinal == 0) {
            this.l.add(qlVar);
        } else if (iOrdinal == 1) {
            this.k.add(qlVar);
        } else {
            if (iOrdinal != 2) {
                c82.b();
                return null;
            }
            this.j.add(qlVar);
        }
        if (fu3Var == fu3.x || fu3Var == fu3.y) {
            this.n.put(qlVar, new Double(1.0d));
            g();
        }
        eu3 eu3Var = new eu3(qlVar, this.k.size() + this.l.size(), this.j.size(), this.i);
        pu3Var.x = fu3Var;
        pu3Var.A = 1;
        Object objD = this.m.d(eu3Var, pu3Var);
        ov0 ov0Var = ov0.x;
        return objD == ov0Var ? ov0Var : fu3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object d(Function1 function1, tt0 tt0Var) throws Exception {
        qu3 qu3Var;
        if (tt0Var instanceof qu3) {
            qu3Var = (qu3) tt0Var;
            int i = qu3Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                qu3Var.A = i - Integer.MIN_VALUE;
            } else {
                qu3Var = new qu3(this, tt0Var);
            }
        } else {
            qu3Var = new qu3(this, tt0Var);
        }
        Object objF = qu3Var.y;
        int i2 = qu3Var.A;
        ov0 ov0Var = ov0.x;
        try {
            if (i2 == 0) {
                tn2.C(objF);
                UpdatesDatabase updatesDatabase = this.d;
                bo7 bo7Var = this.b;
                qu3Var.x = function1;
                qu3Var.A = 1;
                objF = f(updatesDatabase, bo7Var, qu3Var);
                if (objF == ov0Var) {
                }
                return ov0Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    tn2.C(objF);
                    return objF;
                }
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = qu3Var.x;
            tn2.C(objF);
            sn7 sn7Var = (sn7) objF;
            this.g = sn7Var;
            un7 un7Var = sn7Var.b;
            mn7 mn7Var = un7Var != null ? un7Var.d : null;
            ku3 ku3Var = (ku3) function1.invoke(sn7Var);
            if (mn7Var == null || !ku3Var.a) {
                this.h = null;
                return b();
            }
            qu3Var.x = null;
            qu3Var.A = 2;
            Object objH = h(mn7Var, qu3Var);
            if (objH == ov0Var) {
                return ov0Var;
            }
            return objH;
        } catch (Exception e) {
            ax5 ax5Var = this.c;
            ax5Var.getClass();
            ax5Var.b("Load error", e, ho7.UpdateFailedToLoad, null);
            throw e;
        }
    }

    public abstract Object e(ql qlVar, File file, bo7 bo7Var, rn7 rn7Var, rn7 rn7Var2, t62 t62Var);

    public abstract Object f(UpdatesDatabase updatesDatabase, bo7 bo7Var, qu3 qu3Var);

    public final void g() {
        if (this.i > 0) {
            Collection collectionValues = this.n.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += ((Number) it.next()).doubleValue();
            }
            double d = dDoubleValue / ((double) this.i);
            Function1 function1 = this.o;
            if (function1 != null) {
                function1.invoke(Double.valueOf(d));
            }
        }
    }

    public final Object h(mn7 mn7Var, qu3 qu3Var) {
        boolean zC = mn7Var.c();
        UpdatesDatabase updatesDatabase = this.d;
        if (zC) {
            rn7 rn7VarD = mn7Var.d();
            on7 on7VarY = updatesDatabase.y();
            rn7VarD.getClass();
            on7VarY.b(rn7VarD);
            on7 on7VarY2 = updatesDatabase.y();
            on7VarY2.getClass();
            e66 e66Var = on7VarY2.a;
            e66Var.c();
            try {
                on7VarY2.f(rn7VarD);
                e66Var.u();
                e66Var.h();
                this.h = rn7VarD;
                return b();
            } catch (Throwable th) {
                e66Var.h();
                throw th;
            }
        }
        rn7 rn7VarD2 = mn7Var.d();
        on7 on7VarY3 = updatesDatabase.y();
        rn7VarD2.getClass();
        rn7 rn7VarE = on7VarY3.e(rn7VarD2.a);
        if (rn7VarE != null && !t73.d(rn7VarE.d, rn7VarD2.d)) {
            this.c.u("Loaded an update with the same ID but a different scopeKey than one we already have on disk. This is a server error. Overwriting the scopeKey and loading the existing update.", ho7.None, null, null);
            on7 on7VarY4 = updatesDatabase.y();
            String str = rn7VarD2.d;
            on7VarY4.getClass();
            str.getClass();
            rn7VarE.d = str;
            UUID uuid = rn7VarE.a;
            e66 e66Var2 = on7VarY4.a;
            e66Var2.b();
            ml mlVar = on7VarY4.g;
            aj2 aj2VarA = mlVar.a();
            aj2VarA.u(1, str);
            on7VarY4.c.getClass();
            aj2VarA.X(bu0.j(uuid), 2);
            try {
                e66Var2.c();
                try {
                    aj2VarA.i();
                    e66Var2.u();
                    e66Var2.h();
                    mlVar.d(aj2VarA);
                } catch (Throwable th2) {
                    e66Var2.h();
                    throw th2;
                }
            } catch (Throwable th3) {
                mlVar.d(aj2VarA);
                throw th3;
            }
        }
        if (rn7VarE != null && rn7VarE.i == vn7.x && updatesDatabase.y().d(rn7VarE.a) != null) {
            this.h = rn7VarE;
            return b();
        }
        boolean z = false;
        if (rn7VarE == null) {
            this.h = rn7VarD2;
            boolean z2 = rn7VarD2.i == vn7.z;
            if (!z2) {
                on7 on7VarY5 = updatesDatabase.y();
                rn7 rn7Var = this.h;
                rn7Var.getClass();
                on7VarY5.b(rn7Var);
            }
            z = z2;
        } else {
            this.h = rn7VarE;
        }
        return a(mn7Var, z, qu3Var);
    }
}
