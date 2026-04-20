package com.qcwireless.smart.ui.device.contact.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.ContactsRepository;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.device.contact.bean.ContactBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002KLB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0012\u0010\rJ\u001b\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\rR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\rR(\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\rR(\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010\rR(\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001b\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\rR(\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\rR(\u00107\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001b\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\rR\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u0002090C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020=0C8F¢\u0006\u0006\u001a\u0004\bG\u0010ER\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020@0C8F¢\u0006\u0006\u001a\u0004\bI\u0010E¨\u0006M"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/ContactsRepository;", "contactsRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/ContactsRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "list", "", "initData", "(Ljava/util/List;)V", "deleteLocalContact", "()V", "queryLocalContactList", "mutableList", "addContactDefaultStatus", "addContact", "queryDeviceContact", "a", "Lcom/qcwireless/smart/ui/base/repository/device/ContactsRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Lcom/qcwireless/smart/ui/device/contact/bean/ContactBean;", "c", "Ljava/util/List;", "getContactsList", "()Ljava/util/List;", "setContactsList", "contactsList", "d", "getContactsBackUpList", "setContactsBackUpList", "contactsBackUpList", "e", "getAddList", "setAddList", "addList", "f", "getLocalList", "setLocalList", "localList", "g", "getDeleteList", "setDeleteList", "deleteList", "h", "getDeviceContacts", "setDeviceContacts", "deviceContacts", "i", "getTempList", "setTempList", "tempList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel$ContactUI;", "j", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel$LocalContactUI;", "k", "_localUiState", "", "l", "_textStatus", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLocalUiState", "localUiState", "getTextStatus", "textStatus", "ContactUI", "LocalContactUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ContactsRepository contactsRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List contactsList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List contactsBackUpList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List addList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List localList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List deleteList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List deviceContacts;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List tempList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MutableLiveData _localUiState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final MutableLiveData _textStatus;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel$ContactUI;", "", "<init>", "()V", "", "Lcom/qcwireless/smart/ui/device/contact/bean/ContactBean;", "a", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ContactUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public List list = new ArrayList();

        @NotNull
        public final List<ContactBean> getList() {
            return this.list;
        }

        public final void setList(@NotNull List<ContactBean> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel$LocalContactUI;", "", "<init>", "()V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "a", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LocalContactUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public List list = new ArrayList();

        @NotNull
        public final List<ContactsEntity> getList() {
            return this.list;
        }

        public final void setList(@NotNull List<ContactsEntity> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel$queryDeviceContact$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.contact.vm.ContactViewModel$queryDeviceContact$1", f = "ContactViewModel.kt", i = {}, l = {92, 92}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C06921(Continuation<? super C06921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ContactViewModel.this.new C06921(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = ContactViewModel.this.deviceSettingRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = deviceSettingRepository.getDeviceContact(deviceAddressNoClear, this);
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
            final ContactViewModel contactViewModel = ContactViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel.queryDeviceContact.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<ContactsEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable List<ContactsEntity> list, @NotNull Continuation<? super Unit> continuation) {
                    LocalContactUI localContactUI = new LocalContactUI();
                    if (list != null) {
                        localContactUI.setList(list);
                        contactViewModel._textStatus.postValue(Boxing.boxBoolean(true));
                        contactViewModel.getDeviceContacts().clear();
                        contactViewModel.getDeviceContacts().addAll(list);
                        contactViewModel.contactsRepository.addDefaultContact(list);
                    } else {
                        localContactUI.setList(new ArrayList());
                    }
                    XLog.i(Boxing.boxInt(localContactUI.getList().size()));
                    contactViewModel._localUiState.postValue(localContactUI);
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
            return ((C06921) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public ContactViewModel(@NotNull ContactsRepository contactsRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(contactsRepository, "contactsRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.contactsRepository = contactsRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.contactsList = new ArrayList();
        this.contactsBackUpList = new ArrayList();
        this.addList = new ArrayList();
        this.localList = new ArrayList();
        this.deleteList = new ArrayList();
        this.deviceContacts = new ArrayList();
        this.tempList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._localUiState = new MutableLiveData();
        this._textStatus = new MutableLiveData();
    }

    public final void addContact(@NotNull List<ContactsEntity> mutableList) {
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        this.deviceContacts.clear();
        this.deviceContacts.addAll(mutableList);
        this.deviceSettingRepository.saveContact(mutableList);
    }

    public final void addContactDefaultStatus(@NotNull final List<ContactsEntity> mutableList) {
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<ContactViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel.addContactDefaultStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel contactViewModel) {
                invoke2(contactViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ContactViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.contactsRepository.deleteAllData();
                ktxRunOnBgSingle.contactsRepository.addDefaultContact(mutableList);
            }
        });
    }

    public final void deleteLocalContact() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<ContactViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel.deleteLocalContact.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel contactViewModel) {
                invoke2(contactViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ContactViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.contactsRepository.deleteAllData();
            }
        });
    }

    @NotNull
    public final List<ContactsEntity> getAddList() {
        return this.addList;
    }

    @NotNull
    public final List<ContactBean> getContactsBackUpList() {
        return this.contactsBackUpList;
    }

    @NotNull
    public final List<ContactBean> getContactsList() {
        return this.contactsList;
    }

    @NotNull
    public final List<ContactsEntity> getDeleteList() {
        return this.deleteList;
    }

    @NotNull
    public final List<ContactsEntity> getDeviceContacts() {
        return this.deviceContacts;
    }

    @NotNull
    public final List<ContactsEntity> getLocalList() {
        return this.localList;
    }

    @NotNull
    public final LiveData<LocalContactUI> getLocalUiState() {
        return this._localUiState;
    }

    @NotNull
    public final List<ContactsEntity> getTempList() {
        return this.tempList;
    }

    @NotNull
    public final LiveData<Boolean> getTextStatus() {
        return this._textStatus;
    }

    @NotNull
    public final LiveData<ContactUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull final List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        try {
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<ContactViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel.initData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel contactViewModel) {
                    invoke2(contactViewModel);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ContactViewModel ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    List<ContactBean> contactsFromPhone = ktxRunOnBgSingle.contactsRepository.getContactsFromPhone(list);
                    ContactUI contactUI = new ContactUI();
                    contactUI.setList(contactsFromPhone);
                    ktxRunOnBgSingle._uiState.postValue(contactUI);
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void queryDeviceContact() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06921(null), 3, null);
    }

    public final void queryLocalContactList() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<ContactViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.vm.ContactViewModel.queryLocalContactList.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel contactViewModel) {
                invoke2(contactViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ContactViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<ContactsEntity> listQueryAll = ktxRunOnBgSingle.contactsRepository.queryAll();
                LocalContactUI localContactUI = new LocalContactUI();
                localContactUI.setList(listQueryAll);
                XLog.i(Integer.valueOf(listQueryAll.size()));
                ktxRunOnBgSingle._localUiState.postValue(localContactUI);
            }
        });
    }

    public final void setAddList(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addList = list;
    }

    public final void setContactsBackUpList(@NotNull List<ContactBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contactsBackUpList = list;
    }

    public final void setContactsList(@NotNull List<ContactBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contactsList = list;
    }

    public final void setDeleteList(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deleteList = list;
    }

    public final void setDeviceContacts(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deviceContacts = list;
    }

    public final void setLocalList(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.localList = list;
    }

    public final void setTempList(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tempList = list;
    }
}
