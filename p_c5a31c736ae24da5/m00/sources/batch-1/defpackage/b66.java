package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import io.sentry.a2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b66 {
    public final nh3 a;
    public final Context b;
    public final String c;
    public Executor f;
    public Executor g;
    public do3 h;
    public boolean i;
    public boolean q;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final c66 j = c66.x;
    public final long k = -1L;
    public final d66 l = new d66(0);
    public final LinkedHashSet m = new LinkedHashSet();
    public final LinkedHashSet n = new LinkedHashSet();
    public final ArrayList o = new ArrayList();
    public boolean p = true;
    public final boolean r = true;

    public b66(Context context, Class cls, String str) {
        this.a = iz5.a.b(cls);
        this.b = context;
        this.c = str;
    }

    public final void a(ge4... ge4VarArr) {
        for (ge4 ge4Var : ge4VarArr) {
            Integer numValueOf = Integer.valueOf(ge4Var.a);
            LinkedHashSet linkedHashSet = this.n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(ge4Var.b));
        }
        ge4[] ge4VarArr2 = (ge4[]) Arrays.copyOf(ge4VarArr, ge4VarArr.length);
        d66 d66Var = this.l;
        d66Var.getClass();
        for (ge4 ge4Var2 : ge4VarArr2) {
            d66Var.g(ge4Var2);
        }
    }

    public final e66 b() {
        c66 c66Var;
        c66 c66Var2;
        String name;
        kx kxVarF;
        int i;
        int i2;
        Object vp0Var;
        de1 de1Var;
        v37 v37VarE;
        v37 v37VarE2;
        boolean zContainsKey;
        Executor executor = this.f;
        if (executor == null && this.g == null) {
            wj wjVar = xj.n;
            this.g = wjVar;
            this.f = wjVar;
        } else if (executor != null && this.g == null) {
            this.g = executor;
        } else if (executor == null) {
            this.f = this.g;
        }
        LinkedHashSet linkedHashSet = this.n;
        linkedHashSet.getClass();
        LinkedHashSet linkedHashSet2 = this.m;
        linkedHashSet2.getClass();
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    p70.q(pa3.g(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        u37 wo4Var = this.h;
        if (wo4Var == null) {
            wo4Var = new wo4(25);
        }
        u37 u37Var = wo4Var;
        if (this.k > 0) {
            if (this.c != null) {
                p70.s("Required value was null.");
                return null;
            }
            p70.s("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z = this.i;
        c66 c66Var3 = this.j;
        c66Var3.getClass();
        Context context = this.b;
        context.getClass();
        c66 c66Var4 = c66.x;
        c66 c66Var5 = c66.z;
        if (c66Var3 != c66Var4) {
            c66Var2 = c66Var3;
            c66Var = c66Var5;
        } else {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || activityManager.isLowRamDevice()) {
                c66Var3 = c66.y;
                c66Var2 = c66Var3;
                c66Var = c66Var5;
            } else {
                c66Var = c66Var5;
                c66Var2 = c66Var;
            }
        }
        Executor executor2 = this.f;
        if (executor2 == null) {
            p70.s("Required value was null.");
            return null;
        }
        Executor executor3 = this.g;
        if (executor3 == null) {
            p70.s("Required value was null.");
            return null;
        }
        c66 c66Var6 = c66Var;
        h41 h41Var = new h41(context, this.c, u37Var, this.l, this.d, z, c66Var2, executor2, executor3, null, this.p, this.q, linkedHashSet2, null, null, null, this.e, this.o, false, null, null);
        h41Var.v = this.r;
        Class clsQ = yh7.q(this.a);
        Package r0 = clsQ.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsQ.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsQ.getClassLoader());
            cls.getClass();
            e66 e66Var = (e66) cls.getDeclaredConstructor(null).newInstance(null);
            e66Var.getClass();
            e66Var.k = h41Var.v;
            try {
                kxVarF = e66Var.f();
                kxVarF.getClass();
            } catch (qp4 unused) {
                kxVarF = null;
            }
            List list = dr1.x;
            List list2 = h41Var.e;
            if (kxVarF == null) {
                i1 i1Var = new i1(24, e66Var);
                x73 x73Var = new x73(2, e66Var, f66.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 2);
                de1Var = new de1();
                de1Var.c = h41Var;
                de1Var.d = new y56("", -1, "");
                de1Var.e = list2 == null ? list : list2;
                i1 i1Var2 = new i1(23, de1Var);
                if (list2 != null) {
                    list = list2;
                }
                ArrayList arrayListO0 = gl0.O0(list, new oi0(i1Var2));
                Context context2 = h41Var.a;
                context2.getClass();
                d66 d66Var = h41Var.d;
                d66Var.getClass();
                Executor executor4 = h41Var.h;
                executor4.getClass();
                Executor executor5 = h41Var.i;
                executor5.getClass();
                List list3 = h41Var.q;
                list3.getClass();
                List list4 = h41Var.r;
                list4.getClass();
                String str = h41Var.b;
                u37 u37Var2 = h41Var.c;
                i = -1;
                boolean z2 = h41Var.f;
                c66 c66Var7 = h41Var.g;
                v37 v37Var = (v37) i1Var.invoke(new h41(context2, str, u37Var2, d66Var, arrayListO0, z2, c66Var7, executor4, executor5, h41Var.j, h41Var.k, h41Var.l, h41Var.m, h41Var.n, h41Var.o, h41Var.p, list3, list4, h41Var.s, h41Var.t, h41Var.u));
                de1Var.g = v37Var;
                d66 d66Var2 = new d66(v37Var);
                String str2 = h41Var.b;
                if (str2 == null) {
                    str2 = ":memory:";
                }
                de1Var.f = new m15(d66Var2, str2, x73Var);
                boolean z3 = c66Var7 == c66Var6;
                if (v37Var != null) {
                    v37Var.setWriteAheadLoggingEnabled(z3);
                }
            } else {
                i = -1;
                x73 x73Var2 = new x73(2, e66Var, f66.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 3);
                de1 de1Var2 = new de1();
                de1Var2.c = h41Var;
                de1Var2.d = kxVarF;
                if (list2 != null) {
                    list = list2;
                }
                de1Var2.e = list;
                c66 c66Var8 = h41Var.g;
                x76 x76Var = h41Var.t;
                String str3 = h41Var.b;
                if (x76Var == null) {
                    u37 u37Var3 = h41Var.c;
                    if (u37Var3 == null) {
                        p70.s("SQLiteManager was constructed with both null driver and open helper factory!");
                        throw null;
                    }
                    Context context3 = h41Var.a;
                    context3.getClass();
                    v37 v37VarE3 = u37Var3.e(new ip6(context3, str3, new z56(de1Var2, kxVarF.a), false, false));
                    de1Var2.g = v37VarE3;
                    d66 d66Var3 = new d66(v37VarE3);
                    if (str3 == null) {
                        str3 = ":memory:";
                    }
                    de1Var2.f = new m15(d66Var3, str3, x73Var2);
                } else {
                    de1Var2.g = null;
                    if (x76Var.e()) {
                        be1 be1Var = new be1(de1Var2, x76Var);
                        if (str3 == null) {
                            str3 = ":memory:";
                        }
                        vp0Var = new m15(be1Var, str3, x73Var2);
                    } else if (str3 == null) {
                        vp0Var = new vp0(new be1(de1Var2, x76Var));
                    } else {
                        be1 be1Var2 = new be1(de1Var2, x76Var);
                        int iOrdinal = c66Var8.ordinal();
                        if (iOrdinal == 1) {
                            i2 = 1;
                        } else {
                            if (iOrdinal != 2) {
                                jf4.r(c66Var8, "Can't get max number of reader for journal mode '");
                                throw null;
                            }
                            i2 = 4;
                        }
                        int iOrdinal2 = c66Var8.ordinal();
                        if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                            jf4.r(c66Var8, "Can't get max number of writers for journal mode '");
                            throw null;
                        }
                        vp0Var = new vp0(be1Var2, str3, i2);
                    }
                    de1Var2.f = vp0Var;
                }
                boolean z4 = c66Var8 == c66Var6;
                v37 v37Var2 = (v37) de1Var2.g;
                if (v37Var2 != null) {
                    v37Var2.setWriteAheadLoggingEnabled(z4);
                }
                de1Var = de1Var2;
            }
            e66Var.e = de1Var;
            e66Var.f = e66Var.e();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<nh3> setL = e66Var.l();
            List list5 = h41Var.r;
            int size = list5.size();
            boolean[] zArr = new boolean[size];
            for (nh3 nh3Var : setL) {
                int size2 = list5.size() - 1;
                if (size2 < 0) {
                    size2 = i;
                    break;
                }
                while (true) {
                    int i3 = size2 - 1;
                    if (nh3Var.m(list5.get(size2))) {
                        zArr[size2] = true;
                        break;
                    }
                    if (i3 < 0) {
                        size2 = i;
                        break;
                    }
                    size2 = i3;
                }
                if (size2 < 0) {
                    a66.c(nh3Var.e(), ") is missing in the database configuration.", "A required auto migration spec (");
                    return null;
                }
                linkedHashMap.put(nh3Var, list5.get(size2));
            }
            int size3 = list5.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i4 = size3 - 1;
                    if (size3 >= size || !zArr[size3]) {
                        p70.s("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        return null;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    size3 = i4;
                }
            }
            for (ge4 ge4Var : e66Var.d(linkedHashMap)) {
                int i5 = ge4Var.a;
                int i6 = ge4Var.b;
                d66 d66Var4 = h41Var.d;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) d66Var4.x;
                if (linkedHashMap2.containsKey(Integer.valueOf(i5))) {
                    Map map = (Map) linkedHashMap2.get(Integer.valueOf(i5));
                    if (map == null) {
                        map = er1.x;
                    }
                    zContainsKey = map.containsKey(Integer.valueOf(i6));
                } else {
                    zContainsKey = false;
                }
                if (!zContainsKey) {
                    d66Var4.g(ge4Var);
                }
            }
            LinkedHashMap linkedHashMapN = e66Var.n();
            List list6 = h41Var.q;
            boolean[] zArr2 = new boolean[list6.size()];
            for (Map.Entry entry : linkedHashMapN.entrySet()) {
                nh3 nh3Var2 = (nh3) entry.getKey();
                for (nh3 nh3Var3 : (List) entry.getValue()) {
                    int size4 = list6.size() - 1;
                    if (size4 < 0) {
                        size4 = i;
                        break;
                    }
                    while (true) {
                        int i7 = size4 - 1;
                        if (nh3Var3.m(list6.get(size4))) {
                            zArr2[size4] = true;
                            break;
                        }
                        if (i7 < 0) {
                            size4 = i;
                            break;
                        }
                        size4 = i7;
                    }
                    if (size4 < 0) {
                        p70.o("A required type converter (", nh3Var3.e(), ") for ", nh3Var2.e(), " is missing in the database configuration.");
                        return null;
                    }
                    Object obj = list6.get(size4);
                    nh3Var3.getClass();
                    obj.getClass();
                    e66Var.j.put(nh3Var3, obj);
                }
            }
            int size5 = list6.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i8 = size5 - 1;
                    if (!zArr2[size5]) {
                        a2.k(list6.get(size5), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", "Unexpected type converter ");
                        return null;
                    }
                    if (i8 < 0) {
                        break;
                    }
                    size5 = i8;
                }
            }
            e66Var.c = h41Var.h;
            e66Var.d = new tj6(h41Var.i, 1);
            Executor executor6 = e66Var.c;
            if (executor6 == null) {
                t73.J("internalQueryExecutor");
                throw null;
            }
            nt0 nt0VarC = zj4.c(to.h(executor6).plus(a51.a()));
            e66Var.a = nt0VarC;
            fv0 fv0Var = nt0VarC.x;
            tj6 tj6Var = e66Var.d;
            if (tj6Var == null) {
                t73.J("internalTransactionExecutor");
                throw null;
            }
            e66Var.b = fv0Var.plus(to.h(tj6Var));
            e66Var.h = h41Var.f;
            de1 de1Var3 = e66Var.e;
            if (de1Var3 == null) {
                t73.J("connectionManager");
                throw null;
            }
            v37 v37Var3 = (v37) de1Var3.g;
            if (v37Var3 == null) {
                v37VarE = null;
                break;
            }
            v37VarE = v37Var3;
            while (!(v37VarE instanceof j95)) {
                if (!(v37VarE instanceof bd1)) {
                    v37VarE = null;
                    break;
                }
                v37VarE = ((bd1) v37VarE).e();
            }
            de1 de1Var4 = e66Var.e;
            if (de1Var4 == null) {
                t73.J("connectionManager");
                throw null;
            }
            v37 v37Var4 = (v37) de1Var4.g;
            if (v37Var4 == null) {
                v37VarE2 = null;
                break;
            }
            v37VarE2 = v37Var4;
            while (!(v37VarE2 instanceof ct)) {
                if (!(v37VarE2 instanceof bd1)) {
                    v37VarE2 = null;
                    break;
                }
                v37VarE2 = ((bd1) v37VarE2).e();
            }
            return e66Var;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + clsQ.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot access the constructor " + clsQ.getCanonicalName(), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Failed to create an instance of " + clsQ.getCanonicalName(), e3);
        }
    }
}
