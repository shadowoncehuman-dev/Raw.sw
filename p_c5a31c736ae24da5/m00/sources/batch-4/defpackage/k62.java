package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k62 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ n62 y;

    public k62(n62 n62Var, lf4 lf4Var) {
        this.x = 11;
        this.y = n62Var;
    }

    public final Object invoke(Object obj, Object obj2) throws h72, j72, i72, IOException, p52, o52, r52, q52 {
        yv4 yv4Var;
        Uri uri;
        int i = this.x;
        s42 s42Var = s42.x;
        s42 s42Var2 = s42.y;
        int i2 = 0;
        n62 n62Var = this.y;
        switch (i) {
            case 0:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                RelocatingOptions relocatingOptions = (RelocatingOptions) obj3;
                Uri uri2 = Uri.parse(o62.a(relocatingOptions.getFrom()));
                Uri uriWithAppendedPath = Uri.withAppendedPath(uri2, "..");
                uriWithAppendedPath.getClass();
                n62Var.i(uriWithAppendedPath, s42Var2, pa3.j("Location '", "' isn't movable.", uri2));
                Uri uri3 = Uri.parse(o62.a(relocatingOptions.getTo()));
                uri3.getClass();
                n62Var.h(uri3, s42Var2);
                if (!t73.d(uri2.getScheme(), "file")) {
                    if (!n62.n(uri2)) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri2));
                        return null;
                    }
                    ko8 ko8VarM = n62Var.m(uri2);
                    if (!ko8VarM.F0()) {
                        throw new p52(uri2, uri3);
                    }
                    n62Var.r(ko8VarM, n62.q(uri3), false);
                } else if (!n62.q(uri2).renameTo(n62.q(uri3))) {
                    throw new p52(uri2, uri3);
                }
                return Unit.INSTANCE;
            case 1:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                RelocatingOptions relocatingOptions2 = (RelocatingOptions) obj4;
                Uri uri4 = Uri.parse(o62.a(relocatingOptions2.getFrom()));
                uri4.getClass();
                n62Var.i(uri4, s42Var, pa3.j("Location '", "' isn't readable.", uri4));
                Uri uri5 = Uri.parse(o62.a(relocatingOptions2.getTo()));
                uri5.getClass();
                n62Var.h(uri5, s42Var2);
                if (t73.d(uri4.getScheme(), "file")) {
                    File fileQ = n62.q(uri4);
                    File fileQ2 = n62.q(uri5);
                    if (fileQ.isDirectory()) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            e74.g(fileQ, fileQ2);
                        } else {
                            k82.I(fileQ, fileQ2);
                        }
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        e74.h(fileQ, fileQ2);
                    } else {
                        k82.J(fileQ, fileQ2, true, 4);
                    }
                } else if (n62.n(uri4)) {
                    ko8 ko8VarM2 = n62Var.m(uri4);
                    if (!ko8VarM2.F0()) {
                        throw new r52(uri4);
                    }
                    n62Var.r(ko8VarM2, n62.q(uri5), true);
                } else if (t73.d(uri4.getScheme(), "content")) {
                    rw2.a(n62Var.k().getContentResolver().openInputStream(uri4), new FileOutputStream(n62.q(uri5)));
                } else if (t73.d(uri4.getScheme(), "asset")) {
                    rw2.a(n62Var.o(uri4), new FileOutputStream(n62.q(uri5)));
                } else {
                    if (uri4.getScheme() != null) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri4));
                        return null;
                    }
                    rw2.a(n62Var.p(relocatingOptions2.getFrom()), new FileOutputStream(n62.q(uri5)));
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Object obj5 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                Uri uri6 = Uri.parse(o62.a((String) obj5));
                uri6.getClass();
                n62Var.h(uri6, s42Var);
                if (!t73.d(uri6.getScheme(), "file")) {
                    if (n62.n(uri6)) {
                        throw new j72();
                    }
                    c82.l(pa3.j("Unsupported scheme for location '", "'.", uri6));
                    return null;
                }
                File[] fileArrListFiles = n62.q(uri6).listFiles();
                if (fileArrListFiles == null) {
                    throw new q52(uri6);
                }
                ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                int length = fileArrListFiles.length;
                while (i2 < length) {
                    File file = fileArrListFiles[i2];
                    arrayList.add(file != null ? file.getName() : null);
                    i2++;
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Object obj6 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj6.getClass();
                String str = (String) obj6;
                Uri uri7 = Uri.parse(o62.a(str));
                uri7.getClass();
                n62Var.h(uri7, s42Var2);
                n62Var.h(uri7, s42Var);
                n62.a(uri7);
                if (!t73.d(uri7.getScheme(), "file")) {
                    throw new i72(str);
                }
                n62.b(n62Var, n62.q(uri7)).toString();
                return Unit.INSTANCE;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Object obj7 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj7.getClass();
                Uri uri8 = Uri.parse(o62.a((String) obj7));
                uri8.getClass();
                n62Var.h(uri8, s42Var);
                if (!n62.n(uri8)) {
                    c82.l(pa3.j("The URI '", "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.", uri8));
                    return null;
                }
                gq6 gq6VarI0 = ko8.I0(n62Var.k(), uri8);
                if (!gq6VarI0.F0() || !gq6VarI0.P0()) {
                    throw new q52(uri8);
                }
                ko8[] ko8VarArrU0 = gq6VarI0.U0();
                ArrayList arrayList2 = new ArrayList(ko8VarArrU0.length);
                int length2 = ko8VarArrU0.length;
                while (i2 < length2) {
                    arrayList2.add(ko8VarArrU0[i2].O0().toString());
                    i2++;
                }
                return Unit.INSTANCE;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                Object obj8 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj8.getClass();
                g62 g62Var = (g62) n62Var.c.get((String) obj8);
                if (g62Var != null) {
                    g62Var.a.cancel();
                }
                return Unit.INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                Object obj9 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj9.getClass();
                String str2 = (String) obj9;
                HashMap map = n62Var.c;
                g62 g62Var2 = (g62) map.get(str2);
                if (g62Var2 == null) {
                    c82.l("No download object available");
                    return null;
                }
                if (!(g62Var2 instanceof e62)) {
                    throw new o52();
                }
                g62Var2.a.cancel();
                map.remove(str2);
                new Bundle().putString("resumeData", String.valueOf(n62.q(((e62) g62Var2).b).length()));
                return Unit.INSTANCE;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var = (cd5) obj2;
                objArr.getClass();
                cd5Var.getClass();
                Object obj10 = objArr[0];
                Object obj11 = objArr[1];
                String str3 = (String) objArr[2];
                sa6 sa6VarC = n62.c(n62Var, (String) obj10, (String) obj11, (FileSystemUploadOptions) objArr[3], new jm4(15, new i62(str3, n62Var)));
                yv4 yv4VarE = n62.e(n62Var);
                yv4VarE.getClass();
                qv5 qv5Var = new qv5(yv4VarE, sa6VarC, false);
                n62Var.c.put(str3, new g62(qv5Var));
                qv5Var.d(new d68(cd5Var, 13, n62Var));
                return Unit.INSTANCE;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                Object[] objArr2 = (Object[]) obj;
                cd5 cd5Var2 = (cd5) obj2;
                objArr2.getClass();
                cd5Var2.getClass();
                Object obj12 = objArr2[0];
                Object obj13 = objArr2[1];
                DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) objArr2[2];
                String str4 = (String) obj12;
                Uri uri9 = Uri.parse(o62.a((String) obj13));
                uri9.getClass();
                n62 n62Var2 = this.y;
                n62Var2.h(uri9, s42Var2);
                n62.a(uri9);
                if (!m17.j0(str4, ":", false)) {
                    ReactApplicationContext reactApplicationContextK = n62Var2.k();
                    InputStream inputStreamOpenRawResource = reactApplicationContextK.getResources().openRawResource(reactApplicationContextK.getResources().getIdentifier(str4, "raw", reactApplicationContextK.getPackageName()));
                    inputStreamOpenRawResource.getClass();
                    mv5 mv5Var = new mv5(q40.E(inputStreamOpenRawResource));
                    File fileQ3 = n62.q(uri9);
                    fileQ3.delete();
                    lv5 lv5Var = new lv5(q40.D(fileQ3));
                    lv5Var.D(mv5Var);
                    lv5Var.close();
                    Bundle bundle = new Bundle();
                    bundle.putString("uri", Uri.fromFile(fileQ3).toString());
                    boolean md5 = downloadOptionsLegacy.getMd5();
                    if ((md5 ? Boolean.valueOf(md5) : null) != null) {
                        bundle.putString("md5", n62.f(n62Var2, fileQ3));
                    }
                    cd5Var2.resolve(bundle);
                } else {
                    if (!"file".equals(uri9.getScheme())) {
                        c82.l(pa3.j("Unsupported scheme for location '", "'.", uri9));
                        return null;
                    }
                    nc1 nc1Var = new nc1(5);
                    nc1Var.r(str4);
                    if (downloadOptionsLegacy.getHeaders() != null) {
                        for (Map.Entry entry : downloadOptionsLegacy.getHeaders().entrySet()) {
                            nc1Var.a((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    yv4 yv4VarE2 = n62.e(n62Var2);
                    if (yv4VarE2 != null) {
                        new qv5(yv4VarE2, nc1Var.c(), false).d(new r57(cd5Var2, n62Var2, uri9, downloadOptionsLegacy, 12));
                    } else {
                        cd5Var2.g(new e72());
                    }
                }
                return Unit.INSTANCE;
            case 9:
                Object[] objArr3 = (Object[]) obj;
                cd5 cd5Var3 = (cd5) obj2;
                objArr3.getClass();
                cd5Var3.getClass();
                Object obj14 = objArr3[0];
                Object obj15 = objArr3[1];
                Object obj16 = objArr3[2];
                Object obj17 = objArr3[3];
                String str5 = (String) objArr3[4];
                DownloadOptionsLegacy downloadOptionsLegacy2 = (DownloadOptionsLegacy) obj17;
                String str6 = (String) obj16;
                String str7 = (String) obj14;
                Uri uri10 = Uri.parse(o62.a((String) obj15));
                uri10.getClass();
                n62.a(uri10);
                if (!t73.d(uri10.getScheme(), "file")) {
                    c82.l(pa3.j("Unsupported scheme for location '", "'.", uri10));
                    return null;
                }
                qp1 qp1Var = new qp1(str5, str6, n62Var);
                yv4 yv4VarE3 = n62.e(n62Var);
                if (yv4VarE3 != null) {
                    xv4 xv4VarA = yv4VarE3.a();
                    xv4VarA.c.add(new ha0(2, qp1Var));
                    yv4Var = new yv4(xv4VarA);
                } else {
                    yv4Var = null;
                }
                if (yv4Var == null) {
                    cd5Var3.g(new e72());
                } else {
                    nc1 nc1Var2 = new nc1(5);
                    if (str5 != null) {
                        nc1Var2.a("Range", "bytes=" + str5 + "-");
                    }
                    if (downloadOptionsLegacy2.getHeaders() != null) {
                        for (Map.Entry entry2 : downloadOptionsLegacy2.getHeaders().entrySet()) {
                            nc1Var2.a((String) entry2.getKey(), (String) entry2.getValue());
                        }
                    }
                    nc1Var2.r(str7);
                    qv5 qv5Var2 = new qv5(yv4Var, nc1Var2.c(), false);
                    n62Var.c.put(str6, new e62(uri10, qv5Var2));
                    qj8.q(n62Var.d, null, null, new ii(n62Var, new d62(downloadOptionsLegacy2, qv5Var2, n62.q(uri10), str5 != null, cd5Var3), null, 17), 3);
                }
                return Unit.INSTANCE;
            case 10:
                Object[] objArr4 = (Object[]) obj;
                cd5 cd5Var4 = (cd5) obj2;
                objArr4.getClass();
                cd5Var4.getClass();
                String str8 = (String) objArr4[0];
                if (n62Var.b != null) {
                    throw new h72("You have an unfinished permission request", null);
                }
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (Build.VERSION.SDK_INT >= 26 && str8 != null && (uri = Uri.parse(o62.a(str8))) != null) {
                    intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                }
                n62Var.b = cd5Var4;
                n62Var.getAppContext().i().startActivityForResult(intent, 5394);
                return Unit.INSTANCE;
            case 11:
                Object[] objArr5 = (Object[]) obj;
                cd5 cd5Var5 = (cd5) obj2;
                objArr5.getClass();
                cd5Var5.getClass();
                sa6 sa6VarC2 = n62.c(n62Var, (String) objArr5[0], (String) objArr5[1], (FileSystemUploadOptions) objArr5[2], s9.C);
                yv4 yv4VarE4 = n62.e(n62Var);
                if (yv4VarE4 != null) {
                    new qv5(yv4VarE4, sa6VarC2, false).d(new s58(cd5Var5, 13, n62Var));
                } else {
                    cd5Var5.g(new e72());
                }
                return Unit.INSTANCE;
            default:
                jw4 jw4Var = (jw4) obj2;
                ((Activity) obj).getClass();
                jw4Var.getClass();
                int i3 = jw4Var.a;
                int i4 = jw4Var.b;
                Intent intent2 = jw4Var.c;
                if (i3 == 5394 && n62Var.b != null) {
                    Bundle bundle2 = new Bundle();
                    if (i4 != -1 || intent2 == null) {
                        bundle2.putBoolean("granted", false);
                    } else {
                        Uri data = intent2.getData();
                        int flags = intent2.getFlags() & 3;
                        if (data != null) {
                            n62Var.getAppContext().i().getContentResolver().takePersistableUriPermission(data, flags);
                        }
                        bundle2.putBoolean("granted", true);
                        bundle2.putString("directoryUri", String.valueOf(data));
                    }
                    cd5 cd5Var6 = n62Var.b;
                    if (cd5Var6 != null) {
                        cd5Var6.resolve(bundle2);
                    }
                    n62Var.b = null;
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ k62(n62 n62Var, int i) {
        this.x = i;
        this.y = n62Var;
    }
}
