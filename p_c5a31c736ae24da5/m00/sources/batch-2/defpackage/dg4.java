package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dg4 implements Comparable, Parcelable {
    public static final Parcelable.Creator<dg4> CREATOR = new cg4(0);
    public final int A;
    public final int B;
    public final long C;
    public String D;
    public final Calendar x;
    public final int y;
    public final int z;

    public dg4(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = kq7.a(calendar);
        this.x = calendarA;
        this.y = calendarA.get(2);
        this.z = calendarA.get(1);
        this.A = calendarA.getMaximum(7);
        this.B = calendarA.getActualMaximum(5);
        this.C = calendarA.getTimeInMillis();
    }

    public static dg4 a(int i, int i2) {
        Calendar calendarC = kq7.c(null);
        calendarC.set(1, i);
        calendarC.set(2, i2);
        return new dg4(calendarC);
    }

    public static dg4 b(long j) {
        Calendar calendarC = kq7.c(null);
        calendarC.setTimeInMillis(j);
        return new dg4(calendarC);
    }

    public final String c() {
        if (this.D == null) {
            long timeInMillis = this.x.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = kq7.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.D = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.D;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.x.compareTo(((dg4) obj).x);
    }

    public final int d(dg4 dg4Var) {
        if (this.x instanceof GregorianCalendar) {
            return (dg4Var.y - this.y) + ((dg4Var.z - this.z) * 12);
        }
        p70.s("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg4)) {
            return false;
        }
        dg4 dg4Var = (dg4) obj;
        return this.y == dg4Var.y && this.z == dg4Var.z;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.y), Integer.valueOf(this.z)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.z);
        parcel.writeInt(this.y);
    }
}
