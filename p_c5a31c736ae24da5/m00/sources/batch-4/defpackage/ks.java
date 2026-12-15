package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ks {
    public final Context a;
    public final wo4 b;
    public final be1 c;
    public final jm4 d;
    public pt3 e;
    public j57 f;
    public co g;
    public xf7 h;
    public Looper i;
    public Context j;

    public ks(r57 r57Var) {
        Context context = (Context) r57Var.y;
        this.a = context;
        be1 be1Var = (be1) r57Var.z;
        be1Var.getClass();
        this.c = be1Var;
        this.b = (wo4) r57Var.A;
        this.g = (co) r57Var.B;
        this.d = context == null ? null : new jm4(4, this);
        this.f = j57.a;
    }

    public final hs a(lq lqVar) throws jq {
        Throwable e;
        Context context;
        Context context2;
        try {
            int i = lqVar.h;
            int i2 = lqVar.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            try {
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(lqVar.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : lqVar.g.b()).setAudioFormat(new AudioFormat.Builder().setSampleRate(lqVar.b).setChannelMask(lqVar.c).setEncoding(lqVar.a).build()).setTransferMode(1).setBufferSizeInBytes(lqVar.f).setSessionId(i);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    g5.g(sessionId, lqVar.e);
                }
                if (i3 >= 34 && context != null) {
                    sessionId.setContext(context);
                }
                AudioTrack audioTrackBuild = sessionId.build();
                if (audioTrackBuild.getState() == 1) {
                    return new hs(audioTrackBuild, lqVar, this.d, this.f);
                }
                try {
                    audioTrackBuild.release();
                } catch (Exception unused) {
                }
                throw new jq();
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new jq(e);
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e3) {
            e = e3;
        }
    }

    public final iq b(gq gqVar) {
        e(gqVar);
        ue2 ue2Var = gqVar.a;
        yn ynVar = gqVar.b;
        dq dqVarM = this.c.m(ue2Var, ynVar);
        hq hqVar = new hq();
        String str = ue2Var.n;
        int i = ue2Var.H;
        int i2 = 0;
        if (!Objects.equals(str, "audio/raw") ? this.g.d(ue2Var, ynVar) != null : i == 2) {
            i2 = 2;
        }
        hqVar.a = i2;
        hqVar.b = dqVarM.a;
        hqVar.c = dqVarM.b;
        hqVar.d = dqVarM.c;
        return hqVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008b */
    /* JADX WARN: Code duplicated, block: B:23:0x008f */
    /* JADX WARN: Code duplicated, block: B:25:0x0096 */
    /* JADX WARN: Code duplicated, block: B:26:0x0098 */
    /* JADX WARN: Code duplicated, block: B:30:0x009f */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:50:0x00db */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd */
    /* JADX WARN: Code duplicated, block: B:59:0x0100 */
    /* JADX WARN: Code duplicated, block: B:61:0x0111 */
    /* JADX WARN: Code duplicated, block: B:65:0x015e */
    /* JADX WARN: Code duplicated, block: B:66:0x0160 */
    public final lq c(gq gqVar) throws fq {
        int iIntValue;
        char c;
        int iT;
        boolean z;
        boolean z2;
        int i;
        int iMax;
        int minBufferSize;
        boolean z3;
        double d;
        boolean z4;
        int iJ;
        int iP;
        boolean z5;
        int i2;
        int iP2;
        boolean z6;
        int iH;
        boolean z7;
        boolean z8;
        ue2 ue2Var = gqVar.a;
        boolean z9 = gqVar.d;
        yn ynVar = gqVar.b;
        e(gqVar);
        String str = ue2Var.n;
        int i3 = ue2Var.G;
        int iIntValue2 = ue2Var.H;
        int i4 = ue2Var.F;
        if (!Objects.equals(str, "audio/raw")) {
            dq dqVarM = z9 ? this.c.m(ue2Var, ynVar) : dq.d;
            if (z9 && dqVarM.a) {
                str.getClass();
                int iD = je4.d(str, ue2Var.k);
                int iS = sq7.s(i4);
                boolean z10 = dqVarM.b;
                iIntValue2 = iD;
                iIntValue = iS;
                z = z10;
                iT = -1;
                c = 1;
                z2 = true;
            } else {
                Pair pairD = this.g.d(ue2Var, ynVar);
                if (pairD == null) {
                    throw new fq("Unable to configure passthrough for: " + ue2Var);
                }
                iIntValue2 = ((Integer) pairD.first).intValue();
                iIntValue = ((Integer) pairD.second).intValue();
                c = 2;
                iT = -1;
                z = false;
            }
            i = ue2Var.j;
            if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i == -1) {
                i = 768000;
            }
            iMax = gqVar.h;
            if (iMax != -1) {
                z4 = true;
            } else {
                minBufferSize = AudioTrack.getMinBufferSize(i3, iIntValue, iIntValue2);
                if (minBufferSize != -2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                t78.s(z3);
                if (iT == -1) {
                    iT = 1;
                }
                if (z2) {
                    d = 8.0d;
                } else {
                    d = 1.0d;
                }
                this.b.getClass();
                if (c != 0) {
                    z4 = true;
                    long j = i3;
                    long j2 = 250000 * j;
                    long j3 = iT;
                    iJ = sq7.j(minBufferSize * 4, ml6.c((j2 * j3) / 1000000), ml6.c(((750000 * j) * j3) / 1000000));
                } else if (c != 1) {
                    z4 = true;
                    iP = ej2.p(iIntValue2);
                    if (iP != -2147483647) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    t78.s(z5);
                    iJ = ml6.c((50000000 * ((long) iP)) / 1000000);
                } else {
                    if (c == 2) {
                        a66.i();
                        return null;
                    }
                    if (iIntValue2 == 5) {
                        i2 = 500000;
                    } else if (iIntValue2 == 8) {
                        i2 = 1000000;
                    } else {
                        i2 = 250000;
                    }
                    if (i != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iH = ua1.h(i, 8);
                    } else {
                        iP2 = ej2.p(iIntValue2);
                        if (iP2 != -2147483647) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        t78.s(z6);
                        iH = iP2;
                    }
                    z4 = true;
                    iJ = ml6.c((((long) i2) * ((long) iH)) / 1000000);
                }
                iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d)) + iT) - 1) / iT) * iT;
            }
            kq kqVar = new kq();
            yn ynVar2 = yn.i;
            kqVar.i = -1;
            kqVar.b = i3;
            kqVar.c = iIntValue;
            kqVar.a = iIntValue2;
            kqVar.f = iMax;
            kqVar.h = gqVar.e;
            kqVar.g = ynVar;
            z7 = z4;
            if (c == (z7 ? 1 : 0)) {
                z8 = z7;
            } else {
                z8 = false;
            }
            kqVar.e = z8;
            kqVar.d = gqVar.g;
            kqVar.j = z2;
            kqVar.k = z;
            kqVar.i = gqVar.f;
            return new lq(kqVar);
        }
        t78.g(sq7.J(iIntValue2));
        iIntValue = sq7.s(i4);
        iT = sq7.t(iIntValue2) * i4;
        z = false;
        c = 0;
        z2 = false;
        i = ue2Var.j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i = 768000;
        }
        iMax = gqVar.h;
        if (iMax != -1) {
            z4 = true;
        } else {
            minBufferSize = AudioTrack.getMinBufferSize(i3, iIntValue, iIntValue2);
            if (minBufferSize != -2) {
                z3 = true;
            } else {
                z3 = false;
            }
            t78.s(z3);
            if (iT == -1) {
                iT = 1;
            }
            if (z2) {
                d = 8.0d;
            } else {
                d = 1.0d;
            }
            this.b.getClass();
            if (c != 0) {
                z4 = true;
                long j4 = i3;
                long j5 = 250000 * j4;
                long j6 = iT;
                iJ = sq7.j(minBufferSize * 4, ml6.c((j5 * j6) / 1000000), ml6.c(((750000 * j4) * j6) / 1000000));
            } else if (c != 1) {
                z4 = true;
                iP = ej2.p(iIntValue2);
                if (iP != -2147483647) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                t78.s(z5);
                iJ = ml6.c((50000000 * ((long) iP)) / 1000000);
            } else {
                if (c == 2) {
                    a66.i();
                    return null;
                }
                if (iIntValue2 == 5) {
                    i2 = 500000;
                } else if (iIntValue2 == 8) {
                    i2 = 1000000;
                } else {
                    i2 = 250000;
                }
                if (i != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iH = ua1.h(i, 8);
                } else {
                    iP2 = ej2.p(iIntValue2);
                    if (iP2 != -2147483647) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    t78.s(z6);
                    iH = iP2;
                }
                z4 = true;
                iJ = ml6.c((((long) i2) * ((long) iH)) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, (int) (((double) iJ) * d)) + iT) - 1) / iT) * iT;
        }
        kq kqVar2 = new kq();
        yn ynVar3 = yn.i;
        kqVar2.i = -1;
        kqVar2.b = i3;
        kqVar2.c = iIntValue;
        kqVar2.a = iIntValue2;
        kqVar2.f = iMax;
        kqVar2.h = gqVar.e;
        kqVar2.g = ynVar;
        z7 = z4;
        if (c == (z7 ? 1 : 0)) {
            z8 = z7;
        } else {
            z8 = false;
        }
        kqVar2.e = z8;
        kqVar2.d = gqVar.g;
        kqVar2.j = z2;
        kqVar2.k = z;
        kqVar2.i = gqVar.f;
        return new lq(kqVar2);
    }

    public final void d() {
        pt3 pt3Var = this.e;
        if (pt3Var != null) {
            pt3Var.d();
        }
        xf7 xf7Var = this.h;
        if (xf7Var != null) {
            Context context = (Context) xf7Var.b;
            if (xf7Var.a) {
                xf7Var.h = null;
                to.m(context).unregisterAudioDeviceCallback((eo) xf7Var.e);
                context.unregisterReceiver((mf) xf7Var.f);
                fo foVar = (fo) xf7Var.g;
                if (foVar != null) {
                    foVar.a.unregisterContentObserver(foVar);
                }
                xf7Var.a = false;
            }
        }
    }

    public final void e(gq gqVar) {
        Context context;
        co coVarC;
        AudioDeviceInfo audioDeviceInfo = gqVar.c;
        yn ynVar = gqVar.b;
        f();
        xf7 xf7Var = this.h;
        if (xf7Var == null && (context = this.a) != null) {
            xf7 xf7Var2 = new xf7(context, new js(0, this), ynVar, audioDeviceInfo);
            this.h = xf7Var2;
            Handler handler = (Handler) xf7Var2.d;
            Context context2 = (Context) xf7Var2.b;
            if (xf7Var2.a) {
                coVarC = (co) xf7Var2.h;
                coVarC.getClass();
            } else {
                xf7Var2.a = true;
                fo foVar = (fo) xf7Var2.g;
                if (foVar != null) {
                    foVar.a.registerContentObserver(foVar.b, false, foVar);
                }
                to.m(context2).registerAudioDeviceCallback((eo) xf7Var2.e, handler);
                coVarC = co.c(context2, context2.registerReceiver((mf) xf7Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (yn) xf7Var2.j, (AudioDeviceInfo) xf7Var2.i);
                xf7Var2.h = coVarC;
            }
            this.g = coVarC;
        } else if (xf7Var != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) xf7Var.i)) {
                xf7Var.i = audioDeviceInfo;
                xf7Var.e(co.b((Context) xf7Var.b, (yn) xf7Var.j, audioDeviceInfo));
            }
            xf7 xf7Var3 = this.h;
            if (!Objects.equals(ynVar, (yn) xf7Var3.j)) {
                xf7Var3.j = ynVar;
                xf7Var3.e(co.b((Context) xf7Var3.b, ynVar, (AudioDeviceInfo) xf7Var3.i));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (z) {
            this.i = looperMyLooper;
        } else {
            a66.m(to.y("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", new Object[]{name, name2}));
        }
    }
}
