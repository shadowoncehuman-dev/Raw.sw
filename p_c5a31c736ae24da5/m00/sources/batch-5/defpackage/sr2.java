package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sr2 implements Function1 {
    public final /* synthetic */ da5 A;
    public final /* synthetic */ ur2 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public /* synthetic */ sr2(ur2 ur2Var, String str, String str2, da5 da5Var) {
        this.x = ur2Var;
        this.y = str;
        this.z = str2;
        this.A = da5Var;
    }

    public final Object invoke(Object obj) {
        Object obj2;
        ur2 ur2Var = this.x;
        String str = this.y;
        String str2 = this.z;
        da5 da5Var = this.A;
        ii4 ii4Var = (ii4) obj;
        Object obj3 = null;
        if (((String) t73.p(ii4Var, ur2.d, "")).equals(str)) {
            da5 da5VarC = ur2Var.c(ii4Var, str);
            if (da5VarC == null || da5VarC.a.equals(str2)) {
                return null;
            }
            synchronized (ur2Var) {
                ur2Var.d(ii4Var, str);
                HashSet hashSet = new HashSet((Collection) t73.p(ii4Var, da5Var, new HashSet()));
                hashSet.add(str);
                ii4Var.d(da5Var, hashSet);
            }
            return null;
        }
        da5 da5Var2 = ur2.c;
        long jLongValue = ((Long) t73.p(ii4Var, da5Var2, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            synchronized (ur2Var) {
                try {
                    long jLongValue2 = ((Long) t73.p(ii4Var, da5Var2, 0L)).longValue();
                    String str3 = "";
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : ii4Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                Object obj4 = obj3;
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((da5) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                                obj3 = obj4;
                            }
                        }
                        obj3 = obj3;
                    }
                    obj2 = obj3;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    ii4Var.d(new da5(str3), hashSet3);
                    jLongValue = jLongValue2 - 1;
                    ii4Var.c(ur2.c, Long.valueOf(jLongValue));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            obj2 = null;
        }
        HashSet hashSet4 = new HashSet((Collection) t73.p(ii4Var, da5Var, new HashSet()));
        hashSet4.add(str);
        ii4Var.d(da5Var, hashSet4);
        ii4Var.c(ur2.c, Long.valueOf(jLongValue + 1));
        ii4Var.c(ur2.d, str);
        return obj2;
    }
}
