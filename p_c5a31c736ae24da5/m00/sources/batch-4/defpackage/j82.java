package defpackage;

import java.io.FileOutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j82 extends d52 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Object b(Object obj, tt0 tt0Var) throws Throwable {
        i82 i82Var;
        Throwable th;
        FileOutputStream fileOutputStream;
        if (tt0Var instanceof i82) {
            i82Var = (i82) tt0Var;
            int i = i82Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                i82Var.B = i - Integer.MIN_VALUE;
            } else {
                i82Var = new i82(this, tt0Var);
            }
        } else {
            i82Var = new i82(this, tt0Var);
        }
        Object obj2 = i82Var.z;
        int i2 = i82Var.B;
        try {
            if (i2 == 0) {
                tn2.C(obj2);
                if (((d52) this).b.get()) {
                    a66.m("This scope has already been closed.");
                    return null;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(((d52) this).a);
                try {
                    u50 u50Var = new u50(fileOutputStream2);
                    i82Var.x = fileOutputStream2;
                    i82Var.y = fileOutputStream2;
                    i82Var.B = 1;
                    Unit unitS = uo4.s(obj, u50Var);
                    ov0 ov0Var = ov0.x;
                    if (unitS == ov0Var) {
                        return ov0Var;
                    }
                    fileOutputStream = fileOutputStream2;
                    obj = fileOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    obj = fileOutputStream2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        qj8.f(obj, th);
                        throw th3;
                    }
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream = i82Var.y;
                FileOutputStream fileOutputStream3 = i82Var.x;
                tn2.C(obj2);
                obj = fileOutputStream3;
            }
            fileOutputStream.getFD().sync();
            qj8.f(obj, null);
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
