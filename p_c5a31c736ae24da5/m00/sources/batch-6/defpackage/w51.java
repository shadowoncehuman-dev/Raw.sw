package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.imageutils.BitmapUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class w51 implements cc3, mt3, w74, bs0, sm7, y47 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ w51(int i, p55 p55Var, p55 p55Var2) {
        this.x = i;
        this.y = p55Var;
        this.z = p55Var2;
    }

    public Object a() {
        return ((Method) this.y).invoke(null, (Class) this.z, Integer.valueOf(this.x));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d */
    /* JADX WARN: Code duplicated, block: B:14:0x002f */
    public void accept(Object obj) {
        Throwable e;
        vk6 vk6Var;
        int i;
        l74 l74Var = (l74) this.y;
        r64 r64Var = (r64) this.z;
        try {
            vk6Var = (vk6) ((et3) obj).get();
            t78.o(vk6Var, "SessionResult must not be null");
        } catch (InterruptedException e2) {
            e = e2;
            q40.J("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i = -6;
            } else {
                i = -1;
            }
            vk6Var = new vk6(i);
        } catch (CancellationException e3) {
            q40.J("MediaSessionStub", "Session operation cancelled", e3);
            vk6Var = new vk6(1);
        } catch (ExecutionException e4) {
            e = e4;
            q40.J("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i = -6;
            } else {
                i = -1;
            }
            vk6Var = new vk6(i);
        }
        x84.O(l74Var, r64Var, this.x, vk6Var);
    }

    public void b(or1 or1Var, int i) {
        String str;
        long j;
        Exception e;
        o51 e2;
        bk0 bk0Var;
        y51 y51Var;
        long j2;
        bk0 bk0VarA;
        s71 s71Var;
        y51 y51Var2 = (y51) this.y;
        z51 z51Var = (z51) this.z;
        int i2 = this.x;
        if (or1Var == null) {
            return;
        }
        ky kyVar = y51Var2.c;
        d23 d23Var = kyVar.a;
        or1Var.m0();
        kyVar.h(or1Var.y.a, "image_format");
        or1Var.H = d23Var.b.toString();
        il1 il1Var = d23Var.q;
        if (il1Var == null) {
            il1Var = z51Var.e;
        }
        boolean z = (i & 16) == 16;
        if ((il1Var == il1.x || (il1Var == il1.y && !z)) && (z51Var.f || !dq7.c(d23Var.b))) {
            u66 u66Var = d23Var.i;
            u66Var.getClass();
            or1Var.D = q23.o(u66Var, d23Var.h, or1Var, i2);
        }
        v13 v13Var = kyVar.l;
        d23 d23Var2 = kyVar.a;
        v13Var.t.getClass();
        int i3 = y51Var2.i;
        String str2 = "unknown";
        hz2 hz2Var = y51Var2.f;
        String str3 = "DecodeProducer";
        xb5 xb5Var = y51Var2.e;
        or1Var.m0();
        if ((or1Var.y != i91.a && (i & 1) != 1) || y51Var2.g || !or1.K(or1Var)) {
            return;
        }
        or1Var.m0();
        if (t73.d(or1Var.y, i91.c)) {
            or1Var.m0();
            long j3 = or1Var.B;
            or1Var.m0();
            if (j3 * ((long) or1Var.C) * ((long) BitmapUtil.getPixelSizeForBitmapConfig(hz2Var.a)) > 104857600) {
                or1Var.m0();
                int i4 = or1Var.B;
                or1Var.m0();
                int i5 = or1Var.C;
                Bitmap.Config config = hz2Var.a;
                StringBuilder sbN = dr0.n(i4, "Image is too big to attempt decoding: w = ", i5, ", h = ", ", pixel config = ");
                sbN.append(config);
                sbN.append(", max bitmap size = 104857600");
                IllegalStateException illegalStateException = new IllegalStateException(sbN.toString());
                xb5Var.e(kyVar, "DecodeProducer", illegalStateException, null);
                y51Var2.m(true);
                ((ad1) y51Var2).b.c(illegalStateException);
                return;
            }
        }
        or1Var.m0();
        sz2 sz2Var = or1Var.y;
        sz2Var.getClass();
        String str4 = sz2Var.a;
        or1Var.m0();
        int i6 = or1Var.B;
        or1Var.m0();
        String str5 = i6 + "x" + or1Var.C;
        String strValueOf = String.valueOf(or1Var.D);
        boolean z2 = (i & 1) == 1;
        boolean z3 = z2 && (i & 8) != 8;
        boolean z4 = (i & 4) == 4;
        k36 k36Var = d23Var2.h;
        if (k36Var != null) {
            str2 = k36Var.a + "x" + k36Var.b;
        }
        try {
            dc3 dc3Var = y51Var2.h;
            synchronized (dc3Var) {
                str = str2;
                j = dc3Var.i - dc3Var.h;
            }
            String string = d23Var2.b.toString();
            string.getClass();
            int iB = (z3 || z4) ? or1Var.B() : y51Var2.k(or1Var);
            q33 q33VarL = (z3 || z4) ? q33.d : y51Var2.l();
            xb5Var.c(kyVar, "DecodeProducer");
            try {
                try {
                    q33VarL.getClass();
                    try {
                        try {
                            bk0VarA = y51Var2.j.c.a(or1Var, iB, q33VarL, y51Var2.f);
                            try {
                                int i7 = or1Var.D != 1 ? i | 16 : i;
                                xb5Var.g(kyVar, "DecodeProducer", y51Var2.j(bk0VarA, j, q33VarL, z2, str4, str5, str2, strValueOf));
                                y51Var2.n(or1Var, bk0VarA, i3);
                                no2 no2Var = (no2) y51Var2.j.i.y;
                                if (bk0VarA == null) {
                                    s71Var = null;
                                } else {
                                    lp1 lp1Var = s71.B;
                                    no2Var.y();
                                    s71Var = new s71(bk0VarA, lp1Var, no2Var, null, true);
                                }
                                try {
                                    y51Var2.m((i7 & 1) == 1);
                                    ((ad1) y51Var2).b.e(i7, s71Var);
                                    s71.w(s71Var);
                                    or1Var.close();
                                } catch (Throwable th) {
                                    s71.w(s71Var);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                xb5Var = xb5Var;
                                z2 = z2;
                                str2 = str;
                                str3 = "DecodeProducer";
                                q33VarL = q33VarL;
                                str5 = str5;
                                y51Var = y51Var2;
                                j2 = j;
                                q33VarL.getClass();
                                y51 y51Var3 = y51Var;
                                xb5Var.e(kyVar, str3, e, y51Var3.j(bk0VarA, j2, q33VarL, z2, str4, str5, str2, strValueOf));
                                y51Var3.m(true);
                                ((ad1) y51Var3).b.c(e);
                                or1Var.close();
                            }
                        } catch (o51 e4) {
                            e2 = e4;
                            j = j;
                            bk0Var = null;
                            try {
                                or1 or1Var2 = e2.x;
                                o51 o51Var = e2;
                                y51Var = y51Var2;
                                try {
                                    j2 = j;
                                    try {
                                        g12.u(y51Var2.d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", new Object[]{o51Var.getMessage(), string, or1Var2.q(), Integer.valueOf(or1Var2.B())});
                                        throw o51Var;
                                    } catch (Exception e5) {
                                        e = e5;
                                        bk0VarA = bk0Var;
                                        q33VarL.getClass();
                                        y51 y51Var4 = y51Var;
                                        xb5Var.e(kyVar, str3, e, y51Var4.j(bk0VarA, j2, q33VarL, z2, str4, str5, str2, strValueOf));
                                        y51Var4.m(true);
                                        ((ad1) y51Var4).b.c(e);
                                        or1Var.close();
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    j2 = j;
                                    bk0VarA = bk0Var;
                                    q33VarL.getClass();
                                    y51 y51Var5 = y51Var;
                                    xb5Var.e(kyVar, str3, e, y51Var5.j(bk0VarA, j2, q33VarL, z2, str4, str5, str2, strValueOf));
                                    y51Var5.m(true);
                                    ((ad1) y51Var5).b.c(e);
                                    or1Var.close();
                                }
                            } catch (Exception e7) {
                                e = e7;
                                y51Var = y51Var2;
                                j2 = j;
                                bk0VarA = bk0Var;
                                q33VarL.getClass();
                                y51 y51Var6 = y51Var;
                                xb5Var.e(kyVar, str3, e, y51Var6.j(bk0VarA, j2, q33VarL, z2, str4, str5, str2, strValueOf));
                                y51Var6.m(true);
                                ((ad1) y51Var6).b.c(e);
                                or1Var.close();
                            }
                        } catch (Exception e8) {
                            e = e8;
                            j = j;
                            bk0Var = null;
                            y51Var = y51Var2;
                            j2 = j;
                            bk0VarA = bk0Var;
                            q33VarL.getClass();
                            y51 y51Var7 = y51Var;
                            xb5Var.e(kyVar, str3, e, y51Var7.j(bk0VarA, j2, q33VarL, z2, str4, str5, str2, strValueOf));
                            y51Var7.m(true);
                            ((ad1) y51Var7).b.c(e);
                            or1Var.close();
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (o51 e10) {
                    e2 = e10;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            or1Var.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c5 */
    public void c(r64 r64Var) {
        byte[] bArr;
        x74 x74Var = (x74) this.y;
        g54 g54Var = (g54) this.z;
        if (TextUtils.isEmpty(g54Var.x)) {
            q40.I("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = kq3.a;
        String str = g54Var.x;
        o54 o54Var = new o54();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        List list = Collections.EMPTY_LIST;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        n21 n21Var = new n21();
        n21Var.x = g54Var.F;
        v54 v54Var2 = new v54(n21Var);
        CharSequence charSequence = g54Var.y;
        c64 c64Var = new c64();
        c64Var.f = g54Var.z;
        c64Var.g = g54Var.A;
        c64Var.m = g54Var.D;
        c64Var.i = kq3.c(null);
        Bitmap bitmap = g54Var.B;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (g54Var.C == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        g54Var.C = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    q40.J("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = g54Var.C;
        }
        int i2 = 3;
        if (bArr != null) {
            c64Var.k = (byte[]) bArr.clone();
            c64Var.l = 3;
        }
        Bundle bundle = g54Var.E;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j == 0) {
                i2 = 0;
            } else if (j == 1) {
                i2 = 1;
            } else if (j == 2) {
                i2 = 2;
            } else if (j != 3) {
                if (j == 4) {
                    i2 = 4;
                } else if (j == 5) {
                    i2 = 5;
                } else if (j == 6) {
                    i2 = 6;
                } else {
                    i2 = 0;
                }
            }
            c64Var.p = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        c64Var.q = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            c64Var.G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            c64Var.I = e33.k(e33.k(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            c64Var.a = charSequence;
        } else {
            c64Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            c64Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            c64Var.H = bundle2;
        }
        c64Var.r = Boolean.TRUE;
        et3 et3VarL = x74Var.g.l(r64Var, e33.o(new y54(str2, new q54(o54Var), null, new t54(s54Var), new d64(c64Var), v54Var2)));
        et3VarL.h(new jl2(et3VarL, 0, new qi2(x74Var, r64Var, this.x)), zh1.x);
    }

    public void invoke(Object obj) {
        p55 p55Var = (p55) this.y;
        p55 p55Var2 = (p55) this.z;
        o55 o55Var = (o55) obj;
        int i = this.x;
        o55Var.b(i);
        o55Var.C(i, p55Var, p55Var2);
    }

    public Object k() {
        yh yhVar = (yh) this.y;
        ((n21) yhVar.d).E((pu) this.z, this.x + 1, false);
        return null;
    }

    public /* synthetic */ w51(Object obj, int i, Object obj2) {
        this.y = obj;
        this.z = obj2;
        this.x = i;
    }
}
