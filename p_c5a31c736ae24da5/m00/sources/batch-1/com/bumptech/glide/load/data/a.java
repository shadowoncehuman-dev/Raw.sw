package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import defpackage.q21;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements q21 {
    public final ParcelFileDescriptorRewinder$InternalRewinder x;

    public a(ParcelFileDescriptor parcelFileDescriptor) {
        this.x = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    public final ParcelFileDescriptor a() {
        return this.x.rewind();
    }

    @Override // defpackage.q21
    public final Object d() {
        return this.x.rewind();
    }

    @Override // defpackage.q21
    public final void c() {
    }
}
