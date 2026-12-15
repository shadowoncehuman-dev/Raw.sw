package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sl implements ol7 {
    public final mu0 A;
    public final ReactApplicationContext x;
    public final Uri y;
    public final String z;

    public sl(ReactApplicationContext reactApplicationContext, Uri uri) {
        CharSequence charSequenceSubSequence;
        uri.getClass();
        this.x = reactApplicationContext;
        this.y = uri;
        String path = uri.getPath();
        if (path != null) {
            char[] cArr = {'/'};
            int length = path.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    charSequenceSubSequence = "";
                    break;
                }
                char cCharAt = path.charAt(i);
                int i2 = 0;
                while (true) {
                    if (i2 >= 1) {
                        i2 = -1;
                        break;
                    } else if (cCharAt == cArr[i2]) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    charSequenceSubSequence = path.subSequence(i, path.length());
                    break;
                }
                i++;
            }
            String string = charSequenceSubSequence.toString();
            if (string != null) {
                this.z = string;
                this.A = new mu0(this, 0);
                return;
            }
        }
        p70.s(d37.j(this.y, "Invalid asset URI: "));
        throw null;
    }

    public final ParcelFileDescriptor a(String str) {
        return null;
    }

    public final Uri b() {
        return this.y;
    }

    public final ol7 c(String str) {
        throw new UnsupportedOperationException("Asset directories are not writable and cannot be created");
    }

    public final OutputStream d(boolean z) {
        throw new UnsupportedOperationException("Asset files are not writable");
    }

    public final boolean delete() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    public final List e() throws IOException {
        ReactApplicationContext reactApplicationContext = this.x;
        AssetManager assets = reactApplicationContext.getAssets();
        String str = this.z;
        String[] list = assets.list(str);
        if (list == null) {
            return dr1.x;
        }
        ArrayList arrayList = new ArrayList(list.length);
        for (String strI : list) {
            if (str.length() != 0) {
                strI = bv0.i(str, "/", strI);
            }
            arrayList.add(new sl(reactApplicationContext, Uri.parse("asset:///" + strI)));
        }
        return arrayList;
    }

    public final boolean exists() {
        return isDirectory() || isFile();
    }

    public final tn2 f() {
        return this.A;
    }

    public final Uri g(mh mhVar) throws IOException {
        InputStream inputStreamN = n();
        try {
            File file = new File(this.x.getCacheDir(), "expo_shared_assets/" + this.y.getLastPathSegment());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                a51.d(inputStreamN, fileOutputStream, 8192);
                fileOutputStream.close();
                Uri uriG = new ma3(Uri.fromFile(file)).g(mhVar);
                inputStreamN.close();
                return uriG;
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
                qj8.f(inputStreamN, th3);
                throw th4;
            }
        }
    }

    public final Long getCreationTime() {
        return null;
    }

    public final String getFileName() {
        return this.y.getLastPathSegment();
    }

    public final String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.y.toString());
        fileExtensionFromUrl.getClass();
        if (fileExtensionFromUrl.length() <= 0) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    public final Object h(jg1 jg1Var, f72 f72Var) {
        f().s(jg1Var, f72Var);
        throw null;
    }

    public final ol7 i(String str, String str2) {
        str2.getClass();
        throw new UnsupportedOperationException("Asset files are not writable and cannot be created");
    }

    public final boolean isDirectory() throws IOException {
        String[] list = this.x.getAssets().list(this.z);
        if (list != null) {
            if (!(list.length == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isFile() {
        Object z46Var;
        try {
            qj8.f(this.x.getAssets().open(this.z), null);
            z46Var = Boolean.TRUE;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (a56.a(z46Var) != null) {
            z46Var = Boolean.FALSE;
        }
        return ((Boolean) z46Var).booleanValue();
    }

    public final boolean j() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    public final dj6 k() {
        return new cl(3, new rl(this, null, 0));
    }

    public final Long l() {
        return null;
    }

    public final long length() {
        String str = this.z;
        ReactApplicationContext reactApplicationContext = this.x;
        AssetFileDescriptor assetFileDescriptorOpenFd = reactApplicationContext.getAssets().openFd(str);
        try {
            long length = assetFileDescriptorOpenFd.getLength();
            if (length > 0) {
                assetFileDescriptorOpenFd.close();
                return length;
            }
            assetFileDescriptorOpenFd.close();
            try {
                InputStream inputStreamOpen = reactApplicationContext.getAssets().open(str);
                try {
                    byte[] bArr = new byte[8192];
                    long j = 0;
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            inputStreamOpen.close();
                            return j;
                        }
                        j += (long) i;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                return 0L;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(assetFileDescriptorOpenFd, th3);
                throw th4;
            }
        }
    }

    public final InputStream n() throws IOException {
        InputStream inputStreamOpen = this.x.getAssets().open(this.z);
        inputStreamOpen.getClass();
        return inputStreamOpen;
    }
}
