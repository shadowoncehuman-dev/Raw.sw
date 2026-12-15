package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d80 implements t36 {
    public final /* synthetic */ int a;

    public /* synthetic */ d80(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0049 */
    public static ja6 d(InputStream inputStream, hy4 hy4Var) {
        Map map = (Map) hy4Var.c(ez0.b);
        byte[] bArrT = a51.t(inputStream);
        String string = null;
        if (bArrT.length >= 2) {
            byte b = bArrT[0];
            if ((b != -2 || bArrT[1] != -1) && (b != -1 || bArrT[1] != -2)) {
                List listQ0 = zk.q0(bArrT, 16);
                if (listQ0.isEmpty()) {
                    try {
                        CharsetDecoder charsetDecoderNewDecoder = qf0.a.newDecoder();
                        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                        string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArrT)).toString();
                    } catch (CharacterCodingException unused) {
                    }
                } else {
                    Iterator it = listQ0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            try {
                                CharsetDecoder charsetDecoderNewDecoder2 = qf0.a.newDecoder();
                                CodingErrorAction codingErrorAction2 = CodingErrorAction.REPORT;
                                string = charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2).decode(ByteBuffer.wrap(bArrT)).toString();
                            } catch (CharacterCodingException unused2) {
                            }
                        } else if (((Number) it.next()).byteValue() == 0) {
                        }
                    }
                }
            }
        } else {
            try {
                CharsetDecoder charsetDecoderNewDecoder3 = qf0.a.newDecoder();
                CodingErrorAction codingErrorAction3 = CodingErrorAction.REPORT;
                string = charsetDecoderNewDecoder3.onMalformedInput(codingErrorAction3).onUnmappableCharacter(codingErrorAction3).decode(ByteBuffer.wrap(bArrT)).toString();
            } catch (CharacterCodingException unused3) {
            }
        }
        if (string == null) {
            ja6 ja6VarF = new eb6().f(new ByteArrayInputStream(bArrT));
            if (map != null) {
                Log.w("ExpoImage", "`svgVariables` was ignored because the SVG document is not encoded in UTF-8. Re-encoding it would contradict the document's own XML declaration. Save the file as UTF-8 to use this prop.");
            }
            ja6VarF.getClass();
            return ja6VarF;
        }
        if (map != null) {
            string = hj7.O(string, map);
        } else if (m17.j0(string, "var(", false)) {
            string = hj7.O(string, er1.x);
        }
        ja6 ja6VarF2 = new eb6().f(new ByteArrayInputStream(string.getBytes()));
        ja6VarF2.getClass();
        return ja6VarF2;
    }

    @Override // defpackage.t36
    public final boolean a(Object obj, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                if (!((Boolean) hy4Var.c(zb.b)).booleanValue() && q40.v(new j18(byteBuffer))) {
                    return true;
                }
                if (!((Boolean) hy4Var.c(zb.c)).booleanValue() && x78.v(new j18(byteBuffer))) {
                    return true;
                }
                if (((Boolean) hy4Var.c(zb.a)).booleanValue() || !t78.J(new j18(byteBuffer))) {
                    return !((Boolean) hy4Var.c(zb.e)).booleanValue() && zj4.t(new j18(byteBuffer));
                }
                return true;
            case 1:
                return true;
            case 2:
                ((InputStream) obj).getClass();
                hy4Var.getClass();
                return true;
            case 3:
                return true;
            default:
                return true;
        }
    }

    @Override // defpackage.t36
    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        gi2 zm2Var;
        switch (this.a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                b80 b80Var = new b80(byteBuffer, 0);
                if (q40.v(new j18(byteBuffer))) {
                    zm2Var = new k18(b80Var);
                } else if (x78.v(new j18(byteBuffer))) {
                    zm2Var = new o(b80Var);
                } else if (t78.J(new j18(byteBuffer))) {
                    zm2Var = new zm2(b80Var);
                } else {
                    if (!zj4.t(new j18(byteBuffer))) {
                        return null;
                    }
                    q0 q0Var = new q0(b80Var);
                    q0Var.t = null;
                    zm2Var = q0Var;
                }
                return new c80(zm2Var, byteBuffer.limit());
            case 1:
                return new f52((File) obj);
            case 2:
                return c((InputStream) obj, i, i2, hy4Var);
            case 3:
                return new ob(3, (Bitmap) obj);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new cn2(1, drawable);
                }
                return null;
        }
    }

    public p36 c(InputStream inputStream, int i, int i2, hy4 hy4Var) throws IOException {
        inputStream.getClass();
        hy4Var.getClass();
        try {
            ja6 ja6VarD = d(inputStream, hy4Var);
            if (ja6VarD.b() == null) {
                if (ja6VarD.a == null) {
                    throw new IllegalArgumentException("SVG document is empty");
                }
                float f = ja6VarD.a().c;
                if (ja6VarD.a == null) {
                    throw new IllegalArgumentException("SVG document is empty");
                }
                float f2 = ja6VarD.a().d;
                if (f != -1.0f && f2 != -1.0f) {
                    l96 l96Var = ja6VarD.a;
                    if (l96Var == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    l96Var.o = new k86(0.0f, 0.0f, f, f2);
                }
            }
            RectF rectFB = ja6VarD.b();
            if (rectFB != null && rectFB.width() > 0.0f && rectFB.height() > 0.0f) {
                float fWidth = i > 0 ? i / rectFB.width() : Float.POSITIVE_INFINITY;
                float fHeight = i2 > 0 ? i2 / rectFB.height() : Float.POSITIVE_INFINITY;
                float fMin = (Math.abs(fWidth) > Float.MAX_VALUE && Math.abs(fHeight) > Float.MAX_VALUE) ? 1.0f : Math.min(fWidth, fHeight);
                if (Math.abs(fMin) <= Float.MAX_VALUE && fMin > 0.0f) {
                    float fWidth2 = rectFB.width() * fMin;
                    l96 l96Var2 = ja6VarD.a;
                    if (l96Var2 == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    l96Var2.r = new w86(fWidth2);
                    float fHeight2 = rectFB.height() * fMin;
                    l96 l96Var3 = ja6VarD.a;
                    if (l96Var3 == null) {
                        throw new IllegalArgumentException("SVG document is empty");
                    }
                    l96Var3.s = new w86(fHeight2);
                }
            } else if (i > 0 && i2 > 0) {
                float f3 = i;
                l96 l96Var4 = ja6VarD.a;
                if (l96Var4 == null) {
                    throw new IllegalArgumentException("SVG document is empty");
                }
                l96Var4.r = new w86(f3);
                float f4 = i2;
                if (l96Var4 == null) {
                    throw new IllegalArgumentException("SVG document is empty");
                }
                l96Var4.s = new w86(f4);
            }
            return new ob(ja6VarD);
        } catch (va6 e) {
            throw new IOException("Cannot load SVG from stream", e);
        }
    }
}
