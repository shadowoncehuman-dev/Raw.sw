package com.facebook.soloader;

import android.os.StrictMode;
import android.os.Trace;
import defpackage.v05;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class d {
    public static final t33 a;

    static {
        new ReentrantReadWriteLock();
        t33 t33Var = new t33();
        t33Var.add("libEGL.so");
        t33Var.add("libGLESv2.so");
        t33Var.add("libGLESv3.so");
        t33Var.add("libOpenSLES.so");
        t33Var.add("libandroid.so");
        t33Var.add("libc.so");
        t33Var.add("libdl.so");
        t33Var.add("libjnigraphics.so");
        t33Var.add("liblog.so");
        t33Var.add("libm.so");
        t33Var.add("libstdc++.so");
        t33Var.add("libz.so");
        a = t33Var;
    }

    public static String[] a(String str, tp1 tp1Var) {
        boolean z = SoLoader.a;
        if (z) {
            Api18TraceUtils.a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            try {
                String[] strArrL = v05.L(tp1Var);
                iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
                if (iv4VarArr2 != null && iv4VarArr2.length > 0) {
                    iv4 iv4Var2 = iv4VarArr2[0];
                    throw null;
                }
                if (z) {
                    Trace.endSection();
                }
                return strArrL;
            } catch (ke4 e) {
                throw v05.G(str, e);
            } catch (Error e2) {
                throw e2;
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
            if (iv4VarArr3 != null && iv4VarArr3.length > 0) {
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
            if (SoLoader.a) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public static void b(String str, up1 up1Var, int i, StrictMode.ThreadPolicy threadPolicy) {
        String[] strArrA = a(str, up1Var);
        StringBuilder sbN = bv0.n("Loading ", str, "'s dependencies: ");
        sbN.append(Arrays.toString(strArrA));
        hm5.I(sbN.toString());
        for (String str2 : strArrA) {
            if (!str2.startsWith("/") && !a.contains(str2)) {
                SoLoader.k(str2, i, threadPolicy);
            }
        }
    }
}
