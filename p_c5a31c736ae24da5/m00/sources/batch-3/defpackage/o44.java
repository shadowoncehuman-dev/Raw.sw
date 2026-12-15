package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import io.sentry.a2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class o44 extends py {
    public static final byte[] e1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public int A0;
    public int B0;
    public ByteBuffer C0;
    public boolean D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public int K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public long O0;
    public final Context P;
    public boolean P0;
    public final g44 Q;
    public boolean Q0;
    public final p70 R;
    public boolean R0;
    public final boolean S;
    public boolean S0;
    public final float T;
    public fx1 T0;
    public final i61 U;
    public f61 U0;
    public final i61 V;
    public n44 V0;
    public final i61 W;
    public long W0;
    public final iz X;
    public boolean X0;
    public final MediaCodec.BufferInfo Y;
    public boolean Y0;
    public final ArrayDeque Z;
    public boolean Z0;
    public final qv4 a0;
    public long a1;
    public final AtomicInteger b0;
    public lk0 b1;
    public ue2 c0;
    public lk0 c1;
    public ue2 d0;
    public s33 d1;
    public tm1 e0;
    public tm1 f0;
    public yx1 g0;
    public MediaCrypto h0;
    public final long i0;
    public float j0;
    public float k0;
    public h44 l0;
    public ue2 m0;
    public MediaFormat n0;
    public boolean o0;
    public float p0;
    public ArrayDeque q0;
    public m44 r0;
    public l44 s0;
    public int t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public long y0;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o44(Context context, int i, g44 g44Var, boolean z, float f) {
        super(i);
        p70 p70Var = p70.A;
        this.P = context.getApplicationContext();
        this.Q = g44Var;
        this.R = p70Var;
        this.S = z;
        this.T = f;
        this.b0 = new AtomicInteger();
        this.U = new i61(0);
        this.V = new i61(0);
        this.W = new i61(2);
        iz izVar = new iz(2);
        izVar.I = 32;
        this.X = izVar;
        this.Y = new MediaCodec.BufferInfo();
        this.j0 = 1.0f;
        this.k0 = 1.0f;
        this.i0 = -9223372036854775807L;
        this.Z = new ArrayDeque();
        this.V0 = n44.f;
        izVar.z(0);
        ((i61) izVar).B.order(ByteOrder.nativeOrder());
        qv4 qv4Var = new qv4();
        qv4Var.z = wq.a;
        qv4Var.y = 0;
        qv4Var.x = 2;
        this.a0 = qv4Var;
        this.p0 = -1.0f;
        this.t0 = 0;
        this.I0 = 0;
        this.A0 = -1;
        this.B0 = -1;
        this.z0 = -9223372036854775807L;
        this.O0 = -9223372036854775807L;
        this.W0 = -9223372036854775807L;
        this.y0 = -9223372036854775807L;
        this.J0 = 0;
        this.K0 = 0;
        this.U0 = new f61();
        this.Z0 = false;
        this.a1 = 0L;
        int i2 = s33.z;
        this.d1 = n06.G;
        lk0 lk0Var = lk0.b;
        this.b1 = lk0Var;
        this.c1 = lk0Var;
    }

    public final boolean A0(ue2 ue2Var) throws fx1 {
        if (this.l0 != null && this.K0 != 3 && ((py) this).E != 0) {
            float f = this.k0;
            ue2Var.getClass();
            ue2[] ue2VarArr = ((py) this).G;
            ue2VarArr.getClass();
            float fP = P(f, ue2Var, ue2VarArr);
            float f2 = this.p0;
            if (f2 != fP) {
                if (fP == -1.0f) {
                    if (this.L0) {
                        this.J0 = 1;
                        this.K0 = 3;
                        return false;
                    }
                    n0();
                    X();
                    return false;
                }
                if (f2 != -1.0f || fP > this.T) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fP);
                    h44 h44Var = this.l0;
                    h44Var.getClass();
                    h44Var.c(bundle);
                    this.p0 = fP;
                }
            }
        }
        return true;
    }

    public final void B0() throws fx1 {
        tm1 tm1Var = this.f0;
        tm1Var.getClass();
        oi2 oi2VarG = tm1Var.g();
        if (oi2VarG != null) {
            try {
                MediaCrypto mediaCrypto = this.h0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(oi2VarG.b);
            } catch (MediaCryptoException e) {
                throw d(e, this.c0, false, 6006);
            }
        }
        s0(this.f0);
        this.J0 = 0;
        this.K0 = 0;
    }

    public void C(float f, float f2) throws fx1 {
        this.j0 = f;
        this.k0 = f2;
        A0(this.m0);
    }

    public final void C0(long j) {
        ue2 ue2Var = (ue2) this.V0.d.L(j);
        if (ue2Var == null && this.X0 && this.n0 != null) {
            ue2Var = (ue2) this.V0.d.K();
        }
        if (ue2Var != null) {
            this.d0 = ue2Var;
        } else if (!this.o0 || this.d0 == null) {
            return;
        }
        ue2 ue2Var2 = this.d0;
        ue2Var2.getClass();
        f0(ue2Var2, this.n0);
        this.o0 = false;
        this.X0 = false;
    }

    public final int D(ue2 ue2Var) throws fx1 {
        try {
            return z0(this.R, ue2Var);
        } catch (q44 e) {
            throw d(e, ue2Var, false, 4002);
        }
    }

    public final int E() {
        return 8;
    }

    public final void G(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.b1.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02f3 */
    public final boolean H(long j, long j2) throws fx1 {
        iz izVar;
        int length;
        ByteBuffer byteBuffer;
        t78.s(!this.Q0);
        iz izVar2 = this.X;
        if (izVar2.C()) {
            ByteBuffer byteBuffer2 = ((i61) izVar2).B;
            int i = this.B0;
            int i2 = izVar2.H;
            long j3 = ((i61) izVar2).D;
            boolean zW = W(((py) this).I, izVar2.G);
            boolean zI = izVar2.i(4);
            ue2 ue2Var = this.d0;
            ue2Var.getClass();
            izVar = izVar2;
            if (!l0(j, j2, null, byteBuffer2, i, 0, i2, j3, zW, zI, ue2Var)) {
                return false;
            }
            h0(izVar.G);
            izVar.x();
        } else {
            izVar = izVar2;
        }
        if (this.P0) {
            this.Q0 = true;
            return false;
        }
        boolean z = this.F0;
        i61 i61Var = this.W;
        if (z) {
            t78.s(izVar.B(i61Var));
            this.F0 = false;
        }
        if (this.G0) {
            if (izVar.C()) {
                return true;
            }
            this.E0 = false;
            p0();
            this.G0 = false;
            X();
            if (!this.E0) {
                return false;
            }
        }
        t78.s(!this.P0);
        d68 d68Var = ((py) this).z;
        d68Var.l();
        i61Var.x();
        while (true) {
            i61Var.x();
            int iY = y(d68Var, i61Var, 0);
            if (iY == -5) {
                e0(d68Var);
                break;
            }
            if (iY != -4) {
                if (iY != -3) {
                    a2.f();
                    return false;
                }
                if (!l()) {
                    break;
                }
                S().e = this.O0;
                break;
            }
            if (i61Var.i(4)) {
                this.P0 = true;
                S().e = this.O0;
                break;
            }
            this.O0 = Math.max(this.O0, i61Var.D);
            if (l() || this.V.i(536870912)) {
                S().e = this.O0;
            }
            byte[] bArr = null;
            if (this.R0) {
                ue2 ue2Var2 = this.c0;
                ue2Var2.getClass();
                this.d0 = ue2Var2;
                if (Objects.equals(ue2Var2.n, "audio/opus") && !this.d0.q.isEmpty()) {
                    byte[] bArr2 = (byte[]) this.d0.q.get(0);
                    int i3 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                    te2 te2VarA = this.d0.a();
                    te2VarA.H = i3;
                    this.d0 = new ue2(te2VarA);
                }
                f0(this.d0, null);
                this.R0 = false;
            }
            i61Var.A();
            ue2 ue2Var3 = this.d0;
            if (ue2Var3 == null || !Objects.equals(ue2Var3.n, "audio/opus")) {
                izVar = izVar;
            } else {
                if (i61Var.i(268435456)) {
                    i61Var.z = this.d0;
                    U(i61Var);
                }
                if (((py) this).I - i61Var.D <= 80000) {
                    List list = this.d0.q;
                    qv4 qv4Var = this.a0;
                    qv4Var.getClass();
                    i61Var.B.getClass();
                    if (i61Var.B.limit() - i61Var.B.position() == 0) {
                        izVar = izVar;
                    } else {
                        if (qv4Var.x == 2 && (list.size() == 1 || list.size() == 3)) {
                            bArr = (byte[]) list.get(0);
                        }
                        ByteBuffer byteBuffer3 = i61Var.B;
                        int iPosition = byteBuffer3.position();
                        int iLimit = byteBuffer3.limit();
                        int i4 = iLimit - iPosition;
                        int i5 = (i4 + 255) / 255;
                        int i6 = i5 + 27 + i4;
                        if (qv4Var.x == 2) {
                            length = bArr != null ? bArr.length + 28 : 47;
                            i6 = length + 44 + i6;
                        } else {
                            length = 0;
                        }
                        if (((ByteBuffer) qv4Var.z).capacity() < i6) {
                            qv4Var.z = ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
                        } else {
                            ((ByteBuffer) qv4Var.z).clear();
                        }
                        ByteBuffer byteBuffer4 = (ByteBuffer) qv4Var.z;
                        if (qv4Var.x == 2) {
                            if (bArr != null) {
                                qv4.e(byteBuffer4, 0L, 0, 1, true);
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(v05.E(bArr.length));
                                byteBuffer.put(bArr);
                                byteBuffer.putInt(22, sq7.o(byteBuffer.arrayOffset(), bArr.length + 28, 0, byteBuffer.array()));
                                byteBuffer.position(bArr.length + 28);
                            } else {
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(qv4.A);
                            }
                            byteBuffer.put(qv4.B);
                        } else {
                            izVar = izVar;
                            byteBuffer = byteBuffer4;
                        }
                        int iR = qv4Var.y + ((int) ((ej2.r(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
                        qv4Var.y = iR;
                        qv4.e(byteBuffer, iR, qv4Var.x, i5, false);
                        for (int i7 = 0; i7 < i5; i7++) {
                            if (i4 >= 255) {
                                byteBuffer.put((byte) -1);
                                i4 -= 255;
                            } else {
                                byteBuffer.put((byte) i4);
                                i4 = 0;
                            }
                        }
                        while (iPosition < iLimit) {
                            byteBuffer.put(byteBuffer3.get(iPosition));
                            iPosition++;
                        }
                        byteBuffer3.position(byteBuffer3.limit());
                        byteBuffer.flip();
                        if (qv4Var.x == 2) {
                            byteBuffer.putInt(length + 66, sq7.o(byteBuffer.arrayOffset() + length + 44, byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                        } else {
                            byteBuffer.putInt(22, sq7.o(byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                        }
                        qv4Var.x++;
                        qv4Var.z = byteBuffer;
                        i61Var.x();
                        i61Var.z(((ByteBuffer) qv4Var.z).remaining());
                        i61Var.B.put((ByteBuffer) qv4Var.z);
                        i61Var.A();
                    }
                } else {
                    izVar = izVar;
                }
            }
            if (izVar.C()) {
                long j4 = ((py) this).I;
                izVar = izVar;
                if (W(j4, izVar.G) == W(j4, i61Var.D)) {
                }
                this.F0 = true;
                break;
            }
            izVar = izVar;
            if (!izVar.B(i61Var)) {
                this.F0 = true;
                break;
            }
        }
        if (izVar.C()) {
            izVar.A();
        }
        return izVar.C() || this.P0 || this.G0;
    }

    public abstract k61 I(l44 l44Var, ue2 ue2Var, ue2 ue2Var2);

    public k44 J(IllegalStateException illegalStateException, l44 l44Var) {
        return new k44(illegalStateException, l44Var);
    }

    public final boolean K(long j, long j2) throws fx1 {
        h44 h44Var = this.l0;
        h44Var.getClass();
        int i = this.B0;
        MediaCodec.BufferInfo bufferInfo = this.Y;
        if (i < 0) {
            int iL = h44Var.l(bufferInfo);
            if (iL < 0) {
                if (iL != -2) {
                    if (this.x0 && (this.P0 || this.J0 == 2)) {
                        k0();
                    }
                    long j3 = this.y0;
                    if (j3 != -9223372036854775807L) {
                        long j4 = j3 + 100;
                        ((py) this).D.getClass();
                        if (j4 < System.currentTimeMillis()) {
                            k0();
                            return false;
                        }
                    }
                    return false;
                }
                this.N0 = true;
                h44 h44Var2 = this.l0;
                h44Var2.getClass();
                MediaFormat mediaFormatH = h44Var2.h();
                if (this.t0 != 0 && mediaFormatH.getInteger("width") == 32 && mediaFormatH.getInteger("height") == 32) {
                    this.w0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.d1.isEmpty()) {
                    s33<String> s33Var = this.d1;
                    lk0 lk0Var = lk0.b;
                    HashMap map = new HashMap();
                    for (String str : s33Var) {
                        if (mediaFormatH.containsKey(str)) {
                            int iB = e20.b(mediaFormatH, str);
                            if (iB == 1) {
                                map.put(str, Integer.valueOf(mediaFormatH.getInteger(str)));
                            } else if (iB == 2) {
                                map.put(str, Long.valueOf(mediaFormatH.getLong(str)));
                            } else if (iB == 3) {
                                map.put(str, Float.valueOf(mediaFormatH.getFloat(str)));
                            } else if (iB == 4) {
                                map.put(str, mediaFormatH.getString(str));
                            } else if (iB == 5) {
                                ByteBuffer byteBuffer = mediaFormatH.getByteBuffer(str);
                                if (byteBuffer == null) {
                                    map.put(str, null);
                                } else {
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                                    byteBufferAllocate.put(byteBuffer.duplicate());
                                    byteBufferAllocate.flip();
                                    map.put(str, byteBufferAllocate);
                                }
                            }
                        }
                    }
                    lk0 lk0Var2 = new lk0(map);
                    if (!lk0Var2.equals(this.c1)) {
                        this.c1 = lk0Var2;
                        c0(lk0Var2);
                    }
                }
                this.n0 = mediaFormatH;
                this.o0 = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.a1;
            if (this.w0) {
                this.w0 = false;
                h44Var.e(iL);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                k0();
                return false;
            }
            this.B0 = iL;
            ByteBuffer byteBufferR = h44Var.r(iL);
            this.C0 = byteBufferR;
            if (byteBufferR != null) {
                byteBufferR.position(bufferInfo.offset);
                this.C0.limit(bufferInfo.offset + bufferInfo.size);
            }
            C0(bufferInfo.presentationTimeUs);
        }
        boolean z = this.Z0 || bufferInfo.presentationTimeUs < ((py) this).I;
        long j5 = this.V0.e;
        boolean z2 = j5 != -9223372036854775807L && j5 <= bufferInfo.presentationTimeUs;
        this.D0 = z2;
        ByteBuffer byteBuffer2 = this.C0;
        int i2 = this.B0;
        int i3 = bufferInfo.flags;
        long j6 = bufferInfo.presentationTimeUs;
        ue2 ue2Var = this.d0;
        ue2Var.getClass();
        if (!l0(j, j2, h44Var, byteBuffer2, i2, i3, 1, j6, z, z2, ue2Var)) {
            return false;
        }
        h0(bufferInfo.presentationTimeUs);
        boolean z3 = (bufferInfo.flags & 4) != 0;
        if (!z3 && this.M0 && this.D0) {
            ((py) this).D.getClass();
            this.y0 = System.currentTimeMillis();
        }
        this.B0 = -1;
        this.C0 = null;
        if (!z3) {
            return true;
        }
        k0();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:103:0x01bd */
    /* JADX WARN: Code duplicated, block: B:112:0x0091 */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 */
    /* JADX WARN: Code duplicated, block: B:20:0x0037 */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 */
    /* JADX WARN: Code duplicated, block: B:25:0x004d */
    /* JADX WARN: Code duplicated, block: B:27:0x006a */
    /* JADX WARN: Code duplicated, block: B:29:0x006e */
    /* JADX WARN: Code duplicated, block: B:32:0x007c */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:63:0x0109 */
    /* JADX WARN: Code duplicated, block: B:71:0x011d */
    /* JADX WARN: Code duplicated, block: B:74:0x0126 */
    /* JADX WARN: Code duplicated, block: B:76:0x012e */
    /* JADX WARN: Code duplicated, block: B:78:0x0132 */
    /* JADX WARN: Code duplicated, block: B:79:0x0136 */
    /* JADX WARN: Code duplicated, block: B:81:0x013c */
    /* JADX WARN: Code duplicated, block: B:85:0x0153 */
    /* JADX WARN: Code duplicated, block: B:88:0x0171 */
    /* JADX WARN: Code duplicated, block: B:90:0x0179 */
    /* JADX WARN: Code duplicated, block: B:93:0x018c */
    /* JADX WARN: Code duplicated, block: B:96:0x0193 */
    /* JADX WARN: Code duplicated, block: B:98:0x0199 */
    public final boolean L() throws fx1 {
        int iPosition;
        d68 d68Var;
        int i;
        long j;
        boolean zI;
        int iO;
        long j2;
        int i2;
        long j3;
        hp0 hp0Var;
        int i3;
        ue2 ue2Var;
        h44 h44Var = this.l0;
        if (h44Var != null && this.J0 != 2 && !this.P0) {
            int i4 = this.A0;
            i61 i61Var = this.V;
            if (i4 < 0) {
                int iK = h44Var.k();
                this.A0 = iK;
                if (iK >= 0) {
                    i61Var.B = h44Var.o(iK);
                    i61Var.x();
                    if (this.J0 == 1) {
                        if (!this.x0) {
                            this.M0 = true;
                            h44Var.d(this.A0, 0, 0L, 4);
                            this.A0 = -1;
                            i61Var.B = null;
                        }
                        this.J0 = 2;
                        return false;
                    }
                    if (this.v0) {
                        this.v0 = false;
                        ByteBuffer byteBuffer = i61Var.B;
                        byteBuffer.getClass();
                        byteBuffer.put(e1);
                        h44Var.d(this.A0, 38, 0L, 0);
                        this.A0 = -1;
                        i61Var.B = null;
                        this.L0 = true;
                        return true;
                    }
                    if (this.I0 == 1) {
                        i3 = 0;
                        while (true) {
                            ue2Var = this.m0;
                            ue2Var.getClass();
                            if (i3 < ue2Var.q.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.m0.q.get(i3);
                            ByteBuffer byteBuffer2 = i61Var.B;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i3++;
                        }
                        this.I0 = 2;
                    }
                    ByteBuffer byteBuffer3 = i61Var.B;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    d68Var = ((py) this).z;
                    d68Var.l();
                    try {
                        h44Var.g(new j03(this, 4, d68Var));
                        i = this.b0.get();
                        if (i == -3) {
                            if (l()) {
                                S().e = this.O0;
                                return false;
                            }
                        } else {
                            if (i == -5) {
                                if (this.I0 == 2) {
                                    i61Var.x();
                                    this.I0 = 1;
                                }
                                e0(d68Var);
                                return true;
                            }
                            if (i61Var.i(4)) {
                                if (!this.L0 || i61Var.i(1)) {
                                    j = i61Var.D;
                                    if (!u0(i61Var)) {
                                        zI = i61Var.i(1073741824);
                                        if (zI) {
                                            hp0Var = i61Var.A;
                                            if (iPosition == 0) {
                                                hp0Var.getClass();
                                            } else {
                                                if (((int[]) hp0Var.g) == null) {
                                                    int[] iArr = new int[1];
                                                    hp0Var.g = iArr;
                                                    ((MediaCodec.CryptoInfo) hp0Var.i).numBytesOfClearData = iArr;
                                                }
                                                int[] iArr2 = (int[]) hp0Var.g;
                                                iArr2[0] = iArr2[0] + iPosition;
                                            }
                                        }
                                        if (this.R0) {
                                            z40 z40Var = S().d;
                                            ue2 ue2Var2 = this.c0;
                                            ue2Var2.getClass();
                                            z40Var.f(j, ue2Var2);
                                            this.R0 = false;
                                        }
                                        this.O0 = Math.max(this.O0, j);
                                        if (l() || i61Var.i(536870912)) {
                                            S().e = this.O0;
                                        }
                                        i61Var.A();
                                        if (i61Var.i(268435456)) {
                                            U(i61Var);
                                        }
                                        if (this.Z0) {
                                            j3 = this.O0;
                                            if (j <= j3) {
                                                this.a1 = (j3 - j) + 1 + this.a1;
                                            }
                                            this.O0 = j;
                                            this.Z0 = false;
                                        }
                                        j0(i61Var);
                                        iO = O(i61Var);
                                        j2 = j + this.a1;
                                        i2 = this.A0;
                                        if (zI) {
                                            h44Var.b(i2, i61Var.A, j2, iO);
                                        } else {
                                            ByteBuffer byteBuffer4 = i61Var.B;
                                            byteBuffer4.getClass();
                                            h44Var.d(i2, byteBuffer4.limit(), j2, iO);
                                        }
                                        this.A0 = -1;
                                        i61Var.B = null;
                                        this.L0 = true;
                                        this.I0 = 0;
                                        this.U0.c++;
                                        return true;
                                    }
                                } else {
                                    i61Var.x();
                                    if (this.I0 == 2) {
                                        this.I0 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            S().e = this.O0;
                            if (this.I0 == 2) {
                                i61Var.x();
                                this.I0 = 1;
                            }
                            this.P0 = true;
                            if (!this.L0) {
                                k0();
                                return false;
                            }
                            if (!this.x0) {
                                this.M0 = true;
                                h44Var.d(this.A0, 0, 0L, 4);
                                this.A0 = -1;
                                i61Var.B = null;
                                return false;
                            }
                        }
                    } catch (h61 e) {
                        a0(e);
                        m0(0);
                        M();
                        return true;
                    }
                }
            } else {
                if (this.J0 == 1) {
                    if (!this.x0) {
                        this.M0 = true;
                        h44Var.d(this.A0, 0, 0L, 4);
                        this.A0 = -1;
                        i61Var.B = null;
                    }
                    this.J0 = 2;
                    return false;
                }
                if (this.v0) {
                    this.v0 = false;
                    ByteBuffer byteBuffer5 = i61Var.B;
                    byteBuffer5.getClass();
                    byteBuffer5.put(e1);
                    h44Var.d(this.A0, 38, 0L, 0);
                    this.A0 = -1;
                    i61Var.B = null;
                    this.L0 = true;
                    return true;
                }
                if (this.I0 == 1) {
                    i3 = 0;
                    while (true) {
                        ue2Var = this.m0;
                        ue2Var.getClass();
                        if (i3 < ue2Var.q.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.m0.q.get(i3);
                        ByteBuffer byteBuffer6 = i61Var.B;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i3++;
                    }
                    this.I0 = 2;
                }
                ByteBuffer byteBuffer7 = i61Var.B;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                d68Var = ((py) this).z;
                d68Var.l();
                try {
                    h44Var.g(new j03(this, 4, d68Var));
                    i = this.b0.get();
                    if (i == -3) {
                        if (l()) {
                            S().e = this.O0;
                            return false;
                        }
                    } else {
                        if (i == -5) {
                            if (this.I0 == 2) {
                                i61Var.x();
                                this.I0 = 1;
                            }
                            e0(d68Var);
                            return true;
                        }
                        if (i61Var.i(4)) {
                            if (this.L0) {
                                j = i61Var.D;
                                if (!u0(i61Var)) {
                                    zI = i61Var.i(1073741824);
                                    if (zI) {
                                        hp0Var = i61Var.A;
                                        if (iPosition == 0) {
                                            hp0Var.getClass();
                                        } else {
                                            if (((int[]) hp0Var.g) == null) {
                                                int[] iArr3 = new int[1];
                                                hp0Var.g = iArr3;
                                                ((MediaCodec.CryptoInfo) hp0Var.i).numBytesOfClearData = iArr3;
                                            }
                                            int[] iArr4 = (int[]) hp0Var.g;
                                            iArr4[0] = iArr4[0] + iPosition;
                                        }
                                    }
                                    if (this.R0) {
                                        z40 z40Var2 = S().d;
                                        ue2 ue2Var3 = this.c0;
                                        ue2Var3.getClass();
                                        z40Var2.f(j, ue2Var3);
                                        this.R0 = false;
                                    }
                                    this.O0 = Math.max(this.O0, j);
                                    if (l()) {
                                        S().e = this.O0;
                                    } else {
                                        S().e = this.O0;
                                    }
                                    i61Var.A();
                                    if (i61Var.i(268435456)) {
                                        U(i61Var);
                                    }
                                    if (this.Z0) {
                                        j3 = this.O0;
                                        if (j <= j3) {
                                            this.a1 = (j3 - j) + 1 + this.a1;
                                        }
                                        this.O0 = j;
                                        this.Z0 = false;
                                    }
                                    j0(i61Var);
                                    iO = O(i61Var);
                                    j2 = j + this.a1;
                                    i2 = this.A0;
                                    if (zI) {
                                        h44Var.b(i2, i61Var.A, j2, iO);
                                    } else {
                                        ByteBuffer byteBuffer8 = i61Var.B;
                                        byteBuffer8.getClass();
                                        h44Var.d(i2, byteBuffer8.limit(), j2, iO);
                                    }
                                    this.A0 = -1;
                                    i61Var.B = null;
                                    this.L0 = true;
                                    this.I0 = 0;
                                    this.U0.c++;
                                    return true;
                                }
                            } else {
                                j = i61Var.D;
                                if (!u0(i61Var)) {
                                    zI = i61Var.i(1073741824);
                                    if (zI) {
                                        hp0Var = i61Var.A;
                                        if (iPosition == 0) {
                                            hp0Var.getClass();
                                        } else {
                                            if (((int[]) hp0Var.g) == null) {
                                                int[] iArr5 = new int[1];
                                                hp0Var.g = iArr5;
                                                ((MediaCodec.CryptoInfo) hp0Var.i).numBytesOfClearData = iArr5;
                                            }
                                            int[] iArr6 = (int[]) hp0Var.g;
                                            iArr6[0] = iArr6[0] + iPosition;
                                        }
                                    }
                                    if (this.R0) {
                                        z40 z40Var3 = S().d;
                                        ue2 ue2Var4 = this.c0;
                                        ue2Var4.getClass();
                                        z40Var3.f(j, ue2Var4);
                                        this.R0 = false;
                                    }
                                    this.O0 = Math.max(this.O0, j);
                                    if (l()) {
                                        S().e = this.O0;
                                    } else {
                                        S().e = this.O0;
                                    }
                                    i61Var.A();
                                    if (i61Var.i(268435456)) {
                                        U(i61Var);
                                    }
                                    if (this.Z0) {
                                        j3 = this.O0;
                                        if (j <= j3) {
                                            this.a1 = (j3 - j) + 1 + this.a1;
                                        }
                                        this.O0 = j;
                                        this.Z0 = false;
                                    }
                                    j0(i61Var);
                                    iO = O(i61Var);
                                    j2 = j + this.a1;
                                    i2 = this.A0;
                                    if (zI) {
                                        h44Var.b(i2, i61Var.A, j2, iO);
                                    } else {
                                        ByteBuffer byteBuffer9 = i61Var.B;
                                        byteBuffer9.getClass();
                                        h44Var.d(i2, byteBuffer9.limit(), j2, iO);
                                    }
                                    this.A0 = -1;
                                    i61Var.B = null;
                                    this.L0 = true;
                                    this.I0 = 0;
                                    this.U0.c++;
                                    return true;
                                }
                            }
                            return true;
                        }
                        S().e = this.O0;
                        if (this.I0 == 2) {
                            i61Var.x();
                            this.I0 = 1;
                        }
                        this.P0 = true;
                        if (!this.L0) {
                            k0();
                            return false;
                        }
                        if (!this.x0) {
                            this.M0 = true;
                            h44Var.d(this.A0, 0, 0L, 4);
                            this.A0 = -1;
                            i61Var.B = null;
                            return false;
                        }
                    }
                } catch (h61 e2) {
                    a0(e2);
                    m0(0);
                    M();
                    return true;
                }
            }
        }
        return false;
    }

    public final void M() {
        try {
            h44 h44Var = this.l0;
            h44Var.getClass();
            h44Var.flush();
        } finally {
            q0();
        }
    }

    public final List N(boolean z) {
        ue2 ue2Var = this.c0;
        ue2Var.getClass();
        p70 p70Var = this.R;
        ArrayList arrayListQ = Q(p70Var, ue2Var, z);
        if (!arrayListQ.isEmpty() || !z) {
            return arrayListQ;
        }
        ArrayList arrayListQ2 = Q(p70Var, ue2Var, false);
        if (!arrayListQ2.isEmpty()) {
            q40.I("MediaCodecRenderer", "Drm session requires secure decoder for " + ue2Var.n + ", but no secure decoder available. Trying to proceed with " + arrayListQ2 + ".");
        }
        return arrayListQ2;
    }

    public int O(i61 i61Var) {
        return 0;
    }

    public abstract float P(float f, ue2 ue2Var, ue2[] ue2VarArr);

    public abstract ArrayList Q(p70 p70Var, ue2 ue2Var, boolean z);

    public long R(long j, long j2) {
        return super.i(j, j2);
    }

    public final n44 S() {
        ArrayDeque arrayDeque = this.Z;
        return !arrayDeque.isEmpty() ? (n44) arrayDeque.getLast() : this.V0;
    }

    public abstract sa6 T(l44 l44Var, ue2 ue2Var, MediaCrypto mediaCrypto, float f);

    public abstract void U(i61 i61Var);

    /* JADX WARN: Code duplicated, block: B:27:0x00d1 */
    public final void V(l44 l44Var, MediaCrypto mediaCrypto) {
        int i;
        this.s0 = l44Var;
        ue2 ue2Var = this.c0;
        ue2Var.getClass();
        String str = l44Var.a;
        float f = this.k0;
        ue2[] ue2VarArr = ((py) this).G;
        ue2VarArr.getClass();
        float fP = P(f, ue2Var, ue2VarArr);
        if (fP <= this.T) {
            fP = -1.0f;
        }
        ((py) this).D.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        sa6 sa6VarT = T(l44Var, ue2Var, mediaCrypto, fP);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            g75 g75Var = ((py) this).C;
            g75Var.getClass();
            LogSessionId logSessionIdA = g75Var.a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                ((MediaFormat) sa6VarT.z).setString("log-session-id", n82.o(logSessionIdA));
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            h44 h44VarL = this.Q.l(sa6VarT);
            this.l0 = h44VarL;
            h44VarL.q(new rr5(22, this));
            Trace.endSection();
            ((py) this).D.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!l44Var.e(this.P, ue2Var)) {
                String strC = ue2.c(ue2Var);
                Locale locale = Locale.US;
                q40.I("MediaCodecRenderer", dr0.k("Format exceeds selected codec's capabilities [", strC, ", ", str, "]"));
            }
            this.p0 = fP;
            this.m0 = ue2Var;
            boolean z = false;
            if (i2 > 25 || !"OMX.Exynos.avc.dec.secure".equals(str)) {
                i = 0;
            } else {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            this.t0 = i;
            this.u0 = i2 == 29 && "c2.android.aac.decoder".equals(str);
            String str3 = l44Var.a;
            if ((i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && l44Var.f))) {
                z = true;
            }
            this.x0 = z;
            this.l0.getClass();
            if (((py) this).E == 2) {
                ((py) this).D.getClass();
                this.z0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.U0.a++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i2 >= 31 && !this.d1.isEmpty()) {
                h44 h44Var = this.l0;
                h44Var.getClass();
                h44Var.s(new ArrayList(this.d1));
            }
            b0(jElapsedRealtime2, str, j);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean W(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        ue2 ue2Var = this.d0;
        return ue2Var == null || !Objects.equals(ue2Var.n, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084 */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:70:0x008d */
    /* JADX WARN: Code duplicated, block: B:72:0x00a3 */
    public final void X() throws fx1 {
        ue2 ue2Var;
        tm1 tm1Var;
        if (this.l0 != null || this.E0 || (ue2Var = this.c0) == null) {
            return;
        }
        String str = ue2Var.n;
        boolean z = true;
        if (this.f0 == null && y0(ue2Var)) {
            this.E0 = false;
            p0();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            iz izVar = this.X;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                izVar.getClass();
                izVar.I = 32;
            } else {
                izVar.getClass();
                izVar.I = 1;
            }
            this.E0 = true;
            return;
        }
        s0(this.f0);
        if (this.e0 == null) {
            try {
                tm1Var = this.e0;
                if (tm1Var == null && (tm1Var.getState() == 3 || this.e0.getState() == 4)) {
                    tm1 tm1Var2 = this.e0;
                    str.getClass();
                    if (!tm1Var2.e(str)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                Y(this.h0, z);
            } catch (m44 e) {
                throw d(e, ue2Var, false, 4001);
            }
        } else {
            t78.s(this.h0 == null);
            tm1 tm1Var3 = this.e0;
            oi2 oi2VarG = tm1Var3.g();
            if (oi2.c && oi2VarG != null) {
                int state = tm1Var3.getState();
                if (state == 1) {
                    sm1 sm1VarF = tm1Var3.f();
                    sm1VarF.getClass();
                    throw d(sm1VarF, this.c0, false, sm1VarF.x);
                }
                if (state == 4) {
                    if (oi2VarG == null) {
                        try {
                            this.h0 = new MediaCrypto(oi2VarG.a, oi2VarG.b);
                            try {
                                tm1Var = this.e0;
                                if (tm1Var == null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                Y(this.h0, z);
                            } catch (m44 e2) {
                                throw d(e2, ue2Var, false, 4001);
                            }
                        } catch (MediaCryptoException e3) {
                            throw d(e3, this.c0, false, 6006);
                        }
                    } else if (tm1Var3.f() != null) {
                        try {
                            tm1Var = this.e0;
                            if (tm1Var == null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            Y(this.h0, z);
                        } catch (m44 e4) {
                            throw d(e4, ue2Var, false, 4001);
                        }
                    }
                }
            } else if (oi2VarG == null) {
                try {
                    this.h0 = new MediaCrypto(oi2VarG.a, oi2VarG.b);
                    try {
                        tm1Var = this.e0;
                        if (tm1Var == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        Y(this.h0, z);
                    } catch (m44 e5) {
                        throw d(e5, ue2Var, false, 4001);
                    }
                } catch (MediaCryptoException e6) {
                    throw d(e6, this.c0, false, 6006);
                }
            } else if (tm1Var3.f() != null) {
                try {
                    tm1Var = this.e0;
                    if (tm1Var == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    Y(this.h0, z);
                } catch (m44 e7) {
                    throw d(e7, ue2Var, false, 4001);
                }
            }
        }
        MediaCrypto mediaCrypto = this.h0;
        if (mediaCrypto == null || this.l0 != null) {
            return;
        }
        mediaCrypto.release();
        this.h0 = null;
    }

    public final void Y(MediaCrypto mediaCrypto, boolean z) throws m44 {
        ue2 ue2Var = this.c0;
        ue2Var.getClass();
        if (this.q0 == null) {
            try {
                List listN = N(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.q0 = arrayDeque;
                if (this.S) {
                    arrayDeque.addAll(listN);
                } else {
                    ArrayList arrayList = (ArrayList) listN;
                    if (!arrayList.isEmpty()) {
                        this.q0.add((l44) arrayList.get(0));
                    }
                }
                this.r0 = null;
            } catch (q44 e) {
                throw new m44(ue2Var, e, z, -49998);
            }
        }
        if (this.q0.isEmpty()) {
            throw new m44(ue2Var, null, z, -49999);
        }
        ArrayDeque arrayDeque2 = this.q0;
        arrayDeque2.getClass();
        while (this.l0 == null) {
            l44 l44Var = (l44) arrayDeque2.peekFirst();
            l44Var.getClass();
            if (!Z(ue2Var) || !w0(l44Var)) {
                return;
            }
            try {
                V(l44Var, mediaCrypto);
            } catch (Exception e2) {
                q40.J("MediaCodecRenderer", "Failed to initialize decoder: " + l44Var, e2);
                arrayDeque2.removeFirst();
                m44 m44Var = new m44("Decoder init failed: " + l44Var.a + ", " + ue2Var, e2, ue2Var.n, z, l44Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                a0(m44Var);
                m44 m44Var2 = this.r0;
                if (m44Var2 == null) {
                    this.r0 = m44Var;
                } else {
                    this.r0 = new m44(m44Var2.getMessage(), m44Var2.getCause(), m44Var2.x, m44Var2.y, m44Var2.z, m44Var2.A);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.r0;
                }
            }
        }
        this.q0 = null;
    }

    public boolean Z(ue2 ue2Var) {
        return true;
    }

    public abstract void a0(Exception exc);

    public abstract void b0(long j, String str, long j2);

    public void c(int i, Object obj) {
        int i2;
        if (i == 11) {
            yx1 yx1Var = (yx1) obj;
            yx1Var.getClass();
            this.g0 = yx1Var;
            return;
        }
        if (i != 21) {
            if (i == 22 && (i2 = Build.VERSION.SDK_INT) >= 29) {
                obj.getClass();
                s33 s33Var = (s33) obj;
                if (this.d1.equals(s33Var)) {
                    return;
                }
                if (i2 >= 31) {
                    HashSet hashSet = new HashSet(s33Var);
                    HashSet hashSet2 = new HashSet();
                    em7 em7VarH = this.d1.h();
                    while (em7VarH.hasNext()) {
                        String str = (String) em7VarH.next();
                        if (!hashSet.remove(str)) {
                            hashSet2.add(str);
                        }
                    }
                    h44 h44Var = this.l0;
                    if (h44Var != null) {
                        if (!hashSet2.isEmpty()) {
                            h44Var.u(new ArrayList(hashSet2));
                        }
                        if (!hashSet.isEmpty()) {
                            h44Var.s(new ArrayList(hashSet));
                        }
                    }
                }
                this.d1 = s33Var;
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            lk0 lk0Var = (lk0) obj;
            this.b1 = lk0Var;
            h44 h44Var2 = this.l0;
            if (h44Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : lk0Var.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                h44Var2.c(bundle);
            }
        }
    }

    public abstract void c0(lk0 lk0Var);

    public abstract void d0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
    
        if (r4.e(r2) != false) goto L123;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k61 e0(d68 r13) throws defpackage.fx1 {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o44.e0(d68):k61");
    }

    public abstract void f0(ue2 ue2Var, MediaFormat mediaFormat);

    public void h0(long j) {
        this.W0 = j;
        while (true) {
            ArrayDeque arrayDeque = this.Z;
            if (arrayDeque.isEmpty() || j < ((n44) arrayDeque.peek()).a) {
                return;
            }
            n44 n44Var = (n44) arrayDeque.poll();
            n44Var.getClass();
            t0(n44Var);
            i0();
        }
    }

    public final long i(long j, long j2) {
        return R(j, j2);
    }

    public abstract void i0();

    public final void k0() throws fx1 {
        int i = this.K0;
        if (i == 1) {
            M();
            return;
        }
        if (i == 2) {
            M();
            B0();
        } else if (i != 3) {
            this.Q0 = true;
            o0();
        } else {
            n0();
            X();
        }
    }

    public abstract boolean l0(long j, long j2, h44 h44Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ue2 ue2Var);

    public final boolean m0(int i) throws fx1 {
        d68 d68Var = ((py) this).z;
        d68Var.l();
        i61 i61Var = this.U;
        i61Var.x();
        int iY = y(d68Var, i61Var, i | 4);
        if (iY == -5) {
            e0(d68Var);
            return true;
        }
        if (iY != -4 || !i61Var.i(4)) {
            return false;
        }
        this.P0 = true;
        k0();
        return false;
    }

    public final void n0() {
        try {
            h44 h44Var = this.l0;
            if (h44Var != null) {
                h44Var.a();
                this.U0.b++;
                l44 l44Var = this.s0;
                l44Var.getClass();
                d0(l44Var.a);
            }
            this.l0 = null;
            try {
                MediaCrypto mediaCrypto = this.h0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.h0 = null;
                s0(null);
                r0();
            }
        } catch (Throwable th) {
            this.l0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.h0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.h0 = null;
                s0(null);
                r0();
            }
        }
    }

    public abstract void o0();

    public void p() {
        this.c0 = null;
        t0(n44.f);
        this.Z.clear();
        if (this.E0) {
            this.E0 = false;
            p0();
        } else {
            if (this.l0 == null) {
                return;
            }
            if (x0()) {
                n0();
            } else if (v0()) {
                M();
            } else {
                this.Z0 = true;
            }
        }
    }

    public final void p0() {
        this.O0 = -9223372036854775807L;
        S().e = -9223372036854775807L;
        this.W0 = -9223372036854775807L;
        this.G0 = false;
        this.X.x();
        this.W.x();
        this.F0 = false;
        qv4 qv4Var = this.a0;
        qv4Var.getClass();
        qv4Var.z = wq.a;
        qv4Var.y = 0;
        qv4Var.x = 2;
    }

    public void q0() {
        this.A0 = -1;
        this.V.B = null;
        this.B0 = -1;
        this.C0 = null;
        this.O0 = -9223372036854775807L;
        S().e = -9223372036854775807L;
        this.W0 = -9223372036854775807L;
        this.z0 = -9223372036854775807L;
        this.M0 = false;
        this.y0 = -9223372036854775807L;
        this.L0 = false;
        this.v0 = false;
        this.w0 = false;
        this.D0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.I0 = this.H0 ? 1 : 0;
        this.Z0 = false;
        this.a1 = 0L;
    }

    public void r(boolean z, boolean z2, long j) throws fx1 {
        ArrayDeque arrayDeque = this.Z;
        if (!arrayDeque.isEmpty()) {
            this.V0 = (n44) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.P0 = false;
            this.Q0 = false;
            this.S0 = false;
            if (this.E0) {
                p0();
            } else if (this.l0 != null) {
                if (x0()) {
                    n0();
                    X();
                } else if (v0()) {
                    M();
                } else {
                    this.Z0 = true;
                }
            }
            if (this.V0.d.P() > 0) {
                this.R0 = true;
            }
            this.V0.d.k();
        }
    }

    public final void r0() {
        q0();
        this.T0 = null;
        this.q0 = null;
        this.s0 = null;
        this.m0 = null;
        this.n0 = null;
        this.o0 = false;
        this.N0 = false;
        this.p0 = -1.0f;
        this.t0 = 0;
        this.u0 = false;
        this.x0 = false;
        this.H0 = false;
        this.I0 = 0;
    }

    public final void s0(tm1 tm1Var) {
        tm1 tm1Var2 = this.e0;
        if (tm1Var2 != tm1Var) {
            if (tm1Var != null) {
                tm1Var.d(null);
            }
            if (tm1Var2 != null) {
                tm1Var2.c(null);
            }
        }
        this.e0 = tm1Var;
    }

    public final void t0(n44 n44Var) {
        this.V0 = n44Var;
        if (n44Var.c != -9223372036854775807L) {
            this.X0 = true;
            g0();
        }
    }

    public boolean u0(i61 i61Var) {
        return false;
    }

    public boolean v0() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(ue2[] r12, long r13, long r15, z84 r17) {
        /*
            r11 = this;
            n44 r12 = r11.V0
            long r0 = r12.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            n44 r4 = new n44
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.t0(r4)
            boolean r12 = r11.Y0
            if (r12 == 0) goto L56
            r11.i0()
            return
        L24:
            java.util.ArrayDeque r12 = r11.Z
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L57
            long r0 = r11.O0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3c
            long r4 = r11.W0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L57
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L57
        L3c:
            n44 r4 = new n44
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.t0(r4)
            n44 r12 = r11.V0
            long r12 = r12.c
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.i0()
        L56:
            return
        L57:
            n44 r0 = new n44
            long r1 = r11.O0
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o44.w(ue2[], long, long, z84):void");
    }

    public boolean w0(l44 l44Var) {
        return true;
    }

    public boolean x0() {
        int i = this.K0;
        if (i == 3 || (this.u0 && !this.N0)) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            B0();
            return false;
        } catch (fx1 e) {
            q40.J("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean y0(ue2 ue2Var) {
        return false;
    }

    public void z(long j, long j2) throws fx1 {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.S0) {
            this.S0 = false;
            k0();
        }
        fx1 fx1Var = this.T0;
        if (fx1Var != null) {
            this.T0 = null;
            throw fx1Var;
        }
        try {
            if (this.Q0) {
                o0();
                return;
            }
            if (this.c0 != null || m0(2)) {
                X();
                if (this.E0) {
                    Trace.beginSection("bypassRender");
                    while (H(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.l0 != null) {
                    ((py) this).D.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (K(j, j2)) {
                        long j3 = this.i0;
                        if (j3 != -9223372036854775807L) {
                            ((py) this).D.getClass();
                            if (SystemClock.elapsedRealtime() - jElapsedRealtime < j3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            break;
                        }
                    }
                    while (L()) {
                        long j4 = this.i0;
                        if (j4 != -9223372036854775807L) {
                            ((py) this).D.getClass();
                            if (SystemClock.elapsedRealtime() - jElapsedRealtime < j4) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        if (!z) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    f61 f61Var = this.U0;
                    int i = f61Var.d;
                    tc6 tc6Var = ((py) this).F;
                    tc6Var.getClass();
                    f61Var.d = i + tc6Var.l(j - ((py) this).H);
                    m0(1);
                }
                synchronized (this.U0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw d(e, this.c0, false, sq7.x(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z4 = e2 instanceof MediaCodec.CodecException;
            if (!z4) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            a0(e2);
            if (z4 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z3 = true;
            }
            if (z3) {
                n0();
            }
            k44 k44VarJ = J(e2, this.s0);
            throw d(k44VarJ, this.c0, z3, k44VarJ.x == 1101 ? 4006 : 4003);
        }
    }

    public abstract int z0(p70 p70Var, ue2 ue2Var);

    public void g0() {
    }

    public void j0(i61 i61Var) {
    }
}
