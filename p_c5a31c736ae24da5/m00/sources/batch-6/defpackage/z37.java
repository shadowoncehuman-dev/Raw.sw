package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z37 extends b47 {
    public final /* synthetic */ int A = 1;
    public final Object B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z37(ti2 ti2Var, String str) {
        super(ti2Var, str);
        ti2Var.getClass();
        str.getClass();
        this.B = ti2Var.p(str);
    }

    public final void N(int i, String str) {
        int i2 = this.A;
        Object obj = this.B;
        switch (i2) {
            case 0:
                str.getClass();
                ((a47) obj).N(i, str);
                return;
            case 1:
                str.getClass();
                e();
                ((aj2) obj).u(i, str);
                return;
            default:
                str.getClass();
                e();
                v05.b0(25, "column index out of range");
                throw null;
        }
    }

    public boolean P() {
        switch (this.A) {
            case 0:
                return ((a47) this.B).P();
            default:
                return super.P();
        }
    }

    public final void R(double d) {
        int i = this.A;
        Object obj = this.B;
        switch (i) {
            case 0:
                ((a47) obj).R(d);
                return;
            case 1:
                e();
                ((aj2) obj).C(6, d);
                return;
            default:
                e();
                v05.b0(25, "column index out of range");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.A;
        Object obj = this.B;
        switch (i) {
            case 0:
                ((a47) obj).close();
                break;
            case 1:
                ((aj2) obj).close();
                ((b47) this).z = true;
                break;
            default:
                ((b47) this).z = true;
                break;
        }
    }

    public final String d0(int i) {
        switch (this.A) {
            case 0:
                return ((a47) this.B).d0(i);
            case 1:
                e();
                v05.b0(21, "no row");
                throw null;
            default:
                e();
                v05.b0(21, "no row");
                throw null;
        }
    }

    public final int getColumnCount() {
        switch (this.A) {
            case 0:
                return ((a47) this.B).getColumnCount();
            case 1:
                e();
                return 0;
            default:
                e();
                return 0;
        }
    }

    public final String getColumnName(int i) {
        switch (this.A) {
            case 0:
                return ((a47) this.B).getColumnName(i);
            case 1:
                e();
                v05.b0(21, "no row");
                throw null;
            default:
                e();
                v05.b0(21, "no row");
                throw null;
        }
    }

    public final double getDouble(int i) {
        switch (this.A) {
            case 0:
                return ((a47) this.B).getDouble(i);
            case 1:
                e();
                v05.b0(21, "no row");
                throw null;
            default:
                e();
                v05.b0(21, "no row");
                throw null;
        }
    }

    public final long getLong(int i) {
        switch (this.A) {
            case 0:
                return ((a47) this.B).getLong(i);
            case 1:
                e();
                v05.b0(21, "no row");
                throw null;
            default:
                e();
                v05.b0(21, "no row");
                throw null;
        }
    }

    public final void h(int i, long j) {
        int i2 = this.A;
        Object obj = this.B;
        switch (i2) {
            case 0:
                ((a47) obj).h(i, j);
                return;
            case 1:
                e();
                ((aj2) obj).h(i, j);
                return;
            default:
                e();
                v05.b0(25, "column index out of range");
                throw null;
        }
    }

    public final boolean isNull(int i) {
        switch (this.A) {
            case 0:
                return ((a47) this.B).isNull(i);
            case 1:
                e();
                v05.b0(21, "no row");
                throw null;
            default:
                e();
                v05.b0(21, "no row");
                throw null;
        }
    }

    public final void k(int i) {
        int i2 = this.A;
        Object obj = this.B;
        switch (i2) {
            case 0:
                ((a47) obj).k(i);
                return;
            case 1:
                e();
                ((aj2) obj).k(i);
                return;
            default:
                e();
                v05.b0(25, "column index out of range");
                throw null;
        }
    }

    public void reset() {
        switch (this.A) {
            case 0:
                ((a47) this.B).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f */
    public final boolean v0() throws IllegalAccessException, InvocationTargetException {
        int i = this.A;
        ti2 ti2Var = ((b47) this).x;
        Object obj = this.B;
        switch (i) {
            case 0:
                a47 a47Var = (a47) obj;
                boolean zV0 = a47Var.v0();
                if (a47Var.d0(0).equalsIgnoreCase("wal")) {
                    ti2Var.x.enableWriteAheadLogging();
                } else {
                    ti2Var.x.disableWriteAheadLogging();
                }
                return zV0;
            case 1:
                e();
                ((aj2) obj).y.execute();
                return false;
            default:
                int iOrdinal = ((y37) obj).ordinal();
                if (iOrdinal == 0) {
                    ti2Var.J();
                    ti2Var.q();
                } else if (iOrdinal == 1) {
                    ti2Var.q();
                } else if (iOrdinal == 2) {
                    ti2Var.e();
                } else if (iOrdinal == 3) {
                    ti2Var.i();
                } else if (iOrdinal == 4) {
                    SQLiteDatabase sQLiteDatabase = ti2Var.x;
                    Lazy lazy = ti2.B;
                    if (((Method) lazy.getValue()) != null) {
                        Lazy lazy2 = ti2.A;
                        if (((Method) lazy2.getValue()) != null) {
                            Method method = (Method) lazy.getValue();
                            method.getClass();
                            Method method2 = (Method) lazy2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                a66.m("Required value was null.");
                            }
                        } else {
                            ti2Var.e();
                        }
                    } else {
                        ti2Var.e();
                    }
                } else {
                    c82.b();
                }
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z37(ti2 ti2Var, String str, a47 a47Var) {
        super(ti2Var, str);
        ti2Var.getClass();
        str.getClass();
        this.B = a47Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z37(ti2 ti2Var, String str, y37 y37Var) {
        super(ti2Var, str);
        ti2Var.getClass();
        str.getClass();
        this.B = y37Var;
    }
}
