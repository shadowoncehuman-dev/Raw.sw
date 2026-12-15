package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.imagepicker.ImagePickerAsset;
import expo.modules.imagepicker.ImagePickerOptions;
import expo.modules.imagepicker.MediaType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g13 implements ph {
    public final n13 x;

    public /* synthetic */ g13(n13 n13Var) {
        this.x = n13Var;
    }

    public t8 a(Uri uri) throws IOException {
        Object z46Var;
        Cursor cursorQuery = b().getContentResolver().query(uri, (String[]) hl0.T("_display_name", "_size").toArray(new String[0]), null, null, null);
        Object obj = null;
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return null;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                Integer numValueOf = Integer.valueOf(columnIndex);
                if (columnIndex == -1) {
                    numValueOf = null;
                }
                String string = numValueOf != null ? cursorQuery.getString(numValueOf.intValue()) : null;
                int columnIndex2 = cursorQuery.getColumnIndex("_size");
                Integer numValueOf2 = Integer.valueOf(columnIndex2);
                if (columnIndex2 == -1) {
                    numValueOf2 = null;
                }
                z46Var = new t8(string, numValueOf2 != null ? Long.valueOf(cursorQuery.getLong(numValueOf2.intValue())) : null);
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            if (!(z46Var instanceof z46)) {
                obj = z46Var;
            }
            t8 t8Var = (t8) obj;
            cursorQuery.close();
            return t8Var;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                qj8.f(cursorQuery, th2);
                throw th3;
            }
        }
    }

    public ReactApplicationContext b() {
        ReactApplicationContext reactApplicationContextF = this.x.getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        p70.s("React Application Context is null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0147 */
    /* JADX WARN: Code duplicated, block: B:57:0x0155 */
    /* JADX WARN: Code duplicated, block: B:62:0x0169 */
    /* JADX WARN: Code duplicated, block: B:64:0x016c */
    /* JADX WARN: Code duplicated, block: B:67:0x0195 */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb */
    /* JADX WARN: Code duplicated, block: B:75:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2 */
    public Object c(Uri uri, ImagePickerOptions imagePickerOptions, tt0 tt0Var) throws IOException {
        k54 k54Var;
        String str;
        File fileE;
        ImagePickerOptions imagePickerOptions2;
        String str2;
        oz2 oz2Var;
        Uri uri2;
        oz2 oz2Var2;
        ImagePickerOptions imagePickerOptions3;
        File file;
        oz2 oz2Var3;
        String strEncodeToString;
        File file2;
        String str3;
        boolean exif;
        Boolean boolValueOf;
        Object objA;
        File file3;
        Uri uri3;
        ByteArrayOutputStream byteArrayOutputStream;
        t8 t8VarA;
        String name;
        long length;
        Long l;
        Uri uri4 = uri;
        if (tt0Var instanceof k54) {
            k54Var = (k54) tt0Var;
            int i = k54Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                k54Var.F = i - Integer.MIN_VALUE;
            } else {
                k54Var = new k54(this, tt0Var);
            }
        } else {
            k54Var = new k54(this, tt0Var);
        }
        Object objC = k54Var.D;
        int i2 = k54Var.F;
        Bundle bundle = null;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(objC);
            double quality = imagePickerOptions.getQuality();
            n13 n13Var = this.x;
            pz2 ra4Var = quality == 1.0d ? new ra4(4) : new sw(n13Var, imagePickerOptions.getQuality());
            ContentResolver contentResolver = b().getContentResolver();
            contentResolver.getClass();
            String strX = vl8.x(contentResolver, uri4);
            if (strX == null) {
                p70.s("Required value was null.");
                return null;
            }
            File fileC = n13Var.getAppContext().c();
            if (u17.a0(strX, "png", true)) {
                str = ".png";
            } else if (u17.a0(strX, "gif", true)) {
                str = ".gif";
            } else if (u17.a0(strX, "bmp", true)) {
                str = ".bmp";
            } else if (u17.a0(strX, "webp", true)) {
                str = ".webp";
            } else {
                if (!u17.a0(strX, "jpeg", true)) {
                    Log.w("ExponentImagePicker", "Image file " + strX + " is of unsupported type. Falling back to JPEG instead.");
                }
                str = ".jpeg";
            }
            fileE = vl8.e(fileC, str);
            ContentResolver contentResolver2 = b().getContentResolver();
            contentResolver2.getClass();
            k54Var.x = uri4;
            imagePickerOptions2 = imagePickerOptions;
            k54Var.y = imagePickerOptions2;
            k54Var.z = strX;
            k54Var.A = fileE;
            k54Var.F = 1;
            objC = ra4Var.c(uri4, fileE, contentResolver2, k54Var);
            if (objC != ov0Var) {
                str2 = strX;
            }
            return ov0Var;
        }
        if (i2 == 1) {
            File file4 = k54Var.A;
            String str4 = k54Var.z;
            ImagePickerOptions imagePickerOptions4 = k54Var.y;
            Uri uri5 = k54Var.x;
            tn2.C(objC);
            imagePickerOptions2 = imagePickerOptions4;
            str2 = str4;
            fileE = file4;
            uri4 = uri5;
        } else {
            if (i2 == 2) {
                oz2Var2 = k54Var.B;
                fileE = k54Var.A;
                str2 = k54Var.z;
                imagePickerOptions3 = k54Var.y;
                uri2 = k54Var.x;
                tn2.C(objC);
                byteArrayOutputStream = (ByteArrayOutputStream) objC;
                if (byteArrayOutputStream != null) {
                    file = fileE;
                    oz2Var3 = oz2Var2;
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } else {
                    oz2Var = oz2Var2;
                    imagePickerOptions2 = imagePickerOptions3;
                    uri4 = uri2;
                    file = fileE;
                    oz2Var3 = oz2Var;
                    uri2 = uri4;
                    strEncodeToString = null;
                    imagePickerOptions3 = imagePickerOptions2;
                }
                file2 = file;
                str3 = str2;
                exif = imagePickerOptions3.getExif();
                boolValueOf = Boolean.valueOf(exif);
                if (!exif) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    ContentResolver contentResolver3 = b().getContentResolver();
                    contentResolver3.getClass();
                    k54Var.x = uri2;
                    k54Var.y = null;
                    k54Var.z = str3;
                    k54Var.A = file2;
                    k54Var.B = oz2Var3;
                    k54Var.C = strEncodeToString;
                    k54Var.F = 3;
                    oz2Var3.getClass();
                    objA = ve2.A(new nz2(contentResolver3, oz2Var3, 0), k54Var);
                    if (objA != ov0Var) {
                        file3 = file2;
                        objC = objA;
                        uri3 = uri2;
                    }
                    return ov0Var;
                }
                String str5 = strEncodeToString;
                String str6 = str3;
                Bundle bundle2 = bundle;
                t8VarA = a(uri2);
                Uri uri6 = uri2;
                MediaType mediaType = MediaType.IMAGE;
                String string = Uri.fromFile(file2).toString();
                string.getClass();
                int i3 = oz2Var3.a;
                int i4 = oz2Var3.b;
                if (t8VarA != null || (name = t8VarA.a) == null) {
                    name = file2.getName();
                }
                String str7 = name;
                if (t8VarA != null || (l = t8VarA.b) == null) {
                    length = file2.length();
                } else {
                    length = l.longValue();
                }
                return new ImagePickerAsset(vl8.q(uri6), mediaType, string, i3, i4, str7, new Long(length), str6, str5, bundle2, null, null, 3072, null);
            }
            if (i2 != 3) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            strEncodeToString = k54Var.C;
            oz2Var3 = k54Var.B;
            file3 = k54Var.A;
            str3 = k54Var.z;
            uri3 = k54Var.x;
            tn2.C(objC);
        }
        bundle = (Bundle) objC;
        uri2 = uri3;
        file2 = file3;
        String str8 = strEncodeToString;
        String str9 = str3;
        Bundle bundle3 = bundle;
        t8VarA = a(uri2);
        Uri uri7 = uri2;
        MediaType mediaType2 = MediaType.IMAGE;
        String string2 = Uri.fromFile(file2).toString();
        string2.getClass();
        int i5 = oz2Var3.a;
        int i6 = oz2Var3.b;
        if (t8VarA != null) {
            name = file2.getName();
        } else {
            name = file2.getName();
        }
        String str10 = name;
        if (t8VarA != null) {
            length = file2.length();
        } else {
            length = file2.length();
        }
        return new ImagePickerAsset(vl8.q(uri7), mediaType2, string2, i5, i6, str10, new Long(length), str9, str8, bundle3, null, null, 3072, null);
        oz2Var = (oz2) objC;
        boolean base64 = imagePickerOptions2.getBase64();
        Boolean boolValueOf2 = Boolean.valueOf(base64);
        if (!base64) {
            boolValueOf2 = null;
        }
        if (boolValueOf2 == null) {
            file = fileE;
            oz2Var3 = oz2Var;
            uri2 = uri4;
            strEncodeToString = null;
            imagePickerOptions3 = imagePickerOptions2;
            file2 = file;
            str3 = str2;
            exif = imagePickerOptions3.getExif();
            boolValueOf = Boolean.valueOf(exif);
            if (!exif) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                ContentResolver contentResolver4 = b().getContentResolver();
                contentResolver4.getClass();
                k54Var.x = uri2;
                k54Var.y = null;
                k54Var.z = str3;
                k54Var.A = file2;
                k54Var.B = oz2Var3;
                k54Var.C = strEncodeToString;
                k54Var.F = 3;
                oz2Var3.getClass();
                objA = ve2.A(new nz2(contentResolver4, oz2Var3, 0), k54Var);
                if (objA != ov0Var) {
                    file3 = file2;
                    objC = objA;
                    uri3 = uri2;
                    bundle = (Bundle) objC;
                    uri2 = uri3;
                    file2 = file3;
                }
            }
            String str11 = strEncodeToString;
            String str12 = str3;
            Bundle bundle4 = bundle;
            t8VarA = a(uri2);
            Uri uri8 = uri2;
            MediaType mediaType3 = MediaType.IMAGE;
            String string3 = Uri.fromFile(file2).toString();
            string3.getClass();
            int i7 = oz2Var3.a;
            int i8 = oz2Var3.b;
            if (t8VarA != null) {
                name = file2.getName();
            } else {
                name = file2.getName();
            }
            String str13 = name;
            if (t8VarA != null) {
                length = file2.length();
            } else {
                length = file2.length();
            }
            return new ImagePickerAsset(vl8.q(uri8), mediaType3, string3, i7, i8, str13, new Long(length), str12, str11, bundle4, null, null, 3072, null);
        }
        ContentResolver contentResolver5 = b().getContentResolver();
        contentResolver5.getClass();
        k54Var.x = uri4;
        k54Var.y = imagePickerOptions2;
        k54Var.z = str2;
        k54Var.A = fileE;
        k54Var.B = oz2Var;
        k54Var.F = 2;
        Object objA2 = oz2Var.a(contentResolver5, k54Var);
        if (objA2 != ov0Var) {
            uri2 = uri4;
            oz2Var2 = oz2Var;
            objC = objA2;
            imagePickerOptions3 = imagePickerOptions2;
            byteArrayOutputStream = (ByteArrayOutputStream) objC;
            if (byteArrayOutputStream != null) {
                file = fileE;
                oz2Var3 = oz2Var2;
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            } else {
                oz2Var = oz2Var2;
                imagePickerOptions2 = imagePickerOptions3;
                uri4 = uri2;
                file = fileE;
                oz2Var3 = oz2Var;
                uri2 = uri4;
                strEncodeToString = null;
                imagePickerOptions3 = imagePickerOptions2;
            }
            file2 = file;
            str3 = str2;
            exif = imagePickerOptions3.getExif();
            boolValueOf = Boolean.valueOf(exif);
            if (!exif) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                ContentResolver contentResolver6 = b().getContentResolver();
                contentResolver6.getClass();
                k54Var.x = uri2;
                k54Var.y = null;
                k54Var.z = str3;
                k54Var.A = file2;
                k54Var.B = oz2Var3;
                k54Var.C = strEncodeToString;
                k54Var.F = 3;
                oz2Var3.getClass();
                objA = ve2.A(new nz2(contentResolver6, oz2Var3, 0), k54Var);
                if (objA != ov0Var) {
                    file3 = file2;
                    objC = objA;
                    uri3 = uri2;
                    bundle = (Bundle) objC;
                    uri2 = uri3;
                    file2 = file3;
                }
            }
            String str14 = strEncodeToString;
            String str15 = str3;
            Bundle bundle5 = bundle;
            t8VarA = a(uri2);
            Uri uri9 = uri2;
            MediaType mediaType4 = MediaType.IMAGE;
            String string4 = Uri.fromFile(file2).toString();
            string4.getClass();
            int i9 = oz2Var3.a;
            int i10 = oz2Var3.b;
            if (t8VarA != null) {
                name = file2.getName();
            } else {
                name = file2.getName();
            }
            String str16 = name;
            if (t8VarA != null) {
                length = file2.length();
            } else {
                length = file2.length();
            }
            return new ImagePickerAsset(vl8.q(uri9), mediaType4, string4, i9, i10, str16, new Long(length), str15, str14, bundle5, null, null, 3072, null);
        }
        return ov0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 */
    public Object d(Uri uri, tt0 tt0Var) throws w12, IOException {
        l54 l54Var;
        File fileE;
        int i;
        int i2;
        Uri uri2 = uri;
        if (tt0Var instanceof l54) {
            l54Var = (l54) tt0Var;
            int i3 = l54Var.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                l54Var.B = i3 - Integer.MIN_VALUE;
            } else {
                l54Var = new l54(this, tt0Var);
            }
        } else {
            l54Var = new l54(this, tt0Var);
        }
        Object obj = l54Var.z;
        int i4 = l54Var.B;
        if (i4 == 0) {
            tn2.C(obj);
            fileE = vl8.e(this.x.getAppContext().c(), ".mp4");
            ContentResolver contentResolver = b().getContentResolver();
            contentResolver.getClass();
            l54Var.x = uri2;
            l54Var.y = fileE;
            l54Var.B = 1;
            Object objA = ve2.A(new q13(fileE, uri2, contentResolver, 0), l54Var);
            ov0 ov0Var = ov0.x;
            if (objA == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i4 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file = l54Var.y;
            Uri uri3 = l54Var.x;
            tn2.C(obj);
            fileE = file;
            uri2 = uri3;
        }
        Uri uriFromFile = Uri.fromFile(fileE);
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(b(), uriFromFile);
            t8 t8VarA = a(uri2);
            ContentResolver contentResolver2 = b().getContentResolver();
            contentResolver2.getClass();
            String strX = vl8.x(contentResolver2, uri2);
            int i5 = vl8.i(mediaMetadataRetriever, 18);
            int i6 = vl8.i(mediaMetadataRetriever, 19);
            int i7 = vl8.i(mediaMetadataRetriever, 24);
            if (i7 % 180 != 0) {
                i2 = i5;
                i = i6;
            } else {
                i = i5;
                i2 = i6;
            }
            MediaType mediaType = MediaType.VIDEO;
            String string = uriFromFile.toString();
            string.getClass();
            return new ImagePickerAsset(vl8.q(uri2), mediaType, string, i, i2, t8VarA != null ? t8VarA.a : null, t8VarA != null ? t8VarA.b : null, strX, null, null, new Integer(vl8.i(mediaMetadataRetriever, 9)), new Integer(i7), 768, null);
        } catch (w12 e) {
            throw new w12(fileE, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 */
    /* JADX WARN: Code duplicated, block: B:21:0x0083 */
    /* JADX WARN: Code duplicated, block: B:22:0x0085 */
    /* JADX WARN: Code duplicated, block: B:24:0x008f */
    /* JADX WARN: Code duplicated, block: B:26:0x0093 */
    /* JADX WARN: Code duplicated, block: B:27:0x0095 */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00aa -> B:31:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00cf -> B:40:0x00f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:21:0x0083
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public java.lang.Object e(java.util.List r29, expo.modules.imagepicker.ImagePickerOptions r30, tt0 r31) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g13.e(java.util.List, expo.modules.imagepicker.ImagePickerOptions, tt0):java.lang.Object");
    }

    @Override // defpackage.ph
    public void i(Serializable serializable, Object obj) {
        f13 f13Var = (f13) obj;
        f13Var.getClass();
        n13.b(this.x, f13Var, ((b03) serializable).x);
    }
}
