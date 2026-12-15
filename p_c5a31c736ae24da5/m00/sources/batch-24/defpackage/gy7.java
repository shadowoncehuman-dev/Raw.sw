package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gy7 implements Runnable {
    public final Object A;
    public final Serializable B;
    public final Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ int x = 1;
    public final Serializable y;
    public final Object z;

    public gy7(dh8 dh8Var, String str, URL url, byte[] bArr, Map map, ah8 ah8Var) {
        Objects.requireNonNull(dh8Var);
        this.D = dh8Var;
        lq7.i(str);
        lq7.l(url);
        this.y = url;
        this.z = bArr;
        this.A = ah8Var;
        this.B = str;
        this.C = map;
    }

    public void a(int i, IOException iOException, byte[] bArr, Map map) {
        ii8 ii8Var = ((ni8) ((ko8) ((kl8) this.D)).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new sk1(this, i, iOException, bArr, map));
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:177:0x0313 */
    /* JADX WARN: Code duplicated, block: B:195:0x016f */
    /* JADX WARN: Code duplicated, block: B:198:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:200:0x02fe */
    /* JADX WARN: Code duplicated, block: B:206:0x014b */
    /* JADX WARN: Code duplicated, block: B:82:0x0160 */
    /* JADX WARN: Code duplicated, block: B:92:0x0184 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [gy7] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        int responseCode;
        HttpURLConnection httpURLConnection;
        IOException iOException;
        ug8 ug8Var;
        ii8 ii8Var;
        Throwable th2;
        Throwable th3;
        InputStream inputStream;
        Throwable th4;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection2;
        ?? r6;
        IOException iOException2;
        OutputStream outputStream2;
        ?? r5;
        Throwable th5;
        IOException e;
        String str;
        Object obj;
        String str2;
        Throwable th6;
        InputStream inputStream2;
        int i = this.x;
        String str3 = "Content-Encoding";
        Object obj2 = this.z;
        Object obj3 = this.C;
        Serializable serializable = this.y;
        Object obj4 = this.D;
        int responseCode2 = 0;
        Object obj5 = this.A;
        Serializable serializable2 = this.B;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                CountDownLatch countDownLatch = (CountDownLatch) obj2;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                if (!atomicInteger.compareAndSet(0, 1)) {
                    countDownLatch.countDown();
                    return;
                }
                try {
                    ((oc7) obj5).c((AtomicBoolean) serializable2);
                    break;
                } catch (Throwable th7) {
                    try {
                        ((AtomicReference) obj4).set(th7);
                    } finally {
                        atomicInteger.set(2);
                        atomicBoolean.set(true);
                        countDownLatch.countDown();
                    }
                    break;
                }
                atomicInteger.set(2);
                boolean z = true;
                return;
            case 1:
                OutputStream outputStream3 = null;
                Map map = null;
                outputStream = null;
                outputStream3 = null;
                outputStream = null;
                outputStream3 = null;
                OutputStream outputStream4 = null;
                String str4 = (String) serializable2;
                dh8 dh8Var = (dh8) obj4;
                ni8 ni8Var = (ni8) ((ko8) dh8Var).y;
                ni8 ni8Var2 = (ni8) ((ko8) dh8Var).y;
                ii8 ii8Var2 = ni8Var.D;
                ni8.g(ii8Var2);
                ii8Var2.k1();
                try {
                    URLConnection uRLConnectionOpenConnection = ((URL) serializable).openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    ni8Var2.getClass();
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        Map map2 = (Map) obj3;
                        if (map2 != null) {
                            for (Map.Entry entry : map2.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        byte[] bArr = (byte[]) obj2;
                        if (bArr != null) {
                            dh8 dh8Var2 = ((eo8) dh8Var).z.D;
                            fp8.R(dh8Var2);
                            byte[] bArrS1 = dh8Var2.S1(bArr);
                            yg8 yg8Var = ni8Var2.C;
                            ni8.g(yg8Var);
                            a20 a20Var = yg8Var.L;
                            int length = bArrS1.length;
                            a20Var.c(Integer.valueOf(length), "Uploading data. size");
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            httpURLConnection.connect();
                            OutputStream outputStream5 = httpURLConnection.getOutputStream();
                            try {
                                outputStream5.write(bArrS1);
                                outputStream5.close();
                            } catch (IOException e2) {
                                iOException = e2;
                                responseCode = 0;
                                outputStream4 = outputStream5;
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.close();
                                    } catch (IOException e3) {
                                        yg8 yg8Var2 = ni8Var2.C;
                                        ni8.g(yg8Var2);
                                        yg8Var2.D.d(yg8.o1(str4), e3, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                ii8Var = ni8Var2.D;
                                ni8.g(ii8Var);
                                ug8Var = new ug8((String) serializable2, (ah8) obj5, responseCode, iOException, null, 0);
                                ii8Var.p1(ug8Var);
                                return;
                            } catch (Throwable th8) {
                                th2 = th8;
                                responseCode = 0;
                                outputStream3 = outputStream5;
                                httpURLConnection = httpURLConnection;
                                th = th2;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.close();
                                    } catch (IOException e4) {
                                        yg8 yg8Var3 = ni8Var2.C;
                                        ni8.g(yg8Var3);
                                        yg8Var3.D.d(yg8.o1(str4), e4, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                ii8 ii8Var3 = ni8Var2.D;
                                ni8.g(ii8Var3);
                                ii8Var3.p1(new ug8((String) serializable2, (ah8) obj5, responseCode, null, null, map));
                                throw th;
                            }
                        }
                        responseCode = httpURLConnection.getResponseCode();
                        try {
                            try {
                                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    inputStream = httpURLConnection.getInputStream();
                                    try {
                                        byte[] bArr2 = new byte[1024];
                                        while (true) {
                                            int i2 = inputStream.read(bArr2);
                                            if (i2 <= 0) {
                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                inputStream.close();
                                                httpURLConnection.disconnect();
                                                ii8Var = ni8Var2.D;
                                                ni8.g(ii8Var);
                                                ug8Var = new ug8((String) serializable2, (ah8) obj5, responseCode, null, byteArray, headerFields);
                                                ii8Var.p1(ug8Var);
                                                return;
                                            }
                                            byteArrayOutputStream.write(bArr2, 0, i2);
                                        }
                                    } catch (Throwable th9) {
                                        th3 = th9;
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        throw th3;
                                    }
                                } catch (Throwable th10) {
                                    th3 = th10;
                                    inputStream = null;
                                }
                            } catch (IOException e5) {
                                iOException = e5;
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.close();
                                    } catch (IOException e6) {
                                        yg8 yg8Var4 = ni8Var2.C;
                                        ni8.g(yg8Var4);
                                        yg8Var4.D.d(yg8.o1(str4), e6, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                ii8Var = ni8Var2.D;
                                ni8.g(ii8Var);
                                ug8Var = new ug8((String) serializable2, (ah8) obj5, responseCode, iOException, null, 0);
                                break;
                            } catch (Throwable th11) {
                                th2 = th11;
                                httpURLConnection = httpURLConnection;
                                th = th2;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.close();
                                    } catch (IOException e7) {
                                        yg8 yg8Var5 = ni8Var2.C;
                                        ni8.g(yg8Var5);
                                        yg8Var5.D.d(yg8.o1(str4), e7, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                ii8 ii8Var4 = ni8Var2.D;
                                ni8.g(ii8Var4);
                                ii8Var4.p1(new ug8((String) serializable2, (ah8) obj5, responseCode, null, null, map));
                                throw th;
                            }
                        } catch (IOException e8) {
                            iOException = e8;
                            if (outputStream4 != null) {
                                try {
                                    outputStream4.close();
                                } catch (IOException e9) {
                                    yg8 yg8Var6 = ni8Var2.C;
                                    ni8.g(yg8Var6);
                                    yg8Var6.D.d(yg8.o1(str4), e9, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            ii8Var = ni8Var2.D;
                            ni8.g(ii8Var);
                            ug8Var = new ug8((String) serializable2, (ah8) obj5, responseCode, iOException, null, 0);
                            break;
                        } catch (Throwable th12) {
                            th2 = th12;
                            th = th2;
                            if (outputStream3 != null) {
                                try {
                                    outputStream3.close();
                                } catch (IOException e10) {
                                    yg8 yg8Var7 = ni8Var2.C;
                                    ni8.g(yg8Var7);
                                    yg8Var7.D.d(yg8.o1(str4), e10, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            ii8 ii8Var5 = ni8Var2.D;
                            ni8.g(ii8Var5);
                            ii8Var5.p1(new ug8((String) serializable2, (ah8) obj5, responseCode, null, null, map));
                            throw th;
                        }
                    } catch (IOException e11) {
                        iOException = e11;
                        responseCode = 0;
                    } catch (Throwable th13) {
                        th2 = th13;
                        responseCode = 0;
                    }
                } catch (IOException e12) {
                    iOException = e12;
                    responseCode = 0;
                    httpURLConnection = null;
                } catch (Throwable th14) {
                    th = th14;
                    responseCode = 0;
                    httpURLConnection = null;
                    map = null;
                }
                break;
            default:
                String str5 = (String) serializable2;
                kl8 kl8Var = (kl8) obj4;
                ni8 ni8Var3 = (ni8) ((ko8) kl8Var).y;
                ni8 ni8Var4 = (ni8) ((ko8) kl8Var).y;
                ii8 ii8Var6 = ni8Var3.D;
                ni8.g(ii8Var6);
                ii8Var6.k1();
                try {
                    URLConnection uRLConnectionOpenConnection2 = ((URL) serializable).openConnection();
                    if (!(uRLConnectionOpenConnection2 instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
                    httpURLConnection2.setDefaultUseCaches(false);
                    ni8Var4.getClass();
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(61000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setDoInput(true);
                    try {
                        try {
                            Map map3 = (Map) obj3;
                            if (map3 != null) {
                                for (Map.Entry entry2 : map3.entrySet()) {
                                    httpURLConnection2.addRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            }
                            byte[] bArr3 = (byte[]) obj2;
                            if (bArr3 != null) {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                                    gZIPOutputStream.write(bArr3);
                                    gZIPOutputStream.close();
                                    byteArrayOutputStream2.close();
                                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                    yg8 yg8Var8 = ni8Var4.C;
                                    ni8.g(yg8Var8);
                                    a20 a20Var2 = yg8Var8.L;
                                    int length2 = byteArray2.length;
                                    a20Var2.c(Integer.valueOf(length2), "Uploading data. size");
                                    httpURLConnection2.setDoOutput(true);
                                    httpURLConnection2.addRequestProperty("Content-Encoding", "gzip");
                                    httpURLConnection2.setFixedLengthStreamingMode(length2);
                                    httpURLConnection2.connect();
                                    outputStream = httpURLConnection2.getOutputStream();
                                    try {
                                        outputStream.write(byteArray2);
                                        outputStream.close();
                                    } catch (IOException e13) {
                                        iOException2 = e13;
                                        outputStream2 = outputStream;
                                        httpURLConnection2 = httpURLConnection2;
                                        r5 = 0;
                                        if (outputStream2 != null) {
                                            try {
                                                outputStream2.close();
                                            } catch (IOException e14) {
                                                yg8 yg8Var9 = ni8Var4.C;
                                                ni8.g(yg8Var9);
                                                yg8Var9.D.d(yg8.o1(str5), e14, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                            break;
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        a(responseCode2, iOException2, null, r5);
                                        return;
                                    } catch (Throwable th15) {
                                        th5 = th15;
                                        httpURLConnection2 = httpURLConnection2;
                                        obj = null;
                                        th4 = th5;
                                        r6 = obj;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e15) {
                                                yg8 yg8Var10 = ni8Var4.C;
                                                ni8.g(yg8Var10);
                                                yg8Var10.D.d(yg8.o1(str5), e15, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                            break;
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        a(responseCode2, null, null, r6);
                                        throw th4;
                                    }
                                } catch (IOException e16) {
                                    yg8 yg8Var11 = ni8Var4.C;
                                    ni8.g(yg8Var11);
                                    yg8Var11.D.c(e16, "Failed to gzip post request content");
                                    throw e16;
                                }
                            }
                            responseCode2 = httpURLConnection2.getResponseCode();
                            try {
                                try {
                                    Map<String, List<String>> headerFields2 = httpURLConnection2.getHeaderFields();
                                    try {
                                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                        inputStream2 = httpURLConnection2.getInputStream();
                                        try {
                                            byte[] bArr4 = new byte[1024];
                                            while (true) {
                                                int i3 = inputStream2.read(bArr4);
                                                if (i3 <= 0) {
                                                    byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                                    inputStream2.close();
                                                    httpURLConnection2.disconnect();
                                                    a(responseCode2, null, byteArray3, headerFields2);
                                                    return;
                                                }
                                                byteArrayOutputStream3.write(bArr4, 0, i3);
                                            }
                                        } catch (Throwable th16) {
                                            th6 = th16;
                                            if (inputStream2 != null) {
                                                inputStream2.close();
                                            }
                                            throw th6;
                                        }
                                    } catch (Throwable th17) {
                                        th6 = th17;
                                        inputStream2 = null;
                                    }
                                } catch (IOException e17) {
                                    e = e17;
                                    str2 = null;
                                    str = str2;
                                    iOException2 = e;
                                    outputStream2 = null;
                                    r5 = str;
                                    if (outputStream2 != null) {
                                        try {
                                            outputStream2.close();
                                        } catch (IOException e18) {
                                            yg8 yg8Var12 = ni8Var4.C;
                                            ni8.g(yg8Var12);
                                            yg8Var12.D.d(yg8.o1(str5), e18, "Error closing HTTP compressed POST connection output stream. appId");
                                        }
                                        break;
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    a(responseCode2, iOException2, null, r5);
                                    return;
                                } catch (Throwable th18) {
                                    th5 = th18;
                                    responseCode2 = responseCode2;
                                    outputStream = null;
                                    obj = null;
                                    th4 = th5;
                                    r6 = obj;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException e19) {
                                            yg8 yg8Var13 = ni8Var4.C;
                                            ni8.g(yg8Var13);
                                            yg8Var13.D.d(yg8.o1(str5), e19, "Error closing HTTP compressed POST connection output stream. appId");
                                        }
                                        break;
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    a(responseCode2, null, null, r6);
                                    throw th4;
                                }
                            } catch (IOException e20) {
                                e = e20;
                                str2 = str3;
                                str = str2;
                                iOException2 = e;
                                outputStream2 = null;
                                r5 = str;
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.close();
                                    } catch (IOException e110) {
                                        yg8 yg8Var14 = ni8Var4.C;
                                        ni8.g(yg8Var14);
                                        yg8Var14.D.d(yg8.o1(str5), e110, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, iOException2, null, r5);
                                return;
                            } catch (Throwable th19) {
                                th5 = th19;
                                responseCode2 = responseCode2;
                                obj = "Content-Encoding";
                                outputStream = null;
                                httpURLConnection2 = httpURLConnection2;
                                th4 = th5;
                                r6 = obj;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e111) {
                                        yg8 yg8Var15 = ni8Var4.C;
                                        ni8.g(yg8Var15);
                                        yg8Var15.D.d(yg8.o1(str5), e111, "Error closing HTTP compressed POST connection output stream. appId");
                                    }
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, null, null, r6);
                                throw th4;
                            }
                        } catch (IOException e21) {
                            e = e21;
                            str = null;
                        }
                    } catch (Throwable th20) {
                        th5 = th20;
                    }
                } catch (IOException e22) {
                    iOException2 = e22;
                    outputStream2 = null;
                    httpURLConnection2 = null;
                } catch (Throwable th21) {
                    th4 = th21;
                    outputStream = null;
                    httpURLConnection2 = null;
                    r6 = 0;
                }
                break;
        }
    }

    public gy7(kl8 kl8Var, String str, URL url, byte[] bArr, HashMap map, il8 il8Var) {
        Objects.requireNonNull(kl8Var);
        this.D = kl8Var;
        lq7.i(str);
        this.y = url;
        this.z = bArr;
        this.A = il8Var;
        this.B = str;
        this.C = map;
    }

    public gy7(AtomicInteger atomicInteger, CountDownLatch countDownLatch, oc7 oc7Var, AtomicBoolean atomicBoolean, AtomicReference atomicReference, AtomicBoolean atomicBoolean2) {
        this.y = atomicInteger;
        this.z = countDownLatch;
        this.A = oc7Var;
        this.B = atomicBoolean;
        this.D = atomicReference;
        this.C = atomicBoolean2;
    }
}
