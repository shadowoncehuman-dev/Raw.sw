package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h80 implements t36 {
    public static final o71 f = new o71(16);
    public static final rr5 g = new rr5(5);
    public final Context a;
    public final ArrayList b;
    public final be1 e;
    public final o71 d = f;
    public final rr5 c = g;

    public h80(Context context, ArrayList arrayList, x10 x10Var, c71 c71Var) {
        this.a = context.getApplicationContext();
        this.b = arrayList;
        this.e = new be1(x10Var, 16, c71Var);
    }

    public static int d(in2 in2Var, int i, int i2) {
        int iMin = Math.min(in2Var.g / i2, in2Var.f / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbN = dr0.n(iMax, "Downsampling GIF, sampleSize: ", i, ", target dimens: [", "x");
            sbN.append(i2);
            sbN.append("], actual dimens: [");
            sbN.append(in2Var.f);
            sbN.append("x");
            sbN.append(in2Var.g);
            sbN.append("]");
            Log.v("BufferGifDecoder", sbN.toString());
        }
        return iMax;
    }

    public final boolean a(Object obj, hy4 hy4Var) {
        return !((Boolean) hy4Var.c(ln2.b)).booleanValue() && t78.E((ByteBuffer) obj, this.b) == ImageHeaderParser.ImageType.GIF;
    }

    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        jn2 jn2Var;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        rr5 rr5Var = this.c;
        synchronized (rr5Var) {
            try {
                jn2 jn2Var2 = (jn2) ((ArrayDeque) rr5Var.y).poll();
                if (jn2Var2 == null) {
                    jn2Var2 = new jn2();
                }
                jn2Var = jn2Var2;
                jn2Var.b = null;
                Arrays.fill(jn2Var.a, (byte) 0);
                jn2Var.c = new in2();
                jn2Var.d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                jn2Var.b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                jn2Var.b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i, i2, jn2Var, hy4Var);
        } finally {
            this.c.R(jn2Var);
        }
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Attempt to invoke virtual method 'int java.lang.Object.hashCode()' on a null object reference
    	at Oo00oo0OoO0o00.O00Oo000O0O000o.hashCode(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
    	at java.util.HashMap.hash(HashMap.java:337)
    	at java.util.HashMap.getNode(HashMap.java:576)
    	at java.util.HashMap.containsKey(HashMap.java:602)
    	at oOo0o000o0o00O0.Oo00o0O0OoooOO.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:8)
    	at oOo00oOOoOO.OOOO000oooO0O.O0OO00O0oooo0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:179)
    	at o0o0000O0o0O.O0OO00O0oooo0o.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:40)
    	at o0o0000O0o0O.O0OO00O0oooo0o.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:205)
    	at o0o0000O0o0O.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:12)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.OOOOOo0o000oO00(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:140)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.oooooooo0Oo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:30)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:13)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:111)
     */
    public final cn2 c(ByteBuffer byteBuffer, int i, int i2, jn2 jn2Var, hy4 hy4Var) {
        StringBuilder sb;
        int i3 = hx3.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            in2 in2VarB = jn2Var.b();
            if (in2VarB.c > 0 && in2VarB.b == 0) {
                Bitmap.Config config = hy4Var.c(ln2.a) == q51.y ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(in2VarB, i, i2);
                o71 o71Var = this.d;
                be1 be1Var = this.e;
                o71Var.getClass();
                sy6 sy6Var = new sy6(be1Var, in2VarB, byteBuffer, iD);
                sy6Var.c(config);
                sy6Var.k = (sy6Var.k + 1) % sy6Var.l.c;
                Bitmap bitmapB = sy6Var.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(hx3.a(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                cn2 cn2Var = new cn2(0, new bn2(new ub(2, new hn2(a.a(this.a), sy6Var, i, i2, bitmapB))));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + hx3.a(jElapsedRealtimeNanos));
                }
                return cn2Var;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(hx3.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                throw th;
            }
            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + hx3.a(jElapsedRealtimeNanos));
            throw th;
        }
    }
}
