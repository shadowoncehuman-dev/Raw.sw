package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kd2 implements md2 {
    public final String a;
    public final ReactApplicationContext b;

    public kd2(ReactApplicationContext reactApplicationContext, String str) {
        this.a = str;
        this.b = reactApplicationContext;
    }

    @Override // defpackage.md2
    public final Typeface b() {
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.b.getAssets(), this.a);
        typefaceCreateFromAsset.getClass();
        return typefaceCreateFromAsset;
    }

    @Override // defpackage.md2
    public final Font.Builder c() {
        l16.B();
        return jd2.e(this.b.getAssets(), this.a);
    }

    @Override // defpackage.md2
    public final ByteBuffer d() throws IOException {
        InputStream inputStreamOpen = this.b.getAssets().open(this.a);
        try {
            inputStreamOpen.getClass();
            byte[] bArr = new byte[4092];
            boolean z = false;
            int i = 0;
            while (i < 4092) {
                int i2 = inputStreamOpen.read(bArr, i, 4092 - i);
                if (i2 < 0) {
                    break;
                }
                i += i2;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i);
            byteBufferWrap.getClass();
            int[] iArr = pd2.a;
            ByteBuffer byteBufferOrder = byteBufferWrap.duplicate().order(ByteOrder.BIG_ENDIAN);
            if (byteBufferOrder.limit() >= 12) {
                try {
                    if (pd2.a(byteBufferOrder) != null) {
                        z = true;
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            ByteBuffer byteBufferH0 = !z ? null : q58.H0(byteBufferWrap, inputStreamOpen);
            inputStreamOpen.close();
            return byteBufferH0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(inputStreamOpen, th);
                throw th2;
            }
        }
    }
}
