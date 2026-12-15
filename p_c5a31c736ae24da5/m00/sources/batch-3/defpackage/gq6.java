package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gq6 extends ko8 {
    public ReactApplicationContext A;
    public Uri B;
    public final /* synthetic */ int z = 1;

    public gq6(gq6 gq6Var, ReactApplicationContext reactApplicationContext, Uri uri) {
        super(9, gq6Var);
        this.A = reactApplicationContext;
        this.B = uri;
    }

    public final ko8 C0(String str) {
        Uri uriCreateDocument;
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.A;
                try {
                    uriCreateDocument = DocumentsContract.createDocument(reactApplicationContext.getContentResolver(), this.B, "vnd.android.document/directory", str);
                    break;
                } catch (Exception unused) {
                    uriCreateDocument = null;
                }
                if (uriCreateDocument != null) {
                    return new gq6(this, reactApplicationContext, uriCreateDocument);
                }
                return null;
        }
    }

    public final ko8 D0(String str, String str2) {
        Uri uriCreateDocument;
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.A;
                try {
                    uriCreateDocument = DocumentsContract.createDocument(reactApplicationContext.getContentResolver(), this.B, str, str2);
                    break;
                } catch (Exception unused) {
                    uriCreateDocument = null;
                }
                if (uriCreateDocument != null) {
                    return new gq6(this, reactApplicationContext, uriCreateDocument);
                }
                return null;
        }
    }

    public final boolean E0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                try {
                    return DocumentsContract.deleteDocument(this.A.getContentResolver(), this.B);
                } catch (Exception unused) {
                    return false;
                }
            default:
                try {
                    return DocumentsContract.deleteDocument(this.A.getContentResolver(), this.B);
                } catch (Exception unused2) {
                    return false;
                }
        }
    }

    public final boolean F0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return tn2.i(this.A, this.B);
    }

    public final String L0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return tn2.y(this.A, this.B, "_display_name");
    }

    public final String N0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                String strY = tn2.y(this.A, this.B, "mime_type");
                if ("vnd.android.document/directory".equals(strY)) {
                    return null;
                }
                return strY;
            default:
                String strY2 = tn2.y(this.A, this.B, "mime_type");
                if ("vnd.android.document/directory".equals(strY2)) {
                    return null;
                }
                return strY2;
        }
    }

    public final Uri O0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return this.B;
    }

    public final boolean P0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return "vnd.android.document/directory".equals(tn2.y(this.A, this.B, "mime_type"));
    }

    public final boolean Q0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                String strY = tn2.y(this.A, this.B, "mime_type");
                return ("vnd.android.document/directory".equals(strY) || TextUtils.isEmpty(strY)) ? false : true;
            default:
                String strY2 = tn2.y(this.A, this.B, "mime_type");
                return ("vnd.android.document/directory".equals(strY2) || TextUtils.isEmpty(strY2)) ? false : true;
        }
    }

    public final long S0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return tn2.x(this.A, this.B, "last_modified", 0L);
    }

    public final long T0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return tn2.x(this.A, this.B, "_size", 0L);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074 */
    public final ko8[] U0() {
        Uri[] uriArr;
        ko8[] ko8VarArr;
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                throw new UnsupportedOperationException();
            default:
                ReactApplicationContext reactApplicationContext = this.A;
                ContentResolver contentResolver = reactApplicationContext.getContentResolver();
                Uri uri = this.B;
                Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
                ArrayList arrayList = new ArrayList();
                Cursor cursorQuery = null;
                try {
                    try {
                        try {
                            cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                            while (cursorQuery.moveToNext()) {
                                arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(0)));
                            }
                            try {
                                dr0.p(cursorQuery);
                                uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
                                ko8VarArr = new ko8[uriArr.length];
                                for (int i = 0; i < uriArr.length; i++) {
                                    ko8VarArr[i] = new gq6(this, reactApplicationContext, uriArr[i]);
                                }
                                return ko8VarArr;
                            } catch (RuntimeException e) {
                                throw e;
                            }
                        } catch (Exception e2) {
                            Log.w("DocumentFile", "Failed query: " + e2);
                            if (cursorQuery != null) {
                                try {
                                    dr0.p(cursorQuery);
                                } catch (RuntimeException e3) {
                                    throw e3;
                                }
                                break;
                            }
                            uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
                            ko8VarArr = new ko8[uriArr.length];
                            while (i < uriArr.length) {
                                ko8VarArr[i] = new gq6(this, reactApplicationContext, uriArr[i]);
                            }
                            return ko8VarArr;
                        }
                    } catch (Throwable th) {
                        if (cursorQuery == null) {
                            throw th;
                        }
                        try {
                            dr0.p(cursorQuery);
                            throw th;
                        } catch (RuntimeException e4) {
                            throw e4;
                        } catch (Exception unused) {
                            throw th;
                        }
                    }
                } catch (Exception unused2) {
                }
                break;
        }
    }

    public final boolean x0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ReactApplicationContext reactApplicationContext = this.A;
                Uri uri = this.B;
                return reactApplicationContext.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(tn2.y(reactApplicationContext, uri, "mime_type"));
            default:
                ReactApplicationContext reactApplicationContext2 = this.A;
                Uri uri2 = this.B;
                return reactApplicationContext2.checkCallingOrSelfUriPermission(uri2, 1) == 0 && !TextUtils.isEmpty(tn2.y(reactApplicationContext2, uri2, "mime_type"));
        }
    }

    public final boolean y0() {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return tn2.c(this.A, this.B);
    }

    public /* synthetic */ gq6(ko8 ko8Var) {
        super(9, ko8Var);
    }
}
