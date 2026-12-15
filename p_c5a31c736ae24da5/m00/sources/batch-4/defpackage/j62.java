package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import expo.modules.filesystem.legacy.DeletingOptions;
import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.filesystem.legacy.MakeDirectoryOptions;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.filesystem.legacy.WritingOptions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j62 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ n62 y;

    public /* synthetic */ j62(n62 n62Var, int i) {
        this.x = i;
        this.y = n62Var;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x027e */
    public final Object invoke(Object obj) throws j72, i72, IOException, n52, m52, p52, o52, r52, c62, q52 {
        OutputStream outputStreamOpenOutputStream;
        Uri uri;
        Bundle bundle;
        InputStream inputStreamP;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream;
        int i = this.x;
        s42 s42Var = s42.x;
        s42 s42Var2 = s42.y;
        n62 n62Var = this.y;
        ArrayList arrayList = null;
        String strM = null;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                WritingOptions writingOptions = (WritingOptions) objArr[2];
                String str = (String) obj3;
                Uri uri2 = Uri.parse(o62.a((String) obj2));
                uri2.getClass();
                n62Var.h(uri2, s42Var2);
                EncodingType encoding = writingOptions.getEncoding();
                boolean append = writingOptions.getAppend();
                if (t73.d(uri2.getScheme(), "file")) {
                    outputStreamOpenOutputStream = new FileOutputStream(n62.q(uri2), append);
                } else {
                    if (!n62.n(uri2)) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri2));
                        return null;
                    }
                    outputStreamOpenOutputStream = n62Var.k().getContentResolver().openOutputStream(uri2, append ? "wa" : "w");
                    outputStreamOpenOutputStream.getClass();
                }
                OutputStream outputStream = outputStreamOpenOutputStream;
                try {
                    if (encoding == EncodingType.BASE64) {
                        outputStream.write(Base64.decode(str, 0));
                    } else {
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                        try {
                            outputStreamWriter.write(str);
                            outputStreamWriter.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(outputStreamWriter, th);
                                throw th2;
                            }
                        }
                    }
                    outputStream.close();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        qj8.f(outputStream, th3);
                        throw th4;
                    }
                }
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj4 = objArr2[0];
                DeletingOptions deletingOptions = (DeletingOptions) objArr2[1];
                Uri uri3 = Uri.parse(o62.a((String) obj4));
                Uri uriWithAppendedPath = Uri.withAppendedPath(uri3, "..");
                uriWithAppendedPath.getClass();
                n62Var.i(uriWithAppendedPath, s42Var2, pa3.j("Location '", "' isn't deletable.", uri3));
                if (t73.d(uri3.getScheme(), "file")) {
                    File fileQ = n62.q(uri3);
                    if (fileQ.exists()) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            e74.m(fileQ);
                        } else {
                            n62.j(fileQ);
                        }
                    } else if (!deletingOptions.getIdempotent()) {
                        throw new c62(uri3);
                    }
                } else {
                    if (!n62.n(uri3)) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri3));
                        return null;
                    }
                    ko8 ko8VarM = n62Var.m(uri3);
                    if (ko8VarM.F0()) {
                        ko8VarM.E0();
                    } else if (!deletingOptions.getIdempotent()) {
                        throw new c62(uri3);
                    }
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                RelocatingOptions relocatingOptions = (RelocatingOptions) objArr3[0];
                Uri uri4 = Uri.parse(o62.a(relocatingOptions.getFrom()));
                Uri uriWithAppendedPath2 = Uri.withAppendedPath(uri4, "..");
                uriWithAppendedPath2.getClass();
                n62Var.i(uriWithAppendedPath2, s42Var2, pa3.j("Location '", "' isn't movable.", uri4));
                Uri uri5 = Uri.parse(o62.a(relocatingOptions.getTo()));
                uri5.getClass();
                n62Var.h(uri5, s42Var2);
                if (!t73.d(uri4.getScheme(), "file")) {
                    if (!n62.n(uri4)) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri4));
                        return null;
                    }
                    ko8 ko8VarM2 = n62Var.m(uri4);
                    if (!ko8VarM2.F0()) {
                        throw new p52(uri4, uri5);
                    }
                    n62Var.r(ko8VarM2, n62.q(uri5), false);
                } else if (!n62.q(uri4).renameTo(n62.q(uri5))) {
                    throw new p52(uri4, uri5);
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                RelocatingOptions relocatingOptions2 = (RelocatingOptions) objArr4[0];
                Uri uri6 = Uri.parse(o62.a(relocatingOptions2.getFrom()));
                uri6.getClass();
                n62Var.i(uri6, s42Var, pa3.j("Location '", "' isn't readable.", uri6));
                Uri uri7 = Uri.parse(o62.a(relocatingOptions2.getTo()));
                uri7.getClass();
                n62Var.h(uri7, s42Var2);
                if (t73.d(uri6.getScheme(), "file")) {
                    File fileQ2 = n62.q(uri6);
                    File fileQ3 = n62.q(uri7);
                    if (fileQ2.isDirectory()) {
                        if (Build.VERSION.SDK_INT < 26) {
                            return Boolean.valueOf(k82.I(fileQ2, fileQ3));
                        }
                        e74.g(fileQ2, fileQ3);
                        return Unit.INSTANCE;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        e74.h(fileQ2, fileQ3);
                        return Unit.INSTANCE;
                    }
                    k82.J(fileQ2, fileQ3, true, 4);
                    return fileQ3;
                }
                if (n62.n(uri6)) {
                    ko8 ko8VarM3 = n62Var.m(uri6);
                    if (!ko8VarM3.F0()) {
                        throw new r52(uri6);
                    }
                    n62Var.r(ko8VarM3, n62.q(uri7), true);
                    return Unit.INSTANCE;
                }
                if (t73.d(uri6.getScheme(), "content")) {
                    return Integer.valueOf(rw2.a(n62Var.k().getContentResolver().openInputStream(uri6), new FileOutputStream(n62.q(uri7))));
                }
                if (t73.d(uri6.getScheme(), "asset")) {
                    return Integer.valueOf(rw2.a(n62Var.o(uri6), new FileOutputStream(n62.q(uri7))));
                }
                if (uri6.getScheme() == null) {
                    return Integer.valueOf(rw2.a(n62Var.p(relocatingOptions2.getFrom()), new FileOutputStream(n62.q(uri7))));
                }
                c82.l(pa3.j("Unsupported scheme for location '", "'.", uri6));
                return null;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                Object obj5 = objArr5[0];
                MakeDirectoryOptions makeDirectoryOptions = (MakeDirectoryOptions) objArr5[1];
                Uri uri8 = Uri.parse(o62.a((String) obj5));
                uri8.getClass();
                n62Var.h(uri8, s42Var2);
                if (!t73.d(uri8.getScheme(), "file")) {
                    c82.l(pa3.j("Unsupported scheme for location '", "'.", uri8));
                    return null;
                }
                File fileQ4 = n62.q(uri8);
                boolean zIsDirectory = fileQ4.isDirectory();
                boolean intermediates = makeDirectoryOptions.getIntermediates();
                if ((intermediates ? fileQ4.mkdirs() : fileQ4.mkdir()) || (intermediates && zIsDirectory)) {
                    return Unit.INSTANCE;
                }
                throw new m52(uri8);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Uri uri9 = Uri.parse(o62.a((String) objArr6[0]));
                uri9.getClass();
                n62Var.h(uri9, s42Var);
                if (!t73.d(uri9.getScheme(), "file")) {
                    if (n62.n(uri9)) {
                        throw new j72();
                    }
                    c82.l(pa3.j("Unsupported scheme for location '", "'.", uri9));
                    return null;
                }
                File[] fileArrListFiles = n62.q(uri9).listFiles();
                if (fileArrListFiles == null) {
                    throw new q52(uri9);
                }
                ArrayList arrayList2 = new ArrayList(fileArrListFiles.length);
                int length = fileArrListFiles.length;
                for (int i2 = 0; i2 < length; i2++) {
                    File file = fileArrListFiles[i2];
                    arrayList2.add(file != null ? file.getName() : null);
                }
                return arrayList2;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                String str2 = (String) objArr7[0];
                Uri uri10 = Uri.parse(o62.a(str2));
                uri10.getClass();
                n62Var.h(uri10, s42Var2);
                n62Var.h(uri10, s42Var);
                n62.a(uri10);
                if (t73.d(uri10.getScheme(), "file")) {
                    return n62.b(n62Var, n62.q(uri10)).toString();
                }
                throw new i72(str2);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                Uri uri11 = Uri.parse(o62.a((String) objArr8[0]));
                uri11.getClass();
                n62Var.h(uri11, s42Var);
                if (n62.n(uri11)) {
                    gq6 gq6VarI0 = ko8.I0(n62Var.k(), uri11);
                    if (!gq6VarI0.F0() || !gq6VarI0.P0()) {
                        throw new q52(uri11);
                    }
                    ko8[] ko8VarArrU0 = gq6VarI0.U0();
                    arrayList = new ArrayList(ko8VarArrU0.length);
                    for (ko8 ko8Var : ko8VarArrU0) {
                        arrayList.add(ko8Var.O0().toString());
                    }
                } else {
                    c82.l(pa3.j("The URI '", "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.", uri11));
                }
                return arrayList;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                Object obj6 = objArr9[0];
                String str3 = (String) objArr9[1];
                Uri uri12 = Uri.parse(o62.a((String) obj6));
                uri12.getClass();
                n62Var.h(uri12, s42Var2);
                if (!n62.n(uri12)) {
                    c82.l(pa3.j("The URI '", "' is not a Storage Access Framework URI. Try using FileSystem.makeDirectoryAsync instead.", uri12));
                    return null;
                }
                ko8 ko8VarM4 = n62Var.m(uri12);
                if (!ko8VarM4.P0()) {
                    throw new m52(uri12);
                }
                ko8 ko8VarC0 = ko8VarM4.C0(str3);
                if (ko8VarC0 != null) {
                    return ko8VarC0.O0().toString();
                }
                throw new m52("Unknown error", null);
            case 9:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                Object obj7 = objArr10[0];
                InfoOptionsLegacy infoOptionsLegacy = (InfoOptionsLegacy) objArr10[1];
                String strA = o62.a((String) obj7);
                Uri uri13 = Uri.parse(strA);
                if (t73.d(uri13.getScheme(), "file")) {
                    strA.getClass();
                    strA = strA.substring(m17.p0(strA, ':', 0, 6) + 3);
                    uri = Uri.parse(strA);
                } else {
                    uri = uri13;
                }
                uri.getClass();
                n62Var.h(uri, s42Var);
                if (t73.d(uri13.getScheme(), "file")) {
                    File fileQ5 = n62.q(uri);
                    if (fileQ5.exists()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("exists", true);
                        bundle2.putBoolean("isDirectory", fileQ5.isDirectory());
                        bundle2.putString("uri", Uri.fromFile(fileQ5).toString());
                        bundle2.putDouble("size", n62.l(fileQ5));
                        bundle2.putDouble("modificationTime", fileQ5.lastModified() * 0.001d);
                        Boolean md5 = infoOptionsLegacy.getMd5();
                        if ((t73.d(md5, Boolean.TRUE) ? md5 : null) != null) {
                            bundle2.putString("md5", n62.f(n62Var, fileQ5));
                        }
                        return bundle2;
                    }
                    bundle = new Bundle();
                    bundle.putBoolean("exists", false);
                    bundle.putBoolean("isDirectory", false);
                } else {
                    if (!t73.d(uri13.getScheme(), "content") && !t73.d(uri13.getScheme(), "asset") && uri13.getScheme() != null) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri13));
                        return null;
                    }
                    try {
                        String scheme = uri13.getScheme();
                        if (scheme == null) {
                            inputStreamP = n62Var.p(strA);
                        } else {
                            int iHashCode = scheme.hashCode();
                            if (iHashCode != 93121264) {
                                if (iHashCode == 951530617 && scheme.equals("content")) {
                                    inputStreamP = n62Var.k().getContentResolver().openInputStream(uri13);
                                } else {
                                    inputStreamP = n62Var.p(strA);
                                }
                            } else if (scheme.equals("asset")) {
                                inputStreamP = n62Var.o(uri13);
                            } else {
                                inputStreamP = n62Var.p(strA);
                            }
                        }
                        if (inputStreamP == null) {
                            throw new FileNotFoundException();
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("exists", true);
                        bundle3.putBoolean("isDirectory", false);
                        bundle3.putString("uri", uri13.toString());
                        bundle3.putDouble("size", inputStreamP.available());
                        if (t73.d(infoOptionsLegacy.getMd5(), Boolean.TRUE)) {
                            bundle3.putString("md5", new String(cs2.a(ua1.t(inputStreamP))));
                        }
                        return bundle3;
                    } catch (FileNotFoundException unused) {
                        bundle = new Bundle();
                        bundle.putBoolean("exists", false);
                        bundle.putBoolean("isDirectory", false);
                    }
                }
                return bundle;
            case 10:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                Object obj8 = objArr11[0];
                Object obj9 = objArr11[1];
                String str4 = (String) objArr11[2];
                String str5 = (String) obj9;
                Uri uri14 = Uri.parse(o62.a((String) obj8));
                uri14.getClass();
                n62Var.h(uri14, s42Var2);
                if (!n62.n(uri14)) {
                    c82.l(pa3.j("The URI '", "' is not a Storage Access Framework URI.", uri14));
                    return null;
                }
                ko8 ko8VarM5 = n62Var.m(uri14);
                if (!ko8VarM5.P0()) {
                    throw new n52(pa3.j("Provided uri '", "' is not pointing to a directory", uri14), null);
                }
                ko8 ko8VarD0 = ko8VarM5.D0(str4, str5);
                if (ko8VarD0 != null) {
                    return ko8VarD0.O0().toString();
                }
                throw new n52("Unknown error", null);
            case 11:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                g62 g62Var = (g62) n62Var.c.get((String) objArr12[0]);
                if (g62Var == null) {
                    return null;
                }
                g62Var.a.cancel();
                return Unit.INSTANCE;
            case 12:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                String str6 = (String) objArr13[0];
                HashMap map = n62Var.c;
                g62 g62Var2 = (g62) map.get(str6);
                if (g62Var2 == null) {
                    c82.l("No download object available");
                    return null;
                }
                if (!(g62Var2 instanceof e62)) {
                    throw new o52();
                }
                g62Var2.a.cancel();
                map.remove(str6);
                File fileQ6 = n62.q(((e62) g62Var2).b);
                Bundle bundle4 = new Bundle();
                bundle4.putString("resumeData", String.valueOf(fileQ6.length()));
                return bundle4;
            default:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                Object obj10 = objArr14[0];
                ReadingOptions readingOptions = (ReadingOptions) objArr14[1];
                String str7 = (String) obj10;
                Uri uri15 = Uri.parse(o62.a(str7));
                uri15.getClass();
                n62Var.h(uri15, s42Var);
                EncodingType encoding2 = readingOptions.getEncoding();
                if (t73.d(uri15.getScheme(), "file")) {
                    inputStreamOpenInputStream = new FileInputStream(n62.q(uri15));
                    inputStream = inputStreamOpenInputStream;
                    try {
                        strM = un2.M(inputStream, encoding2, readingOptions);
                        inputStream.close();
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            qj8.f(inputStream, th5);
                            throw th6;
                        }
                    }
                } else if (t73.d(uri15.getScheme(), "asset")) {
                    inputStreamOpenInputStream = n62Var.o(uri15);
                    inputStream = inputStreamOpenInputStream;
                    try {
                        strM = un2.M(inputStream, encoding2, readingOptions);
                        inputStream.close();
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            qj8.f(inputStream, th7);
                            throw th8;
                        }
                    }
                } else if (uri15.getScheme() == null && str7 != null && str7.length() != 0) {
                    inputStreamOpenInputStream = n62Var.p(str7);
                    inputStream = inputStreamOpenInputStream;
                    try {
                        strM = un2.M(inputStream, encoding2, readingOptions);
                        inputStream.close();
                    } catch (Throwable th9) {
                        try {
                            throw th9;
                        } catch (Throwable th10) {
                            qj8.f(inputStream, th9);
                            throw th10;
                        }
                    }
                } else if (n62.n(uri15)) {
                    inputStreamOpenInputStream = n62Var.k().getContentResolver().openInputStream(uri15);
                    inputStreamOpenInputStream.getClass();
                    inputStream = inputStreamOpenInputStream;
                    try {
                        strM = un2.M(inputStream, encoding2, readingOptions);
                        inputStream.close();
                    } catch (Throwable th11) {
                        try {
                            throw th11;
                        } catch (Throwable th12) {
                            qj8.f(inputStream, th11);
                            throw th12;
                        }
                    }
                } else {
                    c82.l(pa3.j("Unsupported scheme for location '", "'.", uri15));
                }
                return strM;
        }
    }
}
