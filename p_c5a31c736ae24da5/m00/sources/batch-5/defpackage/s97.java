package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import io.sentry.a2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s97 extends py implements Handler.Callback {
    public final so4 P;
    public final i61 Q;
    public ny0 R;
    public final o27 S;
    public boolean T;
    public int U;
    public m27 V;
    public r27 W;
    public ee0 X;
    public ee0 Y;
    public int Z;
    public final Handler a0;
    public final rx1 b0;
    public final d68 c0;
    public boolean d0;
    public boolean e0;
    public ue2 f0;
    public long g0;
    public long h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s97(rx1 rx1Var, Looper looper) {
        Handler handler;
        super(3);
        r21 r21Var = o27.m;
        this.b0 = rx1Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = sq7.a;
            handler = new Handler(looper, this);
        }
        this.a0 = handler;
        this.S = r21Var;
        this.P = new so4(19);
        this.Q = new i61(1);
        this.c0 = new d68(14, false);
        this.h0 = -9223372036854775807L;
        this.g0 = -9223372036854775807L;
    }

    public final int D(ue2 ue2Var) {
        boolean zEquals = Objects.equals(ue2Var.n, "application/x-media3-cues");
        String str = ue2Var.n;
        if (!zEquals) {
            r21 r21Var = (r21) this.S;
            r21Var.getClass();
            if (!((v60) r21Var.x).e(ue2Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return je4.n(str) ? py.b(1, 0, 0, 0) : py.b(0, 0, 0, 0);
            }
        }
        return py.b(ue2Var.O == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void G() {
        boolean z = Objects.equals(this.f0.n, "application/cea-608") || Objects.equals(this.f0.n, "application/x-mp4-cea-608") || Objects.equals(this.f0.n, "application/cea-708");
        String str = this.f0.n;
        if (z) {
            return;
        }
        a66.m(to.y("Legacy decoding is disabled, can't handle %s samples (expected %s).", new Object[]{str, "application/x-media3-cues"}));
    }

    public final long H() {
        if (this.Z == -1) {
            return Long.MAX_VALUE;
        }
        this.X.getClass();
        if (this.Z >= this.X.j()) {
            return Long.MAX_VALUE;
        }
        return this.X.e(this.Z);
    }

    public final long I(long j) {
        t78.s(j != -9223372036854775807L);
        return j - ((py) this).H;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050 */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 */
    public final void J() {
        m27 ld1Var;
        byte b = 1;
        this.T = true;
        ue2 ue2Var = this.f0;
        ue2Var.getClass();
        v60 v60Var = (v60) ((r21) this.S).x;
        String str = ue2Var.n;
        int i = ue2Var.K;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b = -1;
                    }
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    ld1Var = new yd0(str, i);
                    break;
                case 2:
                    ld1Var = new ce0(i, ue2Var.q);
                    break;
                default:
                    if (v60Var.e(ue2Var)) {
                        p70.s(dr0.i("Attempted to create decoder for unsupported MIME type: ", str));
                        return;
                    }
                    v27 v27VarK = v60Var.k(ue2Var);
                    v27VarK.getClass().getSimpleName().concat("Decoder");
                    ld1Var = new ld1(v27VarK);
                    break;
                    break;
            }
        } else if (v60Var.e(ue2Var)) {
            p70.s(dr0.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        } else {
            v27 v27VarK2 = v60Var.k(ue2Var);
            v27VarK2.getClass().getSimpleName().concat("Decoder");
            ld1Var = new ld1(v27VarK2);
        }
        this.V = ld1Var;
        ld1Var.b(((py) this).I);
    }

    public final void K(my0 my0Var) {
        g06 g06Var = my0Var.a;
        rx1 rx1Var = this.b0;
        rx1Var.x.n.f(27, new s61(1, g06Var));
        wx1 wx1Var = rx1Var.x;
        wx1Var.i0 = my0Var;
        wx1Var.n.f(27, new js(14, my0Var));
    }

    public final void L() {
        this.W = null;
        this.Z = -1;
        ee0 ee0Var = this.X;
        if (ee0Var != null) {
            ee0Var.y();
            this.X = null;
        }
        ee0 ee0Var2 = this.Y;
        if (ee0Var2 != null) {
            ee0Var2.y();
            this.Y = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            K((my0) message.obj);
            return true;
        }
        a2.f();
        return false;
    }

    public final String k() {
        return "TextRenderer";
    }

    public final boolean m() {
        return this.e0;
    }

    public final boolean o() {
        ue2 ue2Var = this.f0;
        if (ue2Var != null) {
            if (Objects.equals(ue2Var.n, "application/x-media3-cues")) {
                ny0 ny0Var = this.R;
                ny0Var.getClass();
                if (ny0Var.a(this.g0) == Long.MIN_VALUE) {
                    try {
                        tc6 tc6Var = ((py) this).F;
                        tc6Var.getClass();
                        tc6Var.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.e0) {
                    return false;
                }
                if (this.d0) {
                    ee0 ee0Var = this.X;
                    long j = this.g0;
                    if (ee0Var == null || ee0Var.j() <= 0 || ee0Var.e(ee0Var.j() - 1) <= j) {
                        ee0 ee0Var2 = this.Y;
                        long j2 = this.g0;
                        if ((ee0Var2 == null || ee0Var2.j() <= 0 || ee0Var2.e(ee0Var2.j() - 1) <= j2) && this.W != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void p() {
        this.f0 = null;
        this.h0 = -9223372036854775807L;
        my0 my0Var = new my0(I(this.g0), g06.B);
        Handler handler = this.a0;
        if (handler != null) {
            handler.obtainMessage(1, my0Var).sendToTarget();
        } else {
            K(my0Var);
        }
        this.g0 = -9223372036854775807L;
        if (this.V != null) {
            L();
            m27 m27Var = this.V;
            m27Var.getClass();
            m27Var.a();
            this.V = null;
            this.U = 0;
        }
    }

    public final void r(boolean z, boolean z2, long j) {
        this.g0 = j;
        ny0 ny0Var = this.R;
        if (ny0Var != null) {
            ny0Var.clear();
        }
        my0 my0Var = new my0(I(this.g0), g06.B);
        Handler handler = this.a0;
        if (handler != null) {
            handler.obtainMessage(1, my0Var).sendToTarget();
        } else {
            K(my0Var);
        }
        this.d0 = false;
        this.e0 = false;
        this.h0 = -9223372036854775807L;
        ue2 ue2Var = this.f0;
        if (ue2Var == null || Objects.equals(ue2Var.n, "application/x-media3-cues")) {
            return;
        }
        if (this.U == 0) {
            L();
            m27 m27Var = this.V;
            m27Var.getClass();
            m27Var.flush();
            m27Var.b(((py) this).I);
            return;
        }
        L();
        m27 m27Var2 = this.V;
        m27Var2.getClass();
        m27Var2.a();
        this.V = null;
        this.U = 0;
        J();
    }

    public final void w(ue2[] ue2VarArr, long j, long j2, z84 z84Var) {
        ue2 ue2Var = ue2VarArr[0];
        this.f0 = ue2Var;
        if (Objects.equals(ue2Var.n, "application/x-media3-cues")) {
            this.R = this.f0.L == 1 ? new hc4() : new xr1(1);
            return;
        }
        G();
        if (this.V != null) {
            this.U = 1;
        } else {
            J();
        }
    }

    public final void z(long j, long j2) {
        boolean z;
        d68 d68Var;
        long jE;
        if (((py) this).K) {
            long j3 = this.h0;
            if (j3 != -9223372036854775807L && j >= j3) {
                L();
                this.e0 = true;
            }
        }
        if (this.e0) {
            return;
        }
        ue2 ue2Var = this.f0;
        ue2Var.getClass();
        boolean zEquals = Objects.equals(ue2Var.n, "application/x-media3-cues");
        Handler handler = this.a0;
        d68 d68Var2 = this.c0;
        boolean zB = false;
        if (zEquals) {
            this.R.getClass();
            if (!this.d0) {
                i61 i61Var = this.Q;
                if (y(d68Var2, i61Var, 0) == -4) {
                    if (i61Var.i(4)) {
                        this.d0 = true;
                    } else {
                        i61Var.A();
                        ByteBuffer byteBuffer = i61Var.B;
                        byteBuffer.getClass();
                        long j4 = i61Var.D;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.P.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        oy0 oy0Var = new oy0(j4, bundle.getLong("d"), l70.l(new q80(7), parcelableArrayList));
                        i61Var.x();
                        zB = this.R.b(oy0Var, j);
                    }
                }
            }
            long jA = this.R.a(this.g0);
            if (jA == Long.MIN_VALUE && this.d0 && !zB) {
                this.e0 = true;
            }
            if (jA != Long.MIN_VALUE && jA <= j) {
                zB = true;
            }
            if (zB) {
                e33 e33VarC = this.R.c(j);
                long jD = this.R.d(j);
                my0 my0Var = new my0(I(jD), e33VarC);
                if (handler != null) {
                    handler.obtainMessage(1, my0Var).sendToTarget();
                } else {
                    K(my0Var);
                }
                this.R.e(jD);
            }
            this.g0 = j;
            return;
        }
        G();
        this.g0 = j;
        if (this.Y == null) {
            m27 m27Var = this.V;
            m27Var.getClass();
            m27Var.c(j);
            try {
                m27 m27Var2 = this.V;
                m27Var2.getClass();
                this.Y = (ee0) m27Var2.d();
            } catch (n27 e) {
                q40.m("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f0, e);
                my0 my0Var2 = new my0(I(this.g0), g06.B);
                if (handler != null) {
                    handler.obtainMessage(1, my0Var2).sendToTarget();
                } else {
                    K(my0Var2);
                }
                L();
                m27 m27Var3 = this.V;
                m27Var3.getClass();
                m27Var3.a();
                this.V = null;
                this.U = 0;
                J();
                return;
            }
        }
        if (((py) this).E != 2) {
            return;
        }
        if (this.X != null) {
            long jH = H();
            z = false;
            while (jH <= j) {
                this.Z++;
                jH = H();
                z = true;
            }
        } else {
            z = false;
        }
        ee0 ee0Var = this.Y;
        if (ee0Var == null) {
            d68Var = d68Var2;
        } else if (ee0Var.i(4)) {
            if (!z && H() == Long.MAX_VALUE) {
                if (this.U == 2) {
                    L();
                    m27 m27Var4 = this.V;
                    m27Var4.getClass();
                    m27Var4.a();
                    this.V = null;
                    this.U = 0;
                    J();
                } else {
                    L();
                    this.e0 = true;
                }
            }
            d68Var = d68Var2;
        } else {
            d68Var = d68Var2;
            if (((j61) ee0Var).z <= j) {
                ee0 ee0Var2 = this.X;
                if (ee0Var2 != null) {
                    ee0Var2.y();
                }
                this.Z = ee0Var.d(j);
                this.X = ee0Var;
                this.Y = null;
                z = true;
            }
        }
        if (z) {
            this.X.getClass();
            int iD = this.X.d(j);
            if (iD == 0 || this.X.j() == 0) {
                jE = ((j61) this.X).z;
            } else {
                ee0 ee0Var3 = this.X;
                jE = iD == -1 ? ee0Var3.e(ee0Var3.j() - 1) : ee0Var3.e(iD - 1);
            }
            my0 my0Var3 = new my0(I(jE), this.X.h(j));
            if (handler != null) {
                handler.obtainMessage(1, my0Var3).sendToTarget();
            } else {
                K(my0Var3);
            }
        }
        if (this.U == 2) {
            return;
        }
        while (!this.d0) {
            try {
                r27 r27Var = this.W;
                if (r27Var == null) {
                    m27 m27Var5 = this.V;
                    m27Var5.getClass();
                    r27Var = (r27) m27Var5.e();
                    if (r27Var == null) {
                        return;
                    } else {
                        this.W = r27Var;
                    }
                }
                if (this.U == 1) {
                    ((w50) r27Var).y = 4;
                    m27 m27Var6 = this.V;
                    m27Var6.getClass();
                    m27Var6.f(r27Var);
                    this.W = null;
                    this.U = 2;
                    return;
                }
                int iY = y(d68Var, r27Var, 0);
                if (iY == -4) {
                    if (r27Var.i(4)) {
                        this.d0 = true;
                        this.T = false;
                    } else {
                        ue2 ue2Var2 = (ue2) d68Var.z;
                        if (ue2Var2 == null) {
                            return;
                        }
                        r27Var.G = ue2Var2.s;
                        r27Var.A();
                        this.T &= !r27Var.i(1);
                    }
                    if (!this.T) {
                        m27 m27Var7 = this.V;
                        m27Var7.getClass();
                        m27Var7.f(r27Var);
                        this.W = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (n27 e2) {
                q40.m("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f0, e2);
                my0 my0Var4 = new my0(I(this.g0), g06.B);
                if (handler != null) {
                    handler.obtainMessage(1, my0Var4).sendToTarget();
                } else {
                    K(my0Var4);
                }
                L();
                m27 m27Var8 = this.V;
                m27Var8.getClass();
                m27Var8.a();
                this.V = null;
                this.U = 0;
                J();
                return;
            }
        }
    }
}
