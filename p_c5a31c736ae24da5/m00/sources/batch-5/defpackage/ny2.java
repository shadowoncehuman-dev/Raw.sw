package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ny2 extends u53 {
    public static final Pattern r = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder p = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder q = StandardCharsets.ISO_8859_1.newDecoder();

    public final jd4 m(od4 od4Var, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.q;
        CharsetDecoder charsetDecoder2 = this.p;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th2;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new jd4(new fd4[]{new py2(bArr, null, null)});
        }
        Matcher matcher = r.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strQ = ml6.Q(strGroup);
                strQ.getClass();
                if (strQ.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strQ.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new jd4(new fd4[]{new py2(bArr, str, str2)});
    }
}
