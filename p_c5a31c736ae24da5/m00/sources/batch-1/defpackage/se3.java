package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class se3 implements Closeable {
    public static final String[] B = new String[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
    public int[] A;
    public int x;
    public int[] y;
    public String[] z;

    static {
        for (int i = 0; i <= 31; i++) {
            B[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = B;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void B();

    public final void G(String str) throws ud3 {
        StringBuilder sbO = pa3.o(str, " at path ");
        sbO.append(e());
        throw new ud3(sbO.toString());
    }

    public final String e() {
        int i = this.x;
        int[] iArr = this.y;
        String[] strArr = this.z;
        int[] iArr2 = this.A;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean hasNext();

    public abstract boolean i();

    public abstract void j();

    public abstract void l();

    public abstract void n0();

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract String nextString();

    public abstract int p();

    public final void q(int i) {
        int i2 = this.x;
        int[] iArr = this.y;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new hd3("Nesting too deep at ".concat(e()));
            }
            this.y = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.z;
            this.z = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.A;
            this.A = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.y;
        int i3 = this.x;
        this.x = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract void t0();

    public abstract int w(s58 s58Var);

    public abstract void x();
}
