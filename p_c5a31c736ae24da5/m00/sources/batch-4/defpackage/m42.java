package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m42 implements i21 {
    public Object A;
    public final /* synthetic */ int x;
    public final Comparable y;
    public final Object z;

    public /* synthetic */ m42(Comparable comparable, Object obj, int i) {
        this.x = i;
        this.y = comparable;
        this.z = obj;
    }

    public static m42 a(Context context, Uri uri, wa7 wa7Var) {
        c71 c71Var = a.a(context).B;
        ArrayList arrayListE = a.a(context).A.a().e();
        ContentResolver contentResolver = context.getContentResolver();
        fk6 fk6Var = new fk6();
        fk6Var.x = wa7Var;
        fk6Var.y = c71Var;
        fk6Var.z = contentResolver;
        fk6Var.A = arrayListE;
        return new m42(uri, fk6Var, 1);
    }

    public final Class b() {
        switch (this.x) {
            case 0:
                return ((n42) this.z).b();
            default:
                return InputStream.class;
        }
    }

    public final void c() {
        switch (this.x) {
            case 0:
                Object obj = this.A;
                if (obj != null) {
                    try {
                        ((n42) this.z).E(obj);
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.A;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    public final void cancel() {
        int i = this.x;
    }

    public final void d(ib5 ib5Var, h21 h21Var) throws Throwable {
        switch (this.x) {
            case 0:
                try {
                    Object objL = ((n42) this.z).l((File) this.y);
                    this.A = objL;
                    h21Var.s(objL);
                } catch (FileNotFoundException e) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e);
                    }
                    h21Var.e(e);
                    return;
                }
                break;
            default:
                try {
                    InputStream inputStreamH = h();
                    this.A = inputStreamH;
                    h21Var.s(inputStreamH);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
                    }
                    h21Var.e(e2);
                }
                break;
        }
    }

    public final u21 f() {
        int i = this.x;
        return u21.x;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031 */
    /* JADX WARN: Code duplicated, block: B:15:0x0033 */
    /* JADX WARN: Code duplicated, block: B:25:0x0047 */
    /* JADX WARN: Code duplicated, block: B:30:0x005f */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 */
    /* JADX WARN: Code duplicated, block: B:33:0x006c */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:76:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:89:? */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0047, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x002c: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:45), block:B:11:0x002c */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.NullPointerException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v0 */
    public InputStream h() throws Throwable {
        Throwable th;
        ?? r6;
        SecurityException e;
        Cursor cursorF;
        String string;
        File file;
        InputStream inputStreamOpenInputStream;
        int iA;
        fk6 fk6Var = (fk6) this.z;
        ContentResolver contentResolver = (ContentResolver) fk6Var.z;
        Uri uri = (Uri) this.y;
        ?? r5 = 0;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                try {
                    try {
                        cursorF = ((wa7) fk6Var.x).f(uri);
                        if (cursorF != null) {
                            try {
                                if (cursorF.moveToFirst()) {
                                    string = cursorF.getString(0);
                                    cursorF.close();
                                } else {
                                    if (cursorF != null) {
                                        cursorF.close();
                                    }
                                    string = null;
                                }
                            } catch (SecurityException e2) {
                                e = e2;
                                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                    Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                                }
                                if (cursorF != null) {
                                }
                                string = null;
                                if (TextUtils.isEmpty(string)) {
                                    inputStreamOpenInputStream = null;
                                } else {
                                    file = new File(string);
                                    if (file.exists()) {
                                        inputStreamOpenInputStream = null;
                                    } else {
                                        inputStreamOpenInputStream = null;
                                    }
                                }
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        try {
                                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                            iA = t78.A((ArrayList) fk6Var.A, inputStreamOpenInputStream2, (c71) fk6Var.y);
                                            if (inputStreamOpenInputStream2 != null) {
                                                try {
                                                    inputStreamOpenInputStream2.close();
                                                } catch (IOException unused) {
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            if (0 != 0) {
                                                try {
                                                    r5.close();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                            throw th2;
                                        }
                                    } catch (IOException | NullPointerException e3) {
                                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                            Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e3);
                                        }
                                        if (inputStreamOpenInputStream2 != null) {
                                            try {
                                                inputStreamOpenInputStream2.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        iA = -1;
                                    }
                                } else {
                                    iA = -1;
                                }
                                if (iA != -1) {
                                    return new ax1(inputStreamOpenInputStream, iA);
                                }
                                return inputStreamOpenInputStream;
                            }
                        } else {
                            if (cursorF != null) {
                                cursorF.close();
                            }
                            string = null;
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        cursorF = null;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorF != null) {
                            cursorF.close();
                        }
                        string = null;
                        if (TextUtils.isEmpty(string)) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iA = t78.A((ArrayList) fk6Var.A, inputStreamOpenInputStream2, (c71) fk6Var.y);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (0 != 0) {
                                        try {
                                            r5.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    throw th3;
                                }
                            } catch (IOException | NullPointerException e5) {
                                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e5);
                                }
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                iA = -1;
                            }
                        } else {
                            iA = -1;
                        }
                        if (iA != -1) {
                            return new ax1(inputStreamOpenInputStream, iA);
                        }
                        return inputStreamOpenInputStream;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th;
                }
            } catch (SecurityException e6) {
                e = e6;
            }
            if (TextUtils.isEmpty(string)) {
                inputStreamOpenInputStream = null;
            } else {
                file = new File(string);
                if (file.exists() || 0 >= file.length()) {
                    inputStreamOpenInputStream = null;
                } else {
                    Uri uriFromFile = Uri.fromFile(file);
                    try {
                        inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                    } catch (NullPointerException e7) {
                        throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e7));
                    }
                }
            }
            if (inputStreamOpenInputStream != null) {
                try {
                    try {
                        inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                        iA = t78.A((ArrayList) fk6Var.A, inputStreamOpenInputStream2, (c71) fk6Var.y);
                        if (inputStreamOpenInputStream2 != null) {
                            try {
                                inputStreamOpenInputStream2.close();
                            } catch (IOException unused7) {
                            }
                        }
                    } catch (Throwable th5) {
                        if (0 != 0) {
                            try {
                                r5.close();
                            } catch (IOException unused8) {
                            }
                        }
                        throw th5;
                    }
                } catch (IOException | NullPointerException e8) {
                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                        Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e8);
                    }
                    if (inputStreamOpenInputStream2 != null) {
                        try {
                            inputStreamOpenInputStream2.close();
                        } catch (IOException unused9) {
                        }
                    }
                    iA = -1;
                }
            } else {
                iA = -1;
            }
            if (iA != -1) {
                return new ax1(inputStreamOpenInputStream, iA);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th6) {
            th = th6;
            r5 = r6;
        }
    }

    private final void e() {
    }

    private final void g() {
    }
}
