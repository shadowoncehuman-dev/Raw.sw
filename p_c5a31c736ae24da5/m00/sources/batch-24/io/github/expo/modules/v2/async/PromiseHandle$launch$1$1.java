package io.github.expo.modules.v2.async;

import defpackage.i47;
import defpackage.nv0;
import defpackage.rt0;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lnv0;", "", "<anonymous>", "(Lnv0;)V"}, k = BinaryTag.LONG, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN})
@y41(c = "io.github.expo.modules.v2.async.PromiseHandle$launch$1$1", f = "PromiseHandle.kt", l = {61}, m = "invokeSuspend")
public final class PromiseHandle$launch$1$1 extends i47 implements Function2 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ boolean $buffered;
    final /* synthetic */ TypeDescriptor $type;
    Object L$0;
    int label;
    final /* synthetic */ PromiseHandle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromiseHandle$launch$1$1(PromiseHandle promiseHandle, Function1 function1, TypeDescriptor typeDescriptor, boolean z, rt0<? super PromiseHandle$launch$1$1> rt0Var) {
        super(2, rt0Var);
        this.this$0 = promiseHandle;
        this.$block = function1;
        this.$type = typeDescriptor;
        this.$buffered = z;
    }

    @Override // defpackage.bx
    public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
        return new PromiseHandle$launch$1$1(this.this$0, this.$block, this.$type, this.$buffered, rt0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(nv0 nv0Var, rt0<? super Unit> rt0Var) {
        return ((PromiseHandle$launch$1$1) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.bx
    public final Object invokeSuspend(Object obj) {
        PromiseHandle promiseHandle;
        int i = this.label;
        try {
            if (i == 0) {
                tn2.C(obj);
                promiseHandle = this.this$0;
                Function1 function1 = this.$block;
                this.L$0 = promiseHandle;
                this.label = 1;
                obj = function1.invoke(this);
                ov0 ov0Var = ov0.x;
                if (obj == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                promiseHandle = (PromiseHandle) this.L$0;
                tn2.C(obj);
            }
            promiseHandle.resolve(obj, this.$type, this.$buffered);
        } catch (CancellationException e) {
            this.this$0.reject(e);
            throw e;
        } catch (Throwable th) {
            this.this$0.reject(th);
        }
        return Unit.INSTANCE;
    }
}
