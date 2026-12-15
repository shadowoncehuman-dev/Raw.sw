package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class to0 extends tt0 {
    public Bitmap A;
    public /* synthetic */ Object B;
    public final /* synthetic */ sw C;
    public int D;
    public Uri x;
    public File y;
    public ContentResolver z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to0(sw swVar, tt0 tt0Var) {
        super(tt0Var);
        this.C = swVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.c(null, null, null, this);
    }
}
