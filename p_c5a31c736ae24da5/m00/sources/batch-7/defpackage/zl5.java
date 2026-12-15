package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zl5 extends dx {
    public final Context B;
    public f31 C;
    public AssetFileDescriptor D;
    public FileInputStream E;
    public long F;
    public boolean G;

    public zl5(Context context) {
        super(false);
        this.B = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public final Uri b() {
        f31 f31Var = this.C;
        if (f31Var != null) {
            return f31Var.a;
        }
        return null;
    }

    public final void close() {
        this.C = null;
        try {
            try {
                FileInputStream fileInputStream = this.E;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.E = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.D;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.D = null;
                        if (this.G) {
                            this.G = false;
                            c();
                        }
                    } catch (IOException e) {
                        throw new yl5(null, e, 2000);
                    }
                } catch (Throwable th) {
                    this.D = null;
                    if (this.G) {
                        this.G = false;
                        c();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new yl5(null, e2, 2000);
            }
        } catch (Throwable th2) {
            this.E = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.D;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.D = null;
                    if (this.G) {
                        this.G = false;
                        c();
                    }
                    throw th2;
                } catch (IOException e3) {
                    throw new yl5(null, e3, 2000);
                }
            } catch (Throwable th3) {
                this.D = null;
                if (this.G) {
                    this.G = false;
                    c();
                }
                throw th3;
            }
        }
    }

    public final long e(f31 f31Var) throws yl5 {
        Resources resourcesForApplication;
        int identifier;
        int i;
        Resources resources;
        this.C = f31Var;
        g();
        Uri uri = f31Var.a;
        long j = f31Var.g;
        long j2 = f31Var.f;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        boolean zEquals = TextUtils.equals("rawresource", uriNormalizeScheme.getScheme());
        Context context = this.B;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new yl5("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new yl5("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new yl5("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new yl5("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new yl5("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(bv0.i(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new yl5("Resource not found.", null, 2005);
                }
            }
            i = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new yl5(d37.j(uriNormalizeScheme, "Resource is compressed: "), null, 2000);
            }
            this.D = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.D.getFileDescriptor());
            this.E = fileInputStream;
            try {
                if (length != -1 && j2 > length) {
                    throw new yl5(null, null, 2008);
                }
                long startOffset = this.D.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new yl5(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.F = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.F = size;
                        if (size < 0) {
                            throw new yl5(null, null, 2008);
                        }
                    }
                } else {
                    long j3 = length - jSkip;
                    this.F = j3;
                    if (j3 < 0) {
                        throw new z21(2008);
                    }
                }
                if (j != -1) {
                    long j4 = this.F;
                    this.F = j4 == -1 ? j : Math.min(j4, j);
                }
                this.G = true;
                j(f31Var);
                return j != -1 ? j : this.F;
            } catch (yl5 e2) {
                throw e2;
            } catch (IOException e3) {
                throw new yl5(null, e3, 2000);
            }
        } catch (Resources.NotFoundException e4) {
            throw new yl5(null, e4, 2005);
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws yl5 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.F;
        if (j != 0) {
            try {
                if (j != -1) {
                    i2 = (int) Math.min(j, i2);
                }
                FileInputStream fileInputStream = this.E;
                String str = sq7.a;
                int i3 = fileInputStream.read(bArr, i, i2);
                long j2 = this.F;
                if (i3 != -1) {
                    if (j2 != -1) {
                        this.F = j2 - ((long) i3);
                    }
                    a(i3);
                    return i3;
                }
                if (j2 != -1) {
                    throw new yl5("End of stream reached having not read sufficient data.", new EOFException(), 2000);
                }
            } catch (IOException e) {
                throw new yl5(null, e, 2000);
            }
        }
        return -1;
    }
}
