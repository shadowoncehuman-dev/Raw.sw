package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.google.android.material.button.MaterialButton;
import com.swmansion.reanimated.css.MainThreadCommandQueue;
import com.swmansion.rnscreens.NativeProxy;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipInputStream;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lt1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ lt1(ey1 ey1Var, int i) {
        this.x = 2;
        this.y = ey1Var;
    }

    private final void a() {
        zc2 zc2Var = (zc2) this.y;
        synchronized (zc2Var.A) {
            try {
                if (zc2Var.E == null) {
                    return;
                }
                try {
                    qd2 qd2VarC = zc2Var.c();
                    int i = qd2VarC.f;
                    if (i == 2) {
                        synchronized (zc2Var.A) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = hd7.a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        pr2 pr2Var = zc2Var.z;
                        Context context = zc2Var.x;
                        pr2Var.getClass();
                        qd2[] qd2VarArr = {qd2VarC};
                        un2 un2Var = wi7.a;
                        Trace.beginSection(xq7.V("TypefaceCompat.createFromFontInfo"));
                        try {
                            Typeface typefaceL = wi7.a.l(context, qd2VarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer mappedByteBufferB = q23.B(qd2VarC.a, zc2Var.x);
                            if (mappedByteBufferB == null || typefaceL == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                r57 r57Var = new r57(typefaceL, t73.E(mappedByteBufferB));
                                Trace.endSection();
                                Trace.endSection();
                                synchronized (zc2Var.A) {
                                    try {
                                        g07 g07Var = zc2Var.E;
                                        if (g07Var != null) {
                                            g07Var.w(r57Var);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                zc2Var.b();
                            } catch (Throwable th2) {
                                int i3 = hd7.a;
                                Trace.endSection();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        int i4 = hd7.a;
                        Trace.endSection();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    synchronized (zc2Var.A) {
                        try {
                            g07 g07Var2 = zc2Var.E;
                            if (g07Var2 != null) {
                                g07Var2.v(th5);
                            }
                            zc2Var.b();
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077 */
    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        String strR;
        TelephonyManager telephonyManager;
        switch (this.x) {
            case 0:
                ((mt1) this.y).d = false;
                return;
            case 1:
                wx1 wx1Var = (wx1) this.y;
                k8 k8Var = wx1Var.D;
                Context context = wx1Var.f;
                String str = sq7.a;
                int iGenerateAudioSessionId = to.m(context).generateAudioSessionId();
                if (iGenerateAudioSessionId == -1) {
                    iGenerateAudioSessionId = 0;
                }
                Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
                k8Var.f = numValueOf;
                ew ewVar = new ew(k8Var, numValueOf, 0);
                p57 p57Var = (p57) k8Var.c;
                if (p57Var.a.getLooper().getThread().isAlive()) {
                    p57Var.c(ewVar);
                    return;
                }
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                y61 y61Var = ((ey1) this.y).U;
                y61Var.W(y61Var.R(), 1034, new q80(27));
                return;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                k75 k75Var = (k75) this.y;
                try {
                    synchronized (k75Var) {
                    }
                    try {
                        k75Var.a.c(k75Var.c, k75Var.d);
                        return;
                    } finally {
                        k75Var.a(true);
                    }
                } catch (fx1 e) {
                    q40.m("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    c82.o(e);
                    return;
                }
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                l12 l12Var = (l12) this.y;
                l12Var.getClass();
                UiThreadUtil.assertOnUiThread();
                l12Var.B.y = true;
                return;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                k12 k12Var = (k12) this.y;
                if (k12Var.x) {
                    return;
                }
                k12Var.x = true;
                jn5 jn5Var = jn5.f;
                if (jn5Var != null) {
                    jn5Var.b(in5.TIMERS_EVENTS, k12Var.z.B);
                    return;
                } else {
                    a66.m("ReactChoreographer needs to be initialized.");
                    return;
                }
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                ((fb2) this.y).m();
                return;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                a();
                return;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                uf2 uf2Var = (uf2) this.y;
                uf2Var.n0.B.T0(uf2Var.A);
                uf2Var.A = null;
                return;
            case 9:
                Iterator it = ((kg2) this.y).n.iterator();
                while (it.hasNext()) {
                    ((hw6) it.next()).getClass();
                }
                return;
            case 10:
                ((z98) this.y).m();
                return;
            case 11:
                ((vt2) this.y).L();
                return;
            case 12:
                ((Function1) this.y).invoke(null);
                return;
            case 13:
                ((jd) this.y).invoke();
                return;
            case 14:
                fv3 fv3Var = (fv3) this.y;
                synchronized (fv3Var) {
                    try {
                        if (!fv3Var.l) {
                            fv3Var.l = true;
                            synchronized (fv3Var) {
                                try {
                                    if (fv3Var.k && fv3Var.l) {
                                        fv3Var.a(null);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return;
                        }
                        synchronized (fv3Var) {
                            fv3Var.l = true;
                            fv3Var.o.quitSafely();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 15:
                ((ey3) this.y).a(false);
                return;
            case 16:
                cr7.b((InputStream) this.y);
                return;
            case 17:
                cr7.b((ZipInputStream) this.y);
                return;
            case 18:
                ((xz3) this.y).c();
                return;
            case 19:
                MainThreadCommandQueue.a((MainThreadCommandQueue) this.y);
                return;
            case 20:
                ((t04) this.y).a();
                return;
            case 21:
                MaterialButton.a((MaterialButton) this.y);
                return;
            case 22:
                MessageQueueThreadImpl.Companion.a((SimpleSettableFuture) this.y);
                return;
            case 23:
                ((cz2) this.y).c(true);
                return;
            case 24:
                fe6 fe6Var = (fe6) this.y;
                ConcurrentHashMap concurrentHashMap = NativeProxy.a;
                fe6Var.O = true;
                if (fe6Var.P) {
                    return;
                }
                fe6Var.P = true;
                fe6Var.e(fe6Var);
                return;
            case 25:
                lm4 lm4Var = (lm4) this.y;
                try {
                    lm4Var.l = ((gq0) lm4Var).a.getNetworkCapabilities(lm4Var.k);
                    lm4Var.e();
                    return;
                } catch (SecurityException unused) {
                    return;
                }
            case 26:
                ((um4) this.y).a();
                return;
            case 27:
                vn4 vn4Var = (vn4) this.y;
                g71 g71Var = (g71) vn4Var.a.get();
                if (g71Var != null) {
                    int iC = vn4Var.c.c();
                    h71 h71Var = g71Var.a;
                    synchronized (h71Var) {
                        int i = h71Var.n;
                        if (i == 0 || h71Var.e) {
                            if (i != iC || h71Var.o == null) {
                                h71Var.n = iC;
                                if (iC != 1 && iC != 0 && iC != 8) {
                                    if (h71Var.o == null) {
                                        Context context2 = h71Var.a;
                                        String str2 = sq7.a;
                                        if (context2 == null || (telephonyManager = (TelephonyManager) context2.getSystemService("phone")) == null) {
                                            strR = ml6.R(Locale.getDefault().getCountry());
                                        } else {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (TextUtils.isEmpty(networkCountryIso)) {
                                                strR = ml6.R(Locale.getDefault().getCountry());
                                            } else {
                                                strR = ml6.R(networkCountryIso);
                                            }
                                        }
                                        h71Var.o = strR;
                                    }
                                    h71Var.l = h71Var.a(iC);
                                    h71Var.d.getClass();
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    h71Var.b(h71Var.i, h71Var.l, h71Var.g > 0 ? (int) (jElapsedRealtime - h71Var.h) : 0);
                                    h71Var.h = jElapsedRealtime;
                                    h71Var.i = 0L;
                                    h71Var.k = 0L;
                                    h71Var.j = 0L;
                                    mr6 mr6Var = h71Var.f;
                                    ((ArrayList) mr6Var.f).clear();
                                    mr6Var.b = -1;
                                    mr6Var.c = 0;
                                    mr6Var.d = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                ((qv5) this.y).cancel();
                return;
            default:
                ((d05) this.y).a(false);
                return;
        }
    }

    public /* synthetic */ lt1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public /* synthetic */ lt1(ey1 ey1Var, k75 k75Var) {
        this.x = 3;
        this.y = k75Var;
    }
}
