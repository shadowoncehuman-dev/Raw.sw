package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class q13 implements pj2 {
    public final /* synthetic */ ContentResolver A;
    public final /* synthetic */ int x;
    public final /* synthetic */ File y;
    public final /* synthetic */ Uri z;

    public /* synthetic */ q13(File file, Uri uri, ContentResolver contentResolver, int i) {
        this.x = i;
        this.y = file;
        this.z = uri;
        this.A = contentResolver;
    }

    public final Object invoke() throws c22, z12, IOException {
        int i = this.x;
        ContentResolver contentResolver = this.A;
        Uri uri = this.z;
        File file = this.y;
        switch (i) {
            case 0:
                if (uri.compareTo(Uri.fromFile(file)) == 0) {
                    return Unit.INSTANCE;
                }
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new z12(hj7.Q(uri), null);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            a51.d(inputStreamOpenInputStream, fileOutputStream, 8192);
                            Unit unit = Unit.INSTANCE;
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return unit;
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
                            qj8.f(inputStreamOpenInputStream, th3);
                            throw th4;
                        }
                    }
                } catch (FileNotFoundException e) {
                    throw new c22(file, e);
                }
            default:
                if (uri.compareTo(Uri.fromFile(file)) == 0) {
                    return Unit.INSTANCE;
                }
                List listT = hl0.T(new String[]{"ImageLength", "ImageWidth", "PixelXDimension", "PixelYDimension", "Orientation"});
                try {
                    InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream2 == null) {
                        throw new z12(hj7.Q(uri), null);
                    }
                    try {
                        yw1 yw1Var = new yw1(inputStreamOpenInputStream2);
                        yw1 yw1Var2 = new yw1(file);
                        bl blVar = b13.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : blVar) {
                            if (!listT.contains((String) ((Pair) obj).y)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str = (String) ((Pair) it.next()).y;
                            arrayList2.add(new Pair(str, yw1Var.c(str)));
                        }
                        ArrayList<Pair> arrayList3 = new ArrayList();
                        for (Object obj2 : arrayList2) {
                            if (((String) ((Pair) obj2).y) != null) {
                                arrayList3.add(obj2);
                            }
                        }
                        for (Pair pair : arrayList3) {
                            yw1Var2.H((String) pair.x, (String) pair.y);
                        }
                        try {
                            yw1Var2.D();
                            inputStreamOpenInputStream2.close();
                            return Unit.INSTANCE;
                        } catch (IOException e2) {
                            throw new b22("Failed to write EXIF data to file '" + Uri.fromFile(file), e2);
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            qj8.f(inputStreamOpenInputStream2, th5);
                            throw th6;
                        }
                    }
                } catch (FileNotFoundException e3) {
                    throw new c22(file, e3);
                }
        }
    }
}
