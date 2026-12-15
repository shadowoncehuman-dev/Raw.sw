package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imageutils/WebpUtil;", "", "Ljava/io/InputStream;", "stream", "Lkotlin/Pair;", "", "getSize", "(Ljava/io/InputStream;)Lkotlin/Pair;", "get2BytesAsInt", "(Ljava/io/InputStream;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class WebpUtil {
    public static final WebpUtil INSTANCE = new WebpUtil();

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(String str, byte[] bArr) {
        int iNextInt;
        if (bArr.length == str.length()) {
            l63 l63Var = new l63(0, bArr.length - 1, 1);
            if (!(l63Var instanceof Collection) || !((Collection) l63Var).isEmpty()) {
                Iterator it = l63Var.iterator();
                do {
                    k63 k63Var = (k63) it;
                    if (k63Var.z) {
                        iNextInt = k63Var.nextInt();
                    }
                } while (((byte) str.charAt(iNextInt)) == bArr[iNextInt]);
            }
            return true;
        }
        return false;
    }

    public static void b(InputStream inputStream) throws IOException {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    public static Pair c(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int i = inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
        int i2 = inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
        int i3 = inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
        if (i == 157 && i2 == 1 && i3 == 42) {
            return new Pair(Integer.valueOf(get2BytesAsInt(inputStream)), Integer.valueOf(get2BytesAsInt(inputStream)));
        }
        return null;
    }

    public static Pair d(InputStream inputStream) throws IOException {
        b(inputStream);
        if ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) != 47) {
            return null;
        }
        int i = inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
        int i2 = inputStream.read();
        return new Pair(Integer.valueOf((i | ((i2 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 2) | ((i2 & JfifUtil.MARKER_SOFn) >> 6)) + 1));
    }

    public static Pair e(InputStream inputStream) throws IOException {
        inputStream.skip(8L);
        return new Pair(Integer.valueOf(((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) | ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 8) | ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 16)) + 1), Integer.valueOf((((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 16) | ((inputStream.read() & JfifUtil.MARKER_FIRST_BYTE) << 8) | (inputStream.read() & JfifUtil.MARKER_FIRST_BYTE)) + 1));
    }

    public static final int get2BytesAsInt(InputStream stream) {
        stream.getClass();
        WebpUtil webpUtil = INSTANCE;
        webpUtil.getClass();
        int i = stream.read() & JfifUtil.MARKER_FIRST_BYTE;
        webpUtil.getClass();
        return ((stream.read() & JfifUtil.MARKER_FIRST_BYTE) << 8) | i;
    }

    public static final Pair<Integer, Integer> getSize(InputStream stream) {
        Pair<Integer, Integer> pairC;
        stream.getClass();
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                INSTANCE.getClass();
                if (a("RIFF", bArr)) {
                    b(stream);
                    stream.read(bArr);
                    if (a("WEBP", bArr)) {
                        stream.read(bArr);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < 4; i++) {
                            sb.append((char) (bArr[i] & 65535));
                        }
                        String string = sb.toString();
                        int iHashCode = string.hashCode();
                        if (iHashCode == 2640674) {
                            if (string.equals("VP8 ")) {
                                INSTANCE.getClass();
                                pairC = c(stream);
                                try {
                                    return pairC;
                                } catch (IOException e) {
                                    return pairC;
                                }
                            }
                            return null;
                        }
                        if (iHashCode == 2640718) {
                            if (!string.equals("VP8L")) {
                                return null;
                            }
                            INSTANCE.getClass();
                            pairC = d(stream);
                            try {
                                return pairC;
                            } catch (IOException e2) {
                                return pairC;
                            }
                        }
                        if (iHashCode != 2640730 || !string.equals("VP8X")) {
                            return null;
                        }
                        INSTANCE.getClass();
                        pairC = e(stream);
                        try {
                            return pairC;
                        } catch (IOException e3) {
                            return pairC;
                        }
                    }
                }
                try {
                    return null;
                } catch (IOException e4) {
                    return null;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
    }
}
