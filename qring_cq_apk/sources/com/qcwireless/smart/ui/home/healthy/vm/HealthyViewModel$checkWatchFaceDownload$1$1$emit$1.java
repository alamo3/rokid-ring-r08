package com.qcwireless.smart.ui.home.healthy.vm;

import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1", f = "HealthyViewModel.kt", i = {0, 0}, l = {1801, 1802}, m = "emit", n = {"this", "version"}, s = {"L$0", "I$0"})
public final class HealthyViewModel$checkWatchFaceDownload$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HealthyViewModel.C09261.C02901<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HealthyViewModel$checkWatchFaceDownload$1$1$emit$1(HealthyViewModel.C09261.C02901<? super T> c02901, Continuation<? super HealthyViewModel$checkWatchFaceDownload$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c02901;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1 for r1v1 'this'  kotlin.coroutines.Continuation
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r2) {
        /*
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r2 = r2.emit(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
