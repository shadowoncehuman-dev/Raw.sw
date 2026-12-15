package defpackage;

import android.graphics.drawable.Drawable;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pw6 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ qw6 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public pw6(qw6 qw6Var, int i) {
        this.b = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Boolean bool = Boolean.FALSE;
                this.c = qw6Var;
                super(bool);
                break;
            case 2:
                Boolean bool2 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool2);
                break;
            case 3:
                Boolean bool3 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool3);
                break;
            case 4:
                Boolean bool4 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool4);
                break;
            case 5:
            case 7:
            case 8:
            case 9:
            case 11:
            default:
                Boolean bool5 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool5);
                break;
            case 6:
                Boolean bool6 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool6);
                break;
            case 10:
                this.c = qw6Var;
                super(tx6.x);
                break;
            case 12:
                this.c = qw6Var;
                super("");
                break;
            case 13:
                Boolean bool7 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool7);
                break;
            case 14:
                Boolean bool8 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool8);
                break;
            case 15:
                Boolean bool9 = Boolean.FALSE;
                this.c = qw6Var;
                super(bool9);
                break;
        }
    }

    public final void a(wj3 wj3Var, Object obj, Object obj2) {
        int i = this.b;
        qw6 qw6Var = this.c;
        wj3Var.getClass();
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(16);
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(16);
                }
                break;
            case 2:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(16);
                }
                break;
            case 3:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(16);
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(16);
                }
                break;
            case 5:
                if (!t73.d((fx6) obj, (fx6) obj2)) {
                    qw6Var.m(32);
                }
                break;
            case 6:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(32);
                }
                break;
            case 7:
                if (((xw6) obj) != ((xw6) obj2)) {
                    qw6Var.m(2);
                }
                break;
            case 8:
                if (((xw6) obj) != ((xw6) obj2)) {
                    qw6Var.m(2);
                }
                break;
            case 9:
                if (((xw6) obj) != ((xw6) obj2)) {
                    qw6Var.m(2);
                }
                break;
            case 10:
                if (((tx6) obj) != ((tx6) obj2)) {
                    qw6Var.m(1);
                }
                break;
            case 11:
                if (((xw6) obj) != ((xw6) obj2)) {
                    qw6Var.m(2);
                }
                break;
            case 12:
                if (!t73.d((String) obj, (String) obj2)) {
                    qw6Var.m(4);
                }
                break;
            case 13:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(1);
                }
                break;
            case 14:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(1);
                }
                break;
            case 15:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue()) {
                    qw6Var.m(8);
                }
                break;
            case 16:
                if (!t73.d((Integer) obj, (Integer) obj2)) {
                    qw6Var.m(8);
                }
                break;
            case 17:
                if (!t73.d((Integer) obj, (Integer) obj2)) {
                    qw6Var.m(8);
                }
                break;
            case 18:
                if (!t73.d((Integer) obj, (Integer) obj2)) {
                    qw6Var.m(8);
                }
                break;
            default:
                if (((Drawable) obj) != ((Drawable) obj2)) {
                    qw6Var.m(8);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw6(qw6 qw6Var, int i, boolean z) {
        super(null);
        this.b = i;
        this.c = qw6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw6(fx6 fx6Var, qw6 qw6Var) {
        super(fx6Var);
        this.b = 5;
        this.c = qw6Var;
    }
}
