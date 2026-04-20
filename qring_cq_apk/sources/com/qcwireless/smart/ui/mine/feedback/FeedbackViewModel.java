package com.qcwireless.smart.ui.mine.feedback;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.request.user.FeedbackRequest;
import com.qcwireless.smart.ui.base.bean.response.mine.feedback.FeedbackResp;
import com.qcwireless.smart.ui.base.repository.entity.FeedbackEntity;
import com.qcwireless.smart.ui.base.repository.mine.FeedbackRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel;
import com.qcwireless.smart.ui.mine.feedback.bean.FeedbackImageBean;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020'0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/mine/FeedbackRepository;", "feedbackRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/mine/FeedbackRepository;)V", "", "queryAll", "()V", "", "language", "downloadListFromServer", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/base/bean/request/user/FeedbackRequest;", "params", "", "Ljava/io/File;", "files", "submitFeedback", "(Lcom/qcwireless/smart/ui/base/bean/request/user/FeedbackRequest;Ljava/util/List;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/mine/FeedbackRepository;", "Lcom/qcwireless/smart/ui/base/repository/entity/FeedbackEntity;", "b", "Ljava/util/List;", "getFeaturesList", "()Ljava/util/List;", "featuresList", "c", "getFirmwareList", "firmwareList", "d", "getHardwareList", "hardwareList", "Lcom/qcwireless/smart/ui/mine/feedback/bean/FeedbackImageBean;", "e", "getImageList", "imageList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel$FeedBackUI;", "f", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "FeedBackUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FeedbackViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FeedbackRepository feedbackRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List featuresList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List firmwareList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List hardwareList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List imageList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel$FeedBackUI;", "", "", "success", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel$FeedBackUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSuccess", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class FeedBackUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean success;

        public FeedBackUI(boolean z) {
            this.success = z;
        }

        public static /* synthetic */ FeedBackUI copy$default(FeedBackUI feedBackUI, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = feedBackUI.success;
            }
            return feedBackUI.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final FeedBackUI copy(boolean success) {
            return new FeedBackUI(success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeedBackUI) && this.success == ((FeedBackUI) other).success;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            boolean z = this.success;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "FeedBackUI(success=" + this.success + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$downloadListFromServer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$downloadListFromServer$1", f = "FeedbackViewModel.kt", i = {0}, l = {59, 59}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $language;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$language = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FeedbackViewModel.this.new AnonymousClass1(this.$language, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                FeedbackRepository feedbackRepository = FeedbackViewModel.this.feedbackRepository;
                String str = this.$language;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = feedbackRepository.downFeedbackFromServer(str, this);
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
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final FeedbackViewModel feedbackViewModel = FeedbackViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel.downloadListFromServer.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<List<FeedbackResp>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull final NetState<List<FeedbackResp>> netState, @NotNull Continuation<? super Unit> continuation) {
                    XLog.i(netState);
                    CoroutineScope coroutineScope2 = coroutineScope;
                    final FeedbackViewModel feedbackViewModel2 = feedbackViewModel;
                    ThreadExtKt.ktxRunOnBgSingle(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel.downloadListFromServer.1.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                            invoke2(coroutineScope3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CoroutineScope ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            try {
                                if (netState.getRetCode() == 0) {
                                    List<FeedbackResp> listIsSuccess = netState.isSuccess();
                                    if (listIsSuccess != null) {
                                        FeedbackViewModel feedbackViewModel3 = feedbackViewModel2;
                                        for (FeedbackResp feedbackResp : listIsSuccess) {
                                            feedbackViewModel3.feedbackRepository.saveEntity(new FeedbackEntity(feedbackResp.getTypeId(), feedbackResp.getFeedbackId(), feedbackResp.getContent()));
                                        }
                                    }
                                    feedbackViewModel2.queryAll();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$queryAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$queryAll$1", f = "FeedbackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFeedbackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackViewModel.kt\ncom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel$queryAll$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1863#2,2:92\n*S KotlinDebug\n*F\n+ 1 FeedbackViewModel.kt\ncom/qcwireless/smart/ui/mine/feedback/FeedbackViewModel$queryAll$1\n*L\n39#1:92,2\n*E\n"})
    public static final class C10531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10531(Continuation<? super C10531> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FeedbackViewModel.this.new C10531(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FeedbackRepository feedbackRepository = FeedbackViewModel.this.feedbackRepository;
            FeedbackViewModel feedbackViewModel = FeedbackViewModel.this;
            List<FeedbackEntity> listQueryAllFeedbackList = feedbackRepository.queryAllFeedbackList();
            if (listQueryAllFeedbackList != null) {
                for (FeedbackEntity feedbackEntity : listQueryAllFeedbackList) {
                    int typeId = feedbackEntity.getTypeId();
                    if (typeId == 1) {
                        feedbackViewModel.getFeaturesList().add(feedbackEntity);
                    } else if (typeId == 2) {
                        feedbackViewModel.getFirmwareList().add(feedbackEntity);
                    } else if (typeId == 3) {
                        feedbackViewModel.getHardwareList().add(feedbackEntity);
                    }
                }
            }
            feedbackViewModel._uiState.postValue(new FeedBackUI(true));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10531) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$submitFeedback$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$submitFeedback$1", f = "FeedbackViewModel.kt", i = {}, l = {81, 81}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<File> $files;
        final /* synthetic */ FeedbackRequest $params;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10541(FeedbackRequest feedbackRequest, List<File> list, Continuation<? super C10541> continuation) {
            super(2, continuation);
            this.$params = feedbackRequest;
            this.$files = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return FeedbackViewModel.this.new C10541(this.$params, this.$files, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final FeedbackViewModel feedbackViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeedbackRepository feedbackRepository = FeedbackViewModel.this.feedbackRepository;
                FeedbackRequest feedbackRequest = this.$params;
                List<File> list = this.$files;
                FeedbackViewModel feedbackViewModel2 = FeedbackViewModel.this;
                this.L$0 = feedbackViewModel2;
                this.label = 1;
                obj = feedbackRepository.upFeedbackImages(feedbackRequest, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                feedbackViewModel = feedbackViewModel2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                feedbackViewModel = (FeedbackViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.feedback.FeedbackViewModel$submitFeedback$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<Integer>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation) {
                    feedbackViewModel._uiState.postValue(new FeedbackViewModel.FeedBackUI(netState.getRetCode() == 0));
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10541) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public FeedbackViewModel(@NotNull FeedbackRepository feedbackRepository) {
        Intrinsics.checkNotNullParameter(feedbackRepository, "feedbackRepository");
        this.feedbackRepository = feedbackRepository;
        this.featuresList = new ArrayList();
        this.firmwareList = new ArrayList();
        this.hardwareList = new ArrayList();
        this.imageList = new ArrayList();
        this._uiState = new MutableLiveData();
    }

    public final void downloadListFromServer(@NotNull String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(language, null), 3, null);
    }

    @NotNull
    public final List<FeedbackEntity> getFeaturesList() {
        return this.featuresList;
    }

    @NotNull
    public final List<FeedbackEntity> getFirmwareList() {
        return this.firmwareList;
    }

    @NotNull
    public final List<FeedbackEntity> getHardwareList() {
        return this.hardwareList;
    }

    @NotNull
    public final List<FeedbackImageBean> getImageList() {
        return this.imageList;
    }

    @NotNull
    public final LiveData<FeedBackUI> getUiState() {
        return this._uiState;
    }

    public final void queryAll() {
        this.featuresList.clear();
        this.firmwareList.clear();
        this.hardwareList.clear();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10531(null), 3, null);
    }

    public final void submitFeedback(@NotNull FeedbackRequest params, @NotNull List<File> files) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(files, "files");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10541(params, files, null), 3, null);
    }
}
