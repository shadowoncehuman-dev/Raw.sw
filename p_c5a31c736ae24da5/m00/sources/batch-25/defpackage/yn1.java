package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yn1 implements Comparable {
    public static final /* synthetic */ int A = 0;
    public static final long y;
    public static final long z;
    public final long x;

    static {
        int i = zn1.a;
        y = ak4.i(4611686018427387903L);
        z = ak4.i(-4611686018427387903L);
    }

    public /* synthetic */ yn1(long j) {
        this.x = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long j4 = j + j3;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return ak4.i(j93.j(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return ak4.k((j4 * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z2) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strX0 = m17.x0(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strX0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strX0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z2 || i6 >= 3) {
                sb.append((CharSequence) strX0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strX0, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return t73.h(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || f(j)) ? i(j, bo1.A) : j >> 1;
    }

    public static final int e(long j) {
        if (f(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean f(long j) {
        return j == y || j == z;
    }

    public static final long g(long j, long j2) {
        if (f(j)) {
            if (!f(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            p70.s("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (f(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        if (i == 0) {
            return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? ak4.i(j3 / 1000000) : ak4.k(j3);
        }
        return ak4.j(j3);
    }

    public static final double h(long j) {
        if (j == y) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == z) {
            return Double.NEGATIVE_INFINITY;
        }
        return qx4.f(j >> 1, (((int) j) & 1) == 0 ? bo1.y : bo1.A, bo1.B);
    }

    public static final long i(long j, bo1 bo1Var) {
        if (j == y) {
            return Long.MAX_VALUE;
        }
        if (j == z) {
            return Long.MIN_VALUE;
        }
        return bo1Var.x.convert(j >> 1, ((((int) j) & 1) == 0 ? bo1.y : bo1.A).x);
    }

    public static String j(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == y) {
            return "Infinity";
        }
        if (j == z) {
            return "-Infinity";
        }
        int i = 0;
        boolean z2 = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append('-');
        }
        if (j < 0) {
            j = k(j);
        }
        long jI = i(j, bo1.E);
        int i2 = f(j) ? 0 : (int) (i(j, bo1.D) % 24);
        int i3 = f(j) ? 0 : (int) (i(j, bo1.C) % 60);
        int i4 = f(j) ? 0 : (int) (i(j, bo1.B) % 60);
        int iE = e(j);
        boolean z3 = jI != 0;
        boolean z4 = i2 != 0;
        boolean z5 = i3 != 0;
        boolean z6 = (i4 == 0 && iE == 0) ? false : true;
        if (z3) {
            sb.append(jI);
            sb.append('d');
            i = 1;
        }
        if (z4 || (z3 && (z5 || z6))) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i2);
            sb.append('h');
            i = i5;
        }
        if (z5 || (z6 && (z4 || z3))) {
            int i6 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i3);
            sb.append('m');
            i = i6;
        }
        if (z6) {
            int i7 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (i4 != 0 || z3 || z4 || z5) {
                b(sb, i4, iE, 9, "s", false);
            } else if (iE >= 1000000) {
                b(sb, iE / 1000000, iE % 1000000, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb.append(iE);
                sb.append("ns");
            }
            i = i7;
        }
        if (z2 && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long k(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = zn1.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.x, ((yn1) obj).x);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yn1) {
            return this.x == ((yn1) obj).x;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.x);
    }

    public final String toString() {
        return j(this.x);
    }
}
