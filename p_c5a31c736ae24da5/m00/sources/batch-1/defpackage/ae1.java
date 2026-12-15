package defpackage;

import android.os.Build;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ae1 extends rs1 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae1(e66 e66Var) {
        super(e66Var);
        this.e = 1;
        e66Var.getClass();
    }

    public final String b() {
        switch (this.e) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    @Override // defpackage.rs1
    public final void e(aj2 aj2Var, Object obj) throws Throwable {
        int i;
        int i2;
        byte[] byteArray;
        int i3 = 3;
        switch (this.e) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                wd1 wd1Var = (wd1) obj;
                aj2Var.u(1, wd1Var.a);
                String str = wd1Var.b;
                if (str == null) {
                    aj2Var.k(2);
                    return;
                } else {
                    aj2Var.u(2, str);
                    return;
                }
            case 1:
                aa5 aa5Var = (aa5) obj;
                aj2Var.u(1, aa5Var.a);
                aj2Var.h(2, aa5Var.b.longValue());
                return;
            case 2:
                q57 q57Var = (q57) obj;
                String str2 = q57Var.a;
                if (str2 == null) {
                    aj2Var.k(1);
                } else {
                    aj2Var.u(1, str2);
                }
                aj2Var.h(2, q57Var.b);
                aj2Var.h(3, q57Var.c);
                return;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                r58 r58Var = (r58) obj;
                String str3 = r58Var.a;
                if (str3 == null) {
                    aj2Var.k(1);
                } else {
                    aj2Var.u(1, str3);
                }
                aj2Var.u(2, r58Var.b);
                return;
            case 4:
                obj.getClass();
                throw new ClassCastException();
            case 5:
                y58 y58Var = (y58) obj;
                String str4 = y58Var.a;
                if (str4 == null) {
                    aj2Var.k(1);
                } else {
                    aj2Var.u(1, str4);
                }
                aj2Var.h(2, qs5.P(y58Var.b));
                String str5 = y58Var.c;
                if (str5 == null) {
                    aj2Var.k(3);
                } else {
                    aj2Var.u(3, str5);
                }
                String str6 = y58Var.d;
                if (str6 == null) {
                    aj2Var.k(4);
                } else {
                    aj2Var.u(4, str6);
                }
                byte[] bArrB = a21.b(y58Var.e);
                if (bArrB == null) {
                    aj2Var.k(5);
                } else {
                    aj2Var.X(bArrB, 5);
                }
                byte[] bArrB2 = a21.b(y58Var.f);
                if (bArrB2 == null) {
                    aj2Var.k(6);
                } else {
                    aj2Var.X(bArrB2, 6);
                }
                aj2Var.h(7, y58Var.g);
                aj2Var.h(8, y58Var.h);
                aj2Var.h(9, y58Var.i);
                aj2Var.h(10, y58Var.k);
                int i4 = y58Var.l;
                if (i4 == 0) {
                    throw null;
                }
                int iY = bv0.y(i4);
                if (iY == 0) {
                    i = 0;
                } else {
                    if (iY != 1) {
                        c82.b();
                        return;
                    }
                    i = 1;
                }
                aj2Var.h(11, i);
                aj2Var.h(12, y58Var.m);
                aj2Var.h(13, y58Var.n);
                aj2Var.h(14, y58Var.o);
                aj2Var.h(15, y58Var.p);
                aj2Var.h(16, y58Var.q ? 1L : 0L);
                int i5 = y58Var.r;
                if (i5 == 0) {
                    throw null;
                }
                int iY2 = bv0.y(i5);
                if (iY2 == 0) {
                    i2 = 0;
                } else {
                    if (iY2 != 1) {
                        c82.b();
                        return;
                    }
                    i2 = 1;
                }
                aj2Var.h(17, i2);
                aj2Var.h(18, y58Var.s);
                aj2Var.h(19, y58Var.t);
                aj2Var.h(20, y58Var.u);
                aj2Var.h(21, y58Var.v);
                aj2Var.h(22, y58Var.w);
                rr0 rr0Var = y58Var.j;
                if (rr0Var == null) {
                    aj2Var.k(23);
                    aj2Var.k(24);
                    aj2Var.k(25);
                    aj2Var.k(26);
                    aj2Var.k(27);
                    aj2Var.k(28);
                    aj2Var.k(29);
                    aj2Var.k(30);
                    return;
                }
                int i6 = rr0Var.a;
                if (i6 == 0) {
                    throw null;
                }
                int iY3 = bv0.y(i6);
                if (iY3 == 0) {
                    i3 = 0;
                } else if (iY3 == 1) {
                    i3 = 1;
                } else if (iY3 == 2) {
                    i3 = 2;
                } else if (iY3 != 3) {
                    if (iY3 == 4) {
                        i3 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                            throw new IllegalArgumentException("Could not convert " + pa3.t(i6) + " to int");
                        }
                        i3 = 5;
                    }
                }
                aj2Var.h(23, i3);
                aj2Var.h(24, rr0Var.b ? 1L : 0L);
                aj2Var.h(25, rr0Var.c ? 1L : 0L);
                aj2Var.h(26, rr0Var.d ? 1L : 0L);
                aj2Var.h(27, rr0Var.e ? 1L : 0L);
                aj2Var.h(28, rr0Var.f);
                aj2Var.h(29, rr0Var.g);
                Set<qr0> set = rr0Var.h;
                set.getClass();
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (qr0 qr0Var : set) {
                                objectOutputStream.writeUTF(qr0Var.a.toString());
                                objectOutputStream.writeBoolean(qr0Var.b);
                            }
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            qj8.f(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                aj2Var.X(byteArray, 30);
                return;
            default:
                c68 c68Var = (c68) obj;
                String str7 = c68Var.a;
                if (str7 == null) {
                    aj2Var.k(1);
                } else {
                    aj2Var.u(1, str7);
                }
                aj2Var.u(2, c68Var.b);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ae1(e66 e66Var, boolean z, int i) {
        super(e66Var);
        this.e = i;
    }
}
