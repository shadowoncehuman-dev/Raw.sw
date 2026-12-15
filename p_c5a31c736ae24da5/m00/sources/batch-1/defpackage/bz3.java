package defpackage;

import android.content.Context;
import android.util.Pair;
import com.facebook.imageutils.JfifUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bz3 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ bz3(Context context, String str, String str2, int i) {
        this.a = i;
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009f */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        zy3 zy3Var;
        vz3 vz3Var;
        zy3 zy3Var2;
        Pair pair;
        vz3 vz3VarG;
        jm4 jm4Var;
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Context context = this.b;
                String str = this.c;
                String str2 = this.d;
                pm4 pm4Var = ua1.f;
                boolean z = false;
                if (pm4Var == null) {
                    synchronized (pm4.class) {
                        try {
                            pm4Var = ua1.f;
                            if (pm4Var == null) {
                                Context applicationContext = context.getApplicationContext();
                                jm4 jm4Var2 = ua1.g;
                                if (jm4Var2 == null) {
                                    synchronized (jm4.class) {
                                        try {
                                            jm4Var = ua1.g;
                                            if (jm4Var == null) {
                                                jm4Var = new jm4(0, new do3(applicationContext));
                                                ua1.g = jm4Var;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    jm4Var2 = jm4Var;
                                }
                                pm4Var = new pm4(jm4Var2, new s9(21));
                                ua1.f = pm4Var;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                AutoCloseable autoCloseable = null;
                if (str2 != null) {
                    try {
                        File fileL = ((jm4) pm4Var.y).l(str);
                        if (fileL == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileL);
                            j42 j42Var = fileL.getAbsolutePath().endsWith(".zip") ? j42.z : fileL.getAbsolutePath().endsWith(".gz") ? j42.A : j42.y;
                            fileL.getAbsolutePath();
                            mx3.a();
                            pair = new Pair(j42Var, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        zy3Var = null;
                    } else {
                        j42 j42Var2 = (j42) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int iOrdinal = j42Var2.ordinal();
                        if (iOrdinal == 1) {
                            vz3VarG = ez3.g(context, new ZipInputStream(inputStream), str2);
                        } else if (iOrdinal != 2) {
                            vz3VarG = ez3.d(inputStream, str2);
                        } else {
                            try {
                                vz3VarG = ez3.d(new GZIPInputStream(inputStream), str2);
                            } catch (IOException e) {
                                vz3VarG = new vz3(e);
                            }
                        }
                        zy3Var = vz3VarG.a;
                        if (zy3Var == null) {
                            zy3Var = null;
                        }
                    }
                    break;
                } else {
                    zy3Var = null;
                }
                if (zy3Var == null) {
                    mx3.a();
                    mx3.a();
                    try {
                        try {
                            aa1 aa1VarN = s9.N(str);
                            HttpURLConnection httpURLConnection = aa1VarN.x;
                            try {
                                if (httpURLConnection.getResponseCode() / 100 == 2) {
                                    z = true;
                                }
                            } catch (IOException unused2) {
                            }
                            if (z) {
                                vz3Var = pm4Var.o(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                zy3 zy3Var3 = vz3Var.a;
                                mx3.a();
                            } else {
                                vz3Var = new vz3(new IllegalArgumentException(aa1VarN.e()));
                            }
                            try {
                                aa1VarN.close();
                            } catch (IOException e2) {
                                mx3.c("LottieFetchResult close failed ", e2);
                            }
                            break;
                        } catch (Throwable th3) {
                            if (0 == 0) {
                                throw th3;
                            }
                            try {
                                autoCloseable.close();
                                throw th3;
                            } catch (IOException e3) {
                                mx3.c("LottieFetchResult close failed ", e3);
                                throw th3;
                            }
                        }
                    } catch (Exception e4) {
                        vz3 vz3Var2 = new vz3(e4);
                        if (0 != 0) {
                            try {
                                autoCloseable.close();
                            } catch (IOException e5) {
                                mx3.c("LottieFetchResult close failed ", e5);
                            }
                        }
                        vz3Var = vz3Var2;
                        break;
                    }
                } else {
                    vz3Var = new vz3(zy3Var);
                }
                if (str2 != null && (zy3Var2 = vz3Var.a) != null) {
                    az3.b.a.m(str2, zy3Var2);
                }
                return vz3Var;
            default:
                return ez3.b(this.b, this.c, this.d);
        }
    }
}
