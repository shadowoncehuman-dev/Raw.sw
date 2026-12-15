package defpackage;

import android.util.Log;
import io.sentry.a2;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pr2 implements zt0, yn0, x93, m45, ci7, an8, wq3, dk0, ou4, sg1, wo7, c12, x36 {
    public final /* synthetic */ int x;
    public static final bd y = new bd();
    public static final pr2 z = new pr2(2);
    public static final pr2 A = new pr2(3);
    public static final pr2 B = new pr2(4);
    public static final pr2 C = new pr2(5);
    public static final pr2 D = new pr2(6);
    public static final pr2 E = new pr2(7);
    public static final /* synthetic */ pr2 F = new pr2(9);
    public static final pr2 G = new pr2(10);
    public static final pr2 H = new pr2(11);
    public static final pr2 I = new pr2(12);
    public static final pr2 J = new pr2(13);

    public pr2(bj4 bj4Var) {
        this.x = 27;
    }

    public static if4 c(if4 if4Var) {
        of2 of2VarG = ye1.g(if4Var);
        String str = gb3.a;
        nf2 nf2Var = (nf2) gb3.k.get(of2VarG);
        if (nf2Var != null) {
            return af1.e(if4Var).j(nf2Var);
        }
        a2.k(if4Var, " is not a read-only collection", "Given class ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 */
    public static x80 g(String str) {
        int i;
        char cCharAt;
        str.getClass();
        byte[] bArr = f.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new x80(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new x80(bArrCopyOf);
        }
        return null;
    }

    public static x80 h(String str) {
        if (str.length() % 2 != 0) {
            p70.q("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (u53.a(str.charAt(i2 + 1)) + (u53.a(str.charAt(i2)) << 4));
        }
        return new x80(bArr);
    }

    public static x80 j(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(qf0.a);
        bytes.getClass();
        x80 x80Var = new x80(bytes);
        x80Var.z = str;
        return x80Var;
    }

    public static t30 l(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1338941519) {
            if (lowerCase.equals("dashed")) {
                return t30.z;
            }
            return null;
        }
        if (iHashCode == -1325970902) {
            if (lowerCase.equals("dotted")) {
                return t30.A;
            }
            return null;
        }
        if (iHashCode == 109618859 && lowerCase.equals("solid")) {
            return t30.y;
        }
        return null;
    }

    public static sc1 q(ln7 ln7Var, boolean z2) {
        boolean zE;
        ln7Var.getClass();
        if (ln7Var instanceof sc1) {
            return (sc1) ln7Var;
        }
        ln7Var.L();
        if ((ln7Var.L().a() instanceof ai7) || (ln7Var instanceof eo4)) {
            li0 li0VarA = ln7Var.L().a();
            bi7 bi7Var = li0VarA instanceof bi7 ? (bi7) li0VarA : null;
            zE = true;
            if (bi7Var == null || bi7Var.J) {
                zE = (z2 && (ln7Var.L().a() instanceof ai7)) ? oi7.e(ln7Var) : true ^ yh7.v(so4.J.I0(), f66.v(ln7Var), bh7.h);
            }
        } else {
            zE = false;
        }
        if (!zE) {
            return null;
        }
        if (ln7Var instanceof ab2) {
            ab2 ab2Var = (ab2) ln7Var;
            t73.d(ab2Var.y.L(), ab2Var.z.L());
        }
        return new sc1(f66.v(ln7Var).o0(false), z2);
    }

    public static x80 r(byte[] bArr) {
        x80 x80Var = x80.A;
        int length = bArr.length;
        vv.g(bArr.length, 0L, length);
        return new x80(zk.X(bArr, 0, length));
    }

    public boolean D(if4 if4Var, ag1 ag1Var) {
        if4Var.getClass();
        return true;
    }

    public void I(bo6 bo6Var, Throwable th) {
        Object objA = bo6Var.a();
        g12.q(s71.class, "Finalized without closing: %x %x (type = %s)", new Object[]{Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(bo6Var)), objA == null ? null : objA.getClass().getName()});
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                Object[] objArr = (Object[]) obj;
                if (objArr != null) {
                    return un2.T(objArr, to4.E);
                }
                return null;
            case 6:
                if (obj != null) {
                    q80.b();
                }
                return null;
            default:
                URI uri = (URI) obj;
                if (uri == null) {
                    return null;
                }
                String string = uri.toString();
                string.getClass();
                return string;
        }
    }

    public void b(er3 er3Var) {
        er3Var.l();
    }

    public Object d(sa6 sa6Var) {
        Object objN = sa6Var.n(new nh5(pk7.class, Executor.class));
        objN.getClass();
        return to.h((Executor) objN);
    }

    public ai7 e(az5 az5Var) {
        az5Var.getClass();
        return null;
    }

    public boolean f(Class cls) {
        return bm8.class.isAssignableFrom(cls);
    }

    public Object getContext() {
        return null;
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.C;
            case 6:
                return i56.H;
            default:
                return i56.B;
        }
    }

    public Object i(Object obj) {
        ((o46) obj).close();
        return null;
    }

    public nn8 k(Class cls) {
        if (!bm8.class.isAssignableFrom(cls)) {
            p70.s("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (nn8) bm8.k(cls.asSubclass(bm8.class)).n(3);
        } catch (Exception e) {
            a66.h("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    public boolean m(Object obj, File file, hy4 hy4Var) {
        try {
            k80.d(((hn2) ((bn2) ((p36) obj).get()).x.b).a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    public void n(int i, String str) {
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            System.load(str);
            iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
            if (iv4VarArr2 == null || iv4VarArr2.length <= 0) {
                return;
            }
            iv4 iv4Var2 = iv4VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
                if (iv4VarArr3 == null || iv4VarArr3.length <= 0) {
                    throw th2;
                }
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
        }
    }

    public void o() {
        throw new UnsupportedOperationException();
    }

    public int p(hy4 hy4Var) {
        return 1;
    }

    public Object t0() {
        return new ConcurrentSkipListMap();
    }

    public pd7 u(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public void v(zh6 zh6Var) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ pr2(int i) {
        this.x = i;
    }

    public void remove() {
    }

    public void y() {
    }

    public void a(er3 er3Var) {
    }
}
