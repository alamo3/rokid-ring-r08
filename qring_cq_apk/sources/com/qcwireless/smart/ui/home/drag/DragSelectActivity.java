package com.qcwireless.smart.ui.home.drag;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityDragSelectBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.home.drag.helper.DragRecyclerViewAdapter;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import com.qcwireless.smart.ui.home.drag.helper.MyItemTouchHelperCallback;
import com.qcwireless.smart.ui.home.drag.helper.OnStartDragListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010)\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00110%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/home/drag/DragSelectActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "Lcom/qcwireless/smart/ui/home/drag/helper/OnStartDragListener;", "<init>", "()V", "", "refreshSupportUi", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "onStartDrag", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;", "list", "onEndDrag", "(Ljava/util/List;)V", "onDestroy", "Landroidx/recyclerview/widget/ItemTouchHelper;", "a", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "b", "Ljava/util/List;", "mList", "Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter;", "c", "Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter;", "adapter", "Lcom/qcwireless/smart/databinding/ActivityDragSelectBinding;", "d", "Lcom/qcwireless/smart/databinding/ActivityDragSelectBinding;", "binding", "", "", "e", "Ljava/util/Map;", "map", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragSelectActivity.kt\ncom/qcwireless/smart/ui/home/drag/DragSelectActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n1863#2,2:245\n*S KotlinDebug\n*F\n+ 1 DragSelectActivity.kt\ncom/qcwireless/smart/ui/home/drag/DragSelectActivity\n*L\n230#1:245,2\n*E\n"})
public final class DragSelectActivity extends BaseActivity implements OnStartDragListener {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List mList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DragRecyclerViewAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ActivityDragSelectBinding binding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Map map;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/drag/DragSelectActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) DragSelectActivity.class));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.drag.DragSelectActivity$refreshSupportUi$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.drag.DragSelectActivity$refreshSupportUi$1", f = "DragSelectActivity.kt", i = {}, l = {82, 83}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DragSelectActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSupport(deviceAddressNoClear, this);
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
            final DragSelectActivity dragSelectActivity = DragSelectActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.drag.DragSelectActivity.refreshSupportUi.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                    ItemEntity itemEntity;
                    ItemEntity itemEntity2;
                    if (map != null) {
                        dragSelectActivity.map = map;
                        dragSelectActivity.mList.clear();
                        UserConfig.Companion companion = UserConfig.INSTANCE;
                        if (companion.getInstance().getDeviceName().length() == 0) {
                            new ArrayList().clear();
                            List list = dragSelectActivity.mList;
                            QCApplication.Companion companion2 = QCApplication.INSTANCE;
                            list.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_6666066), true, -1, false, 8, null));
                            dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_84), true, 1, false, 8, null));
                            dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_85), true, 2, false, 8, null));
                            dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_83), true, 8, false, 8, null));
                            if (companion.getInstance().getDeviceSupportMuslim()) {
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_801024), true, 14, false, 8, null));
                            }
                            if (companion.getInstance().getSupportWorship()) {
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_muslim_6), true, 18, false, 8, null));
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_muslim_1), true, 20, false, 8, null));
                            }
                            if (companion.getInstance().getSupportLoverSpace()) {
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.friends_text_1), true, 17, false, 8, null));
                            }
                            if (companion.getInstance().getSupportFriends()) {
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.friends_text_2), true, 19, false, 8, null));
                            }
                            if (map.get(Boxing.boxInt(11)) != null) {
                                dragSelectActivity.mList.add(new ItemEntity(companion2.getCONTEXT().getString(R.string.qc_text_94), true, 11, false, 8, null));
                            }
                        } else {
                            dragSelectActivity.mList.addAll(CollectionsKt.toList(map.values()));
                            ItemEntity itemEntity3 = map.get(Boxing.boxInt(11));
                            if (itemEntity3 != null && !itemEntity3.getShowOrNot()) {
                                dragSelectActivity.mList.remove(itemEntity3);
                            }
                            if (companion.getInstance().getRescueServices() && !LanguageUtil.isSimplifiedChinese() && (itemEntity2 = map.get(Boxing.boxInt(16))) != null) {
                                dragSelectActivity.mList.remove(itemEntity2);
                            }
                            if (companion.getInstance().getNoSingleTemperature() && (itemEntity = map.get(Boxing.boxInt(13))) != null) {
                                dragSelectActivity.mList.remove(itemEntity);
                            }
                        }
                        if (dragSelectActivity.adapter != null) {
                            DragRecyclerViewAdapter dragRecyclerViewAdapter = dragSelectActivity.adapter;
                            if (dragRecyclerViewAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                dragRecyclerViewAdapter = null;
                            }
                            dragRecyclerViewAdapter.notifyDataSetChanged();
                        }
                    }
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    private final void refreshSupportUi() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDragSelectBinding activityDragSelectBindingInflate = ActivityDragSelectBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDragSelectBindingInflate, "inflate(...)");
        this.binding = activityDragSelectBindingInflate;
        if (activityDragSelectBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDragSelectBindingInflate = null;
        }
        ConstraintLayout root = activityDragSelectBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map map = this.map;
        Map<Integer, ItemEntity> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map = null;
        }
        map.clear();
        for (ItemEntity itemEntity : this.mList) {
            Map map3 = this.map;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("map");
                map3 = null;
            }
            map3.put(Integer.valueOf(itemEntity.getModelType()), itemEntity);
        }
        DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
        Map<Integer, ItemEntity> map4 = this.map;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map2 = map4;
        }
        getInstance.saveDragSelectDeviceSupport(map2);
    }

    @Override // com.qcwireless.smart.ui.home.drag.helper.OnStartDragListener
    public void onEndDrag(@NotNull List<ItemEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.qcwireless.smart.ui.home.drag.helper.OnStartDragListener
    public void onStartDrag(@Nullable RecyclerView.ViewHolder viewHolder) {
        ItemTouchHelper itemTouchHelper = this.mItemTouchHelper;
        Intrinsics.checkNotNull(itemTouchHelper);
        Intrinsics.checkNotNull(viewHolder);
        itemTouchHelper.startDrag(viewHolder);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        refreshSupportUi();
        this.adapter = new DragRecyclerViewAdapter(this.mList, this);
        ActivityDragSelectBinding activityDragSelectBinding = this.binding;
        ActivityDragSelectBinding activityDragSelectBinding2 = null;
        if (activityDragSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDragSelectBinding = null;
        }
        activityDragSelectBinding.c.h.setText(getString(R.string.qc_text_6));
        activityDragSelectBinding.b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        RecyclerView recyclerView = activityDragSelectBinding.b;
        DragRecyclerViewAdapter dragRecyclerViewAdapter = this.adapter;
        if (dragRecyclerViewAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dragRecyclerViewAdapter = null;
        }
        recyclerView.setAdapter(dragRecyclerViewAdapter);
        DragRecyclerViewAdapter dragRecyclerViewAdapter2 = this.adapter;
        if (dragRecyclerViewAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dragRecyclerViewAdapter2 = null;
        }
        dragRecyclerViewAdapter2.setOnClickSwitchListener(new DragRecyclerViewAdapter.OnClickSwitchListener() { // from class: com.qcwireless.smart.ui.home.drag.DragSelectActivity.setupViews.2
            @Override // com.qcwireless.smart.ui.home.drag.helper.DragRecyclerViewAdapter.OnClickSwitchListener
            public void onClick(int position, boolean isChecked) {
                ItemEntity itemEntity = (ItemEntity) DragSelectActivity.this.mList.get(position);
                itemEntity.setChecked(isChecked);
                DragSelectActivity.this.mList.set(position, itemEntity);
                Map map = DragSelectActivity.this.map;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("map");
                    map = null;
                }
                map.clear();
                List<ItemEntity> list = DragSelectActivity.this.mList;
                DragSelectActivity dragSelectActivity = DragSelectActivity.this;
                for (ItemEntity itemEntity2 : list) {
                    Map map2 = dragSelectActivity.map;
                    if (map2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("map");
                        map2 = null;
                    }
                    map2.put(Integer.valueOf(itemEntity2.getModelType()), itemEntity2);
                }
                DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
                Map map3 = DragSelectActivity.this.map;
                if (map3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("map");
                    map3 = null;
                }
                DeviceSupportRepository.saveDeviceSupport$default(getInstance, map3, null, 2, null);
            }
        });
        DragRecyclerViewAdapter dragRecyclerViewAdapter3 = this.adapter;
        if (dragRecyclerViewAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dragRecyclerViewAdapter3 = null;
        }
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new MyItemTouchHelperCallback(dragRecyclerViewAdapter3));
        this.mItemTouchHelper = itemTouchHelper;
        Intrinsics.checkNotNull(itemTouchHelper);
        ActivityDragSelectBinding activityDragSelectBinding3 = this.binding;
        if (activityDragSelectBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDragSelectBinding2 = activityDragSelectBinding3;
        }
        itemTouchHelper.attachToRecyclerView(activityDragSelectBinding2.b);
    }
}
