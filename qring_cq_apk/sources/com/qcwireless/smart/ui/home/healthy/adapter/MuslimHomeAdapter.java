package com.qcwireless.smart.ui.home.healthy.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.base.ext.NumberExt;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.view.QMuslimHomeBarChart;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimItem;
import com.qcwireless.smart.ui.home.healthy.bean.LastMuslimV2Item;
import com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem;
import com.qcwireless.smart.ui.home.healthy.bean.MeasureBean;
import com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b\u0016\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00105\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020#0:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/adapter/MuslimHomeAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "holder", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastQiblaDirectionItem;", "item", "", "updateQiblaDirectionView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastQiblaDirectionItem;)V", "updateQiblaDirectionViewPayload", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;", "updateMuslimView", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimItem;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimV2Item;", "updateMuslimV2ViewPayloads", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/home/healthy/bean/LastMuslimV2Item;)V", "updateMuslimV2View", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/chad/library/adapter/base/entity/MultiItemEntity;)V", "", "number", "", "refresh", "updateMuslimCount", "(IZ)V", "", "", "payloads", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/chad/library/adapter/base/entity/MultiItemEntity;Ljava/util/List;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/healthy/bean/MeasureBean;", "b", "Landroidx/lifecycle/MutableLiveData;", "_clickType", "c", "Z", "muslimUpdate", "d", "I", "muslimCount", "e", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "muslimViewHolder", "f", "getCurrentMuslimTimeOffsetTime", "()I", "setCurrentMuslimTimeOffsetTime", "(I)V", "currentMuslimTimeOffsetTime", "Lkotlinx/coroutines/CoroutineScope;", "g", "Lkotlinx/coroutines/CoroutineScope;", "muslimV2Scope", "Landroidx/lifecycle/LiveData;", "getClickType", "()Landroidx/lifecycle/LiveData;", "clickType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MuslimHomeAdapter extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _clickType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean muslimUpdate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int muslimCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public BaseViewHolder muslimViewHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int currentMuslimTimeOffsetTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final CoroutineScope muslimV2Scope;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter$updateMuslimV2View$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter$updateMuslimV2View$1", f = "MuslimHomeAdapter.kt", i = {0}, l = {241}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextView $date;
        final /* synthetic */ TextView $homeMuslimTime;
        final /* synthetic */ TextView $homeMuslimValue;
        final /* synthetic */ TextView $tvMuslim;
        final /* synthetic */ TextView $tvMuslimTime;
        final /* synthetic */ TextView $tvMuslimTimeCount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tvMuslimTime = textView;
            this.$tvMuslim = textView2;
            this.$date = textView3;
            this.$tvMuslimTimeCount = textView4;
            this.$homeMuslimValue = textView5;
            this.$homeMuslimTime = textView6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tvMuslimTime, this.$tvMuslim, this.$date, this.$tvMuslimTimeCount, this.$homeMuslimValue, this.$homeMuslimTime, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new MuslimHomeAdapter$updateMuslimV2View$1$allTimes$1(null), 3, null);
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final List list = (List) obj;
            if (!list.isEmpty()) {
                final TextView textView = this.$tvMuslimTime;
                final TextView textView2 = this.$tvMuslim;
                final TextView textView3 = this.$date;
                final TextView textView4 = this.$tvMuslimTimeCount;
                final TextView textView5 = this.$homeMuslimValue;
                final TextView textView6 = this.$homeMuslimTime;
                ThreadExtKt.ktxRunOnUi(coroutineScope, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter.updateMuslimV2View.1.1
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
                    public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        Calendar calendar = Calendar.getInstance();
                        int i2 = calendar.get(11);
                        int i3 = calendar.get(12);
                        int i4 = calendar.get(13);
                        int i5 = (i2 * 60) + i3;
                        Iterator<WorshipTimeEntity> it = list.iterator();
                        int i6 = -1;
                        while (it.hasNext()) {
                            i6++;
                            if (i5 < it.next().getWorshipTime()) {
                                break;
                            }
                        }
                        if (i6 != -1) {
                            if (i6 >= list.size()) {
                                i6 = 0;
                            }
                            List listListOf = CollectionsKt.listOf((Object[]) new String[]{GlobalKt.getString(R.string.qc_muslim_worship_1), GlobalKt.getString(R.string.qc_muslim_worship_2), GlobalKt.getString(R.string.qc_muslim_worship_3), GlobalKt.getString(R.string.qc_muslim_worship_4), GlobalKt.getString(R.string.qc_muslim_worship_5), GlobalKt.getString(R.string.qc_muslim_worship_6)});
                            WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) CollectionsKt.getOrNull(list, i6);
                            if (worshipTimeEntity != null) {
                                int offsetTime = worshipTimeEntity.getOffsetTime() - 100;
                                int worshipTime = (worshipTimeEntity.getWorshipTime() + offsetTime) / 60;
                                int worshipTime2 = (worshipTimeEntity.getWorshipTime() + offsetTime) % 60;
                                TextView textView7 = textView;
                                NumberExt numberExt = NumberExt.a;
                                textView7.setText(numberExt.toTwoDigits(worshipTime) + ":" + numberExt.toTwoDigits(worshipTime2));
                                textView2.setText((CharSequence) CollectionsKt.getOrNull(listListOf, i6));
                                textView3.setText(new DateUtil().getY_M_D());
                                int worshipTime3 = ((worshipTimeEntity.getWorshipTime() + offsetTime) * 60) - ((i5 * 60) + i4);
                                boolean z = worshipTime3 > 0;
                                int iAbs = Math.abs(worshipTime3);
                                int i7 = iAbs / 3600;
                                int i8 = iAbs - (i7 * 3600);
                                int i9 = i8 / 60;
                                int i10 = i8 - (i9 * 60);
                                if (z) {
                                    textView4.setText("-" + numberExt.toTwoDigits(i7) + ":" + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i10));
                                } else {
                                    textView4.setText(Marker.ANY_NON_NULL_MARKER + numberExt.toTwoDigits(i7) + ":" + numberExt.toTwoDigits(i9) + ":" + numberExt.toTwoDigits(i10));
                                }
                            }
                            int i11 = i6 + 1;
                            int i12 = i11 < list.size() ? i11 : 0;
                            WorshipTimeEntity worshipTimeEntity2 = list.get(i12);
                            int worshipTime4 = worshipTimeEntity2.getWorshipTime() / 60;
                            int worshipTime5 = worshipTimeEntity2.getWorshipTime() % 60;
                            textView5.setText((CharSequence) listListOf.get(i12));
                            TextView textView8 = textView6;
                            NumberExt numberExt2 = NumberExt.a;
                            textView8.setText(numberExt2.toTwoDigits(worshipTime4) + ":" + numberExt2.toTwoDigits(worshipTime5));
                        }
                    }
                });
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter$updateMuslimView$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter$updateMuslimView$1", f = "MuslimHomeAdapter.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ QMuslimHomeBarChart $chartView;
        final /* synthetic */ TextView $count;
        final /* synthetic */ TextView $date;
        final /* synthetic */ LastMuslimItem $item;
        final /* synthetic */ ConstraintLayout $noData;
        final /* synthetic */ ConstraintLayout $showView;
        final /* synthetic */ TextView $time;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MuslimHomeAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09251(LastMuslimItem lastMuslimItem, QMuslimHomeBarChart qMuslimHomeBarChart, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView3, MuslimHomeAdapter muslimHomeAdapter, Continuation<? super C09251> continuation) {
            super(2, continuation);
            this.$item = lastMuslimItem;
            this.$chartView = qMuslimHomeBarChart;
            this.$date = textView;
            this.$count = textView2;
            this.$noData = constraintLayout;
            this.$showView = constraintLayout2;
            this.$time = textView3;
            this.this$0 = muslimHomeAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09251 c09251 = new C09251(this.$item, this.$chartView, this.$date, this.$count, this.$noData, this.$showView, this.$time, this.this$0, continuation);
            c09251.L$0 = obj;
            return c09251;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Flow<LastMuslimItem> flowQueryLastPressure = this.$item.queryLastPressure();
                final QMuslimHomeBarChart qMuslimHomeBarChart = this.$chartView;
                final TextView textView = this.$date;
                final TextView textView2 = this.$count;
                final ConstraintLayout constraintLayout = this.$noData;
                final ConstraintLayout constraintLayout2 = this.$showView;
                final TextView textView3 = this.$time;
                final MuslimHomeAdapter muslimHomeAdapter = this.this$0;
                FlowCollector<? super LastMuslimItem> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter.updateMuslimView.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LastMuslimItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull final LastMuslimItem lastMuslimItem, @NotNull Continuation<? super Unit> continuation) {
                        if (lastMuslimItem.getValue() == 0) {
                            qMuslimHomeBarChart.setData(new ArrayList());
                            CoroutineScope coroutineScope2 = coroutineScope;
                            final TextView textView4 = textView;
                            final TextView textView5 = textView2;
                            final ConstraintLayout constraintLayout3 = constraintLayout;
                            final ConstraintLayout constraintLayout4 = constraintLayout2;
                            final TextView textView6 = textView3;
                            ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter.updateMuslimView.1.1.1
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
                                public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    textView4.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil()));
                                    textView5.setText("--");
                                    ViewKt.visible(constraintLayout3);
                                    ViewKt.gone(constraintLayout4);
                                    textView6.setText("");
                                }
                            });
                        } else {
                            qMuslimHomeBarChart.setData(lastMuslimItem.getData());
                            CoroutineScope coroutineScope3 = coroutineScope;
                            final ConstraintLayout constraintLayout5 = constraintLayout;
                            final ConstraintLayout constraintLayout6 = constraintLayout2;
                            final TextView textView7 = textView;
                            final MuslimHomeAdapter muslimHomeAdapter2 = muslimHomeAdapter;
                            final TextView textView8 = textView2;
                            final TextView textView9 = textView3;
                            ThreadExtKt.ktxRunOnUi(coroutineScope3, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter.updateMuslimView.1.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope4) {
                                    invoke2(coroutineScope4);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ViewKt.gone(constraintLayout5);
                                    ViewKt.visible(constraintLayout6);
                                    textView7.setText(lastMuslimItem.getDateStr());
                                    if (!muslimHomeAdapter2.muslimUpdate || muslimHomeAdapter2.muslimCount <= lastMuslimItem.getTotal()) {
                                        textView8.setText(String.valueOf(lastMuslimItem.getTotal()));
                                    }
                                    textView9.setText(lastMuslimItem.getTimeStr());
                                }
                            });
                        }
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (flowQueryLastPressure.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09251) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuslimHomeAdapter(@NotNull Context context) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this._clickType = new MutableLiveData();
        addItemType(14, R.layout.recycleview_item_muslim);
        addItemType(20, R.layout.recycleview_item_muslim_v2);
        addItemType(18, R.layout.recycleview_item_qibla_direction);
        this.currentMuslimTimeOffsetTime = -1;
        this.muslimV2Scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateMuslimV2View(BaseViewHolder holder, LastMuslimV2Item item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        TextView textView2 = (TextView) holder.getView(R.id.tv_muslim);
        TextView textView3 = (TextView) holder.getView(R.id.tv_muslim_time);
        TextView textView4 = (TextView) holder.getView(R.id.tv_muslim_time_count);
        TextView textView5 = (TextView) holder.getView(R.id.home_muslim_value);
        TextView textView6 = (TextView) holder.getView(R.id.home_muslim_time);
        JobKt__JobKt.cancelChildren$default(this.muslimV2Scope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(this.muslimV2Scope, null, null, new AnonymousClass1(textView3, textView2, textView, textView4, textView5, textView6, null), 3, null);
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateMuslimV2ViewPayloads(BaseViewHolder holder, LastMuslimV2Item item) {
        TextView textView = (TextView) holder.getView(R.id.tv_muslim_time_count);
        int i = this.currentMuslimTimeOffsetTime;
        if (i == -1) {
            return;
        }
        boolean z = i > 0;
        int iAbs = Math.abs(i);
        int i2 = iAbs / 3600;
        int i3 = iAbs - (i2 * 3600);
        int i4 = i3 / 60;
        int i5 = i3 - (i4 * 60);
        if (z) {
            NumberExt numberExt = NumberExt.a;
            textView.setText("-" + numberExt.toTwoDigits(i2) + ":" + numberExt.toTwoDigits(i4) + ":" + numberExt.toTwoDigits(i5));
            return;
        }
        NumberExt numberExt2 = NumberExt.a;
        textView.setText(Marker.ANY_NON_NULL_MARKER + numberExt2.toTwoDigits(i2) + ":" + numberExt2.toTwoDigits(i4) + ":" + numberExt2.toTwoDigits(i5));
    }

    private final void updateMuslimView(BaseViewHolder holder, LastMuslimItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        QMuslimHomeBarChart qMuslimHomeBarChart = (QMuslimHomeBarChart) holder.getView(R.id.home_muslim_view);
        TextView textView2 = (TextView) holder.getView(R.id.home_ecg_value);
        TextView textView3 = (TextView) holder.getView(R.id.home_ecg_time);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09251(item, qMuslimHomeBarChart, textView, textView2, (ConstraintLayout) holder.getView(R.id.ecg_no_data_layout), (ConstraintLayout) holder.getView(R.id.ecg_layout_show), textView3, this, null), 3, null);
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateQiblaDirectionView(BaseViewHolder holder, LastQiblaDirectionItem item) {
        TextView textView = (TextView) holder.getView(R.id.home_heart_date);
        TextView textView2 = (TextView) holder.getView(R.id.tv_phone_angle);
        TextView textView3 = (TextView) holder.getView(R.id.tv_qibla_angle);
        ImageView imageView = (ImageView) holder.getView(R.id.iv_arrow_out);
        ImageView imageView2 = (ImageView) holder.getView(R.id.iv_qibla_arrow);
        textView.setText(new DateUtil().getY_M_D());
        UserConfig.Companion companion = UserConfig.INSTANCE;
        textView2.setText(((int) companion.getInstance().getLastPhoneAngle()) + "°");
        textView3.setText(MuslimUtilKt.formatToTwoDecimalPlaces(companion.getInstance().getLastQiblaAngle()) + "°");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.r = companion.getInstance().getLastQiblaAngle();
        imageView.setLayoutParams(layoutParams2);
        imageView.setRotation(companion.getInstance().getLastQiblaAngle());
        imageView2.setRotation(companion.getInstance().getLastQiblaAngle());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateQiblaDirectionViewPayload(com.chad.library.adapter.base.viewholder.BaseViewHolder r7, com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem r8) {
        /*
            r6 = this;
            int r0 = com.qcwireless.smart.R.id.tv_phone_angle
            android.view.View r0 = r7.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            int r1 = com.qcwireless.smart.R.id.tv_qibla_angle
            android.view.View r1 = r7.getView(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            int r2 = com.qcwireless.smart.R.id.iv_arrow_out
            android.view.View r2 = r7.getView(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            int r3 = com.qcwireless.smart.R.id.iv_qibla_arrow
            android.view.View r7 = r7.getView(r3)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            float r3 = r8.getNormalizedAzimuth()
            int r3 = (int) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "°"
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r0.setText(r4)
            float r0 = r8.getQiblaAngle()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L70
            com.qcwireless.smart.base.pref.UserConfig$Companion r0 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
            com.qcwireless.smart.base.pref.UserConfig r5 = r0.getInstance()
            float r5 = r5.getLastQiblaAngle()
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L51
            goto L70
        L51:
            com.qcwireless.smart.base.pref.UserConfig r0 = r0.getInstance()
            float r0 = r0.getLastQiblaAngle()
            java.lang.String r0 = com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt.formatToTwoDecimalPlaces(r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            r1.setText(r0)
            goto L8a
        L70:
            float r0 = r8.getQiblaAngle()
            java.lang.String r0 = com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt.formatToTwoDecimalPlaces(r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = r4.toString()
            r1.setText(r0)
        L8a:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r0
            float r1 = r8.getQiblaAngle()
            r0.r = r1
            r2.setLayoutParams(r0)
            float r0 = r8.getQiblaAngle()
            r2.setRotation(r0)
            float r8 = r8.getQiblaAngle()
            r7.setRotation(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.adapter.MuslimHomeAdapter.updateQiblaDirectionViewPayload(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.qcwireless.smart.ui.home.healthy.bean.LastQiblaDirectionItem):void");
    }

    @NotNull
    public final LiveData<MeasureBean> getClickType() {
        return this._clickType;
    }

    public final int getCurrentMuslimTimeOffsetTime() {
        return this.currentMuslimTimeOffsetTime;
    }

    public final void setCurrentMuslimTimeOffsetTime(int i) {
        this.currentMuslimTimeOffsetTime = i;
    }

    public final void updateMuslimCount(int number, boolean refresh) {
        try {
            this.muslimUpdate = refresh;
            this.muslimCount = number;
            BaseViewHolder baseViewHolder = this.muslimViewHolder;
            BaseViewHolder baseViewHolder2 = null;
            if (baseViewHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder = null;
            }
            TextView textView = (TextView) baseViewHolder.getView(R.id.home_ecg_value);
            BaseViewHolder baseViewHolder3 = this.muslimViewHolder;
            if (baseViewHolder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder3 = null;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder3.getView(R.id.ecg_layout_show);
            BaseViewHolder baseViewHolder4 = this.muslimViewHolder;
            if (baseViewHolder4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
                baseViewHolder4 = null;
            }
            ConstraintLayout constraintLayout2 = (ConstraintLayout) baseViewHolder4.getView(R.id.ecg_no_data_layout);
            BaseViewHolder baseViewHolder5 = this.muslimViewHolder;
            if (baseViewHolder5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muslimViewHolder");
            } else {
                baseViewHolder2 = baseViewHolder5;
            }
            ((TextView) baseViewHolder2.getView(R.id.home_heart_date)).setText(new DateUtil().getY_M_D());
            ViewKt.visible(constraintLayout);
            ViewKt.gone(constraintLayout2);
            textView.setText(String.valueOf(number));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Object obj, List list) {
        convert(baseViewHolder, (MultiItemEntity) obj, (List<? extends Object>) list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull MultiItemEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemType = item.getItemType();
        if (itemType == 14) {
            this.muslimViewHolder = holder;
            updateMuslimView(holder, (LastMuslimItem) item);
        } else if (itemType == 18) {
            updateQiblaDirectionView(holder, (LastQiblaDirectionItem) item);
        } else {
            if (itemType != 20) {
                return;
            }
            updateMuslimV2View(holder, (LastMuslimV2Item) item);
        }
    }

    public void convert(@NotNull BaseViewHolder holder, @NotNull MultiItemEntity item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains("muslimV2Time")) {
            if (item instanceof LastMuslimV2Item) {
                updateMuslimV2ViewPayloads(holder, (LastMuslimV2Item) item);
            }
        } else if (payloads.contains("muslimAngle") && (item instanceof LastQiblaDirectionItem)) {
            updateQiblaDirectionViewPayload(holder, (LastQiblaDirectionItem) item);
        }
    }
}
