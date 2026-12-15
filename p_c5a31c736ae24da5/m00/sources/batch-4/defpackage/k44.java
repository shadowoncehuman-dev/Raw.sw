package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k44 extends g61 {
    public final int x;

    public k44(IllegalStateException illegalStateException, l44 l44Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(l44Var == null ? null : l44Var.a);
        super(sb.toString(), illegalStateException);
        boolean z = illegalStateException instanceof MediaCodec.CodecException;
        if (z) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.x = z ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
