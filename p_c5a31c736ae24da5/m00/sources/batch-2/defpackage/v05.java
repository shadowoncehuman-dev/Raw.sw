package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.graphics.Paint;
import android.icu.util.ULocale;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.widget.EdgeEffect;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v05 implements d61, ho0 {
    public static final int[] a = {0, 0, 0, 0, 0, 4096, 9216, 21504, 35840, 44032, 53248, 63488, 74752, 87040, 93696, 100864, 104704, 106752, 108928, 113536, 115968, 118528, 119872, 121280, 122016};
    public static final int[] b = {0, 0, 0, 0, 10, 10, 11, 11, 10, 10, 10, 10, 10, 9, 9, 8, 7, 7, 8, 7, 7, 6, 6, 5, 5};
    public static final Object c = new Object();
    public static Method d;
    public static boolean e;
    public static ScheduledExecutorService f;

    public static boolean D(y05 y05Var, ma2 ma2Var, int i, ka2 ka2Var) {
        long jC = y05Var.C();
        long j = jC >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((jC >> 12) & 15);
        int i3 = (int) ((jC >> 8) & 15);
        int i4 = (int) ((jC >> 4) & 15);
        int i5 = (int) ((jC >> 1) & 7);
        boolean z2 = (jC & 1) == 1;
        if (i4 <= 7) {
            if (i4 != ma2Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || ma2Var.g != 2) {
            return false;
        }
        if (!(i5 == 0 || i5 == ma2Var.i) || z2) {
            return false;
        }
        try {
            long jI = y05Var.I();
            if (!z) {
                jI *= (long) ma2Var.b;
            }
            long j2 = ma2Var.j;
            if (j2 != 0 && jI > j2) {
                return false;
            }
            ka2Var.b = jI;
            int iZ = Z(i2, y05Var);
            long j3 = ma2Var.j;
            boolean z3 = j3 == 0 || jI + ((long) iZ) >= j3;
            if (iZ == -1) {
                return false;
            }
            if ((!z3 && iZ < ma2Var.a) || iZ > ma2Var.b) {
                return false;
            }
            int i6 = ma2Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != ma2Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int iH = y05Var.H();
                    if (i3 == 14) {
                        iH *= 10;
                    }
                    if (iH != i6) {
                        return false;
                    }
                } else if (y05Var.A() * 1000 != i6) {
                    return false;
                }
            }
            int iA = y05Var.A();
            int i7 = y05Var.b;
            byte[] bArr = y05Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = y05Var.b; i10 < i8; i10++) {
                i9 = sq7.m[i9 ^ (bArr[i10] & 255)];
            }
            String str = sq7.a;
            if (iA != i9) {
                return false;
            }
            if (y05Var.a() != 0) {
                int iJ = y05Var.j();
                if ((iJ & 128) != 0) {
                    return false;
                }
                int i11 = (iJ & 126) >> 1;
                if ((i11 >= 2 && i11 <= 7) || (i11 >= 13 && i11 <= 31)) {
                    q40.u("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i11);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static byte E(long j) {
        t78.c(j, "out of range: %s", (j >> 8) == 0);
        return (byte) j;
    }

    public static ja4 F(String str, List list) {
        ia4 ia4Var;
        yr6 yr6Var = new yr6();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ia4Var = ia4.b;
            if (!zHasNext) {
                break;
            }
            ja4 ja4Var = (ja4) it.next();
            if (ja4Var != ia4Var) {
                if (ja4Var instanceof ke0) {
                    ml0.m0(yr6Var, ((ke0) ja4Var).c);
                } else {
                    yr6Var.add(ja4Var);
                }
            }
        }
        int i = yr6Var.x;
        if (i != 0) {
            return i != 1 ? new ke0(str, (ja4[]) yr6Var.toArray(new ja4[0])) : (ja4) yr6Var.get(0);
        }
        return ia4Var;
    }

    public static js6 G(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        js6 js6Var;
        if (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) {
            Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
            if (matcher.find()) {
                Log.w("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
                hm5.I("Corrupted lib name detected");
                js6Var = new hs6(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
            } else {
                js6Var = new js6(str, unsatisfiedLinkError.toString());
            }
        } else {
            hm5.I("Corrupted lib file detected");
            js6Var = new gs6(str, unsatisfiedLinkError.toString());
        }
        js6Var.initCause(unsatisfiedLinkError);
        return js6Var;
    }

    public static Uri I(n21 n21Var, int i) {
        String string;
        String extensionFromMimeType;
        Uri uriF;
        String str = (String) n21Var.z;
        ContentResolver contentResolver = yq5.b.getApplicationContext().getContentResolver();
        ContentValues contentValues = new ContentValues();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (i == 1) {
                string = Environment.DIRECTORY_MUSIC;
            } else if (i == 3) {
                string = Environment.DIRECTORY_MOVIES;
            } else if (i == 2) {
                string = Environment.DIRECTORY_PICTURES;
            } else {
                string = i == 4 ? Environment.DIRECTORY_DOWNLOADS : Environment.DIRECTORY_DOWNLOADS;
            }
        } else if (i == 1) {
            string = rq5.c().get("LegacyMusicDir").toString();
        } else if (i == 3) {
            string = rq5.c().get("LegacyMovieDir").toString();
        } else if (i == 2) {
            string = rq5.c().get("LegacyPictureDir").toString();
        } else {
            string = i == 4 ? rq5.c().get("LegacyDownloadDir").toString() : rq5.c().get("LegacyDownloadDir").toString();
        }
        String str2 = (String) n21Var.y;
        String strI = (String) n21Var.x;
        if (i2 >= 29) {
            contentValues.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
            contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
            contentValues.put("mime_type", str);
            contentValues.put("_display_name", strI);
            contentValues.put("relative_path", string + '/' + str2);
            if (i == 1) {
                uriF = i2 >= 29 ? MediaStore.Audio.Media.getContentUri("external_primary") : MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            } else if (i == 3) {
                uriF = i2 >= 29 ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if (i == 2) {
                uriF = i2 >= 29 ? MediaStore.Images.Media.getContentUri("external_primary") : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else {
                uriF = (i != 4 || i2 < 29) ? null : hh4.f();
            }
            try {
                return contentResolver.insert(uriF, contentValues);
            } catch (Exception unused) {
                return null;
            }
        }
        StringBuilder sbM = bv0.m(string);
        StringBuilder sbO = pa3.o(str2, "/");
        if (str != null) {
            extensionFromMimeType = str.equals("application/octet-stream") ? "bin" : MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        } else {
            extensionFromMimeType = "";
        }
        if (extensionFromMimeType != null && !extensionFromMimeType.isEmpty() && !strI.endsWith(".".concat(extensionFromMimeType))) {
            strI = bv0.i(strI, ".", extensionFromMimeType);
            if (strI.endsWith(".")) {
                int i3 = h17.a;
                int length = strI.length();
                if (length != 0) {
                    while (length != 0 && ".".indexOf(strI.charAt(length - 1)) != -1) {
                        length--;
                    }
                    strI = strI.substring(0, length);
                }
            }
        }
        sbO.append(strI);
        sbM.append(sbO.toString());
        File file = new File(sbM.toString());
        if (file.exists()) {
            return Uri.fromFile(file);
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            try {
                file.createNewFile();
                return Uri.fromFile(file);
            } catch (IOException unused2) {
            }
        }
        return null;
    }

    public static final void K(w76 w76Var, String str) {
        w76Var.getClass();
        j86 j86VarB0 = w76Var.B0(str);
        try {
            j86VarB0.v0();
            j93.e(j86VarB0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public static String[] L(tp1 tp1Var) throws ClosedByInterruptException {
        if (!(tp1Var instanceof up1)) {
            return M(tp1Var);
        }
        up1 up1Var = (up1) tp1Var;
        int i = 0;
        while (true) {
            try {
                return M(up1Var);
            } catch (ClosedByInterruptException e2) {
                i++;
                if (i > 4) {
                    throw e2;
                }
                Thread.interrupted();
                Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e2);
                FileInputStream fileInputStream = new FileInputStream(up1Var.x);
                up1Var.y = fileInputStream;
                up1Var.z = fileInputStream.getChannel();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01be */
    /* JADX WARN: Code duplicated, block: B:104:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:105:0x01ca */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:109:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:110:0x01de */
    /* JADX WARN: Code duplicated, block: B:114:0x01fd */
    /* JADX WARN: Code duplicated, block: B:117:0x020f */
    /* JADX WARN: Code duplicated, block: B:120:0x0218 */
    /* JADX WARN: Code duplicated, block: B:122:0x021e */
    /* JADX WARN: Code duplicated, block: B:123:0x0221 */
    /* JADX WARN: Code duplicated, block: B:127:0x022b */
    /* JADX WARN: Code duplicated, block: B:128:0x022c */
    /* JADX WARN: Code duplicated, block: B:130:0x0232 */
    /* JADX WARN: Code duplicated, block: B:132:0x023a */
    /* JADX WARN: Code duplicated, block: B:134:0x0242 */
    /* JADX WARN: Code duplicated, block: B:141:0x0140 */
    /* JADX WARN: Code duplicated, block: B:143:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:145:0x0212 */
    /* JADX WARN: Code duplicated, block: B:148:0x0204 */
    /* JADX WARN: Code duplicated, block: B:68:0x0135 */
    /* JADX WARN: Code duplicated, block: B:69:0x0138 */
    /* JADX WARN: Code duplicated, block: B:74:0x0144 */
    /* JADX WARN: Code duplicated, block: B:77:0x0150 */
    /* JADX WARN: Code duplicated, block: B:78:0x0152 */
    /* JADX WARN: Code duplicated, block: B:79:0x0157 */
    /* JADX WARN: Code duplicated, block: B:82:0x015f */
    /* JADX WARN: Code duplicated, block: B:83:0x0161 */
    /* JADX WARN: Code duplicated, block: B:84:0x0168 */
    /* JADX WARN: Code duplicated, block: B:86:0x0173 */
    /* JADX WARN: Code duplicated, block: B:87:0x017e */
    /* JADX WARN: Code duplicated, block: B:93:0x0194 */
    /* JADX WARN: Code duplicated, block: B:94:0x019b */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac */
    public static String[] M(tp1 tp1Var) {
        long jR;
        int i;
        long jR2;
        long jR3;
        long jR4;
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        int i4;
        String[] strArr;
        int i5;
        long jR5;
        long j4;
        long jR6;
        long j5;
        StringBuilder sb;
        long j6;
        short s;
        long jR7;
        long jR8;
        long jR9;
        long jR10;
        long jR11;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jR12 = R(tp1Var, byteBufferAllocate, 0L);
        if (jR12 != 1179403647) {
            throw new ke4("file is not ELF: magic is 0x" + Long.toHexString(jR12) + ", it should be " + Long.toHexString(1179403647L));
        }
        Y(tp1Var, byteBufferAllocate, 1, 4L);
        boolean z = ((short) (byteBufferAllocate.get() & 255)) == 1;
        Y(tp1Var, byteBufferAllocate, 1, 5L);
        if (((short) (byteBufferAllocate.get() & 255)) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        if (z) {
            jR = R(tp1Var, byteBufferAllocate, 28L);
        } else {
            Y(tp1Var, byteBufferAllocate, 8, 32L);
            jR = byteBufferAllocate.getLong();
        }
        if (z) {
            Y(tp1Var, byteBufferAllocate, 2, 44L);
            i = byteBufferAllocate.getShort() & 65535;
        } else {
            Y(tp1Var, byteBufferAllocate, 2, 56L);
            i = byteBufferAllocate.getShort() & 65535;
        }
        long jR13 = i;
        Y(tp1Var, byteBufferAllocate, 2, z ? 42L : 54L);
        int i6 = byteBufferAllocate.getShort() & 65535;
        long j7 = 40;
        if (jR13 == 65535) {
            if (z) {
                jR11 = R(tp1Var, byteBufferAllocate, 32L);
            } else {
                Y(tp1Var, byteBufferAllocate, 8, 40L);
                jR11 = byteBufferAllocate.getLong();
            }
            jR13 = z ? R(tp1Var, byteBufferAllocate, jR11 + 28) : R(tp1Var, byteBufferAllocate, jR11 + 44);
        }
        long j8 = 0;
        long j9 = jR;
        while (true) {
            if (j8 >= jR13) {
                jR2 = 0;
                break;
            }
            if ((z ? R(tp1Var, byteBufferAllocate, j9) : R(tp1Var, byteBufferAllocate, j9)) == 2) {
                if (!z) {
                    Y(tp1Var, byteBufferAllocate, 8, j9 + 8);
                    jR2 = byteBufferAllocate.getLong();
                    break;
                }
                jR2 = R(tp1Var, byteBufferAllocate, j9 + 4);
                break;
            }
            j9 += (long) i6;
            j8++;
            z = z;
        }
        boolean z2 = z;
        if (jR2 == 0) {
            throw new ke4("ELF file does not contain dynamic linking information");
        }
        long j10 = jR2;
        long j11 = 0;
        int i7 = 0;
        while (true) {
            if (z2) {
                jR3 = R(tp1Var, byteBufferAllocate, j10);
            } else {
                Y(tp1Var, byteBufferAllocate, 8, j10);
                jR3 = byteBufferAllocate.getLong();
            }
            long j12 = j7;
            if (jR3 != 1) {
                if (jR3 == 5) {
                    if (z2) {
                        jR4 = R(tp1Var, byteBufferAllocate, j10 + 4);
                    } else {
                        Y(tp1Var, byteBufferAllocate, 8, j10 + 8);
                        jR4 = byteBufferAllocate.getLong();
                    }
                    j11 = jR4;
                }
                if (z2) {
                    j = 8;
                } else {
                    j = 16;
                }
                j10 += j;
                if (jR3 == 0) {
                    if (j11 != 0) {
                        throw new ke4("Dynamic section string-table not found");
                    }
                    j2 = jR;
                    i2 = 0;
                    while (true) {
                        i3 = i6;
                        if (i2 < jR13) {
                            i7 = i7;
                            j3 = 0;
                            break;
                        }
                        if (z2) {
                            jR7 = R(tp1Var, byteBufferAllocate, j2);
                        } else {
                            jR7 = R(tp1Var, byteBufferAllocate, j2);
                        }
                        if (jR7 == 1) {
                            if (z2) {
                                jR8 = R(tp1Var, byteBufferAllocate, j2 + 8);
                            } else {
                                Y(tp1Var, byteBufferAllocate, 8, j2 + 16);
                                jR8 = byteBufferAllocate.getLong();
                            }
                            if (z2) {
                                jR9 = R(tp1Var, byteBufferAllocate, j2 + 20);
                            } else {
                                Y(tp1Var, byteBufferAllocate, 8, j2 + j12);
                                jR9 = byteBufferAllocate.getLong();
                            }
                            if (jR8 <= j11 && j11 < jR9 + jR8) {
                                if (z2) {
                                    jR10 = R(tp1Var, byteBufferAllocate, j2 + 4);
                                } else {
                                    Y(tp1Var, byteBufferAllocate, 8, j2 + 8);
                                    jR10 = byteBufferAllocate.getLong();
                                }
                                j3 = (j11 - jR8) + jR10;
                                break;
                            }
                        } else {
                            i7 = i7;
                        }
                        i6 = i3;
                        j2 += (long) i6;
                        i2++;
                        i7 = i7;
                    }
                    if (j3 != 0) {
                        throw new ke4("did not find file offset of DT_STRTAB table");
                    }
                    i4 = i7;
                    strArr = new String[i4];
                    i5 = 0;
                    do {
                        if (z2) {
                            jR5 = R(tp1Var, byteBufferAllocate, jR2);
                        } else {
                            Y(tp1Var, byteBufferAllocate, 8, jR2);
                            jR5 = byteBufferAllocate.getLong();
                        }
                        if (jR5 != 1) {
                            if (z2) {
                                jR6 = R(tp1Var, byteBufferAllocate, jR2 + 4);
                            } else {
                                Y(tp1Var, byteBufferAllocate, 8, jR2 + 8);
                                jR6 = byteBufferAllocate.getLong();
                            }
                            j5 = j3 + jR6;
                            sb = new StringBuilder();
                            while (true) {
                                j6 = j5 + 1;
                                Y(tp1Var, byteBufferAllocate, 1, j5);
                                s = (short) (byteBufferAllocate.get() & 255);
                                if (s != 0) {
                                    break;
                                }
                                sb.append((char) s);
                                j5 = j6;
                            }
                            strArr[i5] = sb.toString();
                            if (i5 != Integer.MAX_VALUE) {
                                throw new ke4("malformed DT_NEEDED section");
                            }
                            i5++;
                        }
                        if (z2) {
                            j4 = 8;
                        } else {
                            j4 = 16;
                        }
                        jR2 += j4;
                    } while (jR5 != 0);
                    if (i5 == i4) {
                        return strArr;
                    }
                    throw new ke4("malformed DT_NEEDED section");
                }
                j7 = j12;
            } else {
                if (i7 == Integer.MAX_VALUE) {
                    throw new ke4("malformed DT_NEEDED section");
                }
                i7++;
            }
            if (z2) {
                j = 8;
            } else {
                j = 16;
            }
            j10 += j;
            if (jR3 == 0) {
                if (j11 != 0) {
                    throw new ke4("Dynamic section string-table not found");
                }
                j2 = jR;
                i2 = 0;
                while (true) {
                    i3 = i6;
                    if (i2 < jR13) {
                        i7 = i7;
                        j3 = 0;
                        break;
                    }
                    if (z2) {
                        jR7 = R(tp1Var, byteBufferAllocate, j2);
                    } else {
                        jR7 = R(tp1Var, byteBufferAllocate, j2);
                    }
                    if (jR7 == 1) {
                        if (z2) {
                            jR8 = R(tp1Var, byteBufferAllocate, j2 + 8);
                        } else {
                            Y(tp1Var, byteBufferAllocate, 8, j2 + 16);
                            jR8 = byteBufferAllocate.getLong();
                        }
                        if (z2) {
                            jR9 = R(tp1Var, byteBufferAllocate, j2 + 20);
                        } else {
                            Y(tp1Var, byteBufferAllocate, 8, j2 + j12);
                            jR9 = byteBufferAllocate.getLong();
                        }
                        if (jR8 <= j11) {
                            if (z2) {
                                jR10 = R(tp1Var, byteBufferAllocate, j2 + 4);
                            } else {
                                Y(tp1Var, byteBufferAllocate, 8, j2 + 8);
                                jR10 = byteBufferAllocate.getLong();
                            }
                            j3 = (j11 - jR8) + jR10;
                            break;
                        }
                    } else {
                        i7 = i7;
                    }
                    i6 = i3;
                    j2 += (long) i6;
                    i2++;
                    i7 = i7;
                }
                if (j3 != 0) {
                    throw new ke4("did not find file offset of DT_STRTAB table");
                }
                i4 = i7;
                strArr = new String[i4];
                i5 = 0;
                do {
                    if (z2) {
                        jR5 = R(tp1Var, byteBufferAllocate, jR2);
                    } else {
                        Y(tp1Var, byteBufferAllocate, 8, jR2);
                        jR5 = byteBufferAllocate.getLong();
                    }
                    if (jR5 != 1) {
                        if (z2) {
                            jR6 = R(tp1Var, byteBufferAllocate, jR2 + 4);
                        } else {
                            Y(tp1Var, byteBufferAllocate, 8, jR2 + 8);
                            jR6 = byteBufferAllocate.getLong();
                        }
                        j5 = j3 + jR6;
                        sb = new StringBuilder();
                        while (true) {
                            j6 = j5 + 1;
                            Y(tp1Var, byteBufferAllocate, 1, j5);
                            s = (short) (byteBufferAllocate.get() & 255);
                            if (s != 0) {
                                break;
                                break;
                            }
                            sb.append((char) s);
                            j5 = j6;
                        }
                        strArr[i5] = sb.toString();
                        if (i5 != Integer.MAX_VALUE) {
                            throw new ke4("malformed DT_NEEDED section");
                        }
                        i5++;
                    }
                    if (z2) {
                        j4 = 8;
                    } else {
                        j4 = 16;
                    }
                    jR2 += j4;
                } while (jR5 != 0);
                if (i5 == i4) {
                    return strArr;
                }
                throw new ke4("malformed DT_NEEDED section");
            }
            j7 = j12;
        }
    }

    public static float O(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return cp1.b(edgeEffect);
        }
        return 0.0f;
    }

    public static Paint Q(float f2, int i) {
        if (f2 <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStrokeWidth(f2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public static long R(tp1 tp1Var, ByteBuffer byteBuffer, long j) {
        Y(tp1Var, byteBuffer, 4, j);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public static boolean S() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static final void T(Context context) {
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            fa2.m().a(j58.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(vd.a.a(context), "androidx.work.workdb");
            String[] strArr = j58.b;
            int iQ = y14.Q(strArr.length);
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : x14.X(linkedHashMap, new Pair(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        fa2.m().s(j58.a, "Over-writing contents of " + file3);
                    }
                    fa2.m().a(j58.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static float V(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return cp1.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static final boolean W(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static void X(Throwable th) throws Throwable {
        if (Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (!RuntimeException.class.isInstance(th)) {
            throw new RuntimeException(th);
        }
        throw ((Throwable) RuntimeException.class.cast(th));
    }

    public static void Y(tp1 tp1Var, ByteBuffer byteBuffer, int i, long j) {
        int iQ;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (iQ = tp1Var.Q(byteBuffer, j)) != -1) {
            j += (long) iQ;
        }
        if (byteBuffer.remaining() > 0) {
            throw new ke4("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    public static int Z(int i, y05 y05Var) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return y05Var.A() + 1;
            case 7:
                return y05Var.H() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public static HashMap a0(List list, HashMap map, List list2) {
        ba5 ba5VarE;
        Object obj;
        HashMap map2 = new HashMap();
        if (((String) hl0.b(map, "localeMatcher")).equals("lookup")) {
            String[] strArr = (String[]) list.toArray(new String[list.size()]);
            String[] strArrM = ak4.m();
            ba5VarE = new ba5(20);
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    ba5VarE.x = new uv3(ULocale.getDefault(ULocale.Category.FORMAT));
                    break;
                }
                uv3 uv3VarH = qx4.h(strArr[i]);
                uv3VarH.a();
                ULocale.Builder builder = new ULocale.Builder();
                builder.setLocale(uv3VarH.a);
                builder.clearExtensions();
                String strA = ak4.a(builder.build().toLanguageTag(), strArrM);
                if (!strA.isEmpty()) {
                    ba5VarE.x = qx4.h(strA);
                    ba5VarE.y = uv3VarH.b();
                    break;
                }
                i++;
            }
        } else {
            ba5VarE = ak4.e((String[]) list.toArray(new String[list.size()]));
        }
        HashSet<String> hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            q93 q93Var = hl0.f;
            if (((HashMap) ba5VarE.y).isEmpty() || !((HashMap) ba5VarE.y).containsKey(str)) {
                obj = q93Var;
            } else {
                String str2 = (String) ((HashMap) ba5VarE.y).get(str);
                boolean zIsEmpty = str2.isEmpty();
                String str3 = str2;
                if (zIsEmpty) {
                    str3 = "true";
                }
                hashSet.add(str);
                obj = str3;
            }
            Object obj2 = obj;
            if (map.containsKey(str)) {
                Object objB = hl0.b(map, str);
                boolean z = objB instanceof String;
                Object obj3 = objB;
                if (z) {
                    boolean zIsEmpty2 = ((String) objB).isEmpty();
                    obj3 = objB;
                    if (zIsEmpty2) {
                        obj3 = Boolean.TRUE;
                    }
                }
                obj2 = obj;
                if (!(obj3 instanceof r93)) {
                    boolean zEquals = obj3.equals(obj);
                    obj2 = obj;
                    if (!zEquals) {
                        hashSet.remove(str);
                        obj2 = obj3;
                    }
                }
            }
            boolean z2 = obj2 instanceof q93;
            Object objC = obj2;
            if (!z2) {
                objC = nl7.c(obj2, str);
            }
            if (!(objC instanceof String) || nl7.a(str, (String) objC, (uv3) ba5VarE.x)) {
                map2.put(str, objC);
            } else {
                map2.put(str, q93Var);
            }
        }
        for (String str4 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String str5 = (String) nl7.c((String) ((HashMap) ba5VarE.y).get(str4), str4);
            if (str5 == null || nl7.a(str4, str5, (uv3) ba5VarE.x)) {
                arrayList.add(str5);
                ((uv3) ba5VarE.x).c(str4, arrayList);
            }
        }
        map2.put("locale", (uv3) ba5VarE.x);
        return map2;
    }

    public static final void b0(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00be */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.io.OutputStream] */
    public static boolean c0(Uri uri, String str, boolean z, Promise promise, ReactApplicationContext reactApplicationContext) throws Throwable {
        IOException e2;
        Throwable th;
        ?? r2;
        Throwable th2;
        FileOutputStream fileOutputStream;
        int i = Build.VERSION.SDK_INT;
        ?? r6 = 0;
        FileInputStream fileInputStream = null;
        if (i < 29) {
            try {
                File file = new File(fr5.b(fr5.b(uri.toString())));
                File parentFile = file.getParentFile();
                if (file.exists() || ((parentFile == null || parentFile.exists() || parentFile.mkdirs() || parentFile.exists()) && file.createNewFile())) {
                    File file2 = new File(fr5.b(str));
                    if (file2.exists()) {
                        byte[] bArr = new byte[10240];
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file2);
                            try {
                                fileOutputStream = new FileOutputStream(file, false);
                                while (true) {
                                    try {
                                        int i2 = fileInputStream2.read(bArr);
                                        if (i2 <= 0) {
                                            fileInputStream2.close();
                                            fileOutputStream.close();
                                            return true;
                                        }
                                        fileOutputStream.write(bArr, 0, i2);
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        fileInputStream = fileInputStream2;
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                fileOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            fileOutputStream = null;
                        }
                    }
                }
            } catch (FileNotFoundException | Exception unused) {
            }
            return false;
        }
        try {
            try {
                try {
                    Context applicationContext = reactApplicationContext.getApplicationContext();
                    ContentResolver contentResolver = applicationContext.getContentResolver();
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "w");
                        String strB = fr5.b(str);
                        File file3 = new File(strB);
                        if (!file3.exists()) {
                            promise.reject("ENOENT", "No such file ('" + strB + "')");
                            return false;
                        }
                        FileInputStream fileInputStream3 = new FileInputStream(file3);
                        FileOutputStream fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        if (z) {
                            fileInputStream3.read(new byte[(int) file3.length()]);
                            throw new IllegalStateException("Write to media file with transform was specified but the shared file transformer is not set");
                        }
                        byte[] bArr2 = new byte[10240];
                        while (true) {
                            int i3 = fileInputStream3.read(bArr2);
                            if (i3 <= 0) {
                                try {
                                    break;
                                } catch (Throwable th6) {
                                    r6 = uri;
                                    th = th6;
                                    if (r6 != 0) {
                                        r6.close();
                                    }
                                    throw th;
                                }
                            }
                            fileOutputStream2.write(bArr2, 0, i3);
                        }
                        fileInputStream3.close();
                        fileOutputStream2.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                            return true;
                        }
                        try {
                            promise.reject(new IOException("Failed to get output stream."));
                            if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            return false;
                        } catch (IOException e3) {
                            e2 = e3;
                            r2 = contentResolver;
                            uri = outputStreamOpenOutputStream;
                            r2.delete(null, null, null);
                            promise.reject(e2);
                            if (uri != 0) {
                                uri.close();
                            }
                            return false;
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        promise.reject(new IOException("Failed to get output stream."));
                        return false;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                promise.reject("ReactNativeBlobUtil.createMediaFile", "Cannot write to file, file might not exist");
                return false;
            }
        } catch (IOException e5) {
            e2 = e5;
            uri = 0;
            r2 = i;
        }
    }

    public float A() {
        J();
        throw null;
    }

    public long B(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return t();
    }

    public double C() {
        J();
        throw null;
    }

    public abstract b32 H(ax axVar, ky kyVar);

    public void J() {
        throw new zj6(iz5.a.b(getClass()) + " can't retrieve untyped values");
    }

    public abstract void N(b32 b32Var, s58 s58Var);

    public abstract Map P(b32 b32Var, int i);

    public abstract void U(b32 b32Var);

    public void a(pj6 pj6Var) {
        pj6Var.getClass();
    }

    public ho0 b(pj6 pj6Var) {
        pj6Var.getClass();
        return this;
    }

    public Object d(ek3 ek3Var) {
        ek3Var.getClass();
        return ek3Var.c(this);
    }

    public d61 e(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return p(ya5Var.g(i));
    }

    public boolean f() {
        J();
        throw null;
    }

    public char g() {
        J();
        throw null;
    }

    public char i(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return g();
    }

    public float j(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return A();
    }

    public byte l(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return x();
    }

    public String m(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return s();
    }

    public abstract int n();

    public short o(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return z();
    }

    public d61 p(pj6 pj6Var) {
        pj6Var.getClass();
        return this;
    }

    public Object q(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        return d(ek3Var);
    }

    public int r(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return n();
    }

    public String s() {
        J();
        throw null;
    }

    public abstract long t();

    public boolean u() {
        return true;
    }

    public Object v(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        if (ek3Var.d().isNullable() || u()) {
            return d(ek3Var);
        }
        return null;
    }

    public boolean w(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return f();
    }

    public abstract byte x();

    public double y(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return C();
    }

    public abstract short z();
}
