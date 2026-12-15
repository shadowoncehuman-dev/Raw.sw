package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sy6 {
    public int[] a;
    public final be1 c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public final int[] j;
    public int k;
    public in2 l;
    public Bitmap m;
    public final boolean n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public Boolean s;
    public final int[] b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public sy6(be1 be1Var, in2 in2Var, ByteBuffer byteBuffer, int i) {
        this.c = be1Var;
        this.l = new in2();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = in2Var;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = in2Var.e.iterator();
                while (it.hasNext()) {
                    if (((en2) it.next()).g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i2 = in2Var.f;
                this.r = i2 / iHighestOneBit;
                int i3 = in2Var.g;
                this.q = i3 / iHighestOneBit;
                int i4 = i2 * i3;
                c71 c71Var = (c71) this.c.z;
                this.i = c71Var == null ? new byte[i4] : (byte[]) c71Var.h(i4, byte[].class);
                be1 be1Var2 = this.c;
                int i5 = this.r * this.q;
                c71 c71Var2 = (c71) be1Var2.z;
                this.j = c71Var2 == null ? new int[i5] : (int[]) c71Var2.h(i5, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Boolean bool = this.s;
        Bitmap bitmapB = ((x10) this.c.y).b(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable("sy6", 3)) {
                    Log.d("sy6", "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
                }
                this.o = 1;
            }
            int i = this.o;
            if (i != 1 && i != 2) {
                this.o = 0;
                if (this.e == null) {
                    c71 c71Var = (c71) this.c.z;
                    this.e = c71Var == null ? new byte[255] : (byte[]) c71Var.h(255, byte[].class);
                }
                en2 en2Var = (en2) this.l.e.get(this.k);
                int i2 = this.k - 1;
                en2 en2Var2 = i2 >= 0 ? (en2) this.l.e.get(i2) : null;
                int[] iArr = en2Var.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("sy6", 3)) {
                        Log.d("sy6", "No valid color table found for frame #" + this.k);
                    }
                    this.o = 1;
                    return null;
                }
                if (en2Var.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[en2Var.h] = 0;
                    if (en2Var.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return d(en2Var, en2Var2);
            }
            if (Log.isLoggable("sy6", 3)) {
                Log.d("sy6", "Unable to decode frame, status=" + this.o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:26:0x004b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v29, types: [short] */
    /* JADX WARN: Type inference failed for: r8v31 */
    public final Bitmap d(en2 en2Var, en2 en2Var2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        short s;
        int i7;
        int i8;
        be1 be1Var = this.c;
        byte b = 0;
        int[] iArr2 = this.j;
        if (en2Var2 == null) {
            Bitmap bitmap = this.m;
            if (bitmap != null) {
                ((x10) be1Var.y).g(bitmap);
            }
            this.m = null;
            Arrays.fill(iArr2, 0);
        }
        if (en2Var2 != null && en2Var2.g == 3 && this.m == null) {
            Arrays.fill(iArr2, 0);
        }
        int i9 = this.r;
        int i10 = this.p;
        if (en2Var2 != null && (i7 = en2Var2.g) > 0) {
            if (i7 == 2) {
                if (en2Var.f) {
                    i8 = 0;
                } else {
                    in2 in2Var = this.l;
                    i8 = in2Var.k;
                    if (en2Var.k != null && in2Var.j == en2Var.h) {
                        i8 = 0;
                    }
                }
                int i11 = en2Var2.d / i10;
                int i12 = en2Var2.b / i10;
                int i13 = en2Var2.c / i10;
                int i14 = (i12 * i9) + (en2Var2.a / i10);
                int i15 = (i11 * i9) + i14;
                while (i14 < i15) {
                    int i16 = i14 + i13;
                    for (int i17 = i14; i17 < i16; i17++) {
                        iArr2[i17] = i8;
                    }
                    i14 += i9;
                }
            } else if (i7 == 3) {
                Bitmap bitmap2 = this.m;
                if (bitmap2 != null) {
                    int i18 = this.q;
                    int i19 = this.r;
                    bitmap2.getPixels(iArr2, 0, i19, 0, 0, i19, i18);
                }
            }
        }
        this.d.position(en2Var.j);
        int i20 = en2Var.c * en2Var.d;
        byte[] bArr = this.i;
        if (bArr == null || bArr.length < i20) {
            c71 c71Var = (c71) be1Var.z;
            this.i = c71Var == null ? new byte[i20] : (byte[]) c71Var.h(i20, byte[].class);
        }
        byte[] bArr2 = this.i;
        if (this.f == null) {
            this.f = new short[4096];
        }
        short[] sArr = this.f;
        if (this.g == null) {
            this.g = new byte[4096];
        }
        byte[] bArr3 = this.g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr4 = this.h;
        int i21 = this.d.get() & 255;
        int i22 = 1 << i21;
        int i23 = i22 + 1;
        int i24 = i22 + 2;
        int i25 = i21 + 1;
        int i26 = (1 << i25) - 1;
        for (int i27 = 0; i27 < i22; i27++) {
            sArr[i27] = 0;
            bArr3[i27] = (byte) i27;
        }
        byte[] bArr5 = this.e;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = i25;
        int i37 = i24;
        int i38 = i26;
        int i39 = -1;
        int i40 = -1;
        while (true) {
            if (i28 >= i20) {
                iArr2 = iArr2;
                break;
            }
            if (i29 == 0) {
                i29 = this.d.get() & 255;
                if (i29 > 0) {
                    ByteBuffer byteBuffer = this.d;
                    byteBuffer.get(this.e, 0, Math.min(i29, byteBuffer.remaining()));
                }
                if (i29 <= 0) {
                    this.o = 3;
                    b = 0;
                    break;
                }
                i30 = 0;
            } else {
                iArr2 = iArr2;
                sArr = sArr;
                bArr5 = bArr5;
            }
            i32 += (bArr5[i30] & 255) << i31;
            i30++;
            i29--;
            i40 = i40;
            i31 += 8;
            i37 = i37;
            i36 = i36;
            byte[] bArr6 = bArr3;
            i34 = i34;
            while (true) {
                i31 = i31;
                if (i31 < i36) {
                    i39 = -1;
                    break;
                }
                int i41 = i32 & i38;
                i32 >>= i36;
                i31 -= i36;
                if (i41 == i22) {
                    i36 = i25;
                    i37 = i24;
                    i38 = i26;
                    i40 = i39;
                    i31 = i31;
                } else {
                    if (i41 == i23) {
                        break;
                    }
                    int i42 = i36;
                    if (i40 == i39) {
                        bArr2[i33] = bArr6[i41];
                        i33++;
                        i28++;
                        i40 = i41;
                        i34 = i40;
                        i36 = i42;
                    } else {
                        if (i41 >= i37) {
                            bArr4[i35] = (byte) i34;
                            i35++;
                            s = i40;
                        } else {
                            s = i41;
                        }
                        while (s >= i22) {
                            bArr4[i35] = bArr6[s];
                            i35++;
                            s = sArr[s];
                        }
                        i34 = bArr6[s] & 255;
                        byte b2 = (byte) i34;
                        bArr2[i33] = b2;
                        while (true) {
                            i33++;
                            i28++;
                            if (i35 <= 0) {
                                break;
                            }
                            i35--;
                            bArr2[i33] = bArr4[i35];
                        }
                        int i43 = i22;
                        if (i37 < 4096) {
                            sArr[i37] = (short) i40;
                            bArr6[i37] = b2;
                            i37++;
                            if ((i37 & i38) != 0 || i37 >= 4096) {
                                i36 = i42;
                            } else {
                                i36 = i42 + 1;
                                i38 += i37;
                            }
                        } else {
                            i36 = i42;
                        }
                        i40 = i41;
                        i22 = i43;
                    }
                    i39 = -1;
                }
            }
            b = 0;
        }
        Arrays.fill(bArr2, i33, i20, b);
        boolean z = en2Var.e;
        int[] iArr3 = this.j;
        if (z || i10 != 1) {
            int i44 = en2Var.d / i10;
            int i45 = en2Var.b / i10;
            int i46 = en2Var.c / i10;
            int i47 = en2Var.a / i10;
            boolean z2 = this.k == 0;
            byte[] bArr7 = this.i;
            int[] iArr4 = this.a;
            Boolean bool = this.s;
            int i48 = 8;
            int i49 = 0;
            int i50 = 0;
            int i51 = 1;
            while (i49 < i44) {
                int i52 = i45;
                if (en2Var.e) {
                    if (i50 >= i44) {
                        i51++;
                        if (i51 == 2) {
                            i50 = 4;
                        } else if (i51 == 3) {
                            i48 = 4;
                            i50 = 2;
                        } else if (i51 == 4) {
                            i50 = 1;
                            i48 = 2;
                        }
                    }
                    i = i50 + i48;
                } else {
                    i = i50;
                    i50 = i49;
                }
                int i53 = i50 + i52;
                int i54 = i44;
                boolean z3 = i10 == 1;
                if (i53 < this.q) {
                    int i55 = i53 * i9;
                    int i56 = i55 + i47;
                    int i57 = i56 + i46;
                    int i58 = i55 + i9;
                    if (i58 < i57) {
                        i57 = i58;
                    }
                    i2 = i;
                    int i59 = i49 * i10 * en2Var.c;
                    if (z3) {
                        int i60 = i56;
                        while (i60 < i57) {
                            int i61 = i60;
                            int i62 = iArr4[bArr7[i59] & 255];
                            if (i62 != 0) {
                                iArr3[i61] = i62;
                            } else if (z2 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i59 += i10;
                            i60 = i61 + 1;
                        }
                    } else {
                        int i63 = ((i57 - i56) * i10) + i59;
                        Boolean bool2 = bool;
                        int i64 = i59;
                        int i65 = i56;
                        while (i65 < i57) {
                            int i66 = i57;
                            int i67 = en2Var.c;
                            int i68 = i46;
                            int i69 = i64;
                            int i70 = 0;
                            int i71 = 0;
                            int i72 = 0;
                            int i73 = 0;
                            int i74 = 0;
                            while (true) {
                                if (i69 >= i64 + i10) {
                                    i5 = i47;
                                    break;
                                }
                                byte[] bArr8 = this.i;
                                i5 = i47;
                                if (i69 >= bArr8.length || i69 >= i63) {
                                    break;
                                }
                                int i75 = this.a[bArr8[i69] & 255];
                                if (i75 != 0) {
                                    i70 += (i75 >> 24) & 255;
                                    i71 += (i75 >> 16) & 255;
                                    i72 += (i75 >> 8) & 255;
                                    i73 += i75 & 255;
                                    i74++;
                                }
                                i69++;
                                i47 = i5;
                            }
                            int i76 = i64 + i67;
                            int i77 = i76;
                            while (i77 < i76 + i10) {
                                byte[] bArr9 = this.i;
                                int i78 = i76;
                                if (i77 >= bArr9.length || i77 >= i63) {
                                    break;
                                }
                                int i79 = this.a[bArr9[i77] & 255];
                                if (i79 != 0) {
                                    i70 += (i79 >> 24) & 255;
                                    i71 += (i79 >> 16) & 255;
                                    i72 += (i79 >> 8) & 255;
                                    i73 += i79 & 255;
                                    i74++;
                                }
                                i77++;
                                i76 = i78;
                            }
                            int i80 = i74 == 0 ? 0 : ((i70 / i74) << 24) | ((i71 / i74) << 16) | ((i72 / i74) << 8) | (i73 / i74);
                            if (i80 != 0) {
                                iArr3[i65] = i80;
                            } else if (z2 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i64 += i10;
                            i65++;
                            i57 = i66;
                            i46 = i68;
                            i47 = i5;
                        }
                        i4 = i46;
                        i3 = i47;
                        bool = bool2;
                    }
                    i49++;
                    i45 = i52;
                    i44 = i54;
                    i50 = i2;
                    i46 = i4;
                    i47 = i3;
                } else {
                    i2 = i;
                }
                i4 = i46;
                i3 = i47;
                i49++;
                i45 = i52;
                i44 = i54;
                i50 = i2;
                i46 = i4;
                i47 = i3;
            }
            if (this.s == null) {
                this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int i81 = en2Var.d;
            int i82 = en2Var.b;
            int i83 = en2Var.c;
            int i84 = en2Var.a;
            byte b3 = this.k == 0 ? (byte) 1 : b;
            byte[] bArr10 = this.i;
            int[] iArr5 = this.a;
            byte b4 = -1;
            for (int i85 = b; i85 < i81; i85++) {
                int i86 = (i85 + i82) * i9;
                int i87 = i86 + i84;
                int i88 = i87 + i83;
                int i89 = i86 + i9;
                if (i89 < i88) {
                    i88 = i89;
                }
                int i90 = en2Var.c * i85;
                while (i87 < i88) {
                    int i91 = i81;
                    byte b5 = bArr10[i90];
                    int[] iArr6 = iArr3;
                    int i92 = b5 & 255;
                    if (i92 != b4) {
                        int i93 = iArr5[i92];
                        if (i93 != 0) {
                            iArr6[i87] = i93;
                        } else {
                            b4 = b5;
                        }
                    }
                    i90++;
                    i87++;
                    i81 = i91;
                    iArr3 = iArr6;
                }
            }
            Boolean bool3 = this.s;
            this.s = Boolean.valueOf((bool3 != null && bool3.booleanValue()) || !(this.s != null || b3 == 0 || b4 == -1));
        }
        if (this.n && ((i6 = en2Var.g) == 0 || i6 == 1)) {
            if (this.m == null) {
                this.m = a();
            }
            Bitmap bitmap3 = this.m;
            int i94 = this.q;
            int i95 = this.r;
            iArr = iArr2;
            bitmap3.setPixels(iArr, 0, i95, 0, 0, i95, i94);
        } else {
            iArr = iArr2;
        }
        Bitmap bitmapA = a();
        int i96 = this.q;
        int i97 = this.r;
        bitmapA.setPixels(iArr, 0, i97, 0, 0, i97, i96);
        return bitmapA;
    }
}
