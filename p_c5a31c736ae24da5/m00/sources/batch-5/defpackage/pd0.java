package defpackage;

import com.google.android.material.carousel.CarouselLayoutManager;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pd0 extends w50 {
    public final /* synthetic */ CarouselLayoutManager A;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd0(CarouselLayoutManager carouselLayoutManager, int i) {
        super(1, 1);
        this.z = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.A = carouselLayoutManager;
                super(0, 1);
                break;
            default:
                this.A = carouselLayoutManager;
                break;
        }
    }

    public final int k() {
        int i = this.z;
        CarouselLayoutManager carouselLayoutManager = this.A;
        switch (i) {
            case 0:
                return ((cx5) carouselLayoutManager).o;
            default:
                return ((cx5) carouselLayoutManager).o - carouselLayoutManager.D();
        }
    }

    public final int l() {
        switch (this.z) {
            case 0:
                return this.A.E();
            default:
                return 0;
        }
    }

    public final int m() {
        int i = this.z;
        CarouselLayoutManager carouselLayoutManager = this.A;
        switch (i) {
            case 0:
                return ((cx5) carouselLayoutManager).n - carouselLayoutManager.F();
            default:
                return ((cx5) carouselLayoutManager).n;
        }
    }

    public final int n() {
        switch (this.z) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.A;
                if (carouselLayoutManager.E0()) {
                    return ((cx5) carouselLayoutManager).n;
                }
                return 0;
        }
    }

    public final int o() {
        switch (this.z) {
            case 0:
                return 0;
            default:
                return this.A.G();
        }
    }
}
