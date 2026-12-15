package defpackage;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tp7 {
    public static final z47 a = new z47(new vm5(9));

    public static String a(ql qlVar) {
        qlVar.getClass();
        String strConcat = qlVar.b;
        if (strConcat == null) {
            strConcat = "";
        } else if (!u17.h0(strConcat, ".", false)) {
            strConcat = ".".concat(strConcat);
        }
        String str = qlVar.a;
        if (str != null) {
            return str.concat(strConcat);
        }
        return "asset-" + new Date().getTime() + "-" + new Random().nextInt() + strConcat;
    }

    public static LinkedHashMap b(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                obj.getClass();
                linkedHashMap.put(next, (String) obj);
            } catch (ClassCastException unused) {
                throw new Exception("The values in the JSON object must be strings");
            }
        }
        return linkedHashMap;
    }

    public static File c(Context context) throws Exception {
        context.getClass();
        File file = new File(context.getFilesDir(), ".expo-internal");
        if (file.exists()) {
            if (file.isFile()) {
                throw new Exception("File already exists at the location of the Updates Directory: " + file + " ; aborting");
            }
        } else if (!file.mkdir()) {
            throw new Exception("Failed to create Updates Directory: mkdir() returned false");
        }
        return file;
    }

    public static boolean d(String str) {
        if (str.length() > 0 && !str.equals(".") && !str.equals("..")) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '/' && cCharAt != '\\' && cCharAt != 0) {
                }
            }
            return true;
        }
        return false;
    }

    public static String e(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object value = a.getValue();
        value.getClass();
        Matcher matcher = ((Pattern) value).matcher(str);
        int iP0 = m17.p0(str, ';', 0, 6);
        while (iP0 < str.length()) {
            matcher.region(iP0, str.length());
            if (!matcher.lookingAt()) {
                p70.q(dr0.k("Parameter is not formatted correctly: \"", str.substring(iP0), "\" for: \"", str, "\""));
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                iP0 = matcher.end();
            } else {
                String strGroup2 = matcher.group(2);
                if (strGroup2 == null) {
                    strGroup2 = matcher.group(3);
                } else if (u17.h0(strGroup2, "'", false) && u17.a0(strGroup2, "'", false) && strGroup2.length() > 2) {
                    strGroup2 = strGroup2.substring(1, strGroup2.length() - 1);
                }
                if (!linkedHashMap.containsKey(strGroup)) {
                    linkedHashMap.put(strGroup, strGroup2);
                }
                iP0 = matcher.end();
            }
        }
        return (String) linkedHashMap.get("name");
    }

    public static Date f(String str) throws ParseException {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'X'", Locale.US).parse(str);
            date.getClass();
            return date;
        } catch (Exception unused) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date2 = simpleDateFormat.parse(str);
            date2.getClass();
            return date2;
        }
    }

    public static byte[] g(File file) throws NoSuchAlgorithmException, IOException {
        try {
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance("SHA-256"));
                do {
                    try {
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(digestInputStream, th);
                            throw th2;
                        }
                    }
                } while (digestInputStream.read(bArr) != -1);
                byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                bArrDigest.getClass();
                digestInputStream.close();
                fileInputStream.close();
                return bArrDigest;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(fileInputStream, th3);
                    throw th4;
                }
            }
        } catch (IOException e) {
            Log.e("tp7", "Failed to checksum file via SHA-256: " + file, e);
            throw e;
        } catch (NoSuchAlgorithmException e2) {
            Log.e("tp7", "Failed to checksum file via SHA-256: " + file, e2);
            throw e2;
        }
    }

    public static byte[] h(InputStream inputStream, File file, String str) throws IOException {
        inputStream.getClass();
        file.getClass();
        DigestInputStream digestInputStream = new DigestInputStream(inputStream, MessageDigest.getInstance("SHA-256"));
        try {
            File file2 = new File(file.getAbsolutePath() + ".tmp");
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    a51.d(digestInputStream, fileOutputStream, 8192);
                    fileOutputStream.close();
                    digestInputStream.close();
                    byte[] bArrDigest = digestInputStream.getMessageDigest().digest();
                    bArrDigest.getClass();
                    String strEncodeToString = Base64.encodeToString(bArrDigest, 11);
                    strEncodeToString.getClass();
                    if (str != null && !str.equals(strEncodeToString)) {
                        throw new IOException("File download was successful but base64url-encoded SHA-256 did not match expected; expected: " + str + "; actual: " + strEncodeToString);
                    }
                    try {
                        try {
                            k82.J(file2, file, true, 4);
                            file2.delete();
                            digestInputStream.close();
                            return bArrDigest;
                        } catch (Throwable th) {
                            file2.delete();
                            throw th;
                        }
                    } catch (zo4 unused) {
                        throw new IOException("File download was successful, but temp file " + file2.getAbsolutePath() + " does not exist");
                    } catch (Exception e) {
                        throw new IOException("File download was successful, but an exception occurred: " + e);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        qj8.f(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    qj8.f(digestInputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                qj8.f(digestInputStream, th6);
                throw th7;
            }
        }
    }
}
