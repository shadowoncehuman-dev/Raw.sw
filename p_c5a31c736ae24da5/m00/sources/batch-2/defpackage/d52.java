package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d52 implements zj0 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public d52(File file) {
        this.a = file;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0081 */
    /* JADX WARN: Code duplicated, block: B:46:0x0095 */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [d52] */
    /* JADX WARN: Type inference failed for: r8v0, types: [d52, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [d52] */
    public static Object a(d52 d52Var, tt0 tt0Var) {
        c52 c52Var;
        FileInputStream fileInputStream;
        Throwable th;
        Closeable closeable;
        ii4 ii4VarQ;
        FileInputStream fileInputStream2;
        Throwable th2;
        if (tt0Var instanceof c52) {
            c52Var = (c52) tt0Var;
            int i = c52Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                c52Var.B = i - Integer.MIN_VALUE;
            } else {
                c52Var = new c52(d52Var, tt0Var);
            }
        } else {
            c52Var = new c52(d52Var, tt0Var);
        }
        Object obj = c52Var.z;
        ?? r1 = c52Var.B;
        ov0 ov0Var = ov0.x;
        try {
            if (r1 != 0) {
                if (r1 == 1) {
                    fileInputStream2 = c52Var.y;
                    r1 = (d52) c52Var.x;
                    try {
                        tn2.C(obj);
                        qj8.f(fileInputStream2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            qj8.f(fileInputStream2, th2);
                            throw th4;
                        }
                    }
                }
                if (r1 != 2) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable = (Closeable) c52Var.x;
                try {
                    tn2.C(obj);
                    qj8.f(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        qj8.f(closeable, th);
                        throw th6;
                    }
                }
            }
            tn2.C(obj);
            if (d52Var.b.get()) {
                a66.m("This scope has already been closed.");
                return null;
            }
            try {
                FileInputStream fileInputStream3 = new FileInputStream(d52Var.a);
                try {
                    c52Var.x = d52Var;
                    c52Var.y = fileInputStream3;
                    c52Var.B = 1;
                    ii4 ii4VarQ2 = uo4.q(fileInputStream3);
                    if (ii4VarQ2 != ov0Var) {
                        fileInputStream2 = fileInputStream3;
                        obj = ii4VarQ2;
                        qj8.f(fileInputStream2, null);
                        return obj;
                    }
                    return ov0Var;
                } catch (Throwable th7) {
                    r1 = d52Var;
                    fileInputStream2 = fileInputStream3;
                    th2 = th7;
                    try {
                        throw th2;
                    } catch (Throwable th8) {
                        qj8.f(fileInputStream2, th2);
                        throw th8;
                    }
                }
            } catch (FileNotFoundException unused) {
                if (d52Var.a.exists()) {
                    return new ii4(true);
                }
                fileInputStream = new FileInputStream(d52Var.a);
                try {
                    c52Var.x = fileInputStream;
                    c52Var.y = null;
                    c52Var.B = 2;
                    ii4VarQ = uo4.q(fileInputStream);
                    if (ii4VarQ != ov0Var) {
                        obj = ii4VarQ;
                        closeable = fileInputStream;
                        qj8.f(closeable, null);
                        return obj;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    closeable = fileInputStream;
                    try {
                        throw th;
                    } catch (Throwable th10) {
                        qj8.f(closeable, th);
                        throw th10;
                    }
                }
            }
        } catch (FileNotFoundException unused2) {
            d52Var = r1;
            if (d52Var.a.exists()) {
                return new ii4(true);
            }
            fileInputStream = new FileInputStream(d52Var.a);
            try {
                c52Var.x = fileInputStream;
                c52Var.y = null;
                c52Var.B = 2;
                ii4VarQ = uo4.q(fileInputStream);
                if (ii4VarQ != ov0Var) {
                    obj = ii4VarQ;
                    closeable = fileInputStream;
                    qj8.f(closeable, null);
                    return obj;
                }
                return ov0Var;
            } catch (Throwable th11) {
                th = th11;
                closeable = fileInputStream;
                try {
                    throw th;
                } catch (Throwable th12) {
                    qj8.f(closeable, th);
                    throw th12;
                }
            }
        }
    }

    @Override // defpackage.zj0
    public final void close() {
        this.b.set(true);
    }
}
