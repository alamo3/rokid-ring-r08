package com.qcwireless.smart.ui.device.game;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityGameListBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.game.GameListActivity;
import com.qcwireless.smart.ui.device.game.adapter.GameListAdapter;
import com.qcwireless.smart.ui.device.game.bean.GameBean;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/device/game/GameListActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "readGesture", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "setGestureCmd", "initData", "Lcom/qcwireless/smart/databinding/ActivityGameListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityGameListBinding;", "binding", "Lcom/qcwireless/smart/ui/device/game/adapter/GameListAdapter;", "b", "Lcom/qcwireless/smart/ui/device/game/adapter/GameListAdapter;", "adapter", "", "Lcom/qcwireless/smart/ui/device/game/bean/GameBean;", "c", "Ljava/util/List;", "gameList", "", "d", "I", "appType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGameListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameListActivity.kt\ncom/qcwireless/smart/ui/device/game/GameListActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n16#2,9:84\n25#2,2:94\n86#2,38:96\n27#2:134\n1#3:93\n*S KotlinDebug\n*F\n+ 1 GameListActivity.kt\ncom/qcwireless/smart/ui/device/game/GameListActivity\n*L\n47#1:84,9\n47#1:94,2\n47#1:96,38\n47#1:134\n47#1:93\n*E\n"})
public final class GameListActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityGameListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public GameListAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List gameList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int appType;

    private final void readGesture() {
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(false), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.q5.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                GameListActivity.readGesture$lambda$3(this.a, (TouchControlResp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readGesture$lambda$3(GameListActivity this$0, TouchControlResp touchControlResp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.appType = touchControlResp.getAppType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(GameListActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        Bundle bundle = new Bundle();
        bundle.putInt("gameIndex", i);
        bundle.putInt("appType", this$0.appType);
        bundle.putString("gameUrl", ((GameBean) this$0.gameList.get(i)).getGameDownloadUrl());
        this$0.setGestureCmd();
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) GameWebActivity.class);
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

    public final void initData() {
        this.gameList.clear();
        List list = this.gameList;
        String string = getString(R.string.ring_text_mine_71);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        list.add(new GameBean(string, "", "https://api2.qcwxkjvip.com/download/static/game/game7/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/7.png"));
        List list2 = this.gameList;
        String string2 = getString(R.string.ring_text_mine_72);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        list2.add(new GameBean(string2, "", "https://api2.qcwxkjvip.com/download/static/game/game3/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/3.png"));
        List list3 = this.gameList;
        String string3 = getString(R.string.ring_text_mine_73);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        list3.add(new GameBean(string3, "", "https://api2.qcwxkjvip.com/download/static/game/game2/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/2.png"));
        List list4 = this.gameList;
        String string4 = getString(R.string.ring_text_mine_74);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        list4.add(new GameBean(string4, "", "https://api2.qcwxkjvip.com/download/static/game/game4/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/4.png"));
        List list5 = this.gameList;
        String string5 = getString(R.string.ring_text_mine_75);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        list5.add(new GameBean(string5, "", "https://api2.qcwxkjvip.com/download/static/game/game5/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/5.png"));
        List list6 = this.gameList;
        String string6 = getString(R.string.ring_text_mine_76);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        list6.add(new GameBean(string6, "", "https://api2.qcwxkjvip.com/download/static/game/game6/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/6.png"));
        List list7 = this.gameList;
        String string7 = getString(R.string.ring_text_mine_77);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        list7.add(new GameBean(string7, "", "https://api2.qcwxkjvip.com/download/static/game/game1/index.html", "https://api2.qcwxkjvip.com/download/static/game/imgs/1.png"));
        GameListAdapter gameListAdapter = this.adapter;
        if (gameListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            gameListAdapter = null;
        }
        gameListAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGameListBinding activityGameListBindingInflate = ActivityGameListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityGameListBindingInflate, "inflate(...)");
        this.binding = activityGameListBindingInflate;
        if (activityGameListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameListBindingInflate = null;
        }
        ConstraintLayout root = activityGameListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setGestureCmd() {
        CommandHandle.getInstance().executeReqCmdNoCallback(TouchControlReq.getWriteInstance(7, false, 1, 0));
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityGameListBinding activityGameListBinding = this.binding;
        GameListAdapter gameListAdapter = null;
        if (activityGameListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameListBinding = null;
        }
        activityGameListBinding.c.h.setText(getString(R.string.ring_text_mine_64));
        readGesture();
        this.adapter = new GameListAdapter(this.gameList);
        ActivityGameListBinding activityGameListBinding2 = this.binding;
        if (activityGameListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameListBinding2 = null;
        }
        activityGameListBinding2.b.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        ActivityGameListBinding activityGameListBinding3 = this.binding;
        if (activityGameListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameListBinding3 = null;
        }
        RecyclerView recyclerView = activityGameListBinding3.b;
        GameListAdapter gameListAdapter2 = this.adapter;
        if (gameListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            gameListAdapter2 = null;
        }
        recyclerView.setAdapter(gameListAdapter2);
        initData();
        GameListAdapter gameListAdapter3 = this.adapter;
        if (gameListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            gameListAdapter = gameListAdapter3;
        }
        gameListAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.q5.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GameListActivity.setupViews$lambda$2(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
