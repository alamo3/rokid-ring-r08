package com.qcwireless.smart.ui.device.ebook;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.ktx.ActivityExtKt;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.GetFilePathFromUri;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityEbookSelectBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.EbookEntity;
import com.qcwireless.smart.ui.device.contact.bean.PinYinStringHelper;
import com.qcwireless.smart.ui.device.contact.widget.SideBarLayout;
import com.qcwireless.smart.ui.device.ebook.EbookSelectActivity;
import com.qcwireless.smart.ui.device.ebook.adapter.EbookSelectListAdapter;
import com.qcwireless.smart.ui.device.ebook.bean.Ebook;
import com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0004J1\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u000eH\u0014¢\u0006\u0004\b \u0010\u0004J)\u0010%\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/EbookSelectActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "Landroid/text/TextWatcher;", "<init>", "()V", "", "keyword", "", "Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;", "list", "matcherSearch", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "s", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "onResume", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityEbookSelectBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityEbookSelectBinding;", "binding", "Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/device/ebook/adapter/EbookSelectListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/ebook/adapter/EbookSelectListAdapter;", "adapter", "d", "I", "mScrollState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEbookSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EbookSelectActivity.kt\ncom/qcwireless/smart/ui/device/ebook/EbookSelectActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,342:1\n54#2,3:343\n*S KotlinDebug\n*F\n+ 1 EbookSelectActivity.kt\ncom/qcwireless/smart/ui/device/ebook/EbookSelectActivity\n*L\n38#1:343,3\n*E\n"})
public final class EbookSelectActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityEbookSelectBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public EbookSelectListAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mScrollState;

    public EbookSelectActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<EbookSelectViewModel>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final EbookSelectViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(EbookSelectViewModel.class), qualifier, b);
            }
        });
        this.mScrollState = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EbookSelectViewModel getViewModel() {
        return (EbookSelectViewModel) this.viewModel.getValue();
    }

    private final List<Ebook> matcherSearch(String keyword, List<Ebook> list) {
        ArrayList arrayList = new ArrayList();
        String strQuote = Pattern.quote(keyword);
        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
        Pattern patternCompile = Pattern.compile(strQuote, 2);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Matcher matcher = patternCompile.matcher(getViewModel().getSongList().get(i).getFirstName());
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            Matcher matcher2 = patternCompile.matcher(getViewModel().getSongList().get(i).getName());
            Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
            if (matcher.find() || matcher2.find()) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(EbookSelectActivity this$0, ActivityEbookSelectBinding this_run, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        int size = this$0.getViewModel().getSongList().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this$0.getViewModel().getSongList().get(i).getFirstName(), str)) {
                try {
                    RecyclerView.LayoutManager layoutManager = this_run.f.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                    return;
                } catch (Exception unused) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(EbookSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityEbookSelectBinding activityEbookSelectBinding = this$0.binding;
        if (activityEbookSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding = null;
        }
        activityEbookSelectBinding.d.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(EbookSelectActivity this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i2 = 0;
        for (Ebook ebook : this$0.getViewModel().getSongList()) {
            int i3 = i2 + 1;
            if (i2 == i) {
                ebook.setSelect(!ebook.getSelect());
            } else {
                ebook.setSelect(false);
            }
            i2 = i3;
        }
        Ebook ebook2 = this$0.getViewModel().getSongList().get(i);
        Ebook ebook3 = new Ebook();
        ebook3.setFirstName(ebook2.getFirstName());
        ebook3.setName(ebook2.getName());
        ebook3.setPath(ebook2.getPath());
        ebook3.setSelect(ebook2.getSelect());
        this$0.getViewModel().getAddList().clear();
        if (ebook2.getSelect()) {
            this$0.getViewModel().getAddList().add(ebook3);
        }
        EbookSelectListAdapter ebookSelectListAdapter = this$0.adapter;
        ActivityEbookSelectBinding activityEbookSelectBinding = null;
        if (ebookSelectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookSelectListAdapter = null;
        }
        ebookSelectListAdapter.notifyDataSetChanged();
        ActivityEbookSelectBinding activityEbookSelectBinding2 = this$0.binding;
        if (activityEbookSelectBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEbookSelectBinding = activityEbookSelectBinding2;
        }
        TextView textView = activityEbookSelectBinding.h.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_540);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this$0.getViewModel().getAddList().size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(EbookSelectActivity this$0, EasyAdapter.Operation operation, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ebook ebook = this$0.getViewModel().getSongList().get(i);
        ebook.setSelect(!ebook.getSelect());
        EbookSelectListAdapter ebookSelectListAdapter = this$0.adapter;
        ActivityEbookSelectBinding activityEbookSelectBinding = null;
        if (ebookSelectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookSelectListAdapter = null;
        }
        ebookSelectListAdapter.notifyDataSetChanged();
        Ebook ebook2 = new Ebook();
        ebook2.setFirstName(ebook.getFirstName());
        ebook2.setName(ebook.getName());
        ebook2.setPath(ebook.getPath());
        ebook2.setSelect(ebook.getSelect());
        if (!ebook.getSelect()) {
            this$0.getViewModel().getAddList().remove(ebook2);
        } else if (!this$0.getViewModel().getAddList().contains(ebook2)) {
            this$0.getViewModel().getAddList().add(ebook2);
        }
        XLog.i(Integer.valueOf(this$0.getViewModel().getAddList().size()));
        ActivityEbookSelectBinding activityEbookSelectBinding2 = this$0.binding;
        if (activityEbookSelectBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEbookSelectBinding = activityEbookSelectBinding2;
        }
        TextView textView = activityEbookSelectBinding.h.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_540);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this$0.getViewModel().getAddList().size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        Drawable drawable = ContextCompat.getDrawable(this$0, R.mipmap.music_select_all);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        Drawable drawable2 = ContextCompat.getDrawable(this$0, R.mipmap.music_select_all_not);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(EbookSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewModel().getAddList().size() > 0) {
            this$0.getViewModel().addEbooks(this$0.getViewModel().getAddList().get(0));
        }
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(EbookSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("text/*");
        intent.addCategory("android.intent.category.OPENABLE");
        this$0.startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(EbookSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewModel().getAddList().size() > 0) {
            this$0.getViewModel().deleteBook(this$0.getViewModel().getAddList().get(0).getName());
            this$0.getViewModel().selectEbook();
        }
        this$0.getViewModel().getAddList().clear();
        ActivityEbookSelectBinding activityEbookSelectBinding = this$0.binding;
        if (activityEbookSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding = null;
        }
        TextView textView = activityEbookSelectBinding.h.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_540);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@Nullable Editable s) {
        try {
            String strValueOf = String.valueOf(s);
            EbookSelectListAdapter ebookSelectListAdapter = null;
            if (Intrinsics.areEqual(strValueOf, "")) {
                ActivityEbookSelectBinding activityEbookSelectBinding = this.binding;
                if (activityEbookSelectBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEbookSelectBinding = null;
                }
                ViewKt.gone(activityEbookSelectBinding.c);
                getViewModel().getSongList().clear();
                getViewModel().getSongList().addAll(getViewModel().getSongListBackUp());
                ActivityEbookSelectBinding activityEbookSelectBinding2 = this.binding;
                if (activityEbookSelectBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEbookSelectBinding2 = null;
                }
                activityEbookSelectBinding2.g.OnItemScrollUpdateText(getViewModel().getSongList().get(0).getFirstName());
                EbookSelectListAdapter ebookSelectListAdapter2 = this.adapter;
                if (ebookSelectListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    ebookSelectListAdapter2 = null;
                }
                ebookSelectListAdapter2.setData(getViewModel().getSongList());
                EbookSelectListAdapter ebookSelectListAdapter3 = this.adapter;
                if (ebookSelectListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    ebookSelectListAdapter = ebookSelectListAdapter3;
                }
                ebookSelectListAdapter.notifyDataSetChanged();
                return;
            }
            ActivityEbookSelectBinding activityEbookSelectBinding3 = this.binding;
            if (activityEbookSelectBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEbookSelectBinding3 = null;
            }
            ViewKt.visible(activityEbookSelectBinding3.c);
            getViewModel().getSongList().clear();
            getViewModel().getSongList().addAll(getViewModel().getSongListBackUp());
            if (!matcherSearch(strValueOf, getViewModel().getSongList()).isEmpty()) {
                ActivityEbookSelectBinding activityEbookSelectBinding4 = this.binding;
                if (activityEbookSelectBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityEbookSelectBinding4 = null;
                }
                activityEbookSelectBinding4.g.OnItemScrollUpdateText(matcherSearch(strValueOf, getViewModel().getSongList()).get(0).getFirstName());
            }
            List<Ebook> listMatcherSearch = matcherSearch(strValueOf, getViewModel().getSongList());
            Intrinsics.checkNotNull(listMatcherSearch, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.device.ebook.bean.Ebook>");
            List listAsMutableList = TypeIntrinsics.asMutableList(listMatcherSearch);
            XLog.i(getViewModel().getSongList());
            XLog.i(listAsMutableList);
            getViewModel().getSongList().clear();
            getViewModel().getSongList().addAll(listAsMutableList);
            EbookSelectListAdapter ebookSelectListAdapter4 = this.adapter;
            if (ebookSelectListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                ebookSelectListAdapter4 = null;
            }
            ebookSelectListAdapter4.setData(getViewModel().getSongList());
            EbookSelectListAdapter ebookSelectListAdapter5 = this.adapter;
            if (ebookSelectListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                ebookSelectListAdapter = ebookSelectListAdapter5;
            }
            ebookSelectListAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            final Uri data2 = data != null ? data.getData() : null;
            try {
                if (data2 != null) {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EbookSelectActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity.onActivityResult.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookSelectActivity ebookSelectActivity) {
                            invoke2(ebookSelectActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookSelectActivity ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            String fileAbsolutePath = GetFilePathFromUri.getFileAbsolutePath(ktxRunOnBgSingle, data2);
                            File file = new File(fileAbsolutePath);
                            Intrinsics.checkNotNull(fileAbsolutePath);
                            if (!StringsKt.endsWith$default(fileAbsolutePath, ".txt", false, 2, (Object) null) || !file.exists()) {
                                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<EbookSelectActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity.onActivityResult.1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(EbookSelectActivity ebookSelectActivity) {
                                        invoke2(ebookSelectActivity);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull EbookSelectActivity ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        String string = ktxRunOnUi.getString(R.string.qc_text_558);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        GlobalKt.showToast$default(string, 0, 1, null);
                                    }
                                });
                                return;
                            }
                            String name = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            String alpha = PinYinStringHelper.getAlpha(StringsKt.replace$default(name, " ", "", false, 4, (Object) null));
                            XLog.i(alpha);
                            String name2 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            Intrinsics.checkNotNull(alpha);
                            ktxRunOnBgSingle.getViewModel().saveBook(new EbookEntity(name2, alpha, fileAbsolutePath));
                            ktxRunOnBgSingle.getViewModel().selectEbook();
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(this, new Function1<EbookSelectActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity.onActivityResult.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EbookSelectActivity ebookSelectActivity) {
                            invoke2(ebookSelectActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull EbookSelectActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = ktxRunOnUi.getString(R.string.qc_text_560);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                }
            } catch (Exception unused) {
                ThreadExtKt.ktxRunOnUi(this, new Function1<EbookSelectActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity.onActivityResult.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EbookSelectActivity ebookSelectActivity) {
                        invoke2(ebookSelectActivity);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull EbookSelectActivity ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        String string = ktxRunOnUi.getString(R.string.qc_text_558);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                    }
                });
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEbookSelectBinding activityEbookSelectBindingInflate = ActivityEbookSelectBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityEbookSelectBindingInflate, "inflate(...)");
        this.binding = activityEbookSelectBindingInflate;
        if (activityEbookSelectBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBindingInflate = null;
        }
        ConstraintLayout root = activityEbookSelectBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            ActivityExtKt.hideKeyboard(this);
        } catch (Exception unused) {
        }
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

    @Override // android.text.TextWatcher
    public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        EbookSelectListAdapter ebookSelectListAdapter = new EbookSelectListAdapter(this, getViewModel().getSongList());
        this.adapter = ebookSelectListAdapter;
        ebookSelectListAdapter.setSelectMode(EasyAdapter.SelectMode.SINGLE_SELECT);
        final ActivityEbookSelectBinding activityEbookSelectBinding = this.binding;
        final ActivityEbookSelectBinding activityEbookSelectBinding2 = null;
        if (activityEbookSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding = null;
        }
        activityEbookSelectBinding.h.h.setText(getString(R.string.qc_text_553));
        ViewKt.visible(activityEbookSelectBinding.h.g);
        TextView textView = activityEbookSelectBinding.h.g;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.qc_text_540);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        activityEbookSelectBinding.f.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityEbookSelectBinding.f;
        EbookSelectListAdapter ebookSelectListAdapter2 = this.adapter;
        if (ebookSelectListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookSelectListAdapter2 = null;
        }
        recyclerView.setAdapter(ebookSelectListAdapter2);
        activityEbookSelectBinding.f.setNestedScrollingEnabled(false);
        activityEbookSelectBinding.g.setSideBarLayout(new SideBarLayout.OnSideBarLayoutListener() { // from class: com.realsil.sdk.bbpro.p5.d
            @Override // com.qcwireless.smart.ui.device.contact.widget.SideBarLayout.OnSideBarLayoutListener
            public final void onSideBarScrollUpdateItem(String str2) {
                EbookSelectActivity.setupViews$lambda$1$lambda$0(this.a, activityEbookSelectBinding, str2);
            }
        });
        getViewModel().selectEbook();
        LiveData<EbookSelectViewModel.EbookUi> uiState = getViewModel().getUiState();
        final Function1<EbookSelectViewModel.EbookUi, Unit> function1 = new Function1<EbookSelectViewModel.EbookUi, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EbookSelectViewModel.EbookUi ebookUi) {
                invoke2(ebookUi);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EbookSelectViewModel.EbookUi ebookUi) {
                EbookSelectActivity.this.getViewModel().getSongList().clear();
                EbookSelectActivity.this.getViewModel().getSongListBackUp().clear();
                EbookSelectActivity.this.getViewModel().getSongList().addAll(ebookUi.getList());
                EbookSelectActivity.this.getViewModel().getSongListBackUp().addAll(ebookUi.getList());
                EbookSelectListAdapter ebookSelectListAdapter3 = EbookSelectActivity.this.adapter;
                EbookSelectListAdapter ebookSelectListAdapter4 = null;
                if (ebookSelectListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    ebookSelectListAdapter3 = null;
                }
                ebookSelectListAdapter3.notifyDataSetChanged();
                for (Ebook ebook : EbookSelectActivity.this.getViewModel().getSongList()) {
                    if (ebook.getSelect()) {
                        Ebook ebook2 = new Ebook();
                        ebook2.setFirstName(ebook.getFirstName());
                        ebook2.setName(ebook.getName());
                        ebook2.setPath(ebook.getPath());
                        ebook2.setSelect(ebook.getSelect());
                        EbookSelectActivity.this.getViewModel().getAddList().add(ebook2);
                    }
                }
                EbookSelectListAdapter ebookSelectListAdapter5 = EbookSelectActivity.this.adapter;
                if (ebookSelectListAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    ebookSelectListAdapter4 = ebookSelectListAdapter5;
                }
                ebookSelectListAdapter4.notifyDataSetChanged();
                Drawable drawable = ContextCompat.getDrawable(EbookSelectActivity.this, R.mipmap.music_select_all);
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                }
                Drawable drawable2 = ContextCompat.getDrawable(EbookSelectActivity.this, R.mipmap.music_select_all_not);
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.p5.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EbookSelectActivity.setupViews$lambda$2(function1, obj);
            }
        });
        ActivityEbookSelectBinding activityEbookSelectBinding3 = this.binding;
        if (activityEbookSelectBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding3 = null;
        }
        activityEbookSelectBinding3.d.addTextChangedListener(this);
        ActivityEbookSelectBinding activityEbookSelectBinding4 = this.binding;
        if (activityEbookSelectBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding4 = null;
        }
        activityEbookSelectBinding4.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookSelectActivity.setupViews$lambda$3(this.a, view);
            }
        });
        EbookSelectListAdapter ebookSelectListAdapter3 = this.adapter;
        if (ebookSelectListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookSelectListAdapter3 = null;
        }
        ebookSelectListAdapter3.setOnItemSingleSelectListener(new EasyAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.p5.g
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                EbookSelectActivity.setupViews$lambda$4(this.a, i, z);
            }
        });
        EbookSelectListAdapter ebookSelectListAdapter4 = this.adapter;
        if (ebookSelectListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            ebookSelectListAdapter4 = null;
        }
        ebookSelectListAdapter4.setOnItemMultiSelectListener(new EasyAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.p5.h
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemMultiSelectListener
            public final void onSelected(EasyAdapter.Operation operation, int i, boolean z) {
                EbookSelectActivity.setupViews$lambda$5(this.a, operation, i, z);
            }
        });
        ActivityEbookSelectBinding activityEbookSelectBinding5 = this.binding;
        if (activityEbookSelectBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding5 = null;
        }
        activityEbookSelectBinding5.h.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookSelectActivity.setupViews$lambda$6(this.a, view);
            }
        });
        ActivityEbookSelectBinding activityEbookSelectBinding6 = this.binding;
        if (activityEbookSelectBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding6 = null;
        }
        activityEbookSelectBinding6.i.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookSelectActivity.setupViews$lambda$7(this.a, view);
            }
        });
        ActivityEbookSelectBinding activityEbookSelectBinding7 = this.binding;
        if (activityEbookSelectBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEbookSelectBinding7 = null;
        }
        activityEbookSelectBinding7.j.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.p5.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EbookSelectActivity.setupViews$lambda$8(this.a, view);
            }
        });
        ActivityEbookSelectBinding activityEbookSelectBinding8 = this.binding;
        if (activityEbookSelectBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEbookSelectBinding2 = activityEbookSelectBinding8;
        }
        activityEbookSelectBinding2.f.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.qcwireless.smart.ui.device.ebook.EbookSelectActivity$setupViews$9$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                this.a.mScrollState = newState;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                if (this.a.mScrollState != -1) {
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    try {
                        activityEbookSelectBinding2.g.OnItemScrollUpdateText(this.a.getViewModel().getSongList().get(layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : 0).getFirstName());
                        if (this.a.mScrollState == 0) {
                            this.a.mScrollState = -1;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }
}
