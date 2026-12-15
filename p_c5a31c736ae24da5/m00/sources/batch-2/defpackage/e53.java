package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e53 extends InputConnectionWrapper {
    public final /* synthetic */ js a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e53(InputConnection inputConnection, js jsVar) {
        super(inputConnection, false);
        this.a = jsVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e */
    /* JADX WARN: Code duplicated, block: B:16:0x0025 */
    /* JADX WARN: Code duplicated, block: B:19:0x002f */
    /* JADX WARN: Code duplicated, block: B:22:0x0034 */
    /* JADX WARN: Code duplicated, block: B:25:0x003e */
    /* JADX WARN: Code duplicated, block: B:26:0x0041 */
    /* JADX WARN: Code duplicated, block: B:29:0x004b */
    /* JADX WARN: Code duplicated, block: B:30:0x004e */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 */
    /* JADX WARN: Code duplicated, block: B:34:0x005b */
    /* JADX WARN: Code duplicated, block: B:37:0x0063 */
    /* JADX WARN: Code duplicated, block: B:38:0x0066 */
    /* JADX WARN: Code duplicated, block: B:44:0x007d */
    /* JADX WARN: Code duplicated, block: B:45:0x0085 */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) throws Throwable {
        Object[] objArr;
        String str2;
        Throwable th;
        ResultReceiver resultReceiver;
        String str3;
        Uri uri;
        String str4;
        ClipDescription clipDescription;
        String str5;
        Uri uri2;
        String str6;
        int i;
        String str7;
        Bundle bundle2;
        no2 no2Var;
        js jsVar = this.a;
        boolean zL = false;
        zL = false;
        zL = false;
        zL = false;
        if (bundle != null) {
            if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                objArr = false;
                if (objArr == true) {
                    str2 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                } else {
                    str2 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                }
                try {
                    resultReceiver = (ResultReceiver) bundle.getParcelable(str2);
                    if (objArr == true) {
                        str3 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                    } else {
                        str3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                    }
                    try {
                        uri = (Uri) bundle.getParcelable(str3);
                        if (objArr == true) {
                            str4 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                        } else {
                            str4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                        }
                        clipDescription = (ClipDescription) bundle.getParcelable(str4);
                        if (objArr == true) {
                            str5 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                        } else {
                            str5 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                        }
                        uri2 = (Uri) bundle.getParcelable(str5);
                        if (objArr == true) {
                            str6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                        } else {
                            str6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                        }
                        i = bundle.getInt(str6);
                        if (objArr == true) {
                            str7 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                        } else {
                            str7 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                        }
                        bundle2 = (Bundle) bundle.getParcelable(str7);
                        if (uri != null && clipDescription != null) {
                            no2Var = new no2();
                            if (Build.VERSION.SDK_INT >= 25) {
                                no2Var.x = new f53(uri, clipDescription, uri2);
                            } else {
                                no2Var.x = new n21(uri, clipDescription, uri2);
                            }
                            zL = jsVar.l(no2Var, i, bundle2);
                        }
                        if (resultReceiver != null) {
                            resultReceiver.send(zL ? 1 : 0, null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (resultReceiver != null) {
                            resultReceiver.send(0, null);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    resultReceiver = null;
                }
            } else if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                objArr = true;
                if (objArr == true) {
                    str2 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                } else {
                    str2 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                }
                try {
                    resultReceiver = (ResultReceiver) bundle.getParcelable(str2);
                    if (objArr == true) {
                        str3 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                    } else {
                        str3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                    }
                    try {
                        uri = (Uri) bundle.getParcelable(str3);
                        if (objArr == true) {
                            str4 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                        } else {
                            str4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                        }
                        clipDescription = (ClipDescription) bundle.getParcelable(str4);
                        if (objArr == true) {
                            str5 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                        } else {
                            str5 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                        }
                        uri2 = (Uri) bundle.getParcelable(str5);
                        if (objArr == true) {
                            str6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                        } else {
                            str6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                        }
                        i = bundle.getInt(str6);
                        if (objArr == true) {
                            str7 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                        } else {
                            str7 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                        }
                        bundle2 = (Bundle) bundle.getParcelable(str7);
                        if (uri != null) {
                            no2Var = new no2();
                            if (Build.VERSION.SDK_INT >= 25) {
                                no2Var.x = new f53(uri, clipDescription, uri2);
                            } else {
                                no2Var.x = new n21(uri, clipDescription, uri2);
                            }
                            zL = jsVar.l(no2Var, i, bundle2);
                        }
                        if (resultReceiver != null) {
                            resultReceiver.send(zL ? 1 : 0, null);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        if (resultReceiver != null) {
                            resultReceiver.send(0, null);
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    resultReceiver = null;
                }
            }
        }
        if (zL) {
            return true;
        }
        return super.performPrivateCommand(str, bundle);
    }
}
