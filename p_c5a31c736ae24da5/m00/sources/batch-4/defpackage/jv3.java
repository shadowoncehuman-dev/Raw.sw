package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jv3 extends ov3 {
    public final /* synthetic */ int c;
    public final ContentResolver d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv3(Executor executor, be1 be1Var, ContentResolver contentResolver, int i) {
        super(executor, be1Var);
        this.c = i;
        executor.getClass();
        be1Var.getClass();
        contentResolver.getClass();
        switch (i) {
            case 1:
                super(executor, be1Var);
                this.d = contentResolver;
                break;
            default:
                this.d = contentResolver;
                break;
        }
    }

    public final or1 d(d23 d23Var) throws IOException {
        or1 or1VarC;
        InputStream inputStreamCreateInputStream;
        int i = this.c;
        ContentResolver contentResolver = this.d;
        d23Var.getClass();
        switch (i) {
            case 0:
                Uri uri = d23Var.b;
                uri.getClass();
                Uri uri2 = dq7.a;
                if (uri.getPath() == null || !"content".equals(dq7.b(uri)) || !"com.android.contacts".equals(uri.getAuthority()) || uri.getPath().startsWith(dq7.a.getPath())) {
                    String string = uri.toString();
                    if (string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                a66.m("Required value was null.");
                                return null;
                            }
                            or1VarC = c(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
                            parcelFileDescriptorOpenFileDescriptor.close();
                            if (or1VarC != null) {
                                return or1VarC;
                            }
                        } catch (FileNotFoundException unused) {
                            or1VarC = null;
                        }
                    }
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        return c(inputStreamOpenInputStream, -1);
                    }
                    a66.m("Required value was null.");
                    return null;
                }
                String string2 = uri.toString();
                string2.getClass();
                if (u17.a0(string2, "/photo", false)) {
                    inputStreamCreateInputStream = contentResolver.openInputStream(uri);
                } else {
                    String string3 = uri.toString();
                    string3.getClass();
                    if (u17.a0(string3, "/display_photo", false)) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                        } catch (IOException unused2) {
                            c82.l(d37.j(uri, "Contact photo does not exist: "));
                            return null;
                        }
                    } else {
                        InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
                        if (inputStreamOpenContactPhotoInputStream == null) {
                            c82.l(d37.j(uri, "Contact photo does not exist: "));
                            return null;
                        }
                        inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
                    }
                }
                if (inputStreamCreateInputStream != null) {
                    return c(inputStreamCreateInputStream, -1);
                }
                a66.m("Required value was null.");
                return null;
            default:
                InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(d23Var.b);
                if (inputStreamOpenInputStream2 != null) {
                    return c(inputStreamOpenInputStream2, -1);
                }
                a66.m("ContentResolver returned null InputStream");
                return null;
        }
    }

    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalContentUriFetchProducer";
            default:
                return "QualifiedResourceFetchProducer";
        }
    }
}
