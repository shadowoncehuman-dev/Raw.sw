package com.facebook.soloader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends e {
    public final fy1[] x;

    public b(gy1 gy1Var, gy1 gy1Var2) throws IOException {
        File file = new File("/data/local/tmp/exopackage/" + ((km7) gy1Var).d.getPackageName() + "/native-libs/");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        int length = supportedAbis.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            String str = supportedAbis[i2];
            File file2 = new File(file, str);
            if (file2.isDirectory()) {
                linkedHashSet.add(str);
                File file3 = new File(file2, "metadata.txt");
                if (file3.isFile()) {
                    FileReader fileReader = new FileReader(file3);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    bufferedReader.close();
                                    fileReader.close();
                                    break;
                                }
                                if (line.length() != 0) {
                                    int iIndexOf = line.indexOf(32);
                                    if (iIndexOf == -1) {
                                        throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                    }
                                    String str2 = line.substring(i, iIndexOf) + ".so";
                                    int size = arrayList.size();
                                    int i3 = i;
                                    while (true) {
                                        if (i3 >= size) {
                                            String strSubstring = line.substring(iIndexOf + 1);
                                            arrayList.add(new fy1(str2, strSubstring.substring(strSubstring.indexOf(45), strSubstring.indexOf(".so")), new File(file2, strSubstring)));
                                            break;
                                        } else if (((jm7) ((fy1) arrayList.get(i3))).x.equals(str2)) {
                                            break;
                                        } else {
                                            i3++;
                                        }
                                    }
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                            try {
                                fileReader.close();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            fileReader.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                }
                continue;
            }
            i2++;
            i = 0;
        }
        this.x = (fy1[]) arrayList.toArray(new fy1[arrayList.size()]);
    }

    @Override // com.facebook.soloader.e
    public final jm7[] i() {
        return this.x;
    }

    @Override // com.facebook.soloader.e
    public final void p(File file) throws IOException {
        byte[] bArr = new byte[32768];
        for (fy1 fy1Var : this.x) {
            FileInputStream fileInputStream = new FileInputStream(fy1Var.z);
            try {
                o42 o42Var = new o42(fy1Var, fileInputStream, 2);
                fileInputStream = null;
                try {
                    e.e(o42Var, bArr, file);
                    o42Var.close();
                } catch (Throwable th) {
                    try {
                        o42Var.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th3;
            }
        }
    }
}
