package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xl8 implements Cloneable {
    public final bm8 x;
    public bm8 y;

    public xl8(bm8 bm8Var) {
        this.x = bm8Var;
        if (bm8Var.e()) {
            p70.s("Default instance must be immutable.");
            throw null;
        }
        this.y = (bm8) bm8Var.n(4);
    }

    public static void a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    public final void b() {
        if (this.y.e()) {
            return;
        }
        bm8 bm8Var = (bm8) this.x.n(4);
        ln8.c.a(bm8Var.getClass()).c(bm8Var, this.y);
        this.y = bm8Var;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final xl8 clone() {
        xl8 xl8Var = (xl8) this.x.n(5);
        boolean zE = this.y.e();
        bm8 bm8Var = this.y;
        if (zE) {
            bm8Var.getClass();
            ln8.c.a(bm8Var.getClass()).g(bm8Var);
            bm8Var.f();
            bm8Var = this.y;
        }
        xl8Var.y = bm8Var;
        return xl8Var;
    }

    public final bm8 d() {
        boolean zE = this.y.e();
        bm8 bm8Var = this.y;
        if (zE) {
            bm8Var.getClass();
            ln8.c.a(bm8Var.getClass()).g(bm8Var);
            bm8Var.f();
            bm8Var = this.y;
        }
        bm8Var.getClass();
        boolean zF = true;
        byte bByteValue = ((Byte) bm8Var.n(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zF = false;
            } else {
                zF = ln8.c.a(bm8Var.getClass()).f(bm8Var);
                bm8Var.n(2);
            }
        }
        if (zF) {
            return bm8Var;
        }
        throw new bo8("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void e(bm8 bm8Var) {
        bm8 bm8Var2 = this.x;
        if (bm8Var2.equals(bm8Var)) {
            return;
        }
        if (!this.y.e()) {
            bm8 bm8Var3 = (bm8) bm8Var2.n(4);
            ln8.c.a(bm8Var3.getClass()).c(bm8Var3, this.y);
            this.y = bm8Var3;
        }
        bm8 bm8Var4 = this.y;
        ln8.c.a(bm8Var4.getClass()).c(bm8Var4, bm8Var);
    }

    public final void f(byte[] bArr, int i, nl8 nl8Var) throws lm8 {
        if (!this.y.e()) {
            bm8 bm8Var = (bm8) this.x.n(4);
            ln8.c.a(bm8Var.getClass()).c(bm8Var, this.y);
            this.y = bm8Var;
        }
        try {
            pn8 pn8VarA = ln8.c.a(this.y.getClass());
            bm8 bm8Var2 = this.y;
            yk8 yk8Var = new yk8();
            nl8Var.getClass();
            pn8VarA.i(bm8Var2, bArr, 0, i, yk8Var);
        } catch (IndexOutOfBoundsException unused) {
            of7.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (lm8 e) {
            throw e;
        } catch (IOException e2) {
            a66.h("Reading from byte array should not throw IOException.", e2);
        }
    }
}
