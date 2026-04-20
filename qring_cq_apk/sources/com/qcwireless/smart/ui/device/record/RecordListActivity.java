package com.qcwireless.smart.ui.device.record;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.entity.RecordEntity;
import com.oudmon.ble.base.communication.file.IRecordCallback;
import com.oudmon.ble.base.communication.file.RecordHandle;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRecordListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.record.RecordListActivity;
import com.qcwireless.smart.ui.device.record.adapter.RecordListAdapter;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/device/record/RecordListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityRecordListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRecordListBinding;", "binding", "", "Lcom/oudmon/ble/base/communication/entity/RecordEntity;", "b", "Ljava/util/List;", "getDeviceRecordList", "()Ljava/util/List;", "setDeviceRecordList", "(Ljava/util/List;)V", "deviceRecordList", "Lcom/qcwireless/smart/ui/device/record/adapter/RecordListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/record/adapter/RecordListAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordListActivity.kt\ncom/qcwireless/smart/ui/device/record/RecordListActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n16#2,9:120\n25#2,2:130\n86#2,38:132\n27#2:170\n1#3:129\n*S KotlinDebug\n*F\n+ 1 RecordListActivity.kt\ncom/qcwireless/smart/ui/device/record/RecordListActivity\n*L\n94#1:120,9\n94#1:130,2\n94#1:132,38\n94#1:170\n94#1:129\n*E\n"})
public final class RecordListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRecordListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List deviceRecordList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public RecordListAdapter adapter;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(RecordListActivity this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        SyncStatus.Companion companion = SyncStatus.INSTANCE;
        if (companion.getGetInstance().getSync() || companion.getGetInstance().getSyncSportPlus()) {
            String string = this$0.getString(R.string.qc_text_236);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        RecordEntity recordEntity = (RecordEntity) this$0.deviceRecordList.get(i);
        XLog.i(recordEntity);
        Bundle bundle = new Bundle();
        bundle.putString("fileName", recordEntity.getFileName());
        bundle.putInt("size", recordEntity.getLength());
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) PlayFileActivity.class);
        intent.setFlags(1);
        intent.putExtras(bundle);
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

    @NotNull
    public final List<RecordEntity> getDeviceRecordList() {
        return this.deviceRecordList;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRecordListBinding activityRecordListBindingInflate = ActivityRecordListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRecordListBindingInflate, "inflate(...)");
        this.binding = activityRecordListBindingInflate;
        if (activityRecordListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecordListBindingInflate = null;
        }
        ConstraintLayout root = activityRecordListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BleOperateManager.getInstance().isConnected()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    public final void setDeviceRecordList(@NotNull List<RecordEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deviceRecordList = list;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        RecordListAdapter recordListAdapter = new RecordListAdapter(this, this.deviceRecordList);
        this.adapter = recordListAdapter;
        recordListAdapter.setSelectMode(EasyAdapter.SelectMode.SINGLE_SELECT);
        ActivityRecordListBinding activityRecordListBinding = this.binding;
        RecordListAdapter recordListAdapter2 = null;
        if (activityRecordListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecordListBinding = null;
        }
        activityRecordListBinding.g.h.setText(getString(R.string.qc_text_562));
        ActivityRecordListBinding activityRecordListBinding2 = this.binding;
        if (activityRecordListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecordListBinding2 = null;
        }
        activityRecordListBinding2.f.setLayoutManager(new LinearLayoutManager(this));
        ActivityRecordListBinding activityRecordListBinding3 = this.binding;
        if (activityRecordListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecordListBinding3 = null;
        }
        RecyclerView recyclerView = activityRecordListBinding3.f;
        RecordListAdapter recordListAdapter3 = this.adapter;
        if (recordListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            recordListAdapter3 = null;
        }
        recyclerView.setAdapter(recordListAdapter3);
        RecordHandle.getInstance().clearCallback();
        RecordHandle.getInstance().initRegister();
        RecordHandle.getInstance().registerCallback(new IRecordCallback() { // from class: com.qcwireless.smart.ui.device.record.RecordListActivity.setupViews.2
            @Override // com.oudmon.ble.base.communication.file.IRecordCallback
            public void onActionResult(int errCode) {
            }

            @Override // com.oudmon.ble.base.communication.file.IRecordCallback
            public void onComplete() {
            }

            @Override // com.oudmon.ble.base.communication.file.IRecordCallback
            public void onFileNames(@NotNull ArrayList<RecordEntity> fileNames) {
                Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                RecordListActivity.this.getDeviceRecordList().clear();
                RecordListActivity.this.getDeviceRecordList().addAll(fileNames);
                XLog.i(fileNames);
                final RecordListActivity recordListActivity = RecordListActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.record.RecordListActivity$setupViews$2$onFileNames$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RecordListActivity.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RecordListActivity.AnonymousClass2 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        RecordListAdapter recordListAdapter4 = null;
                        if (recordListActivity.getDeviceRecordList().size() == 0) {
                            ActivityRecordListBinding activityRecordListBinding4 = recordListActivity.binding;
                            if (activityRecordListBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRecordListBinding4 = null;
                            }
                            ViewKt.visible(activityRecordListBinding4.e);
                            ActivityRecordListBinding activityRecordListBinding5 = recordListActivity.binding;
                            if (activityRecordListBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRecordListBinding5 = null;
                            }
                            ViewKt.gone(activityRecordListBinding5.c);
                        } else {
                            ActivityRecordListBinding activityRecordListBinding6 = recordListActivity.binding;
                            if (activityRecordListBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRecordListBinding6 = null;
                            }
                            ViewKt.gone(activityRecordListBinding6.e);
                            ActivityRecordListBinding activityRecordListBinding7 = recordListActivity.binding;
                            if (activityRecordListBinding7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityRecordListBinding7 = null;
                            }
                            ViewKt.visible(activityRecordListBinding7.c);
                        }
                        RecordListAdapter recordListAdapter5 = recordListActivity.adapter;
                        if (recordListAdapter5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            recordListAdapter4 = recordListAdapter5;
                        }
                        recordListAdapter4.notifyDataSetChanged();
                    }
                });
            }

            @Override // com.oudmon.ble.base.communication.file.IRecordCallback
            public void onProgress(float percent) {
            }

            @Override // com.oudmon.ble.base.communication.file.IRecordCallback
            public void onReceiver(@NotNull byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
        RecordHandle.getInstance().start(0);
        RecordListAdapter recordListAdapter4 = this.adapter;
        if (recordListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            recordListAdapter2 = recordListAdapter4;
        }
        recordListAdapter2.setOnItemSingleSelectListener(new EasyAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.x5.d
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                RecordListActivity.setupViews$lambda$2(this.a, i, z);
            }
        });
    }
}
