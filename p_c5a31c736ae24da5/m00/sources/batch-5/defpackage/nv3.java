package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nv3 extends a07 {
    public final /* synthetic */ int C = 2;
    public final /* synthetic */ xb5 D;
    public final /* synthetic */ ky E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ ub5 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(ax axVar, xb5 xb5Var, ky kyVar, ba7 ba7Var) {
        super(axVar, xb5Var, kyVar, "BackgroundThreadHandoffProducer");
        this.F = axVar;
        this.D = xb5Var;
        this.E = kyVar;
        this.G = ba7Var;
    }

    public final void b(Object obj) {
        switch (this.C) {
            case 0:
                or1.i((or1) obj);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                s71.w((s71) obj);
                break;
        }
    }

    public Map c(Object obj) {
        switch (this.C) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return j33.a("createdThumbnail", String.valueOf(((s71) obj) != null));
            default:
                return super.c(obj);
        }
    }

    public final Object d() throws Throwable {
        String strA;
        Bitmap bitmapCreateVideoThumbnail;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap frameAtTime;
        int i = this.C;
        int i2 = 1;
        Object obj = this.F;
        ub5 ub5Var = this.G;
        ky kyVar = this.E;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        switch (i) {
            case 0:
                ov3 ov3Var = (ov3) ub5Var;
                or1 or1VarD = ov3Var.d((d23) obj);
                xb5 xb5Var = this.D;
                if (or1VarD == null) {
                    xb5Var.h(kyVar, ov3Var.e(), false);
                    kyVar.j("local", "fetch");
                    return null;
                }
                or1VarD.Z();
                xb5Var.h(kyVar, ov3Var.e(), true);
                kyVar.j("local", "fetch");
                or1VarD.m0();
                kyVar.h(or1VarD.G, "image_color_space");
                return or1VarD;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ContentResolver contentResolver = (ContentResolver) ((ba7) ub5Var).c;
                d23 d23Var = (d23) obj;
                try {
                    strA = dq7.a(contentResolver, d23Var.b);
                    break;
                } catch (IllegalArgumentException unused) {
                    strA = null;
                }
                if (strA == null || d23Var.r.booleanValue()) {
                    bitmapCreateVideoThumbnail = null;
                } else {
                    k36 k36Var = d23Var.h;
                    if ((k36Var != null ? k36Var.a : 2048) <= 96) {
                        if ((k36Var != null ? k36Var.b : 2048) <= 96) {
                            i2 = 3;
                        }
                    }
                    bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strA, i2);
                }
                if (bitmapCreateVideoThumbnail == null) {
                    Uri uri = d23Var.b;
                    Boolean bool = d23Var.r;
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                        parcelFileDescriptorOpenFileDescriptor.getClass();
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            frameAtTime = mediaMetadataRetriever.getFrameAtTime(bool.booleanValue() ? 0L : -1L);
                            try {
                                mediaMetadataRetriever.release();
                                break;
                            } catch (IOException unused2) {
                            }
                        } catch (FileNotFoundException unused3) {
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                    break;
                                } catch (IOException unused4) {
                                }
                            }
                            frameAtTime = null;
                        } catch (Throwable th2) {
                            th = th2;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                    break;
                                } catch (IOException unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException unused6) {
                        mediaMetadataRetriever = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    bitmapCreateVideoThumbnail = frameAtTime;
                }
                if (bitmapCreateVideoThumbnail == null) {
                    return null;
                }
                if (ta4.y == null) {
                    ta4.y = new ta4(7);
                }
                ta4 ta4Var = ta4.y;
                q33 q33Var = q33.d;
                int i3 = t71.F;
                t71 t71Var = new t71(bitmapCreateVideoThumbnail, ta4Var, q33Var);
                kyVar.h("thumbnail", "image_format");
                t71Var.e(kyVar.f);
                return s71.m0(t71Var);
            default:
                return null;
        }
    }

    public void f(Exception exc) {
        switch (this.C) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                super.f(exc);
                xb5 xb5Var = this.D;
                ky kyVar = this.E;
                xb5Var.h(kyVar, "VideoThumbnailProducer", false);
                kyVar.j("local", "video");
                break;
            default:
                super.f(exc);
                break;
        }
    }

    public void g(Object obj) {
        int i = this.C;
        ky kyVar = this.E;
        xb5 xb5Var = this.D;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                s71 s71Var = (s71) obj;
                super.g(s71Var);
                xb5Var.h(kyVar, "VideoThumbnailProducer", s71Var != null);
                kyVar.j("local", "video");
                break;
            case 2:
                xb5Var.g(kyVar, "BackgroundThreadHandoffProducer", null);
                ((ub5) ((ba7) this.G).b).b((ax) this.F, kyVar);
                break;
            default:
                super.g(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(ov3 ov3Var, ax axVar, xb5 xb5Var, ky kyVar, String str, d23 d23Var, xb5 xb5Var2, ky kyVar2) {
        super(axVar, xb5Var, kyVar, str);
        this.G = ov3Var;
        this.F = d23Var;
        this.D = xb5Var2;
        this.E = kyVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(ba7 ba7Var, ax axVar, xb5 xb5Var, ky kyVar, xb5 xb5Var2, ky kyVar2, d23 d23Var) {
        super(axVar, xb5Var, kyVar, "VideoThumbnailProducer");
        this.G = ba7Var;
        this.D = xb5Var2;
        this.E = kyVar2;
        this.F = d23Var;
    }

    private final void h(Object obj) {
    }
}
