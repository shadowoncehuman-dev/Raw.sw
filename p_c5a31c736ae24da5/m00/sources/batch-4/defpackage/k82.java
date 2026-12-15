package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class k82 extends ak4 {
    public static void H(File file, String str, Charset charset) throws IOException {
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            Q(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static boolean I(File file, File file2) throws IOException {
        zy1 zy1Var = zy1.E;
        if (!file.exists()) {
            zy1Var.invoke(file, new zo4(file, null, "The source file doesn't exist."));
            throw null;
        }
        try {
            z72 z72Var = new z72(new b82(file, h82.x, new l82(0, zy1Var)));
            while (z72Var.hasNext()) {
                File file3 = (File) z72Var.next();
                if (!file3.exists()) {
                    zy1Var.invoke(file3, new zo4(file3, null, "The source file doesn't exist."));
                    throw null;
                }
                File file4 = new File(file2, O(file3, file));
                if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                    if (file4.isDirectory()) {
                        if (!K(file4)) {
                            zy1Var.invoke(file4, new r32(file3, file4, "The destination file already exists."));
                            throw null;
                        }
                    } else if (!file4.delete()) {
                        zy1Var.invoke(file4, new r32(file3, file4, "The destination file already exists."));
                        throw null;
                    }
                }
                if (file3.isDirectory()) {
                    file4.mkdirs();
                } else {
                    J(file3, file4, true, 4);
                    if (file4.length() != file3.length()) {
                        zy1Var.invoke(file3, new IOException("Source file wasn't copied completely, length of destination file differs."));
                        throw null;
                    }
                }
            }
            return true;
        } catch (l87 unused) {
            return false;
        }
    }

    public static void J(File file, File file2, boolean z, int i) throws IOException {
        if ((i & 2) != 0) {
            z = false;
        }
        file2.getClass();
        if (!file.exists()) {
            throw new zo4(file, null, "The source file doesn't exist.");
        }
        if (file2.exists()) {
            if (!z) {
                throw new r32(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new r32(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new z52(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                a51.d(fileInputStream, fileOutputStream, 8192);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean K(File file) {
        z72 z72Var = new z72(new b82(file, h82.y, null));
        while (true) {
            boolean z = true;
            while (z72Var.hasNext()) {
                File file2 = (File) z72Var.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String L(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        int iU0 = m17.u0(name, '.', 0, 6);
        return iU0 == -1 ? "" : name.substring(iU0 + 1, name.length());
    }

    public static final r42 M(r42 r42Var) {
        File file = r42Var.a;
        List<File> list = r42Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file2 : list) {
            String name = file2.getName();
            if (!t73.d(name, ".")) {
                if (!t73.d(name, "..")) {
                    arrayList.add(file2);
                } else if (arrayList.isEmpty() || t73.d(((File) gl0.J0(arrayList)).getName(), "..")) {
                    arrayList.add(file2);
                }
            }
        }
        return new r42(file, arrayList);
    }

    public static String N(File file, Charset charset) throws IOException {
        file.getClass();
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strZ = e74.z(inputStreamReader);
            inputStreamReader.close();
            return strZ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static final String O(File file, File file2) {
        String string;
        r42 r42VarM = M(ak4.y(file));
        List list = r42VarM.b;
        r42 r42VarM2 = M(ak4.y(file2));
        List list2 = r42VarM2.b;
        if (r42VarM.a.equals(r42VarM2.a)) {
            int size = list2.size();
            int size2 = list.size();
            int iMin = Math.min(size2, size);
            int i = 0;
            while (i < iMin && t73.d(list.get(i), list2.get(i))) {
                i++;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = size - 1;
            if (i <= i2) {
                while (true) {
                    if (t73.d(((File) list2.get(i2)).getName(), "..")) {
                        string = null;
                    } else {
                        sb.append("..");
                        if (i2 != i) {
                            sb.append(File.separatorChar);
                        }
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
            }
            if (i < size2) {
                if (i < size) {
                    sb.append(File.separatorChar);
                }
                List listX0 = gl0.x0(i, list);
                String str = File.separator;
                str.getClass();
                gl0.G0(listX0, sb, str, null, null, null, 124);
            }
            string = sb.toString();
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        c82.g(46, file, " and ", file2, "this and base files have different roots: ");
        return null;
    }

    public static void P(File file, String str) throws IOException {
        Charset charset = qf0.a;
        file.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            Q(fileOutputStream, str, charset);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void Q(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        str.getClass();
        charset.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        charsetEncoderOnUnmappableCharacter.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        byteBufferAllocate.getClass();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            cArrArray.getClass();
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i3 == str.length()).isUnderflow()) {
                a66.m("Check failed.");
                return;
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i = i3;
        }
    }
}
