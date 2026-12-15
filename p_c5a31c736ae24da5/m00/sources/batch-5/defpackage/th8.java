package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class th8 extends mr6 {
    public final /* synthetic */ ai8 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th8(ai8 ai8Var) {
        super(20);
        this.j = ai8Var;
    }

    public final Object d(Object obj) {
        LinkedHashMap linkedHashMap;
        String str = (String) obj;
        lq7.i(str);
        ai8 ai8Var = this.j;
        ai8Var.h1();
        lq7.i(str);
        ec8 ec8Var = ((eo8) ai8Var).z.z;
        fp8.R(ec8Var);
        zu4 zu4VarM2 = ec8Var.m2(str);
        if (zu4VarM2 == null) {
            return null;
        }
        yg8 yg8Var = ((ni8) ((ko8) ai8Var).y).C;
        ni8.g(yg8Var);
        yg8Var.L.c(str, "Populate EES config from database on cache miss. appId");
        ai8Var.o1(str, ai8Var.p1(str, (byte[]) zu4VarM2.z));
        th8 th8Var = ai8Var.H;
        synchronized (((wo4) ((mr6) th8Var).g)) {
            Set setEntrySet = ((LinkedHashMap) ((jm4) ((mr6) th8Var).f).y).entrySet();
            setEntrySet.getClass();
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry> setEntrySet2 = ((LinkedHashMap) ((jm4) ((mr6) th8Var).f).y).entrySet();
            setEntrySet2.getClass();
            for (Map.Entry entry : setEntrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (md8) linkedHashMap.get(str);
    }
}
