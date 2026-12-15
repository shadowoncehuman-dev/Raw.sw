package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class js0 extends dx {
    public final ContentResolver B;
    public Uri C;
    public AssetFileDescriptor D;
    public FileInputStream E;
    public long F;
    public boolean G;

    public js0(Context context) {
        super(false);
        this.B = context.getContentResolver();
    }

    public final Uri b() {
        return this.C;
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
                        throw new is0(e, 2000);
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
                throw new is0(e2, 2000);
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
                    throw new is0(e3, 2000);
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

    public final long e(f31 f31Var) throws is0 {
        IOException e;
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uri = f31Var.a;
                long j = f31Var.g;
                long j2 = f31Var.f;
                Uri uriNormalizeScheme = uri.normalizeScheme();
                this.C = uriNormalizeScheme;
                g();
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), "content");
                ContentResolver contentResolver = this.B;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.D = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new is0(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e2) {
                        e = e2;
                        throw new is0(e, e instanceof FileNotFoundException ? 2005 : i);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.E = fileInputStream;
                if (length != -1 && j2 > length) {
                    throw new is0(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                if (jSkip != j2) {
                    throw new is0(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.F = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.F = jPosition;
                        if (jPosition < 0) {
                            throw new is0(null, 2008);
                        }
                    }
                } else {
                    long j3 = length - jSkip;
                    this.F = j3;
                    if (j3 < 0) {
                        throw new is0(null, 2008);
                    }
                }
                if (j != -1) {
                    long j4 = this.F;
                    this.F = j4 == -1 ? j : Math.min(j4, j);
                }
                this.G = true;
                j(f31Var);
                return j != -1 ? j : this.F;
            } catch (is0 e3) {
                throw e3;
            }
        } catch (IOException e4) {
            e = e4;
            i = 2000;
        }
    }

    public final int read(byte[] bArr, int i, int i2) throws is0 {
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
                if (i3 != -1) {
                    long j2 = this.F;
                    if (j2 != -1) {
                        this.F = j2 - ((long) i3);
                    }
                    a(i3);
                    return i3;
                }
            } catch (IOException e) {
                throw new is0(e, 2000);
            }
        }
        return -1;
    }
}
