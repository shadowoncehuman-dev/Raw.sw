package com.facebook.animated.gif;

import android.graphics.Bitmap;
import com.facebook.imageutils.JfifUtil;
import defpackage.ak0;
import defpackage.bk0;
import defpackage.iz2;
import defpackage.lr7;
import defpackage.pa4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/animated/gif/GifImageDecoder;", "Liz2;", "Lk45;", "platformBitmapFactory", "", "isNewRenderImplementation", "downscaleFrameToDrawableDimensions", "treatAnimatedImagesAsStateful", "<init>", "(Lk45;ZZZ)V", "animated-gif_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class GifImageDecoder implements iz2 {
    public final boolean a;

    public GifImageDecoder(k45 k45Var, boolean z, boolean z2, boolean z3) {
        k45Var.getClass();
        this.a = z3;
        new f21(5, z2);
    }

    @Override // defpackage.iz2
    public final bk0 a(or1 or1Var, int i, q33 q33Var, hz2 hz2Var) throws IOException {
        ByteBuffer byteBufferW;
        long J;
        GifImage gifImageB;
        or1Var.getClass();
        hz2Var.getClass();
        s71 s71VarQ = s71.q(or1Var.x);
        s71VarQ.getClass();
        try {
            lr7 lr7VarG0 = hl0.g0(or1Var);
            if (!lr7VarG0.z) {
                g12.s("GifImageDecoder", "Image validation failed: " + ((String) lr7VarG0.y));
                throw new UnsupportedOperationException("Invalid image: " + ((String) lr7VarG0.y));
            }
            wa4 wa4Var = (wa4) s71VarQ.J();
            synchronized (wa4Var) {
                wa4Var.y.getClass();
                s71 s71Var = wa4Var.y;
                s71Var.getClass();
                byteBufferW = ((pa4) s71Var.J()).w();
            }
            if (byteBufferW != null) {
                gifImageB = GifImage.a(byteBufferW, hz2Var);
            } else {
                synchronized (wa4Var) {
                    wa4Var.e();
                    wa4Var.y.getClass();
                    s71 s71Var2 = wa4Var.y;
                    s71Var2.getClass();
                    J = ((pa4) s71Var2.J()).J();
                }
                gifImageB = GifImage.b(J, wa4Var.q(), hz2Var);
            }
            String str = or1Var.H;
            Bitmap.Config config = hz2Var.b;
            config.getClass();
            ak0 ak0VarB = b(str, hz2Var, gifImageB, config);
            s71VarQ.close();
            return ak0VarB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(s71VarQ, th);
                throw th2;
            }
        }
    }

    public final ak0 b(String str, hz2 hz2Var, GifImage gifImage, Bitmap.Config config) {
        hz2Var.getClass();
        config.getClass();
        if (str == null) {
            System.identityHashCode(gifImage);
        }
        System.nanoTime();
        r57 r57Var = new r57(gifImage);
        r57Var.z = null;
        r57Var.A = null;
        r57Var.B = str;
        try {
            fk6 fk6Var = new fk6(r57Var);
            s71.w((s71) r57Var.z);
            r57Var.z = null;
            s71.B((ArrayList) r57Var.A);
            r57Var.A = null;
            ak0 ak0Var = new ak0();
            ak0Var.A = fk6Var;
            ak0Var.B = this.a;
            System.nanoTime();
            return ak0Var;
        } catch (Throwable th) {
            s71.w((s71) r57Var.z);
            r57Var.z = null;
            s71.B((ArrayList) r57Var.A);
            r57Var.A = null;
            throw th;
        }
    }

    public /* synthetic */ GifImageDecoder(k45 k45Var, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(k45Var, z, z2, (i & 8) != 0 ? true : z3);
    }
}
