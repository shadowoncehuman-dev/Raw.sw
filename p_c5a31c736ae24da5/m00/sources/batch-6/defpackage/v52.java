package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v52 extends i47 implements Function2 {
    public final /* synthetic */ dk2 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ long C;
    public final /* synthetic */ InputStream x;
    public final /* synthetic */ FileOutputStream y;
    public final /* synthetic */ pj2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(InputStream inputStream, FileOutputStream fileOutputStream, pj2 pj2Var, dk2 dk2Var, String str, long j, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = inputStream;
        this.y = fileOutputStream;
        this.z = pj2Var;
        this.A = dk2Var;
        this.B = str;
        this.C = j;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new v52(this.x, this.y, this.z, this.A, this.B, this.C, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((v52) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        tn2.C(obj);
        byte[] bArr = new byte[8192];
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = this.x.read(bArr);
            long j3 = this.C;
            String str = this.B;
            dk2 dk2Var = this.A;
            if (i == -1) {
                dk2Var.g(str, new Long(j), new Long(j3));
                return Unit.INSTANCE;
            }
            qx4.l(getContext());
            this.y.write(bArr, 0, i);
            j += (long) i;
            long jLongValue = ((Number) this.z.invoke()).longValue();
            if (jLongValue - j2 >= 100) {
                dk2Var.g(str, new Long(j), new Long(j3));
                j2 = jLongValue;
            }
        }
    }
}
