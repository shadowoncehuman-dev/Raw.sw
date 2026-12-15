package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ce0 extends fe0 {
    public final y05 h = new y05();
    public final be0 i = new be0();
    public int j = -1;
    public final int k;
    public final ae0[] l;
    public ae0 m;
    public List n;
    public List o;
    public be0 p;
    public int q;

    public ce0(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = mk0.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new ae0[8];
        int i2 = 0;
        while (true) {
            ae0[] ae0VarArr = this.l;
            if (i2 >= 8) {
                this.m = ae0VarArr[0];
                return;
            } else {
                ae0VarArr[i2] = new ae0();
                i2++;
            }
        }
    }

    @Override // defpackage.fe0, defpackage.e61
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        m();
        this.p = null;
    }

    @Override // defpackage.fe0
    public final j18 g() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new j18(7, list);
    }

    @Override // defpackage.fe0
    public final void h(de0 de0Var) {
        ByteBuffer byteBuffer = ((i61) de0Var).B;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        y05 y05Var = this.h;
        y05Var.L(bArrArray, iLimit);
        while (y05Var.a() >= 3) {
            int iA = y05Var.A();
            int i = iA & 3;
            boolean z = (iA & 4) == 4;
            byte bA = (byte) y05Var.A();
            byte bA2 = (byte) y05Var.A();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        k();
                        int i2 = (bA & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m();
                            q40.I("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bA & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        be0 be0Var = new be0(i2, i4);
                        this.p = be0Var;
                        byte[] bArr = be0Var.b;
                        be0Var.e = 1;
                        bArr[0] = bA2;
                    } else {
                        t78.g(i == 2);
                        be0 be0Var2 = this.p;
                        if (be0Var2 == null) {
                            q40.l("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = be0Var2.b;
                            int i5 = be0Var2.e;
                            int i6 = i5 + 1;
                            be0Var2.e = i6;
                            bArr2[i5] = bA;
                            be0Var2.e = i5 + 2;
                            bArr2[i6] = bA2;
                        }
                    }
                    be0 be0Var3 = this.p;
                    if (be0Var3.e == (be0Var3.d * 2) - 1) {
                        k();
                    }
                }
            }
        }
    }

    @Override // defpackage.fe0
    public final boolean j() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:228:0x053d */
    public final void k() {
        char c;
        boolean z;
        be0 be0Var = this.p;
        if (be0Var == null) {
            return;
        }
        int i = 2;
        if (be0Var.e != (be0Var.d * 2) - 1) {
            q40.j("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d * 2) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        be0 be0Var2 = this.p;
        byte[] bArr = be0Var2.b;
        int i2 = be0Var2.e;
        be0 be0Var3 = this.i;
        be0Var3.p(bArr, i2);
        boolean z2 = false;
        while (be0Var3.b() > 0) {
            int i3 = 3;
            int i4 = be0Var3.i(3);
            int i5 = be0Var3.i(5);
            if (i4 == 7) {
                be0Var3.t(i);
                i4 = be0Var3.i(6);
                if (i4 < 7) {
                    bv0.t("Invalid extended service number: ", i4, "Cea708Decoder");
                }
            }
            if (i5 == 0) {
                if (i4 != 0) {
                    q40.I("Cea708Decoder", "serviceNumber is non-zero (" + i4 + ") when blockSize is 0");
                }
                if (z2) {
                    this.n = l();
                }
                this.p = null;
            }
            if (i4 != this.k) {
                be0Var3.u(i5);
            } else {
                int iG = (i5 * 8) + be0Var3.g();
                while (be0Var3.g() < iG) {
                    int i6 = be0Var3.i(8);
                    if (i6 != 16) {
                        if (i6 <= 31) {
                            if (i6 != 0) {
                                if (i6 == i3) {
                                    this.n = l();
                                } else if (i6 != 8) {
                                    switch (i6) {
                                        case 12:
                                            m();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (i6 >= 17 && i6 <= 23) {
                                                q40.I("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i6);
                                                be0Var3.t(8);
                                            } else if (i6 < 24 || i6 > 31) {
                                                bv0.t("Invalid C0 command: ", i6, "Cea708Decoder");
                                            } else {
                                                q40.I("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i6);
                                                be0Var3.t(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (i6 <= 127) {
                            ae0 ae0Var = this.m;
                            if (i6 == 127) {
                                ae0Var.a((char) 9835);
                            } else {
                                ae0Var.a((char) (i6 & JfifUtil.MARKER_FIRST_BYTE));
                            }
                            z2 = true;
                        } else {
                            if (i6 <= 159) {
                                ae0[] ae0VarArr = this.l;
                                switch (i6) {
                                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        z = true;
                                        int i7 = i6 - 128;
                                        if (this.q != i7) {
                                            this.q = i7;
                                            this.m = ae0VarArr[i7];
                                        }
                                        break;
                                    case 136:
                                        z = true;
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (be0Var3.h()) {
                                                ae0 ae0Var2 = ae0VarArr[8 - i8];
                                                ae0Var2.a.clear();
                                                ae0Var2.b.clear();
                                                ae0Var2.o = -1;
                                                ae0Var2.p = -1;
                                                ae0Var2.q = -1;
                                                ae0Var2.s = -1;
                                                ae0Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (be0Var3.h()) {
                                                ae0VarArr[8 - i9].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 138:
                                        for (int i10 = 1; i10 <= 8; i10++) {
                                            if (be0Var3.h()) {
                                                ae0VarArr[8 - i10].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 139:
                                        for (int i11 = 1; i11 <= 8; i11++) {
                                            if (be0Var3.h()) {
                                                ae0 ae0Var3 = ae0VarArr[8 - i11];
                                                ae0Var3.d = !ae0Var3.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 140:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (be0Var3.h()) {
                                                ae0VarArr[8 - i12].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 141:
                                        be0Var3.t(8);
                                        z = true;
                                        break;
                                    case 142:
                                        z = true;
                                        break;
                                    case 143:
                                        m();
                                        z = true;
                                        break;
                                    case 144:
                                        int i13 = i;
                                        if (this.m.c) {
                                            be0Var3.i(4);
                                            be0Var3.i(i13);
                                            be0Var3.i(i13);
                                            boolean zH = be0Var3.h();
                                            boolean zH2 = be0Var3.h();
                                            i3 = 3;
                                            be0Var3.i(3);
                                            be0Var3.i(3);
                                            this.m.e(zH, zH2);
                                            z = true;
                                        } else {
                                            be0Var3.t(16);
                                            z = true;
                                            i3 = 3;
                                        }
                                        break;
                                    case 145:
                                        if (this.m.c) {
                                            int iC = ae0.c(be0Var3.i(2), be0Var3.i(2), be0Var3.i(2), be0Var3.i(2));
                                            int iC2 = ae0.c(be0Var3.i(2), be0Var3.i(2), be0Var3.i(2), be0Var3.i(2));
                                            be0Var3.t(2);
                                            ae0.c(be0Var3.i(2), be0Var3.i(2), be0Var3.i(2), 0);
                                            this.m.f(iC, iC2);
                                        } else {
                                            be0Var3.t(24);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case 146:
                                        if (this.m.c) {
                                            be0Var3.t(4);
                                            int i14 = be0Var3.i(4);
                                            be0Var3.t(2);
                                            be0Var3.i(6);
                                            ae0 ae0Var4 = this.m;
                                            if (ae0Var4.u != i14) {
                                                ae0Var4.a('\n');
                                            }
                                            ae0Var4.u = i14;
                                        } else {
                                            be0Var3.t(16);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        bv0.t("Invalid C1 command: ", i6, "Cea708Decoder");
                                        z = true;
                                        break;
                                    case 151:
                                        if (this.m.c) {
                                            int iC3 = ae0.c(be0Var3.i(2), be0Var3.i(2), be0Var3.i(2), be0Var3.i(2));
                                            be0Var3.i(2);
                                            ae0.c(be0Var3.i(2), be0Var3.i(2), be0Var3.i(2), 0);
                                            be0Var3.h();
                                            be0Var3.h();
                                            be0Var3.i(2);
                                            be0Var3.i(2);
                                            int i15 = be0Var3.i(2);
                                            be0Var3.t(8);
                                            ae0 ae0Var5 = this.m;
                                            ae0Var5.n = iC3;
                                            ae0Var5.k = i15;
                                        } else {
                                            be0Var3.t(32);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i16 = i6 - 152;
                                        ae0 ae0Var6 = ae0VarArr[i16];
                                        be0Var3.t(i);
                                        boolean zH3 = be0Var3.h();
                                        be0Var3.t(i);
                                        int i17 = be0Var3.i(i3);
                                        boolean zH4 = be0Var3.h();
                                        int i18 = be0Var3.i(7);
                                        int i19 = be0Var3.i(8);
                                        int i20 = be0Var3.i(4);
                                        int i21 = be0Var3.i(4);
                                        be0Var3.t(i);
                                        be0Var3.t(6);
                                        be0Var3.t(i);
                                        int i22 = be0Var3.i(3);
                                        int i23 = be0Var3.i(3);
                                        ArrayList arrayList = ae0Var6.a;
                                        ae0Var6.c = true;
                                        ae0Var6.d = zH3;
                                        ae0Var6.e = i17;
                                        ae0Var6.f = zH4;
                                        ae0Var6.g = i18;
                                        ae0Var6.h = i19;
                                        ae0Var6.i = i20;
                                        int i24 = i21 + 1;
                                        if (ae0Var6.j != i24) {
                                            ae0Var6.j = i24;
                                            while (true) {
                                                if (arrayList.size() >= ae0Var6.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (i22 != 0 && ae0Var6.l != i22) {
                                            ae0Var6.l = i22;
                                            int i25 = i22 - 1;
                                            int i26 = ae0.B[i25];
                                            boolean z3 = ae0.A[i25];
                                            int i27 = ae0.y[i25];
                                            int i28 = ae0.z[i25];
                                            int i29 = ae0.x[i25];
                                            ae0Var6.n = i26;
                                            ae0Var6.k = i29;
                                        }
                                        if (i23 != 0 && ae0Var6.m != i23) {
                                            ae0Var6.m = i23;
                                            int i30 = i23 - 1;
                                            int i31 = ae0.D[i30];
                                            int i32 = ae0.C[i30];
                                            ae0Var6.e(false, false);
                                            ae0Var6.f(ae0.v, ae0.E[i30]);
                                        }
                                        if (this.q != i16) {
                                            this.q = i16;
                                            this.m = ae0VarArr[i16];
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                }
                            } else {
                                z = true;
                                if (i6 <= 255) {
                                    this.m.a((char) (i6 & JfifUtil.MARKER_FIRST_BYTE));
                                } else {
                                    bv0.t("Invalid base command: ", i6, "Cea708Decoder");
                                }
                                i = 2;
                                c = 7;
                            }
                            z2 = z;
                            i = 2;
                            c = 7;
                        }
                        c = 7;
                    } else {
                        int i33 = be0Var3.i(8);
                        if (i33 <= 31) {
                            c = 7;
                            if (i33 > 7) {
                                if (i33 <= 15) {
                                    be0Var3.t(8);
                                } else if (i33 <= 23) {
                                    be0Var3.t(16);
                                } else if (i33 <= 31) {
                                    be0Var3.t(24);
                                }
                            }
                        } else {
                            c = 7;
                            if (i33 <= 127) {
                                if (i33 == 32) {
                                    this.m.a(' ');
                                } else if (i33 == 33) {
                                    this.m.a((char) 160);
                                } else if (i33 == 37) {
                                    this.m.a((char) 8230);
                                } else if (i33 == 42) {
                                    this.m.a((char) 352);
                                } else if (i33 == 44) {
                                    this.m.a((char) 338);
                                } else if (i33 == 63) {
                                    this.m.a((char) 376);
                                } else if (i33 == 57) {
                                    this.m.a((char) 8482);
                                } else if (i33 == 58) {
                                    this.m.a((char) 353);
                                } else if (i33 == 60) {
                                    this.m.a((char) 339);
                                } else if (i33 != 61) {
                                    switch (i33) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (i33) {
                                                case 118:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    bv0.t("Invalid G2 character: ", i33, "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                i = 2;
                                z2 = true;
                            } else if (i33 > 159) {
                                i = 2;
                                if (i33 <= 255) {
                                    if (i33 == 160) {
                                        this.m.a((char) 13252);
                                    } else {
                                        bv0.t("Invalid G3 character: ", i33, "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    bv0.t("Invalid extended command: ", i33, "Cea708Decoder");
                                }
                            } else if (i33 <= 135) {
                                be0Var3.t(32);
                            } else if (i33 <= 143) {
                                be0Var3.t(40);
                            } else if (i33 <= 159) {
                                i = 2;
                                be0Var3.t(2);
                                be0Var3.t(be0Var3.i(6) * 8);
                            }
                        }
                        i = 2;
                    }
                    i = i;
                }
            }
        }
        if (z2) {
            this.n = l();
        }
        this.p = null;
    }

    public final List l() {
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            ae0[] ae0VarArr = this.l;
            ae0 ae0Var = ae0VarArr[i];
            if (ae0Var.c && (!ae0Var.a.isEmpty() || ae0Var.b.length() != 0)) {
                ae0 ae0Var2 = ae0VarArr[i];
                if (ae0Var2.d) {
                    ArrayList arrayList2 = ae0Var2.a;
                    zd0 zd0Var = null;
                    if (ae0Var2.c && (!arrayList2.isEmpty() || ae0Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) ae0Var2.b());
                        int i3 = ae0Var2.k;
                        if (i3 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i3 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i3 != 2) {
                            if (i3 != 3) {
                                c82.h(ae0Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        boolean z = ae0Var2.f;
                        int i4 = ae0Var2.h;
                        int i5 = ae0Var2.g;
                        if (z) {
                            f = i4 / 99.0f;
                            f2 = i5 / 99.0f;
                        } else {
                            f = i4 / 209.0f;
                            f2 = i5 / 74.0f;
                        }
                        float f3 = (f * 0.9f) + 0.05f;
                        float f4 = (f2 * 0.9f) + 0.05f;
                        int i6 = ae0Var2.i;
                        int i7 = i6 / 3;
                        int i8 = i7 == 0 ? 0 : i7 == 1 ? 1 : 2;
                        int i9 = i6 % 3;
                        int i10 = i9 == 0 ? 0 : i9 == 1 ? 1 : 2;
                        int i11 = ae0Var2.n;
                        zd0Var = new zd0(spannableStringBuilder, alignment2, f4, i8, f3, i10, i11 != ae0.w, i11, ae0Var2.e);
                    }
                    if (zd0Var != null) {
                        arrayList.add(zd0Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, zd0.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList3.add(((zd0) arrayList.get(i12)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void m() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
