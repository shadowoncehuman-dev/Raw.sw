package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final ro3 a = new ro3(new zn0(1));
    public static final ro3 b = new ro3(new zn0(2));
    public static final ro3 c = new ro3(new zn0(3));
    public static final ro3 d = new ro3(new zn0(4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nh5 nh5Var = new nh5(rv.class, ScheduledExecutorService.class);
        nh5[] nh5VarArr = {new nh5(rv.class, ExecutorService.class), new nh5(rv.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(nh5Var);
        for (nh5 nh5Var2 : nh5VarArr) {
            oc8.f(nh5Var2, "Null interface");
        }
        Collections.addAll(hashSet, nh5VarArr);
        kn0 kn0Var = new kn0(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new x61(18), hashSet3);
        nh5 nh5Var3 = new nh5(l20.class, ScheduledExecutorService.class);
        nh5[] nh5VarArr2 = {new nh5(l20.class, ExecutorService.class), new nh5(l20.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(nh5Var3);
        for (nh5 nh5Var4 : nh5VarArr2) {
            oc8.f(nh5Var4, "Null interface");
        }
        Collections.addAll(hashSet4, nh5VarArr2);
        kn0 kn0Var2 = new kn0(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new x61(19), hashSet6);
        nh5 nh5Var5 = new nh5(mr3.class, ScheduledExecutorService.class);
        nh5[] nh5VarArr3 = {new nh5(mr3.class, ExecutorService.class), new nh5(mr3.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(nh5Var5);
        for (nh5 nh5Var6 : nh5VarArr3) {
            oc8.f(nh5Var6, "Null interface");
        }
        Collections.addAll(hashSet7, nh5VarArr3);
        kn0 kn0Var3 = new kn0(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new x61(20), hashSet9);
        jn0 jn0VarA = kn0.a(new nh5(pk7.class, Executor.class));
        jn0VarA.g = new x61(21);
        return Arrays.asList(kn0Var, kn0Var2, kn0Var3, jn0VarA.b());
    }
}
