package defpackage;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class w80 implements Iterable {
    public static final tt3 x = new tt3(new byte[0]);

    public static w80 a(Iterator it, int i) {
        if (i == 1) {
            return (w80) it.next();
        }
        int i2 = i >>> 1;
        return a(it, i2).b(a(it, i - i2));
    }

    public static v80 i() {
        return new v80();
    }

    public final w80 b(w80 w80Var) {
        int size = size();
        int size2 = w80Var.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append("+");
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = r66.E;
        r66 r66Var = this instanceof r66 ? (r66) this : null;
        if (w80Var.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return w80Var;
        }
        int size3 = w80Var.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = w80Var.size();
            byte[] bArr = new byte[size4 + size5];
            c(0, 0, size4, bArr);
            w80Var.c(0, size4, size5, bArr);
            return new tt3(bArr);
        }
        if (r66Var != null) {
            w80 w80Var2 = r66Var.A;
            if (w80Var.size() + w80Var2.size() < 128) {
                int size6 = w80Var2.size();
                int size7 = w80Var.size();
                byte[] bArr2 = new byte[size6 + size7];
                w80Var2.c(0, 0, size6, bArr2);
                w80Var.c(0, size6, size7, bArr2);
                return new r66(r66Var.z, new tt3(bArr2));
            }
        }
        if (r66Var != null) {
            w80 w80Var3 = r66Var.A;
            w80 w80Var4 = r66Var.z;
            if (w80Var4.f() > w80Var3.f() && r66Var.C > w80Var.f()) {
                return new r66(w80Var4, new r66(w80Var3, w80Var));
            }
        }
        if (size3 >= r66.E[Math.max(f(), w80Var.f()) + 1]) {
            return new r66(this, w80Var);
        }
        o66 o66Var = new o66(0);
        o66Var.a(this);
        o66Var.a(w80Var);
        Stack stack = (Stack) o66Var.y;
        w80 r66Var2 = (w80) stack.pop();
        while (!stack.isEmpty()) {
            r66Var2 = new r66((w80) stack.pop(), r66Var2);
        }
        return r66Var2;
    }

    public final void c(int i, int i2, int i3, byte[] bArr) {
        if (i < 0) {
            q80.c(30, i, "Source offset < 0: ");
            return;
        }
        if (i2 < 0) {
            q80.c(30, i2, "Target offset < 0: ");
            return;
        }
        if (i3 < 0) {
            q80.c(23, i3, "Length < 0: ");
            return;
        }
        int i4 = i + i3;
        if (i4 > size()) {
            q80.c(34, i4, "Source end offset < 0: ");
            return;
        }
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            q80.c(34, i5, "Target end offset < 0: ");
        } else if (i3 > 0) {
            d(i, i2, i3, bArr);
        }
    }

    public abstract void d(int i, int i2, int i3, byte[] bArr);

    public abstract int f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract int j(int i, int i2, int i3);

    public abstract int k(int i, int i2, int i3);

    public abstract int l();

    public abstract String m();

    public final String n() {
        try {
            return m();
        } catch (UnsupportedEncodingException e) {
            a66.h("UTF-8 not supported?", e);
            return null;
        }
    }

    public abstract void o(OutputStream outputStream, int i, int i2);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
