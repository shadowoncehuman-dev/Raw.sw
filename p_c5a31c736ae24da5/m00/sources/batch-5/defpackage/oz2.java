package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class oz2 {
    public final int a;
    public final int b;
    public final File c;

    public oz2(int i, int i2, File file) {
        file.getClass();
        this.a = i;
        this.b = i2;
        this.c = file;
    }

    public Object a(final ContentResolver contentResolver, k54 k54Var) {
        final int i = 1;
        return ve2.A(new pj2() { // from class: nz2
            public final Object invoke() throws z12, IOException {
                double dH;
                int i2 = i;
                oz2 oz2Var = this;
                ContentResolver contentResolver2 = contentResolver;
                switch (i2) {
                    case 0:
                        File file = oz2Var.c;
                        InputStream inputStreamOpenInputStream = contentResolver2.openInputStream(Uri.fromFile(file));
                        if (inputStreamOpenInputStream == null) {
                            throw new z12(file, null);
                        }
                        try {
                            Bundle bundle = new Bundle();
                            yw1 yw1Var = new yw1(inputStreamOpenInputStream);
                            bl blVar = b13.a;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : blVar) {
                                if (yw1Var.c((String) ((Pair) obj).y) != null) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (true) {
                                double dH2 = 0.0d;
                                if (!it.hasNext()) {
                                    double[] dArrH = yw1Var.h();
                                    if (dArrH != null) {
                                        bundle.putDouble("GPSLatitude", dArrH[0]);
                                        bundle.putDouble("GPSLongitude", dArrH[1]);
                                        uw1 uw1VarE = yw1Var.e("GPSAltitude");
                                        if (uw1VarE == null) {
                                            dH = -1.0d;
                                        } else {
                                            try {
                                                dH = uw1VarE.h(yw1Var.h);
                                            } catch (NumberFormatException unused) {
                                                dH = -1.0d;
                                            }
                                        }
                                        int iD = yw1Var.d(-1, "GPSAltitudeRef");
                                        if (dH >= 0.0d && iD >= 0) {
                                            dH2 = dH * ((double) (iD == 1 ? -1 : 1));
                                        }
                                        bundle.putDouble("GPSAltitude", dH2);
                                        break;
                                    }
                                    inputStreamOpenInputStream.close();
                                    return bundle;
                                }
                                Pair pair = (Pair) it.next();
                                String str = (String) pair.x;
                                String str2 = (String) pair.y;
                                int iHashCode = str.hashCode();
                                if (iHashCode != -1325958191) {
                                    if (iHashCode != -891985903) {
                                        if (iHashCode == 104431 && str.equals("int")) {
                                            bundle.putInt(str2, yw1Var.d(0, str2));
                                        }
                                    } else if (str.equals("string")) {
                                        bundle.putString(str2, yw1Var.c(str2));
                                    }
                                } else if (str.equals("double")) {
                                    if (str2 == null) {
                                        throw new NullPointerException("tag shouldn't be null");
                                    }
                                    uw1 uw1VarE2 = yw1Var.e(str2);
                                    if (uw1VarE2 != null) {
                                        try {
                                            dH2 = uw1VarE2.h(yw1Var.h);
                                            break;
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                    bundle.putDouble(str2, dH2);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                        break;
                    default:
                        File file2 = oz2Var.c;
                        InputStream inputStreamOpenInputStream2 = contentResolver2.openInputStream(Uri.fromFile(file2));
                        if (inputStreamOpenInputStream2 == null) {
                            throw new z12(file2, null);
                        }
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                a51.d(inputStreamOpenInputStream2, byteArrayOutputStream, 8192);
                                byteArrayOutputStream.close();
                                inputStreamOpenInputStream2.close();
                                return byteArrayOutputStream;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    qj8.f(byteArrayOutputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                qj8.f(inputStreamOpenInputStream2, th5);
                                throw th6;
                            }
                        }
                }
            }
        }, k54Var);
    }
}
