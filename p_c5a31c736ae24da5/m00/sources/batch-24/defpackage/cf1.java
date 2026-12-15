package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class cf1 {
    public static final bf1 a;
    public static final bf1 b;
    public static final bf1 c;
    public static final bf1 d;
    public static final bf1 e;
    public static final bf1 f;
    public static final bf1 g;
    public static final bf1 h;
    public static final bf1 i;
    public static final bf1 j;
    public static final vo4 k;
    public static final wo4 l;
    public static final s9 m;
    public static final xf4 n;
    public static final HashMap o;

    static {
        qz7 qz7Var = qz7.A;
        bf1 bf1Var = new bf1(qz7Var, 0);
        a = bf1Var;
        rz7 rz7Var = rz7.A;
        bf1 bf1Var2 = new bf1(rz7Var, 1);
        b = bf1Var2;
        sz7 sz7Var = sz7.A;
        bf1 bf1Var3 = new bf1(sz7Var, 2);
        c = bf1Var3;
        nz7 nz7Var = nz7.A;
        bf1 bf1Var4 = new bf1(nz7Var, 3);
        d = bf1Var4;
        tz7 tz7Var = tz7.A;
        bf1 bf1Var5 = new bf1(tz7Var, 4);
        e = bf1Var5;
        pz7 pz7Var = pz7.A;
        bf1 bf1Var6 = new bf1(pz7Var, 5);
        f = bf1Var6;
        mz7 mz7Var = mz7.A;
        bf1 bf1Var7 = new bf1(mz7Var, 6);
        g = bf1Var7;
        oz7 oz7Var = oz7.A;
        bf1 bf1Var8 = new bf1(oz7Var, 7);
        h = bf1Var8;
        uz7 uz7Var = uz7.A;
        bf1 bf1Var9 = new bf1(uz7Var, 8);
        i = bf1Var9;
        Collections.unmodifiableSet(zk.z0(new bf1[]{bf1Var, bf1Var2, bf1Var4, bf1Var6}));
        HashMap map = new HashMap(6);
        map.put(bf1Var2, 0);
        map.put(bf1Var, 0);
        map.put(bf1Var4, 1);
        map.put(bf1Var3, 1);
        map.put(bf1Var5, 2);
        Collections.unmodifiableMap(map);
        j = bf1Var5;
        k = new vo4(21);
        l = new wo4(21);
        m = new s9(22);
        try {
            Iterator it = Arrays.asList(new xf4[0]).iterator();
            n = it.hasNext() ? (xf4) it.next() : xf4.a;
            HashMap map2 = new HashMap();
            o = map2;
            map2.put(qz7Var, bf1Var);
            map2.put(rz7Var, bf1Var2);
            map2.put(sz7Var, bf1Var3);
            map2.put(nz7Var, bf1Var4);
            map2.put(tz7Var, bf1Var5);
            map2.put(pz7Var, bf1Var6);
            map2.put(mz7Var, bf1Var7);
            map2.put(oz7Var, bf1Var8);
            map2.put(uz7Var, bf1Var9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a */
    public static /* synthetic */ void a(int i2) {
        String str = i2 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 16 ? 3 : 2];
        if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7) {
            switch (i2) {
                case BinaryTag.BYTE_ARRAY /* 9 */:
                    objArr[0] = "from";
                    break;
                case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i2 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i2) {
            case BinaryTag.INT /* 2 */:
            case BinaryTag.LONG /* 3 */:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.DOUBLE /* 5 */:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "findInvisibleMember";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(bf1 bf1Var, bf1 bf1Var2) {
        if (bf1Var == null) {
            a(12);
            throw null;
        }
        lr7 lr7Var = bf1Var.a;
        if (bf1Var2 == null) {
            a(13);
            throw null;
        }
        lr7 lr7Var2 = bf1Var2.a;
        Integer numA = lr7Var.a(lr7Var2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = lr7Var2.a(lr7Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static k51 c(dw5 dw5Var, k51 k51Var, f51 f51Var) {
        k51 k51VarC;
        if (k51Var == null) {
            a(8);
            throw null;
        }
        if (f51Var == null) {
            a(9);
            throw null;
        }
        for (k51 k51Var2 = (k51) k51Var.a(); k51Var2 != null && k51Var2.getVisibility() != f; k51Var2 = (k51) ye1.i(k51Var2, k51.class, true)) {
            if (!k51Var2.getVisibility().a(dw5Var, k51Var2, f51Var)) {
                return k51Var2;
            }
        }
        if (!(k51Var instanceof wg7) || (k51VarC = c(dw5Var, ((wg7) k51Var).d0, f51Var)) == null) {
            return null;
        }
        return k51VarC;
    }

    public static boolean d(k51 k51Var, f51 f51Var) {
        if (f51Var != null) {
            to4 to4VarF = ye1.f(f51Var);
            return to4VarF != to4.I && to4VarF == ye1.f(k51Var);
        }
        a(7);
        throw null;
    }

    public static boolean e(bf1 bf1Var) {
        if (bf1Var != null) {
            return bf1Var == a || bf1Var == b;
        }
        a(14);
        throw null;
    }

    public static bf1 f(lr7 lr7Var) {
        if (lr7Var == null) {
            a(15);
            throw null;
        }
        bf1 bf1Var = (bf1) o.get(lr7Var);
        if (bf1Var != null) {
            return bf1Var;
        }
        c82.k(lr7Var, "Inapplicable visibility: ");
        return null;
    }
}
