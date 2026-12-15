package defpackage;

import android.webkit.URLUtil;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w52 {
    public static final yv4 a = new yv4();

    /* JADX WARN: Code duplicated, block: B:76:0x01bc */
    /* JADX WARN: Code duplicated, block: B:7:0x001d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x01f4: MOVE (r2 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:501), block:B:102:0x01f3 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [m46] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    public static final Object a(URI uri, FileSystemPath fileSystemPath, DownloadOptions downloadOptions, String str, xe1 xe1Var, s62 s62Var, tt0 tt0Var) throws MalformedURLException {
        s52 s52Var;
        Throwable th;
        Throwable th2;
        ?? r4;
        s62 s62Var2;
        URI uri2;
        Map headers;
        ?? r5;
        boolean zI;
        fr2 fr2Var;
        String str2;
        File file;
        InputStream inputStreamE;
        Throwable th3;
        FileOutputStream fileOutputStream;
        Throwable th4;
        Throwable th5;
        xe1 xe1Var2;
        ?? r3;
        InputStream inputStream;
        String str3;
        ?? r6;
        FileOutputStream fileOutputStream2;
        Throwable th6;
        FileSystemPath fileSystemPath2 = fileSystemPath;
        DownloadOptions downloadOptions2 = downloadOptions;
        String str4 = str;
        xe1 xe1Var3 = xe1Var;
        if (tt0Var instanceof s52) {
            s52Var = (s52) tt0Var;
            int i = s52Var.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                s52Var.I = i - Integer.MIN_VALUE;
            } else {
                s52Var = new s52(tt0Var);
            }
        } else {
            s52Var = new s52(tt0Var);
        }
        ?? r7 = s52Var.H;
        int i2 = s52Var.I;
        Object obj = ov0.x;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            tn2.C(r7);
                            fileSystemPath2.M0(s42.y);
                            nc1 nc1Var = new nc1(5);
                            URL url = uri.toURL();
                            url.getClass();
                            nc1Var.s(url);
                            if (downloadOptions2 != null && (headers = downloadOptions2.getHeaders()) != null) {
                                for (Map.Entry entry : headers.entrySet()) {
                                    nc1Var.a((String) entry.getKey(), (String) entry.getValue());
                                }
                            }
                            sa6 sa6VarC = nc1Var.c();
                            s52Var.x = uri;
                            s52Var.y = fileSystemPath2;
                            s52Var.z = downloadOptions2;
                            s52Var.A = str4;
                            s52Var.B = xe1Var3;
                            s52Var.C = s62Var;
                            s52Var.I = 1;
                            xc0 xc0Var = new xc0(1, ej2.u(s52Var));
                            xc0Var.u();
                            yv4 yv4Var = a;
                            yv4Var.getClass();
                            qv5 qv5Var = new qv5(yv4Var, sa6VarC, false);
                            if (str4 != null) {
                                xe1Var3.getClass();
                                xe1Var3.a.put(str4, qv5Var);
                            }
                            xc0Var.w(new t52(qv5Var, str4, xe1Var3, 0));
                            qv5Var.d(new mr1(xc0Var));
                            Object objS = xc0Var.s();
                            if (objS != obj) {
                                s62Var2 = s62Var;
                                uri2 = uri;
                                r5 = objS;
                            }
                            return obj;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fileOutputStream2 = s52Var.G;
                            inputStream = s52Var.F;
                            file = s52Var.E;
                            m46 m46Var = s52Var.D;
                            xe1Var2 = s52Var.B;
                            str3 = s52Var.A;
                            try {
                                tn2.C(r7);
                                r6 = m46Var;
                                fileOutputStream = fileOutputStream2;
                                inputStreamE = inputStream;
                                r7 = r6;
                                str4 = str3;
                                xe1Var3 = xe1Var2;
                                try {
                                    qj8.f(fileOutputStream, null);
                                    qj8.f(inputStreamE, null);
                                    URI uri3 = file.toURI();
                                    qj8.f(r7, null);
                                    uri3.getClass();
                                    if (str4 != null) {
                                        xe1Var3.getClass();
                                        xe1Var3.a.remove(str4);
                                    }
                                    return uri3;
                                } catch (Throwable th7) {
                                    th3 = th7;
                                    th6 = th3;
                                    r7 = r7;
                                    try {
                                        throw th6;
                                    } catch (Throwable th8) {
                                        qj8.f(inputStreamE, th6);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                fileOutputStream = fileOutputStream2;
                                th5 = th9;
                                r3 = m46Var;
                                try {
                                    throw th5;
                                } catch (Throwable th10) {
                                    try {
                                        qj8.f(fileOutputStream, th5);
                                        throw th10;
                                    } catch (Throwable th11) {
                                        th6 = th11;
                                        inputStreamE = inputStream;
                                        r7 = r3;
                                        str4 = str3;
                                        xe1Var3 = xe1Var2;
                                        try {
                                            throw th6;
                                        } catch (Throwable th12) {
                                            qj8.f(inputStreamE, th6);
                                            throw th12;
                                        }
                                    }
                                }
                            }
                        }
                        s62 s62Var3 = s52Var.C;
                        xe1 xe1Var4 = s52Var.B;
                        str4 = s52Var.A;
                        DownloadOptions downloadOptions3 = s52Var.z;
                        FileSystemPath fileSystemPath3 = s52Var.y;
                        uri2 = s52Var.x;
                        tn2.C(r7);
                        xe1Var3 = xe1Var4;
                        downloadOptions2 = downloadOptions3;
                        s62Var2 = s62Var3;
                        fileSystemPath2 = fileSystemPath3;
                        r5 = r7;
                        if (!zI) {
                            throw new el7("response has status: " + ((m46) r7).A);
                        }
                        file = fileSystemPath2 instanceof FileSystemDirectory ? new File(fileSystemPath2.I0(), URLUtil.guessFileName(uri2.toString(), fr2Var.a("content-disposition"), fr2Var.a("content-type"))) : fileSystemPath2.I0();
                        if ((downloadOptions2 == null || !downloadOptions2.getIdempotent()) && file.exists()) {
                            throw new dg1();
                        }
                        o46 o46Var = ((m46) r7).D;
                        if (o46Var == null) {
                            throw new el7("response body is null");
                        }
                        inputStreamE = o46Var.e();
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                if (str4 != null) {
                                    try {
                                        long jQ = o46Var.q();
                                        s52Var.x = null;
                                        s52Var.y = null;
                                        s52Var.z = null;
                                        s52Var.A = str4;
                                        s52Var.B = xe1Var3;
                                        s52Var.C = null;
                                        s52Var.D = r7;
                                        s52Var.E = file;
                                        s52Var.F = inputStreamE;
                                        s52Var.G = fileOutputStream;
                                        s52Var.I = 2;
                                        u52 u52Var = u52.x;
                                        ra1 ra1Var = xj1.a;
                                        String str5 = str4;
                                        Object objF = qj8.F(m91.x, new v52(inputStreamE, fileOutputStream, u52Var, s62Var2, str5, jQ, null), s52Var);
                                        if (objF != obj) {
                                            objF = Unit.INSTANCE;
                                        }
                                        if (objF != obj) {
                                            xe1Var2 = xe1Var3;
                                            r6 = r7;
                                            inputStream = inputStreamE;
                                            fileOutputStream2 = fileOutputStream;
                                            str3 = str5;
                                            fileOutputStream = fileOutputStream2;
                                            inputStreamE = inputStream;
                                            r7 = r6;
                                            str4 = str3;
                                            xe1Var3 = xe1Var2;
                                        }
                                        return obj;
                                    } catch (Throwable th13) {
                                        th4 = th13;
                                        String str6 = str4;
                                        th5 = th4;
                                        xe1Var2 = xe1Var3;
                                        r3 = r7;
                                        inputStream = inputStreamE;
                                        str3 = str6;
                                        try {
                                            throw th5;
                                        } catch (Throwable th14) {
                                            try {
                                                qj8.f(fileOutputStream, th5);
                                                throw th14;
                                            } catch (Throwable th15) {
                                                th6 = th15;
                                                inputStreamE = inputStream;
                                                r7 = r3;
                                                str4 = str3;
                                                xe1Var3 = xe1Var2;
                                                try {
                                                    throw th6;
                                                } catch (Throwable th16) {
                                                    qj8.f(inputStreamE, th6);
                                                    throw th16;
                                                }
                                            }
                                        }
                                    }
                                }
                                String str7 = str4;
                                new Long(a51.d(inputStreamE, fileOutputStream, 8192));
                                str4 = str7;
                                r7 = r7;
                                try {
                                    qj8.f(fileOutputStream, null);
                                    qj8.f(inputStreamE, null);
                                    URI uri4 = file.toURI();
                                    qj8.f(r7, null);
                                    uri4.getClass();
                                    if (str4 != null) {
                                        xe1Var3.getClass();
                                        xe1Var3.a.remove(str4);
                                    }
                                    return uri4;
                                } catch (Throwable th17) {
                                    th3 = th17;
                                    th6 = th3;
                                    r7 = r7;
                                    try {
                                        throw th6;
                                    } catch (Throwable th18) {
                                        qj8.f(inputStreamE, th6);
                                        throw th18;
                                    }
                                }
                            } catch (Throwable th19) {
                                th4 = th19;
                            }
                        } catch (Throwable th20) {
                            th3 = th20;
                            th6 = th3;
                            r7 = r7;
                            try {
                                throw th6;
                            } catch (Throwable th110) {
                                qj8.f(inputStreamE, th6);
                                throw th110;
                            }
                        }
                    } catch (Throwable th21) {
                        th2 = th21;
                        str4 = str2;
                        r4 = r7;
                    }
                    zI = r7.i();
                    fr2Var = ((m46) r7).C;
                } catch (Throwable th22) {
                    th = th22;
                    th2 = th;
                    r4 = r7;
                }
                r7 = (m46) r5;
            } catch (Throwable th23) {
                if (str4 != null) {
                    xe1Var3.getClass();
                    xe1Var3.a.remove(str4);
                }
                throw th23;
            }
        } catch (Throwable th24) {
            th = th24;
        }
        try {
            throw th2;
        } catch (Throwable th25) {
            qj8.f(r4, th2);
            throw th25;
        }
    }
}
