package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e91 extends dx {
    public final int B;
    public final int C;
    public final d68 D;
    public final d68 E;
    public f31 F;
    public HttpURLConnection G;
    public InputStream H;
    public boolean I;
    public int J;
    public long K;
    public long L;

    public e91(int i, int i2, d68 d68Var) {
        super(true);
        this.B = i;
        this.C = i2;
        this.D = d68Var;
        this.E = new d68(16);
    }

    public final Uri b() {
        HttpURLConnection httpURLConnection = this.G;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        f31 f31Var = this.F;
        if (f31Var != null) {
            return f31Var.a;
        }
        return null;
    }

    public final void close() {
        try {
            InputStream inputStream = this.H;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = sq7.a;
                    throw new yu2(2000, 3, e);
                }
            }
            this.H = null;
            l();
            if (this.I) {
                this.I = false;
                c();
            }
            this.G = null;
            this.F = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.H = null;
            l();
            if (this.I) {
                this.I = false;
                c();
            }
            this.G = null;
            this.F = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    public final long e(f31 f31Var) throws yu2 {
        long jMax;
        String str;
        this.F = f31Var;
        this.L = 0L;
        this.K = 0L;
        g();
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            HttpURLConnection httpURLConnectionM = m(new URL(f31Var.a.toString()), f31Var.c, f31Var.d, f31Var.f, f31Var.g, (f31Var.i & 1) == 1, true, f31Var.e);
            long j = f31Var.g;
            long j2 = f31Var.f;
            this.G = httpURLConnectionM;
            this.J = httpURLConnectionM.getResponseCode();
            httpURLConnectionM.getResponseMessage();
            int i = this.J;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM.getHeaderFields();
                if (this.J == 416 && j2 == ov2.b(httpURLConnectionM.getHeaderField("Content-Range"))) {
                    this.I = true;
                    j(f31Var);
                    if (j != -1) {
                        return j;
                    }
                    return 0L;
                }
                InputStream errorStream = httpURLConnectionM.getErrorStream();
                try {
                    if (errorStream != null) {
                        p80.b(errorStream);
                    } else {
                        String str2 = sq7.a;
                    }
                } catch (IOException unused) {
                    String str3 = sq7.a;
                }
                l();
                throw new av2(this.J, this.J == 416 ? new z21(2008) : null, headerFields);
            }
            httpURLConnectionM.getContentType();
            if (this.J != 200 || j2 == 0) {
                j2 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionM.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j != -1) {
                this.K = j;
            } else {
                String headerField = httpURLConnectionM.getHeaderField("Content-Length");
                String headerField2 = httpURLConnectionM.getHeaderField("Content-Range");
                Pattern pattern = ov2.a;
                if (TextUtils.isEmpty(headerField)) {
                    jMax = -1;
                } else {
                    try {
                        jMax = Long.parseLong(headerField);
                    } catch (NumberFormatException unused2) {
                        q40.l("HttpUtil", "Unexpected Content-Length [" + headerField + "]");
                        jMax = -1;
                    }
                }
                if (!TextUtils.isEmpty(headerField2)) {
                    Matcher matcher = ov2.a.matcher(headerField2);
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(2);
                            strGroup.getClass();
                            long j3 = Long.parseLong(strGroup);
                            String strGroup2 = matcher.group(1);
                            strGroup2.getClass();
                            str = "]";
                            long j4 = (j3 - Long.parseLong(strGroup2)) + 1;
                            if (jMax < 0) {
                                jMax = j4;
                            } else if (jMax != j4) {
                                try {
                                    q40.I("HttpUtil", "Inconsistent headers [" + headerField + "] [" + headerField2 + str);
                                    jMax = Math.max(jMax, j4);
                                } catch (NumberFormatException unused3) {
                                    q40.l("HttpUtil", "Unexpected Content-Range [" + headerField2 + str);
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            str = "]";
                        }
                    }
                }
                this.K = jMax != -1 ? jMax - j2 : -1L;
            }
            try {
                this.H = httpURLConnectionM.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.H = new GZIPInputStream(this.H);
                }
                this.I = true;
                j(f31Var);
                try {
                    o(j2);
                    return this.K;
                } catch (IOException e) {
                    l();
                    if (e instanceof yu2) {
                        throw ((yu2) e);
                    }
                    throw new yu2(2000, 1, e);
                }
            } catch (IOException e2) {
                l();
                throw new yu2(2000, 1, e2);
            }
        } catch (IOException e3) {
            l();
            throw yu2.a(1, e3);
        }
    }

    public final void l() {
        HttpURLConnection httpURLConnection = this.G;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                q40.m("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final HttpURLConnection m(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.B);
        httpURLConnection.setReadTimeout(this.C);
        HashMap map2 = new HashMap();
        d68 d68Var = this.D;
        if (d68Var != null) {
            map2.putAll(d68Var.u());
        }
        map2.putAll(this.E.u());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = ov2.a(j, j2);
        if (strA != null) {
            httpURLConnection.setRequestProperty("Range", strA);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(f31.b(i));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void o(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096L);
            InputStream inputStream = this.H;
            String str = sq7.a;
            int i = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new yu2(2000, 1, new InterruptedIOException());
            }
            if (i == -1) {
                throw new yu2(2008);
            }
            j -= (long) i;
            a(i);
        }
    }

    public final Map q() {
        HttpURLConnection httpURLConnection = this.G;
        return httpURLConnection == null ? l06.D : new d91(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 */
    public final int read(byte[] bArr, int i, int i2) throws yu2 {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.K;
            if (j != -1) {
                long j2 = j - this.L;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.H;
                    String str = sq7.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.L += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.H;
                String str2 = sq7.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.L += (long) i3;
                    a(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = sq7.a;
            throw yu2.a(2, e);
        }
    }
}
