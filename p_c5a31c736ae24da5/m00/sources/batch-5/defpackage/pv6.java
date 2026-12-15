package defpackage;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pv6 extends rg7 {
    public static final uk c = new uk(3);
    public static final uk d = new uk(4);
    public static final uk e = new uk(1);
    public final /* synthetic */ int a;
    public final Object b;

    public pv6(int i) {
        this.a = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.b = new SimpleDateFormat("hh:mm:ss a");
                break;
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                Locale locale = Locale.US;
                arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
                if (!Locale.getDefault().equals(locale)) {
                    arrayList.add(DateFormat.getDateTimeInstance(2, 2));
                }
                if (pb3.a >= 9) {
                    arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
                }
                break;
            default:
                this.b = new SimpleDateFormat("MMM d, yyyy");
                break;
        }
    }

    public final Object a(re3 re3Var) throws IOException {
        Date date;
        Time time;
        Date dateB;
        switch (this.a) {
            case 0:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString = re3Var.nextString();
                try {
                    synchronized (this) {
                        date = ((SimpleDateFormat) this.b).parse(strNextString);
                        break;
                    }
                    return new java.sql.Date(date.getTime());
                } catch (ParseException e2) {
                    q80.g(bv0.n("Failed parsing '", strNextString, "' as SQL Date; at path "), re3Var.q(true), e2);
                    return null;
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString2 = re3Var.nextString();
                try {
                    synchronized (this) {
                        time = new Time(((SimpleDateFormat) this.b).parse(strNextString2).getTime());
                        break;
                    }
                    return time;
                } catch (ParseException e3) {
                    q80.g(bv0.n("Failed parsing '", strNextString2, "' as SQL Time; at path "), re3Var.q(true), e3);
                    return null;
                }
            default:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString3 = re3Var.nextString();
                synchronized (((ArrayList) this.b)) {
                    try {
                        Iterator it = ((ArrayList) this.b).iterator();
                        while (it.hasNext()) {
                            try {
                                dateB = ((DateFormat) it.next()).parse(strNextString3);
                            } catch (ParseException unused) {
                            }
                        }
                        try {
                            dateB = sx2.b(strNextString3, new ParsePosition(0));
                        } catch (ParseException e4) {
                            q80.g(bv0.n("Failed parsing '", strNextString3, "' as Date; at path "), re3Var.q(true), e4);
                            return null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return dateB;
        }
    }

    public final void b(df3 df3Var, Object obj) {
        String str;
        String str2;
        String str3;
        switch (this.a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    df3Var.w();
                    return;
                }
                synchronized (this) {
                    str = ((SimpleDateFormat) this.b).format((Date) date);
                    break;
                }
                df3Var.m0(str);
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Time time = (Time) obj;
                if (time == null) {
                    df3Var.w();
                    return;
                }
                synchronized (this) {
                    str2 = ((SimpleDateFormat) this.b).format((Date) time);
                    break;
                }
                df3Var.m0(str2);
                return;
            default:
                Date date2 = (Date) obj;
                if (date2 == null) {
                    df3Var.w();
                    return;
                }
                DateFormat dateFormat = (DateFormat) ((ArrayList) this.b).get(0);
                synchronized (((ArrayList) this.b)) {
                    str3 = dateFormat.format(date2);
                    break;
                }
                df3Var.m0(str3);
                return;
        }
    }
}
