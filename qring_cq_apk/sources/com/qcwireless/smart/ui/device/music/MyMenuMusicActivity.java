package com.qcwireless.smart.ui.device.music;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MusicEditDialog;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMyMenuMusicBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.device.music.MyMenuMusicActivity;
import com.qcwireless.smart.ui.device.music.adapter.MyMenuMusicListAdapter;
import com.qcwireless.smart.ui.device.music.bean.Song;
import com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/MyMenuMusicActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/view/View;", "view", "", "pos", "", "showPopWindow", "(Landroid/view/View;I)V", "showEditPopWindow", "(Landroid/view/View;)V", "", "text", "showMyMusicNameDialog", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityMyMenuMusicBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMyMenuMusicBinding;", "binding", "Lcom/qcwireless/smart/ui/device/music/vm/MyMusicListViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/music/vm/MyMusicListViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/device/music/adapter/MyMenuMusicListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/music/adapter/MyMenuMusicListAdapter;", "adapter", "d", "I", "menuId", "e", "Ljava/lang/String;", "menuName", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyMenuMusicActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyMenuMusicActivity.kt\ncom/qcwireless/smart/ui/device/music/MyMenuMusicActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,120:1\n54#2,3:121\n*S KotlinDebug\n*F\n+ 1 MyMenuMusicActivity.kt\ncom/qcwireless/smart/ui/device/music/MyMenuMusicActivity\n*L\n19#1:121,3\n*E\n"})
public final class MyMenuMusicActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMyMenuMusicBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MyMenuMusicListAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int menuId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String menuName;

    public MyMenuMusicActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MyMusicListViewModel>() { // from class: com.qcwireless.smart.ui.device.music.MyMenuMusicActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MyMusicListViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MyMusicListViewModel.class), qualifier, b);
            }
        });
        this.menuName = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyMusicListViewModel getViewModel() {
        return (MyMusicListViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(MyMenuMusicActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityMyMenuMusicBinding activityMyMenuMusicBinding = this$0.binding;
        if (activityMyMenuMusicBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyMenuMusicBinding = null;
        }
        TextView tvRightText = activityMyMenuMusicBinding.c.g;
        Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
        this$0.showEditPopWindow(tvRightText);
    }

    private final void showEditPopWindow(View view) {
        String string = getString(R.string.qc_text_546);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WPopupModel wPopupModel = new WPopupModel(string, 0, 2, null);
        String string2 = getString(R.string.qc_text_537);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(wPopupModel, new WPopupModel(string2, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(ContextCompat.getColor(this, R.color.music_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.music_common_1)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.device.music.MyMenuMusicActivity$showEditPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                if (position == 0) {
                    MyMenuMusicActivity myMenuMusicActivity = this.a;
                    myMenuMusicActivity.showMyMusicNameDialog(myMenuMusicActivity.menuName);
                } else {
                    if (position != 1) {
                        return;
                    }
                    this.a.getViewModel().removeMenu(this.a.menuId, this.a.getViewModel().getMenuMusicList());
                    this.a.finish();
                }
            }
        }).create().showAtView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMyMusicNameDialog(String text) {
        MusicEditDialog musicEditDialog = new MusicEditDialog(this, text);
        musicEditDialog.setOnTextConfirmListener(new MusicEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.t5.g0
            @Override // com.qcwireless.smart.base.dialog.MusicEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                MyMenuMusicActivity.showMyMusicNameDialog$lambda$4(this.a, str);
            }
        });
        musicEditDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMyMusicNameDialog$lambda$4(MyMenuMusicActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        if (str.length() > 0) {
            ActivityMyMenuMusicBinding activityMyMenuMusicBinding = this$0.binding;
            if (activityMyMenuMusicBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMyMenuMusicBinding = null;
            }
            activityMyMenuMusicBinding.c.h.setText(str);
            this$0.getViewModel().updateMenuName(str, this$0.menuId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPopWindow(View view, final int pos) {
        String string = getString(R.string.qc_text_545);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new WPopup.Builder(this).setData(CollectionsKt.mutableListOf(new WPopupModel(string, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(ContextCompat.getColor(this, R.color.music_common_1)).setPopupBgColor(ContextCompat.getColor(this, R.color.music_common_1)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.device.music.MyMenuMusicActivity$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                Intrinsics.checkNotNullParameter(view2, "view");
                this.a.getViewModel().deleteFromMenu(this.a.getViewModel().getMenuMusicList().get(pos), this.a.menuId);
            }
        }).create().showAtView(view);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMyMenuMusicBinding activityMyMenuMusicBindingInflate = ActivityMyMenuMusicBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMyMenuMusicBindingInflate, "inflate(...)");
        this.binding = activityMyMenuMusicBindingInflate;
        if (activityMyMenuMusicBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyMenuMusicBindingInflate = null;
        }
        ConstraintLayout root = activityMyMenuMusicBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.menuId = getIntent().getIntExtra("menuId", 0);
        this.menuName = String.valueOf(getIntent().getStringExtra("menuName"));
        this.adapter = new MyMenuMusicListAdapter(this, getViewModel().getMenuMusicList());
        ActivityMyMenuMusicBinding activityMyMenuMusicBinding = this.binding;
        ActivityMyMenuMusicBinding activityMyMenuMusicBinding2 = null;
        if (activityMyMenuMusicBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyMenuMusicBinding = null;
        }
        activityMyMenuMusicBinding.c.h.setText(this.menuName);
        activityMyMenuMusicBinding.c.g.setText(getString(R.string.qc_text_542));
        ViewKt.visible(activityMyMenuMusicBinding.c.g);
        activityMyMenuMusicBinding.b.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityMyMenuMusicBinding.b;
        MyMenuMusicListAdapter myMenuMusicListAdapter = this.adapter;
        if (myMenuMusicListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myMenuMusicListAdapter = null;
        }
        recyclerView.setAdapter(myMenuMusicListAdapter);
        getViewModel().queryMusicsByMenuId(this.menuId);
        LiveData<List<Song>> uiMusicRefresh = getViewModel().getUiMusicRefresh();
        final Function1<List<Song>, Unit> function1 = new Function1<List<Song>, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MyMenuMusicActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Song> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Song> list) {
                MyMenuMusicActivity.this.getViewModel().getMenuMusicList().clear();
                List<Song> menuMusicList = MyMenuMusicActivity.this.getViewModel().getMenuMusicList();
                Intrinsics.checkNotNull(list);
                menuMusicList.addAll(list);
                MyMenuMusicListAdapter myMenuMusicListAdapter2 = MyMenuMusicActivity.this.adapter;
                if (myMenuMusicListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    myMenuMusicListAdapter2 = null;
                }
                myMenuMusicListAdapter2.notifyDataSetChanged();
            }
        };
        uiMusicRefresh.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyMenuMusicActivity.setupViews$lambda$1(function1, obj);
            }
        });
        MyMenuMusicListAdapter myMenuMusicListAdapter2 = this.adapter;
        if (myMenuMusicListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myMenuMusicListAdapter2 = null;
        }
        LiveData<MyMenuMusicListAdapter.PopWindowUI> itemState = myMenuMusicListAdapter2.getItemState();
        final Function1<MyMenuMusicListAdapter.PopWindowUI, Unit> function12 = new Function1<MyMenuMusicListAdapter.PopWindowUI, Unit>() { // from class: com.qcwireless.smart.ui.device.music.MyMenuMusicActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyMenuMusicListAdapter.PopWindowUI popWindowUI) {
                invoke2(popWindowUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MyMenuMusicListAdapter.PopWindowUI popWindowUI) {
                View view = popWindowUI.getView();
                if (view != null) {
                    MyMenuMusicActivity.this.showPopWindow(view, popWindowUI.getPosition());
                }
            }
        };
        itemState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t5.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyMenuMusicActivity.setupViews$lambda$2(function12, obj);
            }
        });
        ActivityMyMenuMusicBinding activityMyMenuMusicBinding3 = this.binding;
        if (activityMyMenuMusicBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMyMenuMusicBinding2 = activityMyMenuMusicBinding3;
        }
        activityMyMenuMusicBinding2.c.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t5.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyMenuMusicActivity.setupViews$lambda$3(this.a, view);
            }
        });
    }
}
