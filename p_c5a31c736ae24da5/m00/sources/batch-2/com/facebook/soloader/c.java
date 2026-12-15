package com.facebook.soloader;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends e {
    public final /* synthetic */ z02 A;
    public y02[] x;
    public final ZipFile y;
    public final z02 z;

    public c(z02 z02Var, z02 z02Var2) {
        this.A = z02Var;
        this.y = new ZipFile(z02Var.e);
        this.z = z02Var2;
    }

    @Override // com.facebook.soloader.e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.y.close();
    }

    @Override // com.facebook.soloader.e
    public final jm7[] i() {
        y02[] y02VarArr = this.x;
        if (y02VarArr != null) {
            return y02VarArr;
        }
        y02[] y02VarArrQ = q();
        this.x = y02VarArrQ;
        return y02VarArrQ;
    }

    @Override // com.facebook.soloader.e
    public final void p(File file) throws IOException {
        y02[] y02VarArrQ = this.x;
        if (y02VarArrQ == null) {
            y02VarArrQ = q();
            this.x = y02VarArrQ;
        }
        byte[] bArr = new byte[32768];
        for (y02 y02Var : y02VarArrQ) {
            InputStream inputStream = this.y.getInputStream(y02Var.z);
            try {
                o42 o42Var = new o42(y02Var, inputStream, 2);
                inputStream = null;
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
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th3;
            }
        }
    }

    public final y02[] q() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile(this.A.f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> enumerationEntries = this.y.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
            if (matcher.matches()) {
                int iGroupCount = matcher.groupCount();
                String strGroup = matcher.group(iGroupCount - 1);
                String strGroup2 = matcher.group(iGroupCount);
                int i = 0;
                while (true) {
                    if (i >= supportedAbis.length) {
                        i = -1;
                        break;
                    }
                    String str = supportedAbis[i];
                    if (str != null && strGroup.equals(str)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    linkedHashSet.add(strGroup);
                    y02 y02Var = (y02) map.get(strGroup2);
                    if (y02Var == null || i < y02Var.A) {
                        map.put(strGroup2, new y02(strGroup2, zipEntryNextElement, i));
                    }
                }
            }
        }
        this.z.getClass();
        y02[] y02VarArr = (y02[]) map.values().toArray(new y02[map.size()]);
        Arrays.sort(y02VarArr);
        return y02VarArr;
    }
}
