package defpackage;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ug8 implements Runnable {
    public final Object A;
    public final Object B;
    public final Object C;
    public final Object D;
    public final /* synthetic */ int x = 1;
    public final int y;
    public final String z;

    public /* synthetic */ ug8(String str, ah8 ah8Var, int i, IOException iOException, byte[] bArr, Map map) {
        lq7.l(ah8Var);
        this.A = ah8Var;
        this.y = i;
        this.B = iOException;
        this.C = bArr;
        this.z = str;
        this.D = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                yg8 yg8Var = (yg8) this.D;
                ph8 ph8Var = ((ni8) ((ko8) yg8Var).y).B;
                ni8.e(ph8Var);
                if (!((lj8) ph8Var).z) {
                    Log.println(6, yg8Var.q1(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (yg8Var.A == 0) {
                    qb8 qb8Var = ((ni8) ((ko8) yg8Var).y).A;
                    if (qb8Var.C == null) {
                        synchronized (qb8Var) {
                            try {
                                if (qb8Var.C == null) {
                                    ni8 ni8Var = (ni8) ((ko8) qb8Var).y;
                                    ApplicationInfo applicationInfo = ni8Var.x.getApplicationInfo();
                                    String strM = vj8.m();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        qb8Var.C = Boolean.valueOf(str != null && str.equals(strM));
                                    }
                                    if (qb8Var.C == null) {
                                        qb8Var.C = Boolean.TRUE;
                                        yg8 yg8Var2 = ni8Var.C;
                                        ni8.g(yg8Var2);
                                        yg8Var2.D.b("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (qb8Var.C.booleanValue()) {
                        yg8Var.A = 'C';
                    } else {
                        yg8Var.A = 'c';
                    }
                    break;
                }
                if (yg8Var.B < 0) {
                    ((ni8) ((ko8) yg8Var).y).A.l1();
                    yg8Var.B = 133005L;
                }
                int i = this.y;
                char c = yg8Var.A;
                long j = yg8Var.B;
                String str2 = this.z;
                Object obj = this.A;
                Object obj2 = this.B;
                Object obj3 = this.C;
                char cCharAt = "01VDIWEA?".charAt(i);
                String strR1 = yg8.r1(true, str2, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length() + 1 + String.valueOf(c).length() + String.valueOf(j).length() + 1 + strR1.length());
                sb.append("2");
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                sb.append(":");
                sb.append(strR1);
                String string = sb.toString();
                if (string.length() > 1024) {
                    string = str2.substring(0, 1024);
                }
                gj1 gj1Var = ph8Var.C;
                if (gj1Var != null) {
                    String str3 = (String) gj1Var.A;
                    ph8 ph8Var2 = (ph8) gj1Var.B;
                    ph8Var2.f1();
                    if (((ph8) gj1Var.B).k1().getLong((String) gj1Var.y, 0L) == 0) {
                        gj1Var.v();
                    }
                    SharedPreferences sharedPreferencesK1 = ph8Var2.k1();
                    String str4 = (String) gj1Var.z;
                    long j2 = sharedPreferencesK1.getLong(str4, 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = ph8Var2.k1().edit();
                        editorEdit.putString(str3, string);
                        editorEdit.putLong(str4, 1L);
                        editorEdit.apply();
                        return;
                    }
                    qp8 qp8Var = ((ni8) ((ko8) ph8Var2).y).F;
                    ni8.e(qp8Var);
                    long jNextLong = qp8Var.d2().nextLong() & Long.MAX_VALUE;
                    long j3 = j2 + 1;
                    long j4 = Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = ph8Var2.k1().edit();
                    if (jNextLong < j4) {
                        editorEdit2.putString(str3, string);
                    }
                    editorEdit2.putLong(str4, j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((ah8) this.A).f(this.z, this.y, (Throwable) this.B, (byte[]) this.C, (Map) this.D);
                return;
        }
    }

    public ug8(yg8 yg8Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.y = i;
        this.z = str;
        this.A = obj;
        this.B = obj2;
        this.C = obj3;
        this.D = yg8Var;
    }
}
