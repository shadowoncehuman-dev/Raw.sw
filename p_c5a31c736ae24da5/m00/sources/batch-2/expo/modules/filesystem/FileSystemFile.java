package expo.modules.filesystem;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.d37;
import defpackage.dr0;
import defpackage.e74;
import defpackage.et0;
import defpackage.ol7;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemFile;", "Lexpo/modules/filesystem/FileSystemPath;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemFile extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemFile(Uri uri) {
        super(uri);
        uri.getClass();
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public final void N0() throws r83 {
        M0(s42.x);
        if (H0().exists() && H0().isDirectory()) {
            throw new r83("A folder with the same name already exists in the file location", null);
        }
    }

    public final Uri O0() throws r83, ne4 {
        N0();
        M0(s42.x);
        ol7 ol7VarH0 = H0();
        mh mhVarU0 = u0();
        if (mhVarU0 != null) {
            return ol7VarH0.g(mhVarU0);
        }
        throw new ne4("The app context is missing.", null);
    }

    public final String P0() throws IOException, r83 {
        N0();
        M0(s42.x);
        InputStream inputStreamN = H0().n();
        try {
            String strEncodeToString = Base64.encodeToString(a51.t(inputStreamN), 2);
            strEncodeToString.getClass();
            inputStreamN.close();
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(inputStreamN, th);
                throw th2;
            }
        }
    }

    public final byte[] Q0() throws IOException, r83 {
        N0();
        M0(s42.x);
        InputStream inputStreamN = H0().n();
        try {
            byte[] bArrT = a51.t(inputStreamN);
            inputStreamN.close();
            return bArrT;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(inputStreamN, th);
                throw th2;
            }
        }
    }

    public final void R0(CreateOptions createOptions) throws r83, bl7 {
        File parentFile;
        if (q23.y(this.z)) {
            throw new bl7("File.create function does not work with SAF content:// uris, use `Directory.createFile` instead");
        }
        N0();
        M0(s42.y);
        if (!createOptions.getOverwrite() && H0().exists()) {
            throw new bl7("it already exists");
        }
        if (createOptions.getOverwrite() && U0()) {
            I0().delete();
        }
        if (createOptions.getIntermediates() && (parentFile = I0().getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (!I0().createNewFile()) {
            throw new bl7("file already exists or could not be created");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 */
    /* JADX WARN: Code duplicated, block: B:40:0x006e */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String T0(String str) throws in7, NoSuchAlgorithmException, IOException, r83 {
        MessageDigest messageDigest;
        InputStream inputStreamN;
        byte[] bArr;
        int i;
        str.getClass();
        N0();
        M0(s42.x);
        switch (str.hashCode()) {
            case -1523887726:
                if (str.equals("SHA-256")) {
                    messageDigest = MessageDigest.getInstance("SHA-256");
                    inputStreamN = H0().n();
                    try {
                        bArr = new byte[65536];
                        while (true) {
                            i = inputStreamN.read(bArr);
                            if (i == -1) {
                                byte[] bArrDigest = messageDigest.digest();
                                bArrDigest.getClass();
                                String strJ = es2.j(bArrDigest);
                                inputStreamN.close();
                                return strJ;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(inputStreamN, th);
                            throw th2;
                        }
                    }
                }
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
            case -1523886674:
                if (str.equals("SHA-384")) {
                    messageDigest = MessageDigest.getInstance("SHA-384");
                    inputStreamN = H0().n();
                    try {
                        bArr = new byte[65536];
                        while (true) {
                            i = inputStreamN.read(bArr);
                            if (i == -1) {
                                byte[] bArrDigest2 = messageDigest.digest();
                                bArrDigest2.getClass();
                                String strJ2 = es2.j(bArrDigest2);
                                inputStreamN.close();
                                return strJ2;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            qj8.f(inputStreamN, th3);
                            throw th4;
                        }
                    }
                }
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
            case -1523884971:
                if (str.equals("SHA-512")) {
                    messageDigest = MessageDigest.getInstance("SHA-512");
                    inputStreamN = H0().n();
                    try {
                        bArr = new byte[65536];
                        while (true) {
                            i = inputStreamN.read(bArr);
                            if (i == -1) {
                                byte[] bArrDigest3 = messageDigest.digest();
                                bArrDigest3.getClass();
                                String strJ3 = es2.j(bArrDigest3);
                                inputStreamN.close();
                                return strJ3;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            qj8.f(inputStreamN, th5);
                            throw th6;
                        }
                    }
                }
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
            case 76158:
                if (str.equals("MD5")) {
                    messageDigest = MessageDigest.getInstance("MD5");
                    inputStreamN = H0().n();
                    try {
                        bArr = new byte[65536];
                        while (true) {
                            i = inputStreamN.read(bArr);
                            if (i == -1) {
                                byte[] bArrDigest4 = messageDigest.digest();
                                bArrDigest4.getClass();
                                String strJ4 = es2.j(bArrDigest4);
                                inputStreamN.close();
                                return strJ4;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            qj8.f(inputStreamN, th7);
                            throw th8;
                        }
                    }
                }
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
            case 78861104:
                if (str.equals("SHA-1")) {
                    messageDigest = MessageDigest.getInstance("SHA-1");
                    inputStreamN = H0().n();
                    try {
                        bArr = new byte[65536];
                        while (true) {
                            i = inputStreamN.read(bArr);
                            if (i == -1) {
                                byte[] bArrDigest5 = messageDigest.digest();
                                bArrDigest5.getClass();
                                String strJ5 = es2.j(bArrDigest5);
                                inputStreamN.close();
                                return strJ5;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                    } catch (Throwable th9) {
                        try {
                            throw th9;
                        } catch (Throwable th10) {
                            qj8.f(inputStreamN, th9);
                            throw th10;
                        }
                    }
                }
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
            default:
                throw new in7(dr0.j("Unsupported digest algorithm: '", str, "'."), null);
        }
    }

    public final boolean U0() {
        if (D0(s42.x)) {
            return H0().isFile();
        }
        return false;
    }

    public final FileSystemFileHandle V0(FileMode fileMode) throws gn7, IOException, tv1 {
        List listS;
        ReactApplicationContext reactApplicationContextF;
        ContentResolver contentResolver;
        ReactApplicationContext reactApplicationContextF2;
        ContentResolver contentResolver2;
        Object objH0 = H0();
        if (fileMode == null) {
            fileMode = ((objH0 instanceof u76) || (objH0 instanceof et0)) ? FileMode.READ : FileMode.READ_WRITE;
        }
        fileMode.getClass();
        int i = b62.a[fileMode.ordinal()];
        s42 s42Var = s42.x;
        if (i != 1) {
            s42 s42Var2 = s42.y;
            if (i == 2 || i == 3 || i == 4) {
                listS = hl0.S(s42Var2);
            } else {
                if (i != 5) {
                    c82.b();
                    return null;
                }
                listS = hl0.T(new s42[]{s42Var, s42Var2});
            }
        } else {
            listS = hl0.S(s42Var);
        }
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            M0((s42) it.next());
        }
        if (objH0 instanceof ma3) {
            FileChannel channel = new RandomAccessFile((File) objH0, fileMode.getRafMode()).getChannel();
            int i2 = a62.a[fileMode.ordinal()];
            if (i2 == 1) {
                channel.position(channel.size());
            } else if (i2 == 2) {
                channel.truncate(0L);
            }
            channel.getClass();
            return new FileSystemFileHandle(channel, fileMode, null);
        }
        if (objH0 instanceof u76) {
            Uri uri = ((u76) objH0).y;
            mh mhVarU0 = u0();
            if (mhVarU0 != null && (reactApplicationContextF2 = mhVarU0.b.f()) != null && (contentResolver2 = reactApplicationContextF2.getContentResolver()) != null) {
                return tn2.k(uri, fileMode, contentResolver2);
            }
            of7.o();
            return null;
        }
        if (!(objH0 instanceof et0)) {
            throw new tv1(d37.j(H0().b(), "File handle is not supported for "), null);
        }
        if (fileMode == FileMode.READ_WRITE) {
            throw new gn7();
        }
        try {
            Uri uri2 = ((et0) objH0).y;
            mh mhVarU1 = u0();
            if (mhVarU1 == null || (reactApplicationContextF = mhVarU1.b.f()) == null || (contentResolver = reactApplicationContextF.getContentResolver()) == null) {
                throw new yv1();
            }
            return tn2.k(uri2, fileMode, contentResolver);
        } catch (Exception e) {
            throw new tv1(pa3.j("Failed to open file handle for content:// URI: ", ". The content provider may not support random access. Try reading the file using File.text() or File.bytes() instead.", ((et0) objH0).y), e);
        }
    }

    public final String W0() throws IOException, r83 {
        N0();
        M0(s42.x);
        InputStream inputStreamN = H0().n();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamN, qf0.a), 8192);
            try {
                String strZ = e74.z(bufferedReader);
                bufferedReader.close();
                inputStreamN.close();
                return strZ;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(inputStreamN, th3);
                throw th4;
            }
        }
    }
}
