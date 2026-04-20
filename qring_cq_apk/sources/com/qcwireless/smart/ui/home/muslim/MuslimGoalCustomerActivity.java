package com.qcwireless.smart.ui.home.muslim;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimTargetReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimTargetRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MuslinEditDialog;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimGoalCustomerActivity;
import com.qcwireless.smart.ui.home.muslim.adapter.CustomerPraiseAdapter;
import com.qcwireless.smart.ui.home.muslim.bean.MuslimCalcModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimGoalCustomerActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "iniView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setCustomDialog", "readCmdMore", "Lkotlin/Function0;", "saveAction", "saveMuslimGoalCustomerToCmd", "(Lkotlin/jvm/functions/Function0;)V", "", "position", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "needRefreshCheck", "deleteAction", "deleteMuslimGoalCustomerToCmd", "(ILkotlin/jvm/functions/Function1;)V", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "addMore", "refresh", "(Ljava/util/List;Z)V", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/adapter/CustomerPraiseAdapter;", "b", "Lcom/qcwireless/smart/ui/home/muslim/adapter/CustomerPraiseAdapter;", "mAdapter", "c", "I", "currentCheckIndex", "d", "mMax", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimGoalCustomerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimGoalCustomerActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalCustomerActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n*L\n1#1,315:1\n1872#2,3:316\n1872#2,3:319\n1872#2,3:322\n1863#2,2:325\n1863#2,2:327\n1872#2,3:329\n1872#2,3:383\n1872#2,3:437\n16#3,9:332\n25#3,2:342\n86#3,38:344\n27#3:382\n16#3,9:386\n25#3,2:396\n86#3,38:398\n27#3:436\n1#4:341\n1#4:395\n28#5:440\n*S KotlinDebug\n*F\n+ 1 MuslimGoalCustomerActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalCustomerActivity\n*L\n239#1:316,3\n258#1:319,3\n276#1:322,3\n298#1:325,2\n302#1:327,2\n308#1:329,3\n59#1:383,3\n107#1:437,3\n44#1:332,9\n44#1:342,2\n44#1:344,38\n44#1:382\n72#1:386,9\n72#1:396,2\n72#1:398,38\n72#1:436\n44#1:341\n72#1:395\n154#1:440\n*E\n"})
public final class MuslimGoalCustomerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CustomerPraiseAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int currentCheckIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mMax = 10;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void deleteMuslimGoalCustomerToCmd$default(MuslimGoalCustomerActivity muslimGoalCustomerActivity, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        muslimGoalCustomerActivity.deleteMuslimGoalCustomerToCmd(i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteMuslimGoalCustomerToCmd$lambda$14(MuslimGoalCustomerActivity this$0, Function1 function1, Ref.BooleanRef needRefreshCheck, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(needRefreshCheck, "$needRefreshCheck");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(needRefreshCheck.element));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteMuslimGoalCustomerToCmd$lambda$16(MuslimGoalCustomerActivity this$0, Function1 function1, Ref.BooleanRef needRefreshCheck, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(needRefreshCheck, "$needRefreshCheck");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(needRefreshCheck.element));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteMuslimGoalCustomerToCmd$lambda$18(MuslimGoalCustomerActivity this$0, Function1 function1, Ref.BooleanRef needRefreshCheck, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(needRefreshCheck, "$needRefreshCheck");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(needRefreshCheck.element));
        }
    }

    private final void iniView() {
        CustomerPraiseAdapter customerPraiseAdapter;
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        ViewKt.visible(activityCommonListBinding.g.f);
        activityCommonListBinding.g.f.setImageResource(R.mipmap.ic_muslim_goal_list);
        activityCommonListBinding.g.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimGoalCustomerActivity.iniView$lambda$7$lambda$0(this.a, view);
            }
        });
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_61));
        ViewKt.visible(activityCommonListBinding.b);
        activityCommonListBinding.h.setText(getString(R.string.qc_muslim_70));
        activityCommonListBinding.h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        activityCommonListBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimGoalCustomerActivity.iniView$lambda$7$lambda$2(this.a, view);
            }
        });
        this.mAdapter = new CustomerPraiseAdapter();
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        CustomerPraiseAdapter customerPraiseAdapter2 = this.mAdapter;
        if (customerPraiseAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter2 = null;
        }
        recyclerView.setAdapter(customerPraiseAdapter2);
        View viewInflate = View.inflate(this, R.layout.muslim_goal_top_view, null);
        ((ImageView) viewInflate.findViewById(R.id.iv_add_muslim_custom_goal)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimGoalCustomerActivity.iniView$lambda$7$lambda$3(this.a, view);
            }
        });
        CustomerPraiseAdapter customerPraiseAdapter3 = this.mAdapter;
        if (customerPraiseAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        } else {
            customerPraiseAdapter = customerPraiseAdapter3;
        }
        Intrinsics.checkNotNull(viewInflate);
        BaseQuickAdapter.addHeaderView$default(customerPraiseAdapter, viewInflate, 0, 0, 6, null);
        CustomerPraiseAdapter customerPraiseAdapter4 = this.mAdapter;
        if (customerPraiseAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter4 = null;
        }
        customerPraiseAdapter4.addChildClickViewIds(R.id.iv_delete);
        CustomerPraiseAdapter customerPraiseAdapter5 = this.mAdapter;
        if (customerPraiseAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter5 = null;
        }
        customerPraiseAdapter5.addChildClickViewIds(R.id.cls_item);
        CustomerPraiseAdapter customerPraiseAdapter6 = this.mAdapter;
        if (customerPraiseAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter6 = null;
        }
        customerPraiseAdapter6.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.realsil.sdk.bbpro.s6.f0
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MuslimGoalCustomerActivity.iniView$lambda$7$lambda$5(this.a, baseQuickAdapter, view, i);
            }
        });
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(true, 0, 0, (ArrayList<Integer>) null), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.g0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalCustomerActivity.iniView$lambda$7$lambda$6(this.a, (MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$7$lambda$0(MuslimGoalCustomerActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) CustomerPraiseHistoryActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$7$lambda$2(MuslimGoalCustomerActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        CustomerPraiseAdapter customerPraiseAdapter = this$0.mAdapter;
        if (customerPraiseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        }
        MuslimCalcModel item = customerPraiseAdapter.getItem(this$0.currentCheckIndex);
        CustomerPraiseAdapter customerPraiseAdapter2 = this$0.mAdapter;
        if (customerPraiseAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter2 = null;
        }
        int i = 0;
        int i2 = -1;
        for (Object obj : customerPraiseAdapter2.getData()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((MuslimCalcModel) obj).getIsSelect()) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 == -1) {
            String string2 = this$0.getString(R.string.qc_muslim_83);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            return;
        }
        this$0.currentCheckIndex = i2;
        Integer intOrNull = StringsKt.toIntOrNull(item.getTitle());
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{new Pair("temp_target_num", Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0)), new Pair("temp_target_index", Integer.valueOf(this$0.currentCheckIndex))});
        ArrayList<Pair> arrayList = new ArrayList();
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        Intent intent = new Intent(this$0, (Class<?>) CustomerGoalStartActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$7$lambda$3(MuslimGoalCustomerActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CustomerPraiseAdapter customerPraiseAdapter = this$0.mAdapter;
        if (customerPraiseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        }
        if (customerPraiseAdapter.getData().size() != this$0.mMax) {
            this$0.setCustomDialog();
            return;
        }
        String string = this$0.getString(R.string.qc_muslim_71);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$7$lambda$5(final MuslimGoalCustomerActivity this$0, BaseQuickAdapter adapter, View view, final int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != R.id.cls_item) {
            if (id == R.id.iv_delete) {
                if (i < 0 || i >= 3) {
                    this$0.deleteMuslimGoalCustomerToCmd(i, new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimGoalCustomerActivity$iniView$1$4$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.a;
                        }

                        public final void invoke(boolean z) {
                            CustomerPraiseAdapter customerPraiseAdapter = this.this$0.mAdapter;
                            if (customerPraiseAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                customerPraiseAdapter = null;
                            }
                            customerPraiseAdapter.removeAt(i);
                        }
                    });
                    return;
                }
                String string = this$0.getString(R.string.qc_muslim_84);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            return;
        }
        this$0.currentCheckIndex = i;
        CustomerPraiseAdapter customerPraiseAdapter = this$0.mAdapter;
        if (customerPraiseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        }
        int i2 = 0;
        for (Object obj : customerPraiseAdapter.getData()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((MuslimCalcModel) obj).setSelect(i == i2);
            i2 = i3;
        }
        CustomerPraiseAdapter customerPraiseAdapter2 = this$0.mAdapter;
        if (customerPraiseAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter2 = null;
        }
        CustomerPraiseAdapter customerPraiseAdapter3 = this$0.mAdapter;
        if (customerPraiseAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter3 = null;
        }
        customerPraiseAdapter2.setList(customerPraiseAdapter3.getData());
        saveMuslimGoalCustomerToCmd$default(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$7$lambda$6(MuslimGoalCustomerActivity this$0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        this$0.currentCheckIndex = muslimTargetRsp.getCustomerPriseIndex();
        List<Integer> customerPriseList = muslimTargetRsp.getCustomerPriseList();
        Intrinsics.checkNotNullExpressionValue(customerPriseList, "getCustomerPriseList(...)");
        this$0.refresh(customerPriseList, false);
        if (muslimTargetRsp.getCustomerPriseCount() > 5) {
            this$0.readCmdMore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readCmdMore$lambda$9(MuslimGoalCustomerActivity this$0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        List<Integer> customerPriseList = muslimTargetRsp.getCustomerPriseList();
        Intrinsics.checkNotNullExpressionValue(customerPriseList, "getCustomerPriseList(...)");
        this$0.refresh(customerPriseList, true);
    }

    public static /* synthetic */ void refresh$default(MuslimGoalCustomerActivity muslimGoalCustomerActivity, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        muslimGoalCustomerActivity.refresh(list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveMuslimGoalCustomerToCmd$default(MuslimGoalCustomerActivity muslimGoalCustomerActivity, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        muslimGoalCustomerActivity.saveMuslimGoalCustomerToCmd(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveMuslimGoalCustomerToCmd$lambda$10(MuslimGoalCustomerActivity this$0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveMuslimGoalCustomerToCmd$lambda$11(MuslimGoalCustomerActivity this$0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveMuslimGoalCustomerToCmd$lambda$12(MuslimGoalCustomerActivity this$0, Function0 function0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismissLoadingDialog();
        XLog.i(new Gson().toJson(muslimTargetRsp));
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomDialog$lambda$8(MuslimGoalCustomerActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0 || str.length() > 6) {
            String string = this$0.getString(R.string.ring_text_mine_26);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (TextUtils.isDigitsOnly(str)) {
            int i = Integer.parseInt(str);
            if (1 > i || i >= 65001) {
                String string2 = this$0.getString(R.string.ring_text_mine_26);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
            } else {
                CustomerPraiseAdapter customerPraiseAdapter = this$0.mAdapter;
                if (customerPraiseAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    customerPraiseAdapter = null;
                }
                customerPraiseAdapter.addData(new MuslimCalcModel(String.valueOf(i), null, false, 6, null));
                saveMuslimGoalCustomerToCmd$default(this$0, null, 1, null);
            }
        }
    }

    public final void deleteMuslimGoalCustomerToCmd(int position, @Nullable final Function1<? super Boolean, Unit> deleteAction) {
        showLoadingDialog();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z = position == this.currentCheckIndex;
        booleanRef.element = z;
        if (z) {
            this.currentCheckIndex = 0;
        }
        ArrayList arrayList = new ArrayList();
        CustomerPraiseAdapter customerPraiseAdapter = this.mAdapter;
        CustomerPraiseAdapter customerPraiseAdapter2 = null;
        if (customerPraiseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        }
        if (customerPraiseAdapter.getData().size() <= 5) {
            CustomerPraiseAdapter customerPraiseAdapter3 = this.mAdapter;
            if (customerPraiseAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                customerPraiseAdapter3 = null;
            }
            int i = 0;
            for (Object obj : customerPraiseAdapter3.getData()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MuslimCalcModel muslimCalcModel = (MuslimCalcModel) obj;
                if (i == position) {
                    arrayList.add(0);
                } else {
                    Integer intOrNull = StringsKt.toIntOrNull(muslimCalcModel.getTitle());
                    arrayList.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
                }
                i = i2;
            }
            CommandHandle commandHandle = CommandHandle.getInstance();
            CustomerPraiseAdapter customerPraiseAdapter4 = this.mAdapter;
            if (customerPraiseAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                customerPraiseAdapter2 = customerPraiseAdapter4;
            }
            commandHandle.executeReqCmd(new MuslimTargetReq(false, customerPraiseAdapter2.getData().size(), this.currentCheckIndex, (ArrayList<Integer>) arrayList), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.k0
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimGoalCustomerActivity.deleteMuslimGoalCustomerToCmd$lambda$14(this.a, deleteAction, booleanRef, (MuslimTargetRsp) baseRspCmd);
                }
            });
            return;
        }
        if (position > 4) {
            CustomerPraiseAdapter customerPraiseAdapter5 = this.mAdapter;
            if (customerPraiseAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                customerPraiseAdapter5 = null;
            }
            List<MuslimCalcModel> data = customerPraiseAdapter5.getData();
            CustomerPraiseAdapter customerPraiseAdapter6 = this.mAdapter;
            if (customerPraiseAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                customerPraiseAdapter2 = customerPraiseAdapter6;
            }
            int i3 = 0;
            for (Object obj2 : data.subList(5, customerPraiseAdapter2.getData().size())) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MuslimCalcModel muslimCalcModel2 = (MuslimCalcModel) obj2;
                if (i3 == position - 5) {
                    arrayList.add(0);
                } else {
                    Integer intOrNull2 = StringsKt.toIntOrNull(muslimCalcModel2.getTitle());
                    arrayList.add(Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 0));
                }
                i3 = i4;
            }
            CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(false, (ArrayList<Integer>) arrayList), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.l0
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimGoalCustomerActivity.deleteMuslimGoalCustomerToCmd$lambda$16(this.a, deleteAction, booleanRef, (MuslimTargetRsp) baseRspCmd);
                }
            });
            return;
        }
        CustomerPraiseAdapter customerPraiseAdapter7 = this.mAdapter;
        if (customerPraiseAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter7 = null;
        }
        int i5 = 0;
        for (Object obj3 : customerPraiseAdapter7.getData().subList(0, 5)) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MuslimCalcModel muslimCalcModel3 = (MuslimCalcModel) obj3;
            if (i5 == position) {
                arrayList.add(0);
            } else {
                Integer intOrNull3 = StringsKt.toIntOrNull(muslimCalcModel3.getTitle());
                arrayList.add(Integer.valueOf(intOrNull3 != null ? intOrNull3.intValue() : 0));
            }
            i5 = i6;
        }
        CommandHandle commandHandle2 = CommandHandle.getInstance();
        CustomerPraiseAdapter customerPraiseAdapter8 = this.mAdapter;
        if (customerPraiseAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            customerPraiseAdapter2 = customerPraiseAdapter8;
        }
        commandHandle2.executeReqCmd(new MuslimTargetReq(false, customerPraiseAdapter2.getData().size(), this.currentCheckIndex, (ArrayList<Integer>) arrayList), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.m0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalCustomerActivity.deleteMuslimGoalCustomerToCmd$lambda$18(this.a, deleteAction, booleanRef, (MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCommonListBinding activityCommonListBindingInflate = ActivityCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCommonListBindingInflate, "inflate(...)");
        this.binding = activityCommonListBindingInflate;
        if (activityCommonListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBindingInflate = null;
        }
        ConstraintLayout root = activityCommonListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        iniView();
    }

    public final void readCmdMore() {
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(true, (ArrayList<Integer>) null), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.d0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalCustomerActivity.readCmdMore$lambda$9(this.a, (MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    public final void refresh(@NotNull List<Integer> data, boolean addMore) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        CustomerPraiseAdapter customerPraiseAdapter = null;
        if (addMore) {
            CustomerPraiseAdapter customerPraiseAdapter2 = this.mAdapter;
            if (customerPraiseAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                customerPraiseAdapter2 = null;
            }
            Iterator<T> it = customerPraiseAdapter2.getData().iterator();
            while (it.hasNext()) {
                arrayList.add((MuslimCalcModel) it.next());
            }
        }
        Iterator<T> it2 = data.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            if (iIntValue > 0) {
                arrayList.add(new MuslimCalcModel(String.valueOf(iIntValue), null, false, 6, null));
            }
        }
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((MuslimCalcModel) obj).setSelect(i == this.currentCheckIndex);
            i = i2;
        }
        CustomerPraiseAdapter customerPraiseAdapter3 = this.mAdapter;
        if (customerPraiseAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            customerPraiseAdapter = customerPraiseAdapter3;
        }
        customerPraiseAdapter.setList(arrayList);
    }

    public final void saveMuslimGoalCustomerToCmd(@Nullable final Function0<Unit> saveAction) {
        showLoadingDialog();
        CustomerPraiseAdapter customerPraiseAdapter = this.mAdapter;
        CustomerPraiseAdapter customerPraiseAdapter2 = null;
        if (customerPraiseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter = null;
        }
        if (customerPraiseAdapter.getData().size() <= 5) {
            ArrayList arrayList = new ArrayList();
            CustomerPraiseAdapter customerPraiseAdapter3 = this.mAdapter;
            if (customerPraiseAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                customerPraiseAdapter3 = null;
            }
            Iterator<MuslimCalcModel> it = customerPraiseAdapter3.getData().iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(it.next().getTitle());
                arrayList.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
            }
            CommandHandle commandHandle = CommandHandle.getInstance();
            CustomerPraiseAdapter customerPraiseAdapter4 = this.mAdapter;
            if (customerPraiseAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                customerPraiseAdapter2 = customerPraiseAdapter4;
            }
            commandHandle.executeReqCmd(new MuslimTargetReq(false, customerPraiseAdapter2.getData().size(), this.currentCheckIndex, (ArrayList<Integer>) arrayList), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.h0
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimGoalCustomerActivity.saveMuslimGoalCustomerToCmd$lambda$10(this.a, (MuslimTargetRsp) baseRspCmd);
                }
            });
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        CustomerPraiseAdapter customerPraiseAdapter5 = this.mAdapter;
        if (customerPraiseAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter5 = null;
        }
        Iterator<MuslimCalcModel> it2 = customerPraiseAdapter5.getData().subList(0, 5).iterator();
        while (it2.hasNext()) {
            Integer intOrNull2 = StringsKt.toIntOrNull(it2.next().getTitle());
            arrayList2.add(Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : 0));
        }
        CommandHandle commandHandle2 = CommandHandle.getInstance();
        CustomerPraiseAdapter customerPraiseAdapter6 = this.mAdapter;
        if (customerPraiseAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter6 = null;
        }
        commandHandle2.executeReqCmd(new MuslimTargetReq(false, customerPraiseAdapter6.getData().size(), this.currentCheckIndex, (ArrayList<Integer>) arrayList2), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.i0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalCustomerActivity.saveMuslimGoalCustomerToCmd$lambda$11(this.a, (MuslimTargetRsp) baseRspCmd);
            }
        });
        ArrayList arrayList3 = new ArrayList();
        CustomerPraiseAdapter customerPraiseAdapter7 = this.mAdapter;
        if (customerPraiseAdapter7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            customerPraiseAdapter7 = null;
        }
        List<MuslimCalcModel> data = customerPraiseAdapter7.getData();
        CustomerPraiseAdapter customerPraiseAdapter8 = this.mAdapter;
        if (customerPraiseAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            customerPraiseAdapter2 = customerPraiseAdapter8;
        }
        Iterator<MuslimCalcModel> it3 = data.subList(5, customerPraiseAdapter2.getData().size()).iterator();
        while (it3.hasNext()) {
            Integer intOrNull3 = StringsKt.toIntOrNull(it3.next().getTitle());
            arrayList3.add(Integer.valueOf(intOrNull3 != null ? intOrNull3.intValue() : 0));
        }
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(false, (ArrayList<Integer>) arrayList3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.j0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalCustomerActivity.saveMuslimGoalCustomerToCmd$lambda$12(this.a, saveAction, (MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    public final void setCustomDialog() {
        MuslinEditDialog muslinEditDialog = new MuslinEditDialog(this);
        muslinEditDialog.setOnTextConfirmListener(new MuslinEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.s6.n0
            @Override // com.qcwireless.smart.base.dialog.MuslinEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                MuslimGoalCustomerActivity.setCustomDialog$lambda$8(this.a, str);
            }
        });
        muslinEditDialog.show();
    }
}
