package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l52 implements zj0 {
    public final File a;
    public final mq6 b;
    public final h52 c;
    public final AtomicBoolean d;
    public final ni4 e;

    public l52(File file, mq6 mq6Var, h52 h52Var) {
        mq6Var.getClass();
        this.a = file;
        this.b = mq6Var;
        this.c = h52Var;
        this.d = new AtomicBoolean(false);
        this.e = new ni4();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 */
    /* JADX WARN: Code duplicated, block: B:53:0x0079 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [n31] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object a(n31 n31Var, tt0 tt0Var) throws Throwable {
        j52 j52Var;
        Throwable th;
        Throwable th2;
        d52 d52Var;
        l52 l52Var;
        boolean z;
        ?? r8;
        Throwable th3;
        if (tt0Var instanceof j52) {
            j52Var = (j52) tt0Var;
            int i = j52Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                j52Var.C = i - Integer.MIN_VALUE;
            } else {
                j52Var = new j52(this, tt0Var);
            }
        } else {
            j52Var = new j52(this, tt0Var);
        }
        ?? r9 = j52Var.A;
        int i2 = j52Var.C;
        try {
            if (i2 == 0) {
                tn2.C(r9);
                if (this.d.get()) {
                    a66.m("StorageConnection has already been disposed.");
                    return null;
                }
                boolean zF = this.e.f();
                d52 d52Var2 = new d52(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zF);
                    j52Var.x = this;
                    j52Var.y = d52Var2;
                    j52Var.z = zF;
                    j52Var.C = 1;
                    Object objG = n31Var.g(d52Var2, boolValueOf, j52Var);
                    ov0 ov0Var = ov0.x;
                    if (objG == ov0Var) {
                        return ov0Var;
                    }
                    l52Var = this;
                    z = zF ? 1 : 0;
                    r8 = objG;
                    d52Var = d52Var2;
                    try {
                        d52Var.close();
                        th3 = null;
                    } catch (Throwable th4) {
                        th3 = th4;
                    }
                    if (th3 == null) {
                        if (z) {
                            l52Var.e.i(null);
                        }
                        return r8;
                    }
                    try {
                        throw th3;
                    } catch (Throwable th5) {
                        th = th5;
                        r9 = z;
                        this = l52Var;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    d52Var = d52Var2;
                    r9 = zF;
                    try {
                        d52Var.close();
                        throw th2;
                    } catch (Throwable th7) {
                        hl0.d(th2, th7);
                        throw th2;
                    }
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = j52Var.z;
                d52Var = j52Var.y;
                l52Var = j52Var.x;
                try {
                    tn2.C(r9);
                    r8 = r9;
                    try {
                        d52Var.close();
                        th3 = null;
                    } catch (Throwable th8) {
                        th3 = th8;
                    }
                    if (th3 == null) {
                        if (z) {
                            l52Var.e.i(null);
                        }
                        return r8;
                    }
                    try {
                        throw th3;
                    } catch (Throwable th9) {
                        th = th9;
                        r9 = z;
                        this = l52Var;
                    }
                } catch (Throwable th10) {
                    r9 = z ? 1 : 0;
                    this = l52Var;
                    th2 = th10;
                    try {
                        d52Var.close();
                        throw th2;
                    } catch (Throwable th11) {
                        hl0.d(th2, th11);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th12) {
            th = th12;
        }
        if (r9 != 0) {
            this.e.i(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ce */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:59:0x0114 */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00e8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, li4] */
    public final Object b(b41 b41Var, tt0 tt0Var) throws Throwable {
        k52 k52Var;
        IOException e;
        File file;
        li4 li4Var;
        Function2 function2;
        j82 j82Var;
        Throwable th;
        j82 j82Var2;
        l52 l52Var;
        File file2;
        Throwable th2;
        File file3;
        boolean zRenameTo;
        if (tt0Var instanceof k52) {
            k52Var = (k52) tt0Var;
            int i = k52Var.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                k52Var.D = i - Integer.MIN_VALUE;
            } else {
                k52Var = new k52(this, tt0Var);
            }
        } else {
            k52Var = new k52(this, tt0Var);
        }
        Object obj = k52Var.B;
        ?? r2 = k52Var.D;
        ov0 ov0Var = ov0.x;
        try {
            try {
                try {
                    try {
                        if (r2 == 0) {
                            tn2.C(obj);
                            if (this.d.get()) {
                                a66.m("StorageConnection has already been disposed.");
                                return null;
                            }
                            File file4 = this.a;
                            File parentFile = file4.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    c82.l(dr0.h(file4, "Unable to create parent directories of "));
                                    return null;
                                }
                            }
                            k52Var.x = this;
                            k52Var.y = b41Var;
                            ni4 ni4Var = this.e;
                            k52Var.z = ni4Var;
                            k52Var.D = 1;
                            if (ni4Var.e(k52Var) != ov0Var) {
                                li4Var = ni4Var;
                                function2 = b41Var;
                            }
                            return ov0Var;
                        }
                        if (r2 != 1) {
                            if (r2 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j82Var2 = k52Var.A;
                            File file5 = (File) k52Var.z;
                            li4Var = (li4) k52Var.y;
                            l52Var = k52Var.x;
                            try {
                                tn2.C(obj);
                                file2 = file5;
                                try {
                                    j82Var2.close();
                                    th2 = null;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                }
                                if (th2 == null) {
                                    throw th2;
                                }
                                if (file2.exists()) {
                                    file3 = l52Var.a;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        zRenameTo = wd.p(file2, file3);
                                    } else {
                                        zRenameTo = file2.renameTo(file3);
                                    }
                                    if (zRenameTo) {
                                        throw new IOException("Unable to rename " + file2 + " to " + l52Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                li4Var.i(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    j82Var2.close();
                                } catch (Throwable th5) {
                                    hl0.d(th, th5);
                                }
                                throw th;
                            }
                        }
                        li4 li4Var2 = (li4) k52Var.z;
                        Function2 function3 = (Function2) k52Var.y;
                        l52 l52Var2 = k52Var.x;
                        tn2.C(obj);
                        li4Var = li4Var2;
                        this = l52Var2;
                        function2 = function3;
                        k52Var.x = this;
                        k52Var.y = li4Var;
                        k52Var.z = file;
                        k52Var.A = j82Var;
                        k52Var.D = 2;
                        if (function2.invoke(j82Var, k52Var) != ov0Var) {
                            l52Var = this;
                            file2 = file;
                            j82Var2 = j82Var;
                            try {
                                j82Var2.close();
                                th2 = null;
                            } catch (Throwable th6) {
                                th2 = th6;
                            }
                            if (th2 == null) {
                                throw th2;
                            }
                            if (file2.exists()) {
                                file3 = l52Var.a;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    zRenameTo = wd.p(file2, file3);
                                } else {
                                    zRenameTo = file2.renameTo(file3);
                                }
                                if (zRenameTo) {
                                    throw new IOException("Unable to rename " + file2 + " to " + l52Var.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                            }
                            li4Var.i(null);
                            return Unit.INSTANCE;
                        }
                        return ov0Var;
                    } catch (Throwable th7) {
                        th = th7;
                        j82Var2 = j82Var;
                        try {
                            j82Var2.close();
                        } catch (Throwable th8) {
                            hl0.d(th, th8);
                        }
                        throw th;
                    }
                    j82Var = new j82(file);
                } catch (IOException e2) {
                    e = e2;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.a.getAbsolutePath() + ".tmp");
            } catch (Throwable th9) {
                r2.i(null);
                throw th9;
            }
        } catch (IOException e3) {
            e = e3;
            file = b41Var;
        }
    }

    public final void close() {
        this.d.set(true);
        this.c.invoke();
    }
}
