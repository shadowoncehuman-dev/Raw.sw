package defpackage;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.a;
import expo.modules.notifications.service.NotificationsService;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i80 implements p21 {
    public final /* synthetic */ int a;

    public /* synthetic */ i80(int i) {
        this.a = i;
    }

    @Override // defpackage.p21
    public final q21 a(Object obj) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new z98(7, (ByteBuffer) obj);
            case NotificationsService.ERROR_CODE /* 1 */:
                return new z98(12, obj);
            default:
                return new a((ParcelFileDescriptor) obj);
        }
    }

    @Override // defpackage.p21
    public final Class b() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ByteBuffer.class;
            case NotificationsService.ERROR_CODE /* 1 */:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }
}
