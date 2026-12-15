package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import com.canhub.cropper.CropImageActivity;
import com.canhub.cropper.CropImageView;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.video.FullscreenPlayerActivity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class js implements f6, JNINoArgsFunctionBody, i7, jh6, mt3, zb1, d00, e46, w16, n75, gc5, t95, JNIFunctionBody, k74, v84, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ js(y9 y9Var, au3 au3Var, b64 b64Var, IOException iOException, boolean z) {
        this.x = 10;
        this.y = b64Var;
    }

    @Override // defpackage.n75
    public void a(boolean z) {
        FullscreenPlayerActivity fullscreenPlayerActivity = (FullscreenPlayerActivity) this.y;
        int i = FullscreenPlayerActivity.I;
        fullscreenPlayerActivity.finish();
    }

    public void accept(Object obj) {
        ((p75) obj).a((b55) this.y);
    }

    public boolean apply(Object obj) {
        Uri uri = (Uri) this.y;
        ja0 ja0Var = (ja0) obj;
        ja0Var.getClass();
        return ja0Var.a(uri);
    }

    public long b(long j) {
        ma2 ma2Var = (ma2) this.y;
        return sq7.k((j * ((long) ma2Var.e)) / 1000000, 0L, ma2Var.j - 1);
    }

    public void c(Object obj) {
        j18 j18Var = (j18) this.y;
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        ((za2) j18Var.y).c(bArr);
    }

    public void d(long j, long j2, boolean z) {
        fw4 fw4Var = ((io2) this.y).b;
        if (fw4Var != null) {
            fw4Var.d(j, j2, z);
        }
    }

    public void e(q64 q64Var, int i) {
        q64Var.f(i, (m55) this.y);
    }

    public boolean f(View view) {
        return ((j40) this.y).c();
    }

    @Override // defpackage.jh6
    public boolean g() {
        gz0 gz0Var = (gz0) this.y;
        jh6 jh6Var = gz0Var.H0;
        boolean zG = jh6Var != null ? jh6Var.g() : false;
        zp0 zp0Var = gz0Var.J0;
        if (zp0Var.x) {
            ((fz0) zp0Var.A).f();
            zp0Var.x = false;
        }
        return zG;
    }

    public void h(Object obj) {
        Uri data;
        k71 k71Var = (k71) this.y;
        h7 h7Var = (h7) obj;
        CropImageActivity cropImageActivity = (CropImageActivity) ((jm4) k71Var.y).y;
        h7Var.getClass();
        if (h7Var.x != -1) {
            cropImageActivity.v();
            return;
        }
        Intent intent = h7Var.y;
        if (intent == null || (data = intent.getData()) == null) {
            data = (Uri) k71Var.B;
        }
        if (data == null) {
            cropImageActivity.v();
            return;
        }
        cropImageActivity.W = data;
        CropImageView cropImageView = cropImageActivity.Y;
        if (cropImageView != null) {
            cropImageView.setImageUriAsync(data);
        }
    }

    @Override // defpackage.w16
    public void i(long j, y05 y05Var) {
        e74.e(j, y05Var, ((nh2) this.y).L);
    }

    public void invoke(Object obj) {
        int i = this.x;
        Object obj2 = this.y;
        switch (i) {
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                ((z9) obj).c((u45) obj2);
                break;
            case 9:
                ((z9) obj).e((f61) obj2);
                break;
            case 10:
                ((z9) obj).d((b64) obj2);
                break;
            case 11:
            default:
                ((o55) obj).N((jd4) obj2);
                break;
            case 12:
                ((o55) obj).l((vd7) obj2);
                break;
            case 13:
                ((o55) obj).k((yn) obj2);
                break;
            case 14:
                ((o55) obj).y((my0) obj2);
                break;
            case 15:
                ((o55) obj).D(((rx1) obj2).x.T);
                break;
        }
    }

    public g06 j(int i, md7 md7Var, int[] iArr) {
        wb1 wb1Var = (wb1) this.y;
        b33 b33VarJ = e33.j();
        for (int i2 = 0; i2 < md7Var.a; i2++) {
            b33VarJ.c(new tb1(i, md7Var, i2, wb1Var, iArr[i2]));
        }
        return b33VarJ.g();
    }

    public ud0 k(n21 n21Var) throws IOException {
        Exception e;
        Exception e2;
        vd0 vd0Var = (vd0) this.y;
        URL url = (URL) n21Var.x;
        String strR = f66.r("CctTransportBackend");
        if (Log.isLoggable(strR, 4)) {
            Log.i(strR, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(vd0Var.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.9 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) n21Var.z;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    j18 j18Var = vd0Var.a;
                    tt ttVar = (tt) n21Var.y;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    gd3 gd3Var = (gd3) j18Var.y;
                    cf3 cf3Var = new cf3(bufferedWriter, gd3Var.a, gd3Var.b, gd3Var.c, gd3Var.d);
                    cf3Var.f(ttVar);
                    cf3Var.h();
                    cf3Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strR2 = f66.r("CctTransportBackend");
                    if (Log.isLoggable(strR2, 4)) {
                        Log.i(strR2, String.format("Status Code: %d", numValueOf));
                    }
                    f66.k("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    f66.k("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new ud0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new ud0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            ud0 ud0Var = new ud0(responseCode, null, fu.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return ud0Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (ConnectException e3) {
            e2 = e3;
            f66.l("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new ud0(500, null, 0L);
        } catch (UnknownHostException e4) {
            e2 = e4;
            f66.l("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new ud0(500, null, 0L);
        } catch (IOException e5) {
            e = e5;
            f66.l("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ud0(400, null, 0L);
        } catch (zr1 e6) {
            e = e6;
            f66.l("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ud0(400, null, 0L);
        }
    }

    public boolean l(no2 no2Var, int i, Bundle bundle) {
        qs0 pm4Var;
        vf vfVar = (vf) this.y;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((g53) no2Var.x).d();
                Parcelable parcelable = (Parcelable) ((g53) no2Var.x).m();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        g53 g53Var = (g53) no2Var.x;
        ClipData clipData = new ClipData(g53Var.getDescription(), new ClipData.Item(g53Var.c()));
        if (i2 >= 31) {
            pm4Var = new pm4(clipData, 2);
        } else {
            rs0 rs0Var = new rs0();
            rs0Var.y = clipData;
            rs0Var.z = 2;
            pm4Var = rs0Var;
        }
        pm4Var.a(g53Var.f());
        pm4Var.setExtras(bundle);
        return nw7.l(vfVar, pm4Var.build()) == null;
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        return l74Var.l(r64Var, (e33) this.y);
    }

    public /* synthetic */ js(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public /* synthetic */ js(y9 y9Var, Object obj, int i) {
        this.x = i;
        this.y = obj;
    }

    public Object invoke() {
        return uo4.h(6, ((nq0) this.y).b.invoke());
    }

    public Object invoke(Object[] objArr) {
        kh khVar = (kh) this.y;
        objArr.getClass();
        khVar.invoke();
        return Unit.INSTANCE;
    }
}
