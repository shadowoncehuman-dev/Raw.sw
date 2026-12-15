package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aj1 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public cj2 g;
    public int h;
    public long i;
    public final /* synthetic */ ej1 j;

    public aj1(ej1 ej1Var, String str) {
        str.getClass();
        this.j = ej1Var;
        this.a = str;
        ej1Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(new File(this.j.x, sb.toString()));
            sb.append(".tmp");
            this.d.add(new File(this.j.x, sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [vm] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    public final cj1 a() {
        byte[] bArr = rq7.a;
        if (!this.e) {
            return null;
        }
        ej1 ej1Var = this.j;
        if (!ej1Var.H && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        for (int i = 0; i < 2; i++) {
            try {
                File file = (File) this.c.get(i);
                file.getClass();
                ?? vmVar = new vm(new FileInputStream(file), nb7.d);
                if (!ej1Var.H) {
                    this.h++;
                    vmVar = new zi1(vmVar, ej1Var, this);
                }
                arrayList.add(vmVar);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    rq7.c((at6) it.next());
                }
                try {
                    ej1Var.o0(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new cj1(this.j, this.a, this.i, arrayList, jArr);
    }
}
