package com.qcwireless.smart.ui.mine.chat;

import com.elvishew.xlog.XLog;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.ws.WebsocketRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.chat.ChatSettingActivity$showCleanDialog$2$1", f = "ChatSettingActivity.kt", i = {}, l = {63, 63}, m = "invokeSuspend", n = {}, s = {})
public final class ChatSettingActivity$showCleanDialog$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChatSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatSettingActivity$showCleanDialog$2$1(ChatSettingActivity chatSettingActivity, Continuation<? super ChatSettingActivity$showCleanDialog$2$1> continuation) {
        super(2, continuation);
        this.this$0 = chatSettingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChatSettingActivity$showCleanDialog$2$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WebsocketRepository getInstance = WebsocketRepository.INSTANCE.getGetInstance();
            this.label = 1;
            obj = getInstance.getDeleteMessage(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.a;
            }
            ResultKt.throwOnFailure(obj);
        }
        final ChatSettingActivity chatSettingActivity = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.chat.ChatSettingActivity$showCleanDialog$2$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                XLog.i(netState);
                ChatSettingActivity chatSettingActivity2 = chatSettingActivity;
                chatSettingActivity2.setResult(chatSettingActivity2.type);
                chatSettingActivity.dismissLoadingDialog();
                return Unit.a;
            }
        };
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ChatSettingActivity$showCleanDialog$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
