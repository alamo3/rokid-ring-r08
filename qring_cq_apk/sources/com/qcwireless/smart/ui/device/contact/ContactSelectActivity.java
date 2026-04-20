package com.qcwireless.smart.ui.device.contact;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.ktx.ActivityExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityContactSelectBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.device.contact.ContactSelectActivity;
import com.qcwireless.smart.ui.device.contact.adapter.ContactsListAdapter;
import com.qcwireless.smart.ui.device.contact.bean.ContactBean;
import com.qcwireless.smart.ui.device.contact.vm.ContactViewModel;
import com.qcwireless.smart.ui.device.contact.widget.SideBarLayout;
import com.squareup.moshi.JsonAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0004J1\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010.¨\u00069"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/ContactSelectActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "Landroid/text/TextWatcher;", "<init>", "()V", "", "keyword", "", "Lcom/qcwireless/smart/ui/device/contact/bean/ContactBean;", "list", "matcherSearch", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "s", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "Lcom/qcwireless/smart/databinding/ActivityContactSelectBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityContactSelectBinding;", "binding", "Lcom/qcwireless/smart/ui/device/contact/adapter/ContactsListAdapter;", "b", "Lcom/qcwireless/smart/ui/device/contact/adapter/ContactsListAdapter;", "adapter", "Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel;", "viewModel", "d", "I", "mScrollState", "e", "Ljava/lang/String;", "modifyString", "", "f", "Z", "selectFlag", "g", "maxContacts", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactSelectActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactSelectActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,296:1\n54#2,3:297\n99#3:300\n33#4:301\n85#4:302\n*S KotlinDebug\n*F\n+ 1 ContactSelectActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactSelectActivity\n*L\n32#1:297,3\n50#1:300\n50#1:301\n50#1:302\n*E\n"})
public final class ContactSelectActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityContactSelectBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ContactsListAdapter adapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mScrollState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String modifyString;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean selectFlag;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int maxContacts;

    public ContactSelectActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<ContactViewModel>() { // from class: com.qcwireless.smart.ui.device.contact.ContactSelectActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.contact.vm.ContactViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ContactViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(ContactViewModel.class), qualifier, b);
            }
        });
        this.mScrollState = -1;
        this.modifyString = "";
        this.maxContacts = 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactViewModel getViewModel() {
        return (ContactViewModel) this.viewModel.getValue();
    }

    private final List<ContactBean> matcherSearch(String keyword, List<ContactBean> list) {
        ArrayList arrayList = new ArrayList();
        String strQuote = Pattern.quote(keyword);
        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
        Pattern patternCompile = Pattern.compile(strQuote, 2);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Matcher matcher = patternCompile.matcher(getViewModel().getContactsList().get(i).getFirstName());
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            Matcher matcher2 = patternCompile.matcher(getViewModel().getContactsList().get(i).getContactName());
            Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
            if (matcher.find() || matcher2.find()) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$0(ContactSelectActivity this$0, ActivityContactSelectBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.getViewModel().getAddList().clear();
        boolean z = this$0.selectFlag;
        this$0.selectFlag = !z;
        if (z) {
            this_run.h.f.setImageResource(R.mipmap.contact_all_not);
            Iterator<ContactBean> it = this$0.getViewModel().getContactsList().iterator();
            while (it.hasNext()) {
                it.next().setSelect(false);
            }
        } else {
            this_run.h.f.setImageResource(R.mipmap.contact_all);
            int size = this$0.getViewModel().getContactsList().size();
            int i = this$0.maxContacts;
            if (size <= i) {
                for (ContactBean contactBean : this$0.getViewModel().getContactsList()) {
                    contactBean.setSelect(true);
                    this$0.getViewModel().getAddList().add(new ContactsEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), contactBean.getPhoneNumber(), contactBean.getContactName(), 0, contactBean.getFirstName()));
                }
            } else {
                for (int i2 = 0; i2 < i; i2++) {
                    this$0.getViewModel().getContactsList().get(i2).setSelect(true);
                    this$0.getViewModel().getAddList().add(new ContactsEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), this$0.getViewModel().getContactsList().get(i2).getPhoneNumber(), this$0.getViewModel().getContactsList().get(i2).getContactName(), 0, this$0.getViewModel().getContactsList().get(i2).getFirstName()));
                }
            }
        }
        ContactsListAdapter contactsListAdapter = this$0.adapter;
        if (contactsListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            contactsListAdapter = null;
        }
        contactsListAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$1(ContactSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewModel().getAddList().size() <= this$0.maxContacts) {
            this$0.getViewModel().addContactDefaultStatus(this$0.getViewModel().getAddList());
            if (Intrinsics.areEqual(this$0.modifyString, MoshiUtilsKt.toJson(this$0.getViewModel().getAddList()))) {
                this$0.setResult(300);
            } else {
                this$0.setResult(500);
            }
            this$0.finish();
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = this$0.getString(R.string.qc_text_476);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this$0.maxContacts)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        GlobalKt.showToast$default(str, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4$lambda$2(ContactSelectActivity this$0, ActivityContactSelectBinding this_run, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        int size = this$0.getViewModel().getContactsList().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this$0.getViewModel().getContactsList().get(i).getFirstName(), str)) {
                try {
                    RecyclerView.LayoutManager layoutManager = this_run.e.getLayoutManager();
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
    public static final void setupViews$lambda$4$lambda$3(ContactSelectActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityContactSelectBinding activityContactSelectBinding = this$0.binding;
        if (activityContactSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactSelectBinding = null;
        }
        activityContactSelectBinding.d.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(ContactSelectActivity this$0, EasyAdapter.Operation operation, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ContactBean contactBean = this$0.getViewModel().getContactsList().get(i);
        ActivityContactSelectBinding activityContactSelectBinding = null;
        if (!contactBean.getSelect() && this$0.getViewModel().getAddList().size() >= this$0.maxContacts) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = this$0.getString(R.string.qc_text_476);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this$0.maxContacts)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            GlobalKt.showToast$default(str, 0, 1, null);
            return;
        }
        contactBean.setSelect(!contactBean.getSelect());
        ContactsListAdapter contactsListAdapter = this$0.adapter;
        if (contactsListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            contactsListAdapter = null;
        }
        contactsListAdapter.notifyDataSetChanged();
        ContactsEntity contactsEntity = new ContactsEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), contactBean.getPhoneNumber(), contactBean.getContactName(), 0, contactBean.getFirstName());
        if (!contactBean.getSelect()) {
            this$0.getViewModel().getAddList().remove(contactsEntity);
        } else if (!this$0.getViewModel().getAddList().contains(contactsEntity)) {
            this$0.getViewModel().getAddList().add(contactsEntity);
        }
        if (this$0.getViewModel().getAddList().size() == this$0.getViewModel().getContactsList().size() || this$0.getViewModel().getAddList().size() == this$0.maxContacts) {
            ActivityContactSelectBinding activityContactSelectBinding2 = this$0.binding;
            if (activityContactSelectBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityContactSelectBinding = activityContactSelectBinding2;
            }
            activityContactSelectBinding.h.f.setImageResource(R.mipmap.contact_all);
            return;
        }
        ActivityContactSelectBinding activityContactSelectBinding3 = this$0.binding;
        if (activityContactSelectBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityContactSelectBinding = activityContactSelectBinding3;
        }
        activityContactSelectBinding.h.f.setImageResource(R.mipmap.contact_all_not);
    }

    @Override // android.text.TextWatcher
    @SuppressLint({"NotifyDataSetChanged"})
    public void afterTextChanged(@NotNull Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            String string = s.toString();
            ContactsListAdapter contactsListAdapter = null;
            if (Intrinsics.areEqual(string, "")) {
                ActivityContactSelectBinding activityContactSelectBinding = this.binding;
                if (activityContactSelectBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactSelectBinding = null;
                }
                ViewKt.gone(activityContactSelectBinding.c);
                getViewModel().getContactsList().clear();
                getViewModel().getContactsList().addAll(getViewModel().getContactsBackUpList());
                ActivityContactSelectBinding activityContactSelectBinding2 = this.binding;
                if (activityContactSelectBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactSelectBinding2 = null;
                }
                activityContactSelectBinding2.g.OnItemScrollUpdateText(getViewModel().getContactsList().get(0).getFirstName());
                ContactsListAdapter contactsListAdapter2 = this.adapter;
                if (contactsListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    contactsListAdapter2 = null;
                }
                contactsListAdapter2.setData(getViewModel().getContactsList());
                ContactsListAdapter contactsListAdapter3 = this.adapter;
                if (contactsListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    contactsListAdapter = contactsListAdapter3;
                }
                contactsListAdapter.notifyDataSetChanged();
                return;
            }
            ActivityContactSelectBinding activityContactSelectBinding3 = this.binding;
            if (activityContactSelectBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactSelectBinding3 = null;
            }
            ViewKt.visible(activityContactSelectBinding3.c);
            getViewModel().getContactsList().clear();
            getViewModel().getContactsList().addAll(getViewModel().getContactsBackUpList());
            if (!matcherSearch(string, getViewModel().getContactsList()).isEmpty()) {
                ActivityContactSelectBinding activityContactSelectBinding4 = this.binding;
                if (activityContactSelectBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactSelectBinding4 = null;
                }
                activityContactSelectBinding4.g.OnItemScrollUpdateText(matcherSearch(string, getViewModel().getContactsList()).get(0).getFirstName());
            }
            List<ContactBean> listMatcherSearch = matcherSearch(string, getViewModel().getContactsList());
            Intrinsics.checkNotNull(listMatcherSearch, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.device.contact.bean.ContactBean>");
            List listAsMutableList = TypeIntrinsics.asMutableList(listMatcherSearch);
            XLog.i(getViewModel().getContactsList());
            XLog.i(listAsMutableList);
            getViewModel().getContactsList().clear();
            getViewModel().getContactsList().addAll(listAsMutableList);
            ContactsListAdapter contactsListAdapter4 = this.adapter;
            if (contactsListAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                contactsListAdapter4 = null;
            }
            contactsListAdapter4.setData(getViewModel().getContactsList());
            ContactsListAdapter contactsListAdapter5 = this.adapter;
            if (contactsListAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                contactsListAdapter = contactsListAdapter5;
            }
            contactsListAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityContactSelectBinding activityContactSelectBindingInflate = ActivityContactSelectBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityContactSelectBindingInflate, "inflate(...)");
        this.binding = activityContactSelectBindingInflate;
        if (activityContactSelectBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactSelectBindingInflate = null;
        }
        ConstraintLayout root = activityContactSelectBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"NotifyDataSetChanged"})
    public void setupViews() {
        super.setupViews();
        int maxContacts = UserConfig.INSTANCE.getInstance().getMaxContacts();
        this.maxContacts = maxContacts;
        XLog.i(Integer.valueOf(maxContacts));
        Bundle extras = getIntent().getExtras();
        final ActivityContactSelectBinding activityContactSelectBinding = null;
        String string = extras != null ? extras.getString("tempList") : null;
        Intrinsics.checkNotNull(string);
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<ContactsEntity>>() { // from class: com.qcwireless.smart.ui.device.contact.ContactSelectActivity$setupViews$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        List<ContactsEntity> arrayList = (List) jsonAdapterAdapter.fromJson(string);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        getViewModel().initData(arrayList);
        ContactsListAdapter contactsListAdapter = new ContactsListAdapter(this, getViewModel().getContactsList());
        this.adapter = contactsListAdapter;
        contactsListAdapter.setSelectMode(EasyAdapter.SelectMode.MULTI_SELECT);
        this.mScrollState = -1;
        final ActivityContactSelectBinding activityContactSelectBinding2 = this.binding;
        if (activityContactSelectBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactSelectBinding2 = null;
        }
        ViewKt.visible(activityContactSelectBinding2.h.f);
        activityContactSelectBinding2.h.h.setText(getString(R.string.qc_text_461));
        activityContactSelectBinding2.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityContactSelectBinding2.e;
        ContactsListAdapter contactsListAdapter2 = this.adapter;
        if (contactsListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            contactsListAdapter2 = null;
        }
        recyclerView.setAdapter(contactsListAdapter2);
        activityContactSelectBinding2.e.setNestedScrollingEnabled(false);
        activityContactSelectBinding2.h.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l5.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSelectActivity.setupViews$lambda$4$lambda$0(this.a, activityContactSelectBinding2, view);
            }
        });
        activityContactSelectBinding2.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l5.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSelectActivity.setupViews$lambda$4$lambda$1(this.a, view);
            }
        });
        activityContactSelectBinding2.g.setSideBarLayout(new SideBarLayout.OnSideBarLayoutListener() { // from class: com.realsil.sdk.bbpro.l5.f
            @Override // com.qcwireless.smart.ui.device.contact.widget.SideBarLayout.OnSideBarLayoutListener
            public final void onSideBarScrollUpdateItem(String str) {
                ContactSelectActivity.setupViews$lambda$4$lambda$2(this.a, activityContactSelectBinding2, str);
            }
        });
        ActivityContactSelectBinding activityContactSelectBinding3 = this.binding;
        if (activityContactSelectBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactSelectBinding3 = null;
        }
        activityContactSelectBinding3.d.addTextChangedListener(this);
        ActivityContactSelectBinding activityContactSelectBinding4 = this.binding;
        if (activityContactSelectBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactSelectBinding4 = null;
        }
        activityContactSelectBinding4.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l5.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSelectActivity.setupViews$lambda$4$lambda$3(this.a, view);
            }
        });
        activityContactSelectBinding2.e.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.qcwireless.smart.ui.device.contact.ContactSelectActivity$setupViews$1$5
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                if (newState == 1) {
                    ActivityExtKt.hideKeyboard(this.a);
                }
            }
        });
        final ContactViewModel viewModel = getViewModel();
        LiveData<ContactViewModel.ContactUI> uiState = viewModel.getUiState();
        final Function1<ContactViewModel.ContactUI, Unit> function1 = new Function1<ContactViewModel.ContactUI, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactSelectActivity$setupViews$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel.ContactUI contactUI) {
                invoke2(contactUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContactViewModel.ContactUI contactUI) {
                this.this$0.dismissLoadingDialog();
                viewModel.getContactsList().clear();
                viewModel.getContactsBackUpList().clear();
                viewModel.getContactsList().addAll(contactUI.getList());
                viewModel.getContactsBackUpList().addAll(contactUI.getList());
                for (ContactBean contactBean : this.this$0.getViewModel().getContactsList()) {
                    if (contactBean.getSelect()) {
                        this.this$0.getViewModel().getAddList().add(new ContactsEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), contactBean.getPhoneNumber(), contactBean.getContactName(), 0, contactBean.getFirstName()));
                    }
                }
                ContactSelectActivity contactSelectActivity = this.this$0;
                contactSelectActivity.modifyString = MoshiUtilsKt.toJson(contactSelectActivity.getViewModel().getAddList());
                ContactsListAdapter contactsListAdapter3 = this.this$0.adapter;
                ActivityContactSelectBinding activityContactSelectBinding5 = null;
                if (contactsListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    contactsListAdapter3 = null;
                }
                contactsListAdapter3.notifyDataSetChanged();
                if ((this.this$0.getViewModel().getAddList().size() < contactUI.getList().size() || this.this$0.getViewModel().getAddList().size() <= 0) && this.this$0.getViewModel().getAddList().size() != this.this$0.maxContacts) {
                    ActivityContactSelectBinding activityContactSelectBinding6 = this.this$0.binding;
                    if (activityContactSelectBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityContactSelectBinding5 = activityContactSelectBinding6;
                    }
                    activityContactSelectBinding5.h.f.setImageResource(R.mipmap.contact_all_not);
                    return;
                }
                ActivityContactSelectBinding activityContactSelectBinding7 = this.this$0.binding;
                if (activityContactSelectBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityContactSelectBinding5 = activityContactSelectBinding7;
                }
                activityContactSelectBinding5.h.f.setImageResource(R.mipmap.contact_all);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l5.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContactSelectActivity.setupViews$lambda$6$lambda$5(function1, obj);
            }
        });
        ContactsListAdapter contactsListAdapter3 = this.adapter;
        if (contactsListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            contactsListAdapter3 = null;
        }
        contactsListAdapter3.setOnItemMultiSelectListener(new EasyAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.l5.i
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemMultiSelectListener
            public final void onSelected(EasyAdapter.Operation operation, int i, boolean z) {
                ContactSelectActivity.setupViews$lambda$7(this.a, operation, i, z);
            }
        });
        ActivityContactSelectBinding activityContactSelectBinding5 = this.binding;
        if (activityContactSelectBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityContactSelectBinding = activityContactSelectBinding5;
        }
        activityContactSelectBinding.e.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.qcwireless.smart.ui.device.contact.ContactSelectActivity$setupViews$4$1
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
                        activityContactSelectBinding.g.OnItemScrollUpdateText(this.a.getViewModel().getContactsList().get(layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : 0).getFirstName());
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
