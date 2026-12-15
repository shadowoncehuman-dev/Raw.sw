package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a47 extends b47 {
    public int[] A;
    public long[] B;
    public double[] C;
    public String[] D;
    public byte[][] E;
    public Cursor F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(ti2 ti2Var, String str) {
        super(ti2Var, str);
        ti2Var.getClass();
        str.getClass();
        this.A = new int[0];
        this.B = new long[0];
        this.C = new double[0];
        this.D = new String[0];
        this.E = new byte[0][];
    }

    public static void q(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            v05.b0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.j86
    public final void N(int i, String str) {
        str.getClass();
        e();
        i(3, i);
        this.A[i] = 3;
        this.D[i] = str;
    }

    @Override // defpackage.j86
    public final void R(double d) {
        e();
        i(2, 6);
        this.A[6] = 2;
        this.C[6] = d;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.z) {
            e();
            this.A = new int[0];
            this.B = new long[0];
            this.C = new double[0];
            this.D = new String[0];
            this.E = new byte[0][];
            reset();
        }
        this.z = true;
    }

    @Override // defpackage.j86
    public final String d0(int i) {
        e();
        Cursor cursorW = w();
        q(cursorW, i);
        String string = cursorW.getString(i);
        string.getClass();
        return string;
    }

    @Override // defpackage.j86
    public final int getColumnCount() {
        e();
        p();
        Cursor cursor = this.F;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.j86
    public final String getColumnName(int i) {
        e();
        p();
        Cursor cursor = this.F;
        if (cursor == null) {
            a66.m("Required value was null.");
            return null;
        }
        q(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.j86
    public final double getDouble(int i) {
        e();
        Cursor cursorW = w();
        q(cursorW, i);
        return cursorW.getDouble(i);
    }

    @Override // defpackage.j86
    public final long getLong(int i) {
        e();
        Cursor cursorW = w();
        q(cursorW, i);
        return cursorW.getLong(i);
    }

    @Override // defpackage.j86
    public final void h(int i, long j) {
        e();
        i(1, i);
        this.A[i] = 1;
        this.B[i] = j;
    }

    public final void i(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.A;
        if (iArr.length < i3) {
            this.A = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.B;
            if (jArr.length < i3) {
                this.B = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.C;
            if (dArr.length < i3) {
                this.C = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.D;
            if (strArr.length < i3) {
                this.D = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.E;
        if (bArr.length < i3) {
            this.E = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    @Override // defpackage.j86
    public final boolean isNull(int i) {
        e();
        Cursor cursorW = w();
        q(cursorW, i);
        return cursorW.isNull(i);
    }

    @Override // defpackage.j86
    public final void k(int i) {
        e();
        i(5, i);
        this.A[i] = 5;
    }

    public final void p() {
        if (this.F == null) {
            this.F = this.x.G(new o66(2, this));
        }
    }

    @Override // defpackage.b47, defpackage.j86
    public final void reset() {
        e();
        Cursor cursor = this.F;
        if (cursor != null) {
            cursor.close();
        }
        this.F = null;
    }

    @Override // defpackage.j86
    public final boolean v0() {
        e();
        p();
        Cursor cursor = this.F;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        a66.m("Required value was null.");
        return false;
    }

    public final Cursor w() {
        Cursor cursor = this.F;
        if (cursor != null) {
            return cursor;
        }
        v05.b0(21, "no row");
        throw null;
    }
}
