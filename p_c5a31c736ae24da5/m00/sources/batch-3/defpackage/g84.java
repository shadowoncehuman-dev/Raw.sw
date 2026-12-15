package defpackage;

import android.os.Bundle;
import expo.modules.notifications.service.NotificationsService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class g84 implements bs0, v84, u84, kk2 {
    public final /* synthetic */ int x;

    public /* synthetic */ g84(String str, int i, int i2, a64 a64Var) {
        this.x = 13;
    }

    public void a(p75 p75Var, r64 r64Var, List list) {
        switch (this.x) {
            case 11:
                p75Var.w0(list);
                break;
            default:
                p75Var.w0(list);
                break;
        }
    }

    public void accept(Object obj) {
        p75 p75Var = (p75) obj;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                p75Var.a0();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
            case 6:
            case 9:
            case 11:
            case 12:
            case 13:
            case 17:
            default:
                p75Var.n();
                break;
            case 2:
                p75Var.E0();
                break;
            case 3:
                p75Var.N0();
                break;
            case 4:
                p75Var.Q();
                break;
            case 5:
                p75Var.x();
                break;
            case 7:
                p75Var.L0();
                break;
            case 8:
                p75Var.K0();
                break;
            case 10:
                p75Var.D();
                break;
            case 14:
                p75Var.stop();
                break;
            case 15:
                p75Var.X();
                break;
            case 16:
                p75Var.z();
                break;
            case 18:
                p75Var.b();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x013b */
    /* JADX WARN: Code duplicated, block: B:61:0x0149 */
    public Object apply(Object obj) {
        StringBuilder sb;
        char cCharAt;
        boolean z = true;
        switch (this.x) {
            case 24:
                String str = (String) obj;
                ff0 ff0Var = u94.g;
                ff0Var.getClass();
                for (int length = str.length() - 1; length >= 0; length--) {
                    if (!ff0Var.c(str.charAt(length))) {
                        z = false;
                        if (!z && !str.isEmpty()) {
                            return str;
                        }
                        sb = new StringBuilder(str.length() + 16);
                        sb.append('\"');
                        for (int i = 0; i < str.length(); i++) {
                            cCharAt = str.charAt(i);
                            if (cCharAt != '\r' || cCharAt == '\\' || cCharAt == '\"') {
                                sb.append('\\');
                            }
                            sb.append(cCharAt);
                        }
                        sb.append('\"');
                        return sb.toString();
                    }
                }
                if (!z) {
                }
                sb = new StringBuilder(str.length() + 16);
                sb.append('\"');
                while (i < str.length()) {
                    cCharAt = str.charAt(i);
                    if (cCharAt != '\r') {
                        sb.append('\\');
                    } else {
                        sb.append('\\');
                    }
                    sb.append(cCharAt);
                }
                sb.append('\"');
                return sb.toString();
            case 25:
                Collection collection = (Collection) obj;
                int i2 = p33.A;
                if (collection instanceof p33) {
                    return (p33) collection;
                }
                boolean z2 = collection instanceof p33;
                int size = z2 ? ((o33) ((m06) ((p33) collection)).i()).size() : 11;
                n33 n33Var = new n33();
                n33Var.b = false;
                qu4 qu4Var = new qu4();
                qu4Var.d(size);
                n33Var.a = qu4Var;
                if (z2) {
                    p33 p33Var = (p33) collection;
                    qu4 qu4Var2 = p33Var instanceof m06 ? ((m06) p33Var).B : null;
                    if (qu4Var2 != null) {
                        qu4Var.a(Math.max(qu4Var.c, qu4Var2.c));
                        i = qu4Var2.c == 0 ? -1 : 0;
                        while (i >= 0) {
                            t78.l(i, qu4Var2.c);
                            Object obj2 = qu4Var2.a[i];
                            t78.l(i, qu4Var2.c);
                            n33Var.c(qu4Var2.b[i], obj2);
                            i++;
                            if (i >= qu4Var2.c) {
                                i = -1;
                            }
                        }
                    } else {
                        s33 s33VarJ = p33Var.j();
                        qu4 qu4Var3 = n33Var.a;
                        qu4Var3.a(Math.max(qu4Var3.c, s33VarJ.size()));
                        for (pu4 pu4Var : p33Var.j()) {
                            n33Var.c(pu4Var.a(), pu4Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        n33Var.a(it.next());
                    }
                }
                Objects.requireNonNull(n33Var.a);
                if (n33Var.a.c == 0) {
                    return m06.E;
                }
                n33Var.b = true;
                return new m06(n33Var.a);
            case 26:
                return Long.valueOf(((oy0) obj).b);
            case 27:
                return Long.valueOf(((oy0) obj).c);
            default:
                return e33.k(e74.E(((k64) obj).q().b, new a66(20)));
        }
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        switch (this.x) {
            case NotificationsService.ERROR_CODE /* 1 */:
                return l74Var.n(r64Var);
            case 6:
                l74Var.getClass();
                throw new ClassCastException();
            case 9:
                wo4 wo4Var = l74Var.e;
                l74Var.s(r64Var);
                wo4Var.getClass();
                return vv.w(new vk6(-6));
            case 13:
                l74Var.getClass();
                throw new ClassCastException();
            case 17:
                l74Var.getClass();
                throw new ClassCastException();
            case 19:
                l74Var.getClass();
                throw new ClassCastException();
            case 21:
                l74Var.getClass();
                throw new ClassCastException();
            default:
                wo4 wo4Var2 = l74Var.e;
                l74Var.s(r64Var);
                wo4Var2.getClass();
                return vv.w(new vk6(-6));
        }
    }

    public /* synthetic */ g84(int i, Object obj) {
        this.x = i;
    }

    public /* synthetic */ g84(int i) {
        this.x = i;
    }

    public /* synthetic */ g84(String str, Object obj, int i) {
        this.x = i;
    }

    public /* synthetic */ g84(boolean z, jk6 jk6Var, Bundle bundle) {
        this.x = 1;
    }
}
