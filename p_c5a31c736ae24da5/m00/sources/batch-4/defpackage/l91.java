package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l91 implements vz2 {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final byte[] b = "MPF".getBytes(Charset.forName("UTF-8"));
    public static final int[] c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int g(k91 k91Var, c71 c71Var) {
        try {
            int iN = k91Var.n();
            if ((iN & 65496) == 65496 || iN == 19789 || iN == 18761) {
                int iK = k(k91Var, 225);
                if (iK != -1) {
                    byte[] bArr = (byte[]) c71Var.h(iK, byte[].class);
                    try {
                        return l(k91Var, bArr, iK);
                    } finally {
                        c71Var.m(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iN);
                return -1;
            }
        } catch (j91 unused) {
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType h(k91 k91Var) {
        try {
            int iN = k91Var.n();
            if (iN == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iV = (iN << 8) | k91Var.v();
            if (iV == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iV2 = (iV << 8) | k91Var.v();
            if (iV2 == -1991225785) {
                k91Var.skip(21L);
                try {
                    return k91Var.v() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (j91 unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iV2 == 1380533830) {
                k91Var.skip(4L);
                if (((k91Var.n() << 16) | k91Var.n()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int iN2 = (k91Var.n() << 16) | k91Var.n();
                if ((iN2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = iN2 & 255;
                if (i != 88) {
                    if (i != 76) {
                        return ImageHeaderParser.ImageType.WEBP;
                    }
                    k91Var.skip(4L);
                    return (k91Var.v() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
                k91Var.skip(4L);
                short sV = k91Var.v();
                if ((sV & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                return (sV & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (((k91Var.n() << 16) | k91Var.n()) != 1718909296) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iN3 = (k91Var.n() << 16) | k91Var.n();
            if (iN3 == 1635150195) {
                return ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            int i2 = 0;
            boolean z = iN3 == 1635150182;
            k91Var.skip(4L);
            int i3 = iV2 - 16;
            if (i3 % 4 == 0) {
                while (i2 < 5 && i3 > 0) {
                    int iN4 = (k91Var.n() << 16) | k91Var.n();
                    if (iN4 == 1635150195) {
                        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                    }
                    if (iN4 == 1635150182) {
                        z = true;
                    }
                    i2++;
                    i3 -= 4;
                }
            }
            return z ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
        } catch (j91 unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public static boolean i(k91 k91Var, c71 c71Var) {
        boolean zJ;
        if (h(k91Var) == ImageHeaderParser.ImageType.JPEG) {
            int iK = k(k91Var, 226);
            while (iK > 0) {
                byte[] bArr = (byte[]) c71Var.h(iK, byte[].class);
                try {
                    int iU = k91Var.u(bArr, iK);
                    if (iU != iK) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + iK + ", actually read: " + iU);
                        }
                        zJ = false;
                    } else {
                        zJ = j(iK, bArr, b);
                    }
                    if (zJ) {
                        c71Var.m(bArr);
                        return true;
                    }
                    c71Var.m(bArr);
                    iK = k(k91Var, 226);
                } catch (Throwable th) {
                    c71Var.m(bArr);
                    throw th;
                }
            }
            if (Log.isLoggable("DfltImageHeaderParser", 2)) {
                Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
            }
        }
        return false;
    }

    public static boolean j(int i, byte[] bArr, byte[] bArr2) {
        boolean z = (bArr == null || bArr2 == null || i <= bArr2.length) ? false : true;
        if (z) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return z;
    }

    public static int k(k91 k91Var, int i) {
        short sV;
        int iN;
        long j;
        long jSkip;
        do {
            short sV2 = k91Var.v();
            if (sV2 == 255) {
                sV = k91Var.v();
                if (sV != 218) {
                    if (sV != 217) {
                        iN = k91Var.n() - 2;
                        if (sV == i) {
                            return iN;
                        }
                        j = iN;
                        jSkip = k91Var.skip(j);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in " + i + " segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sV2));
                return -1;
            }
            return -1;
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbN = dr0.n(sV, "Unable to skip enough data, type: ", iN, ", wanted to skip: ", ", but actually skipped: ");
            sbN.append(jSkip);
            Log.d("DfltImageHeaderParser", sbN.toString());
        }
        return -1;
    }

    public static int l(k91 k91Var, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int iU = k91Var.u(bArr, i);
        if (iU != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + iU);
                return -1;
            }
        } else if (j(i, bArr, a)) {
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
            short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s != 18761) {
                if (s != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i2 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i3 = i2 + 6;
            short s2 = byteBuffer.remaining() - i3 >= 2 ? byteBuffer.getShort(i3) : (short) -1;
            for (int i4 = 0; i4 < s2; i4++) {
                int i5 = (i4 * 12) + i2 + 8;
                short s3 = byteBuffer.remaining() - i5 >= 2 ? byteBuffer.getShort(i5) : (short) -1;
                if (s3 == 274) {
                    int i6 = i5 + 2;
                    short s4 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : (short) -1;
                    if (s4 >= 1 && s4 <= 12) {
                        int i7 = i5 + 4;
                        int i8 = byteBuffer.remaining() - i7 >= 4 ? byteBuffer.getInt(i7) : -1;
                        if (i8 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder sbN = dr0.n(i4, "Got tagIndex=", s3, " tagType=", " formatCode=");
                                sbN.append((int) s4);
                                sbN.append(" componentCount=");
                                sbN.append(i8);
                                Log.d("DfltImageHeaderParser", sbN.toString());
                            }
                            int i9 = i8 + c[s4];
                            if (i9 <= 4) {
                                int i10 = i5 + 8;
                                if (i10 >= 0 && i10 <= byteBuffer.remaining()) {
                                    if (i9 >= 0 && i9 + i10 <= byteBuffer.remaining()) {
                                        if (byteBuffer.remaining() - i10 >= 2) {
                                            return byteBuffer.getShort(i10);
                                        }
                                        return -1;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s3));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) s3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s4));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s4));
                    }
                }
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    @Override // defpackage.vz2
    public final ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        xq7.j(byteBuffer, "Argument must not be null");
        return h(new b80(byteBuffer, 1));
    }

    @Override // defpackage.vz2
    public final boolean b(ByteBuffer byteBuffer, c71 c71Var) {
        b80 b80Var = new b80(byteBuffer, 1);
        xq7.j(c71Var, "Argument must not be null");
        return i(b80Var, c71Var);
    }

    @Override // defpackage.vz2
    public final int c(InputStream inputStream, c71 c71Var) {
        rr5 rr5Var = new rr5(12, inputStream);
        xq7.j(c71Var, "Argument must not be null");
        return g(rr5Var, c71Var);
    }

    @Override // defpackage.vz2
    public final int d(ByteBuffer byteBuffer, c71 c71Var) {
        b80 b80Var = new b80(byteBuffer, 1);
        xq7.j(c71Var, "Argument must not be null");
        return g(b80Var, c71Var);
    }

    @Override // defpackage.vz2
    public final ImageHeaderParser.ImageType e(InputStream inputStream) {
        return h(new rr5(12, inputStream));
    }

    @Override // defpackage.vz2
    public final boolean f(InputStream inputStream, c71 c71Var) {
        xq7.j(inputStream, "Argument must not be null");
        rr5 rr5Var = new rr5(12, inputStream);
        xq7.j(c71Var, "Argument must not be null");
        return i(rr5Var, c71Var);
    }
}
