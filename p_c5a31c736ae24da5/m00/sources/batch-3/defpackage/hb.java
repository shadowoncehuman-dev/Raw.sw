package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.util.SparseArray;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hb implements ra0, hj1 {
    public static final ka2 C = new ka2(1);
    public Object A;
    public Object B;
    public boolean x;
    public final Object y;
    public Object z;

    public hb(File file, int i, so4 so4Var) {
        so4Var.getClass();
        this.y = file;
        boolean z = false;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                String string = externalStorageDirectory.toString();
                string.getClass();
                String canonicalPath = file.getCanonicalPath();
                canonicalPath.getClass();
                if (m17.j0(canonicalPath, string, false)) {
                    z = true;
                }
            }
        } catch (IOException | Exception unused) {
        }
        this.x = z;
        File file2 = new File((File) this.y, String.format(null, "%s.ols%d.%d", Arrays.copyOf(new Object[]{"v2", 100, Integer.valueOf(i)}, 3)));
        this.z = file2;
        this.A = so4Var;
        File file3 = (File) this.y;
        if (!file3.exists()) {
            try {
                zj4.z(file2);
            } catch (d82 unused2) {
                so4 so4Var2 = (so4) this.A;
                Objects.toString(file2);
                so4Var2.getClass();
            }
        } else if (!file2.exists()) {
            t73.j(file3);
            try {
                zj4.z(file2);
            } catch (d82 unused3) {
                so4 so4Var3 = (so4) this.A;
                Objects.toString(file2);
                so4Var3.getClass();
            }
        }
        this.B = s9.K;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0012 */
    public static final be1 o(hb hbVar, File file) {
        be1 be1Var;
        String name = file.getName();
        name.getClass();
        int iU0 = m17.u0(name, '.', 0, 6);
        if (iU0 <= 0) {
            be1Var = null;
        } else {
            String strSubstring = name.substring(iU0);
            String str = ".cnt";
            if (!".cnt".equals(strSubstring)) {
                str = ".tmp".equals(strSubstring) ? ".tmp" : null;
            }
            if (str == null) {
                be1Var = null;
            } else {
                String strSubstring2 = name.substring(0, iU0);
                if (str.equals(".tmp")) {
                    int iU1 = m17.u0(strSubstring2, '.', 0, 6);
                    if (iU1 <= 0) {
                        be1Var = null;
                    } else {
                        strSubstring2 = strSubstring2.substring(0, iU1);
                    }
                }
                be1Var = new be1(str, 11, strSubstring2);
            }
        }
        if (be1Var != null && new File(hbVar.q((String) be1Var.z)).equals(file.getParentFile())) {
            return be1Var;
        }
        return null;
    }

    public static int r(qa0 qa0Var, int i) {
        int iHashCode = qa0Var.b.hashCode() + (qa0Var.a * 31);
        w71 w71Var = qa0Var.e;
        if (i < 2) {
            long jA = vs0.a(w71Var);
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }
        return w71Var.hashCode() + (iHashCode * 31);
    }

    public static qa0 u(int i, DataInputStream dataInputStream) throws IOException {
        w71 w71VarP;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            be1 be1Var = new be1(9);
            be1Var.g(Long.valueOf(j), "exo_len");
            w71VarP = w71.c.b(be1Var);
        } else {
            w71VarP = sa6.p(dataInputStream);
        }
        return new qa0(i2, utf, w71VarP);
    }

    @Override // defpackage.hj1
    public s32 a(String str, qp6 qp6Var) {
        File fileP = p(str);
        if (!fileP.exists()) {
            return null;
        }
        ((s9) this.B).getClass();
        fileP.setLastModified(System.currentTimeMillis());
        return new s32(fileP);
    }

    @Override // defpackage.hj1
    public boolean b(String str, qp6 qp6Var) {
        str.getClass();
        return p(str).exists();
    }

    @Override // defpackage.hj1
    public void c() {
        t73.N((File) this.y, new b40(3, this));
    }

    @Override // defpackage.ra0
    public void d(HashMap map) throws Throwable {
        Throwable th;
        be1 be1Var = (be1) this.A;
        DataOutputStream dataOutputStream = null;
        try {
            hn hnVarW = be1Var.w();
            o56 o56Var = (o56) this.B;
            if (o56Var == null) {
                this.B = new o56(hnVarW);
            } else {
                o56Var.e(hnVarW);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((o56) this.B);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(map.size());
                int iR = 0;
                for (qa0 qa0Var : map.values()) {
                    dataOutputStream2.writeInt(qa0Var.a);
                    dataOutputStream2.writeUTF(qa0Var.b);
                    sa6.q(qa0Var.e, dataOutputStream2);
                    iR += r(qa0Var, 2);
                }
                dataOutputStream2.writeInt(iR);
                dataOutputStream2.close();
                ((File) be1Var.z).delete();
                String str = sq7.a;
                this.x = false;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = dataOutputStream2;
                sq7.h(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.ra0
    public void delete() {
        be1 be1Var = (be1) this.A;
        ((File) be1Var.y).delete();
        ((File) be1Var.z).delete();
    }

    @Override // defpackage.ra0
    public void e(qa0 qa0Var, boolean z) {
        this.x = true;
    }

    @Override // defpackage.ra0
    public boolean exists() {
        be1 be1Var = (be1) this.A;
        return ((File) be1Var.y).exists() || ((File) be1Var.z).exists();
    }

    @Override // defpackage.hj1
    public long f(c81 c81Var) {
        c81Var.getClass();
        File file = c81Var.b.a;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // defpackage.hj1
    public Collection g() {
        d68 d68Var = new d68(this);
        t73.N((File) this.z, d68Var);
        List listUnmodifiableList = Collections.unmodifiableList((ArrayList) d68Var.y);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    @Override // defpackage.ra0
    public void h(qa0 qa0Var) {
        this.x = true;
    }

    @Override // defpackage.ra0
    public void i(HashMap map) throws Throwable {
        if (this.x) {
            d(map);
        }
    }

    @Override // defpackage.hj1
    public boolean isExternal() {
        return this.x;
    }

    @Override // defpackage.hj1
    public void j() {
        File[] fileArrListFiles = ((File) this.y).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                t73.j(file);
            }
        }
    }

    @Override // defpackage.hj1
    public t58 l(Object obj, String str) throws IOException {
        so4 so4Var = (so4) this.A;
        obj.getClass();
        File file = new File(q(str));
        if (!file.exists()) {
            try {
                zj4.z(file);
            } catch (d82 e) {
                so4Var.getClass();
                throw e;
            }
        }
        try {
            File fileCreateTempFile = File.createTempFile(str.concat("."), ".tmp", file);
            fileCreateTempFile.getClass();
            return new t58(this, str, fileCreateTempFile, 1);
        } catch (IOException e2) {
            so4Var.getClass();
            throw e2;
        }
    }

    public void m() {
        synchronized (((x90) this.B)) {
            if (this.x) {
                return;
            }
            this.x = true;
            rq7.c((yq6) this.z);
            try {
                ((cj2) this.y).a();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 */
    @Override // defpackage.ra0
    public void n(HashMap map, SparseArray sparseArray) throws Throwable {
        Throwable th;
        DataInputStream dataInputStream;
        Throwable e;
        t78.s(!this.x);
        Cipher cipher = (Cipher) this.y;
        be1 be1Var = (be1) this.A;
        File file = (File) be1Var.y;
        File file2 = (File) be1Var.y;
        File file3 = (File) be1Var.z;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream3.readInt();
                    if (i < 0 || i > 2) {
                        sq7.h(dataInputStream3);
                    } else {
                        if ((dataInputStream3.readInt() & 1) == 0) {
                            dataInputStream = dataInputStream3;
                        } else if (cipher == null) {
                            sq7.h(dataInputStream3);
                        } else {
                            byte[] bArr = new byte[16];
                            dataInputStream3.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.z;
                                String str = sq7.a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e3) {
                                e = e3;
                                throw new IllegalStateException(e);
                            }
                        }
                        try {
                            int i2 = dataInputStream.readInt();
                            int iR = 0;
                            for (int i3 = 0; i3 < i2; i3++) {
                                qa0 qa0VarU = u(i, dataInputStream);
                                String str2 = qa0VarU.b;
                                map.put(str2, qa0VarU);
                                sparseArray.put(qa0VarU.a, str2);
                                iR += r(qa0VarU, i);
                            }
                            int i4 = dataInputStream.readInt();
                            boolean z = dataInputStream.read() == -1;
                            if (i4 == iR && z) {
                                sq7.h(dataInputStream);
                                return;
                            }
                            sq7.h(dataInputStream);
                        } catch (IOException unused) {
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                sq7.h(dataInputStream2);
                            }
                        } catch (Throwable th2) {
                            dataInputStream2 = dataInputStream;
                            th = th2;
                            if (dataInputStream2 != null) {
                                sq7.h(dataInputStream2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused2) {
                    dataInputStream2 = dataInputStream3;
                } catch (Throwable th3) {
                    th = th3;
                    dataInputStream2 = dataInputStream3;
                }
            } catch (IOException unused3) {
            } catch (Throwable th4) {
                th = th4;
            }
            map.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    public File p(String str) {
        str.getClass();
        return new File(q(str) + File.separator + str + ".cnt");
    }

    public String q(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        return ((File) this.z) + File.separator + strValueOf;
    }

    @Override // defpackage.hj1
    public long remove(String str) {
        str.getClass();
        File fileP = p(str);
        if (!fileP.exists()) {
            return 0L;
        }
        long length = fileP.length();
        if (fileP.delete()) {
            return length;
        }
        return -1L;
    }

    public synchronized void s() {
        try {
            if (this.x) {
                return;
            }
            Boolean boolV = v();
            this.A = boolV;
            if (boolV == null) {
                x92 x92Var = new x92(this);
                this.z = x92Var;
                lu1 lu1Var = (lu1) ((i27) this.y);
                lu1Var.b(lu1Var.c, x92Var);
            }
            this.x = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean t() {
        Boolean bool;
        try {
            s();
            bool = (Boolean) this.A;
        } catch (Throwable th) {
            throw th;
        }
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.B).a.j();
    }

    public Boolean v() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        l92 l92Var = ((FirebaseMessaging) this.B).a;
        l92Var.a();
        Context context = l92Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public boolean w(int i, Bitmap bitmap) {
        try {
            ((cj2) this.A).x(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            g12.d(hb.class, e, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i));
            return false;
        }
    }

    @Override // defpackage.ra0
    public void k(long j) {
    }

    public hb(j10 j10Var, ib ibVar, boolean z) {
        this.y = j10Var;
        this.z = ibVar;
        this.x = z;
        rr5 rr5Var = new rr5(2, this);
        this.B = rr5Var;
        this.A = new cj2(ibVar, z, rr5Var);
    }

    public hb(a12 a12Var, ue2 ue2Var, qb7 qb7Var, t27 t27Var, boolean z) {
        this.y = a12Var;
        this.z = ue2Var;
        this.A = qb7Var;
        this.B = t27Var;
        this.x = z;
    }

    public hb(x90 x90Var, cj2 cj2Var) {
        this.B = x90Var;
        this.y = cj2Var;
        yq6 yq6VarR = cj2Var.r(1);
        this.z = yq6VarR;
        this.A = new w90(x90Var, this, yq6VarR);
    }

    public hb(File file) {
        this.y = null;
        this.z = null;
        this.A = new be1(file);
    }

    public hb(FirebaseMessaging firebaseMessaging, i27 i27Var) {
        this.B = firebaseMessaging;
        this.y = i27Var;
    }
}
