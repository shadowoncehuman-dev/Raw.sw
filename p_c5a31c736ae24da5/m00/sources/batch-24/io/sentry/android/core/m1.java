package io.sentry.android.core;

import io.sentry.r5;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m1 {
    public boolean a;
    public final Object b;
    public final Object c;

    public m1(SentryAndroidOptions sentryAndroidOptions) {
        this.c = new ArrayList();
        this.a = false;
        this.b = sentryAndroidOptions;
    }

    public static void d(BufferedInputStream bufferedInputStream, long j) {
        while (j > 0) {
            long jSkip = bufferedInputStream.skip(j);
            if (jSkip != 0) {
                j -= jSkip;
            } else {
                if (bufferedInputStream.read() == -1) {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
                j--;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058 */
    public l1 a(BufferedInputStream bufferedInputStream, int i, File file) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.b;
        l1 l1Var = null;
        try {
            k1 k1Var = new k1(bufferedInputStream, i);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(k1Var, StandardCharsets.UTF_8);
                try {
                    io.sentry.k2 k2Var = new io.sentry.k2(inputStreamReader);
                    io.sentry.vendor.gson.stream.a aVar = k2Var.x;
                    k2Var.l();
                    String strNextStringOrNull = null;
                    Date dateY = null;
                    while (aVar.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS = aVar.S();
                        int iHashCode = strS.hashCode();
                        if (iHashCode != 55126294) {
                            if (iHashCode == 1874684019 && strS.equals("platform")) {
                                strNextStringOrNull = k2Var.nextStringOrNull();
                            } else {
                                k2Var.x();
                            }
                        } else if (strS.equals("timestamp")) {
                            dateY = k2Var.Y(sentryAndroidOptions.getLogger());
                        } else {
                            k2Var.x();
                        }
                        if (strNextStringOrNull != null && dateY != null) {
                            break;
                        }
                    }
                    if ("native".equals(strNextStringOrNull) && dateY != null) {
                        l1Var = new l1(file, dateY.getTime());
                    }
                    inputStreamReader.close();
                    k1Var.close();
                    return l1Var;
                } catch (Throwable th) {
                    try {
                        inputStreamReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    k1Var.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            sentryAndroidOptions.getLogger().k(r5.DEBUG, th5, "Error parsing event JSON from: %s", file.getName());
            return null;
        }
    }

    public Properties b() {
        io.sentry.q2 q2Var = (io.sentry.q2) this.c;
        String str = (String) this.b;
        try {
            File file = new File(str.trim());
            if (!file.isFile() || !file.canRead()) {
                if (file.isFile()) {
                    if (!file.canRead()) {
                        q2Var.t(r5.ERROR, "Failed to load Sentry configuration since it is not readable: %s", new Object[]{str});
                    }
                } else if (this.a) {
                    q2Var.t(r5.ERROR, "Failed to load Sentry configuration since it is not a file or does not exist: %s", new Object[]{str});
                    return null;
                }
                return null;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                return properties;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            q2Var.k(r5.ERROR, th3, "Failed to load Sentry configuration from file: %s", new Object[]{str});
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 */
    public i18 c(String str) {
        try {
            Charset charset = StandardCharsets.UTF_8;
            InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(str.getBytes(charset)), charset);
            try {
                io.sentry.k2 k2Var = new io.sentry.k2(inputStreamReader);
                io.sentry.vendor.gson.stream.a aVar = k2Var.x;
                k2Var.l();
                int iNextInt = -1;
                String strNextStringOrNull = null;
                while (aVar.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS = aVar.S();
                    int iHashCode = strS.hashCode();
                    if (iHashCode != -1106363674) {
                        if (iHashCode == 3575610 && strS.equals("type")) {
                            strNextStringOrNull = k2Var.nextStringOrNull();
                        } else {
                            k2Var.x();
                        }
                    } else if (strS.equals("length")) {
                        iNextInt = k2Var.nextInt();
                    } else {
                        k2Var.x();
                    }
                    if (strNextStringOrNull != null && iNextInt >= 0) {
                        break;
                    }
                }
                if (iNextInt < 0) {
                    inputStreamReader.close();
                    return null;
                }
                i18 i18Var = new i18(strNextStringOrNull, iNextInt);
                inputStreamReader.close();
                return i18Var;
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            ((SentryAndroidOptions) this.b).getLogger().k(r5.DEBUG, th3, "Error parsing item header", new Object[0]);
            return null;
        }
        ((SentryAndroidOptions) this.b).getLogger().k(r5.DEBUG, th3, "Error parsing item header", new Object[0]);
        return null;
    }

    public m1(String str, io.sentry.q2 q2Var, boolean z) {
        this.b = str;
        this.c = q2Var;
        this.a = z;
    }
}
