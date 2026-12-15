package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ru2 implements Closeable {
    public static final Logger A;
    public final q60 x;
    public final qu2 y;
    public final xt2 z;

    static {
        Logger logger = Logger.getLogger(gu2.class.getName());
        logger.getClass();
        A = logger;
    }

    public ru2(mv5 mv5Var) {
        mv5Var.getClass();
        this.x = mv5Var;
        qu2 qu2Var = new qu2(mv5Var);
        this.y = qu2Var;
        this.z = new xt2(qu2Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(boolean z, t4 t4Var) throws IOException {
        int i;
        boolean z2;
        int i2;
        Object[] array;
        boolean z3 = false;
        try {
            this.x.w0(9L);
            int iS = rq7.s(this.x);
            if (iS > 16384) {
                c82.l(pa3.g(iS, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i3 = this.x.readByte() & 255;
            byte b = this.x.readByte();
            int i4 = b & 255;
            int i5 = this.x.readInt();
            int i6 = i5 & Integer.MAX_VALUE;
            Logger logger = A;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(gu2.a(true, i6, iS, i3, i4));
            }
            if (z && i3 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = gu2.b;
                sb.append(i3 < strArr.length ? strArr[i3] : rq7.h("0x%02x", Integer.valueOf(i3)));
                throw new IOException(sb.toString());
            }
            int i7 = 2;
            switch (i3) {
                case 0:
                    i(t4Var, iS, i4, i6);
                    return true;
                case 1:
                    q(t4Var, iS, i4, i6);
                    return true;
                case 2:
                    if (iS != 5) {
                        c82.l(bv0.g("TYPE_PRIORITY length: ", iS, " != 5"));
                        return false;
                    }
                    if (i6 == 0) {
                        c82.l("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    q60 q60Var = this.x;
                    q60Var.readInt();
                    q60Var.readByte();
                    return true;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    if (iS != 4) {
                        c82.l(bv0.g("TYPE_RST_STREAM length: ", iS, " != 4"));
                        return false;
                    }
                    if (i6 == 0) {
                        c82.l("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i8 = this.x.readInt();
                    int[] iArrA = bv0.A(14);
                    int length = iArrA.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            int i10 = iArrA[i9];
                            if (bv0.y(i10) == i8) {
                                i = i10;
                            } else {
                                i9++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        c82.l(pa3.g(i8, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    ou2 ou2Var = (ou2) t4Var.z;
                    if (i6 != 0 && (i5 & 1) == 0) {
                        ou2Var.F.c(new ku2(ou2Var.z + '[' + i6 + "] onReset", ou2Var, i6, i, 1), 0L);
                        return true;
                    }
                    vu2 vu2VarP = ou2Var.p(i6);
                    if (vu2VarP == null) {
                        return true;
                    }
                    synchronized (vu2VarP) {
                        try {
                            if (i == 0) {
                                throw null;
                            }
                            if (vu2VarP.m == 0) {
                                vu2VarP.m = i;
                                vu2VarP.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 4:
                    q60 q60Var2 = this.x;
                    if (i6 != 0) {
                        c82.l("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) == 0) {
                        if (iS % 6 != 0) {
                            c82.l(pa3.g(iS, "TYPE_SETTINGS length % 6 != 0: "));
                            return false;
                        }
                        ql6 ql6Var = new ql6();
                        j63 j63VarW = j93.W(6, j93.Y(0, iS));
                        int i11 = j63VarW.x;
                        int i12 = j63VarW.y;
                        int i13 = j63VarW.z;
                        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                            while (true) {
                                short s = q60Var2.readShort();
                                byte[] bArr = rq7.a;
                                int i14 = s & 65535;
                                int i15 = q60Var2.readInt();
                                if (i14 == 2) {
                                    z2 = z3;
                                    if (i15 != 0 && i15 != 1) {
                                        c82.l("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        return z2;
                                    }
                                } else if (i14 == 3) {
                                    z2 = z3;
                                    i14 = 4;
                                } else if (i14 == 4) {
                                    z2 = z3;
                                    if (i15 < 0) {
                                        c82.l("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        return z2;
                                    }
                                    i14 = 7;
                                } else if (i14 != 5) {
                                    z2 = z3;
                                } else {
                                    z2 = z3;
                                    if (i15 < 16384 || i15 > 16777215) {
                                        c82.l(pa3.g(i15, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                        return z2;
                                    }
                                }
                                ql6Var.b(i14, i15);
                                if (i11 != i12) {
                                    i11 += i13;
                                    z3 = z2;
                                }
                            }
                        }
                        ou2 ou2Var2 = (ou2) t4Var.z;
                        ou2Var2.E.c(new ju2(i7, t4Var, ql6Var, bv0.j(new StringBuilder(), ou2Var2.z, " applyAndAckSettings")), 0L);
                        return true;
                    }
                    if (iS != 0) {
                        c82.l("FRAME_SIZE_ERROR ack frame should be empty!");
                        return false;
                    }
                    break;
                case 5:
                    w(t4Var, iS, i4, i6);
                    return true;
                case 6:
                    if (iS != 8) {
                        c82.l(pa3.g(iS, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i6 != 0) {
                        c82.l("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i16 = this.x.readInt();
                    int i17 = this.x.readInt();
                    Object[] objArr = (b & 1) != 0 ? 1 : 0;
                    ou2 ou2Var3 = (ou2) t4Var.z;
                    if (objArr == 0) {
                        ou2Var3.E.c(new ku2(bv0.j(new StringBuilder(), ((ou2) t4Var.z).z, " ping"), (ou2) t4Var.z, i16, i17, 0), 0L);
                        return true;
                    }
                    synchronized (ou2Var3) {
                        try {
                            if (i16 == 1) {
                                ou2Var3.I++;
                            } else if (i16 == 2) {
                                ou2Var3.K++;
                            } else if (i16 == 3) {
                                ou2Var3.notifyAll();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return true;
                case 7:
                    if (iS < 8) {
                        c82.l(pa3.g(iS, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i6 != 0) {
                        c82.l("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i18 = this.x.readInt();
                    int i19 = this.x.readInt();
                    int i20 = iS - 8;
                    int[] iArrA2 = bv0.A(14);
                    int length2 = iArrA2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 < length2) {
                            i2 = iArrA2[i21];
                            if (bv0.y(i2) != i19) {
                                i21++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 == 0) {
                        c82.l(pa3.g(i19, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    x80 x80VarT = x80.A;
                    if (i20 > 0) {
                        x80VarT = this.x.t(i20);
                    }
                    x80VarT.getClass();
                    x80VarT.c();
                    ou2 ou2Var4 = (ou2) t4Var.z;
                    synchronized (ou2Var4) {
                        array = ou2Var4.y.values().toArray(new vu2[0]);
                        ou2Var4.C = true;
                    }
                    for (vu2 vu2Var : (vu2[]) array) {
                        if (vu2Var.a > i18 && vu2Var.g()) {
                            synchronized (vu2Var) {
                                if (vu2Var.m == 0) {
                                    vu2Var.m = 8;
                                    vu2Var.notifyAll();
                                }
                                break;
                            }
                            ((ou2) t4Var.z).p(vu2Var.a);
                        }
                    }
                    break;
                    break;
                case 8:
                    if (iS != 4) {
                        c82.l(pa3.g(iS, "TYPE_WINDOW_UPDATE length !=4: "));
                        return false;
                    }
                    long j = 2147483647L & ((long) this.x.readInt());
                    if (j == 0) {
                        c82.l("windowSizeIncrement was 0");
                        return false;
                    }
                    ou2 ou2Var5 = (ou2) t4Var.z;
                    if (i6 == 0) {
                        synchronized (ou2Var5) {
                            ou2Var5.R += j;
                            ou2Var5.notifyAll();
                        }
                        return true;
                    }
                    vu2 vu2VarI = ou2Var5.i(i6);
                    if (vu2VarI != null) {
                        synchronized (vu2VarI) {
                            vu2VarI.f += j;
                            if (j > 0) {
                                vu2VarI.notifyAll();
                            }
                            break;
                        }
                        return true;
                    }
                    break;
                default:
                    this.x.skip(iS);
                    return true;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void i(t4 t4Var, int i, int i2, int i3) {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            c82.l("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            c82.l("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.x.readByte();
            byte[] bArr = rq7.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int I = qx4.I(i, i2, i4);
        q60 q60Var = this.x;
        q60Var.getClass();
        ou2 ou2Var = (ou2) t4Var.z;
        if (i3 != 0 && (i3 & 1) == 0) {
            v50 v50Var = new v50();
            long j = I;
            q60Var.w0(j);
            q60Var.read(v50Var, j);
            ou2Var.F.c(new lu2(ou2Var.z + '[' + i3 + "] onData", ou2Var, i3, v50Var, I, z3), 0L);
        } else {
            vu2 vu2VarI = ou2Var.i(i3);
            if (vu2VarI == null) {
                ((ou2) t4Var.z).G(i3, 2);
                long j2 = I;
                ((ou2) t4Var.z).w(j2);
                q60Var.skip(j2);
            } else {
                byte[] bArr2 = rq7.a;
                tu2 tu2Var = vu2VarI.i;
                long j3 = I;
                tu2Var.getClass();
                long j4 = j3;
                while (true) {
                    vu2 vu2Var = tu2Var.C;
                    if (j4 <= 0) {
                        byte[] bArr3 = rq7.a;
                        vu2Var.b.w(j3);
                        break;
                    }
                    synchronized (vu2Var) {
                        z = tu2Var.y;
                        z2 = tu2Var.A.y + j4 > tu2Var.x;
                    }
                    if (z2) {
                        q60Var.skip(j4);
                        tu2Var.C.e(4);
                        break;
                    }
                    if (z) {
                        q60Var.skip(j4);
                        break;
                    }
                    long j5 = q60Var.read(tu2Var.z, j4);
                    if (j5 == -1) {
                        p70.p();
                        return;
                    }
                    j4 -= j5;
                    vu2 vu2Var2 = tu2Var.C;
                    synchronized (vu2Var2) {
                        try {
                            if (tu2Var.B) {
                                tu2Var.z.e();
                            } else {
                                v50 v50Var2 = tu2Var.A;
                                boolean z4 = v50Var2.y == 0;
                                v50Var2.D(tu2Var.z);
                                if (z4) {
                                    vu2Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    vu2VarI.i(rq7.b, true);
                }
            }
        }
        this.x.skip(i4);
    }

    public final List p(int i, int i2, int i3, int i4) throws IOException {
        qu2 qu2Var = this.y;
        qu2Var.B = i;
        qu2Var.y = i;
        qu2Var.C = i2;
        qu2Var.z = i3;
        qu2Var.A = i4;
        xt2 xt2Var = this.z;
        mv5 mv5Var = xt2Var.c;
        ArrayList arrayList = xt2Var.b;
        while (!mv5Var.F()) {
            byte b = mv5Var.readByte();
            byte[] bArr = rq7.a;
            int i5 = b & 255;
            if (i5 == 128) {
                c82.l("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = xt2Var.e(i5, 127);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    cr2[] cr2VarArr = zt2.a;
                    if (i6 <= cr2VarArr.length - 1) {
                        arrayList.add(cr2VarArr[i6]);
                    }
                }
                int length = xt2Var.e + 1 + (i6 - zt2.a.length);
                if (length >= 0) {
                    cr2[] cr2VarArr2 = xt2Var.d;
                    if (length < cr2VarArr2.length) {
                        cr2 cr2Var = cr2VarArr2[length];
                        cr2Var.getClass();
                        arrayList.add(cr2Var);
                    }
                }
                c82.l(pa3.g(iE, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                cr2[] cr2VarArr3 = zt2.a;
                x80 x80VarD = xt2Var.d();
                zt2.a(x80VarD);
                xt2Var.c(new cr2(x80VarD, xt2Var.d()));
            } else if ((b & 64) == 64) {
                xt2Var.c(new cr2(xt2Var.b(xt2Var.e(i5, 63) - 1), xt2Var.d()));
            } else if ((b & 32) == 32) {
                int iE2 = xt2Var.e(i5, 31);
                xt2Var.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + xt2Var.a);
                }
                int i7 = xt2Var.g;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        zk.b0(xt2Var.d, null);
                        xt2Var.e = xt2Var.d.length - 1;
                        xt2Var.f = 0;
                        xt2Var.g = 0;
                    } else {
                        xt2Var.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                cr2[] cr2VarArr4 = zt2.a;
                x80 x80VarD2 = xt2Var.d();
                zt2.a(x80VarD2);
                arrayList.add(new cr2(x80VarD2, xt2Var.d()));
            } else {
                arrayList.add(new cr2(xt2Var.b(xt2Var.e(i5, 15) - 1), xt2Var.d()));
            }
        }
        List listB1 = gl0.b1(arrayList);
        arrayList.clear();
        return listB1;
    }

    public final void q(t4 t4Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            c82.l("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        int i5 = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.x.readByte();
            byte[] bArr = rq7.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            q60 q60Var = this.x;
            q60Var.readInt();
            q60Var.readByte();
            byte[] bArr2 = rq7.a;
            i -= 5;
        }
        List listP = p(qx4.I(i, i2, i4), i4, i2, i3);
        ou2 ou2Var = (ou2) t4Var.z;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            ou2Var.F.c(new mu2(ou2Var.z + '[' + i3 + "] onHeaders", ou2Var, i3, listP, z2), 0L);
            return;
        }
        synchronized (ou2Var) {
            vu2 vu2VarI = ou2Var.i(i3);
            if (vu2VarI != null) {
                vu2VarI.i(rq7.u(listP), z2);
                return;
            }
            if (ou2Var.C) {
                return;
            }
            if (i3 <= ou2Var.A) {
                return;
            }
            if (i3 % 2 == ou2Var.B % 2) {
                return;
            }
            vu2 vu2Var = new vu2(i3, ou2Var, false, z2, rq7.u(listP));
            ou2Var.A = i3;
            ou2Var.y.put(Integer.valueOf(i3), vu2Var);
            ou2Var.D.e().c(new ju2(i5, ou2Var, vu2Var, ou2Var.z + '[' + i3 + "] onStream"), 0L);
        }
    }

    public final void w(t4 t4Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            c82.l("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.x.readByte();
            byte[] bArr = rq7.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.x.readInt() & Integer.MAX_VALUE;
        List listP = p(qx4.I(i - 4, i2, i4), i4, i2, i3);
        ou2 ou2Var = (ou2) t4Var.z;
        synchronized (ou2Var) {
            if (ou2Var.V.contains(Integer.valueOf(i5))) {
                ou2Var.G(i5, 2);
                return;
            }
            ou2Var.V.add(Integer.valueOf(i5));
            ou2Var.F.c(new mu2(ou2Var.z + '[' + i5 + "] onRequest", ou2Var, i5, listP), 0L);
        }
    }
}
