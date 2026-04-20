package com.qcwireless.smart.ui.home.sport;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivitySportGoBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.sport.SportGoActivity;
import com.qcwireless.smart.ui.home.sport.adapter.SportListAdapter;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/SportGoActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivitySportGoBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySportGoBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sport/adapter/SportListAdapter;", "b", "Lcom/qcwireless/smart/ui/home/sport/adapter/SportListAdapter;", "adapter", "", "", "c", "Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportGoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportGoActivity.kt\ncom/qcwireless/smart/ui/home/sport/SportGoActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n16#2,9:223\n25#2,2:233\n86#2,38:235\n27#2:273\n1#3:232\n*S KotlinDebug\n*F\n+ 1 SportGoActivity.kt\ncom/qcwireless/smart/ui/home/sport/SportGoActivity\n*L\n37#1:223,9\n37#1:233,2\n37#1:235,38\n37#1:273\n37#1:232\n*E\n"})
public final class SportGoActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySportGoBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SportListAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List data = new ArrayList();

    private final void initData() {
        this.data.add(4);
        this.data.add(7);
        this.data.add(9);
        this.data.add(8);
        this.data.add(24);
        this.data.add(5);
        this.data.add(6);
        this.data.add(26);
        this.data.add(22);
        this.data.add(31);
        this.data.add(33);
        this.data.add(21);
        this.data.add(23);
        this.data.add(25);
        this.data.add(36);
        this.data.add(29);
        this.data.add(32);
        this.data.add(30);
        this.data.add(28);
        this.data.add(35);
        this.data.add(34);
        this.data.add(40);
        this.data.add(41);
        this.data.add(42);
        this.data.add(43);
        this.data.add(44);
        this.data.add(45);
        this.data.add(50);
        this.data.add(51);
        this.data.add(52);
        this.data.add(53);
        this.data.add(55);
        this.data.add(56);
        this.data.add(57);
        this.data.add(58);
        this.data.add(60);
        this.data.add(61);
        this.data.add(62);
        this.data.add(63);
        this.data.add(64);
        this.data.add(65);
        this.data.add(66);
        this.data.add(67);
        this.data.add(68);
        this.data.add(69);
        this.data.add(70);
        this.data.add(71);
        this.data.add(80);
        this.data.add(81);
        this.data.add(82);
        this.data.add(83);
        this.data.add(84);
        this.data.add(85);
        this.data.add(86);
        this.data.add(87);
        this.data.add(88);
        this.data.add(89);
        this.data.add(90);
        this.data.add(91);
        this.data.add(92);
        this.data.add(93);
        this.data.add(94);
        this.data.add(95);
        this.data.add(96);
        this.data.add(97);
        this.data.add(98);
        this.data.add(99);
        this.data.add(100);
        this.data.add(110);
        this.data.add(111);
        this.data.add(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
        this.data.add(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED));
        this.data.add(114);
        this.data.add(115);
        this.data.add(116);
        this.data.add(117);
        this.data.add(118);
        this.data.add(119);
        this.data.add(120);
        this.data.add(121);
        this.data.add(122);
        this.data.add(123);
        this.data.add(124);
        this.data.add(125);
        this.data.add(126);
        this.data.add(Integer.valueOf(GattError.GATT_WRONG_STATE));
        this.data.add(Integer.valueOf(GattError.GATT_DB_FULL));
        this.data.add(Integer.valueOf(GattError.GATT_BUSY));
        this.data.add(Integer.valueOf(GattError.GATT_ERROR));
        this.data.add(Integer.valueOf(GattError.GATT_CMD_STARTED));
        this.data.add(Integer.valueOf(GattError.GATT_ILLEGAL_PARAMETER));
        this.data.add(Integer.valueOf(GattError.GATT_PENDING));
        this.data.add(Integer.valueOf(GattError.GATT_AUTH_FAIL));
        this.data.add(138);
        this.data.add(Integer.valueOf(GattError.GATT_INVALID_CFG));
        this.data.add(Integer.valueOf(GattError.GATT_SERVICE_STARTED));
        this.data.add(Integer.valueOf(GattError.GATT_ENCRYPED_NO_MITM));
        this.data.add(Integer.valueOf(GattError.GATT_NOT_ENCRYPTED));
        this.data.add(150);
        this.data.add(151);
        this.data.add(152);
        this.data.add(153);
        this.data.add(154);
        this.data.add(155);
        this.data.add(156);
        this.data.add(157);
        this.data.add(158);
        this.data.add(159);
        this.data.add(Integer.valueOf(BDLocation.TypeCoarseLocation));
        this.data.add(Integer.valueOf(BDLocation.TypeNetWorkLocation));
        this.data.add(Integer.valueOf(BDLocation.TypeServerDecryptError));
        this.data.add(163);
        this.data.add(164);
        this.data.add(165);
        this.data.add(166);
        this.data.add(Integer.valueOf(BDLocation.TypeServerError));
        this.data.add(168);
        this.data.add(169);
        this.data.add(170);
        this.data.add(171);
        this.data.add(172);
        this.data.add(173);
        this.data.add(174);
        this.data.add(175);
        this.data.add(180);
        this.data.add(181);
        this.data.add(182);
        this.data.add(183);
        this.data.add(184);
        this.data.add(185);
        this.data.add(186);
        this.data.add(187);
        this.data.add(188);
        this.data.add(189);
        this.data.add(190);
        this.data.add(191);
        this.data.add(192);
        this.data.add(193);
        this.data.add(194);
        this.data.add(195);
        this.data.add(196);
        this.data.add(197);
        this.data.add(198);
        this.data.add(199);
        this.data.add(200);
        this.data.add(201);
        this.data.add(202);
        this.data.add(210);
        this.data.add(211);
        this.data.add(Integer.valueOf(AudioEq.PARSE_EQ_DATA_LENGTH));
        this.data.add(213);
        this.data.add(214);
        this.data.add(215);
        this.data.add(216);
        this.data.add(217);
        this.data.add(218);
        this.data.add(219);
        this.data.add(220);
        this.data.add(221);
        this.data.add(222);
        this.data.add(223);
        this.data.add(224);
        this.data.add(225);
        this.data.add(230);
        this.data.add(231);
        this.data.add(232);
        this.data.add(233);
        this.data.add(234);
        this.data.add(235);
        this.data.add(236);
        this.data.add(237);
        this.data.add(238);
        this.data.add(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(SportGoActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        int iIntValue = ((Number) this$0.data.get(i)).intValue();
        Bundle bundle = new Bundle();
        bundle.putInt("sportType", iIntValue);
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) SportPrepareActivity.class);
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

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySportGoBinding activitySportGoBindingInflate = ActivitySportGoBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySportGoBindingInflate, "inflate(...)");
        this.binding = activitySportGoBindingInflate;
        if (activitySportGoBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportGoBindingInflate = null;
        }
        ConstraintLayout root = activitySportGoBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivitySportGoBinding activitySportGoBinding = this.binding;
        SportListAdapter sportListAdapter = null;
        if (activitySportGoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportGoBinding = null;
        }
        activitySportGoBinding.c.h.setText(getString(R.string.qc_text_7666008));
        initData();
        this.adapter = new SportListAdapter(this, this.data);
        ActivitySportGoBinding activitySportGoBinding2 = this.binding;
        if (activitySportGoBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportGoBinding2 = null;
        }
        activitySportGoBinding2.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        ActivitySportGoBinding activitySportGoBinding3 = this.binding;
        if (activitySportGoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportGoBinding3 = null;
        }
        RecyclerView recyclerView = activitySportGoBinding3.b;
        SportListAdapter sportListAdapter2 = this.adapter;
        if (sportListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            sportListAdapter2 = null;
        }
        recyclerView.setAdapter(sportListAdapter2);
        SportListAdapter sportListAdapter3 = this.adapter;
        if (sportListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            sportListAdapter = sportListAdapter3;
        }
        sportListAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.f7.h
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SportGoActivity.setupViews$lambda$1(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
