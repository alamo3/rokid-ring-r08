package com.qcwireless.smart.ui.device.contact;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.CollectionUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.bean.BaseBean;
import com.oudmon.ble.base.communication.bigData.bean.ContactBean;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataBaseResponse;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityContactBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.base.view.MyRecycleView;
import com.qcwireless.smart.ui.base.view.ProgressButton;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;
import com.qcwireless.smart.ui.device.contact.ContactActivity;
import com.qcwireless.smart.ui.device.contact.helper.DragRecyclerViewAdapter;
import com.qcwireless.smart.ui.device.contact.helper.MyItemTouchHelperCallback;
import com.qcwireless.smart.ui.device.contact.helper.OnStartDragListener;
import com.qcwireless.smart.ui.device.contact.vm.ContactViewModel;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010;\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/ContactActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "Lcom/qcwireless/smart/ui/device/contact/helper/OnStartDragListener;", "<init>", "()V", "", "text", "", "byteCount", "getWholeText", "(Ljava/lang/String;I)Ljava/lang/String;", "", "showContactDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onDestroy", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "onStartDrag", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "list", "onEndDrag", "(Ljava/util/List;)V", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityContactBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityContactBinding;", "binding", "Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/contact/vm/ContactViewModel;", "viewModel", "Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter;", "c", "Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter;", "adapter", "Landroidx/recyclerview/widget/ItemTouchHelper;", "d", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "e", "I", "type", "f", "maxContacts", "g", "Ljava/lang/String;", "baseGuideUrl", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "handler", "CallPermissionCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,416:1\n54#2,3:417\n*S KotlinDebug\n*F\n+ 1 ContactActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactActivity\n*L\n62#1:417,3\n*E\n"})
public final class ContactActivity extends BaseActivity implements OnStartDragListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityContactBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DragRecyclerViewAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int maxContacts;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String baseGuideUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/ContactActivity$CallPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/contact/ContactActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContactActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactActivity$CallPermissionCallback\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n54#2,9:417\n63#2,2:427\n86#2,38:429\n65#2:467\n1#3:426\n*S KotlinDebug\n*F\n+ 1 ContactActivity.kt\ncom/qcwireless/smart/ui/device/contact/ContactActivity$CallPermissionCallback\n*L\n281#1:417,9\n281#1:427,2\n281#1:429,38\n281#1:467\n281#1:426\n*E\n"})
    public final class CallPermissionCallback implements OnPermissionCallback {
        public CallPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                String string = ContactActivity.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                XXPermissions.startPermissionActivity((Activity) ContactActivity.this, permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (!all) {
                String string = ContactActivity.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("tempList", MoshiUtilsKt.toJson(ContactActivity.this.getViewModel().getLocalList()));
            ContactActivity contactActivity = ContactActivity.this;
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(contactActivity, (Class<?>) ContactSelectActivity.class);
            intent.setFlags(0);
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
            contactActivity.startActivityForResult(intent, 300);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.contact.ContactActivity$setupViews$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function1<View, Unit> {
        public AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ContactActivity this$0, BaseBean baseBean) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismissLoadingDialog();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(ContactActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            ActivityContactBinding activityContactBinding = this$0.binding;
            ActivityContactBinding activityContactBinding2 = null;
            if (activityContactBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding = null;
            }
            activityContactBinding.c.reset();
            ActivityContactBinding activityContactBinding3 = this$0.binding;
            if (activityContactBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding3 = null;
            }
            activityContactBinding3.c.setProgress(60);
            ActivityContactBinding activityContactBinding4 = this$0.binding;
            if (activityContactBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityContactBinding2 = activityContactBinding4;
            }
            activityContactBinding2.c.setText(this$0.getString(R.string.qc_text_468));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(ContactActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            ActivityContactBinding activityContactBinding = this$0.binding;
            ActivityContactBinding activityContactBinding2 = null;
            if (activityContactBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding = null;
            }
            activityContactBinding.c.reset();
            ActivityContactBinding activityContactBinding3 = this$0.binding;
            if (activityContactBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding3 = null;
            }
            activityContactBinding3.c.setProgress(100);
            ActivityContactBinding activityContactBinding4 = this$0.binding;
            if (activityContactBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding4 = null;
            }
            activityContactBinding4.c.setText(this$0.getString(R.string.qc_text_465));
            ActivityContactBinding activityContactBinding5 = this$0.binding;
            if (activityContactBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding5 = null;
            }
            activityContactBinding5.c.setEnabled(false);
            ActivityContactBinding activityContactBinding6 = this$0.binding;
            if (activityContactBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityContactBinding2 = activityContactBinding6;
            }
            activityContactBinding2.c.setButtonColor(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke2(view);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull View setOnClickListener) {
            boolean zAreEqual;
            Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
            ActivityContactBinding activityContactBinding = ContactActivity.this.binding;
            ActivityContactBinding activityContactBinding2 = null;
            if (activityContactBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding = null;
            }
            if (Intrinsics.areEqual(setOnClickListener, activityContactBinding.b)) {
                zAreEqual = true;
            } else {
                ActivityContactBinding activityContactBinding3 = ContactActivity.this.binding;
                if (activityContactBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding3 = null;
                }
                zAreEqual = Intrinsics.areEqual(setOnClickListener, activityContactBinding3.h.g);
            }
            if (zAreEqual) {
                if (ContactActivity.this.getViewModel().getLocalList().size() <= ContactActivity.this.maxContacts) {
                    Activity activity = ContactActivity.this.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    PermissionUtilKt.requestCallPhonePermission((FragmentActivity) activity, ContactActivity.this.new CallPermissionCallback());
                    return;
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string = ContactActivity.this.getString(R.string.qc_text_463);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(ContactActivity.this.maxContacts)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    GlobalKt.showToast$default(str, 0, 1, null);
                    return;
                }
            }
            ActivityContactBinding activityContactBinding4 = ContactActivity.this.binding;
            if (activityContactBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding4 = null;
            }
            if (!Intrinsics.areEqual(setOnClickListener, activityContactBinding4.c)) {
                ActivityContactBinding activityContactBinding5 = ContactActivity.this.binding;
                if (activityContactBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityContactBinding2 = activityContactBinding5;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityContactBinding2.j)) {
                    ContactActivity.this.showContactDialog();
                    return;
                }
                return;
            }
            if (ContactActivity.this.getViewModel().getLocalList().size() > ContactActivity.this.maxContacts) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                String string2 = ContactActivity.this.getString(R.string.qc_text_463);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(ContactActivity.this.maxContacts)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                GlobalKt.showToast$default(str2, 0, 1, null);
                return;
            }
            if (!BleOperateManager.getInstance().isConnected()) {
                String string3 = ContactActivity.this.getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                GlobalKt.showToast$default(string3, 0, 1, null);
                return;
            }
            if (ContactActivity.this.maxContacts > 20) {
                ArrayList arrayList = new ArrayList();
                for (ContactsEntity contactsEntity : ContactActivity.this.getViewModel().getLocalList()) {
                    ContactBean contactBean = new ContactBean();
                    contactBean.setContactName(contactsEntity.getContactName());
                    contactBean.setPhoneNumber(contactsEntity.getPhoneNumber());
                    arrayList.add(contactBean);
                }
                ContactActivity.this.showLoadingDialogTimeoutNotCancel(5000);
                LargeDataHandler largeDataHandler = LargeDataHandler.getInstance();
                final ContactActivity contactActivity = ContactActivity.this;
                largeDataHandler.syncContactMore(arrayList, new ILargeDataBaseResponse() { // from class: com.qcwireless.smart.ui.device.contact.a
                    @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataBaseResponse
                    public final void resp(BaseBean baseBean) {
                        ContactActivity.AnonymousClass2.invoke$lambda$0(contactActivity, baseBean);
                    }
                });
            } else {
                byte[] bArrConcat = new byte[0];
                for (ContactsEntity contactsEntity2 : ContactActivity.this.getViewModel().getLocalList()) {
                    contactsEntity2.setStatus(1);
                    String contactName = contactsEntity2.getContactName();
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = contactName.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    if (bytes.length > 32) {
                        contactName = ContactActivity.this.getWholeText(contactName, 32);
                    }
                    byte[] bytes2 = contactName.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    int length = bytes2.length;
                    byte[] bytes3 = contactName.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    byte[] bArrConcat2 = ByteUtil.concat(bArrConcat, ByteUtil.concat(new byte[]{(byte) length}, bytes3));
                    Intrinsics.checkNotNullExpressionValue(bArrConcat2, "concat(...)");
                    String phoneNumber = contactsEntity2.getPhoneNumber();
                    byte[] bytes4 = phoneNumber.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                    if (bytes4.length > 18) {
                        phoneNumber = ContactActivity.this.getWholeText(phoneNumber, 18);
                    }
                    byte[] bytes5 = phoneNumber.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                    int length2 = bytes5.length;
                    byte[] bytes6 = phoneNumber.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                    bArrConcat = ByteUtil.concat(bArrConcat2, ByteUtil.concat(new byte[]{(byte) length2}, bytes6));
                    Intrinsics.checkNotNullExpressionValue(bArrConcat, "concat(...)");
                }
                LargeDataHandler.getInstance().syncContact(bArrConcat);
                ContactActivity.this.showLoadingDialogTimeoutNotCancel(1000);
            }
            ContactActivity.this.getViewModel().addContact(ContactActivity.this.getViewModel().getLocalList());
            ActivityContactBinding activityContactBinding6 = ContactActivity.this.binding;
            if (activityContactBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding6 = null;
            }
            activityContactBinding6.c.reset();
            ActivityContactBinding activityContactBinding7 = ContactActivity.this.binding;
            if (activityContactBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding7 = null;
            }
            activityContactBinding7.c.setProgress(30);
            ActivityContactBinding activityContactBinding8 = ContactActivity.this.binding;
            if (activityContactBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityContactBinding2 = activityContactBinding8;
            }
            activityContactBinding2.c.setText(ContactActivity.this.getString(R.string.qc_text_468));
            Handler handler = setOnClickListener.getHandler();
            final ContactActivity contactActivity2 = ContactActivity.this;
            handler.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.device.contact.b
                @Override // java.lang.Runnable
                public final void run() {
                    ContactActivity.AnonymousClass2.invoke$lambda$1(contactActivity2);
                }
            }, 500L);
            Handler handler2 = setOnClickListener.getHandler();
            final ContactActivity contactActivity3 = ContactActivity.this;
            handler2.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.device.contact.c
                @Override // java.lang.Runnable
                public final void run() {
                    ContactActivity.AnonymousClass2.invoke$lambda$2(contactActivity3);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.contact.ContactActivity$showContactDialog$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.contact.ContactActivity$showContactDialog$2", f = "ContactActivity.kt", i = {}, l = {367, 368}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ImageView $image;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06892(ImageView imageView, Continuation<? super C06892> continuation) {
            super(2, continuation);
            this.$image = imageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ContactActivity.this.new C06892(this.$image, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceDisplay(deviceAddressNoClear, this);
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
            final ContactActivity contactActivity = ContactActivity.this;
            final ImageView imageView = this.$image;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.showContactDialog.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable final Integer num, @NotNull Continuation<? super Unit> continuation) {
                    RequestBuilder requestBuilderDiskCacheStrategy = Glide.with((FragmentActivity) contactActivity).asGif().load(contactActivity.baseGuideUrl + UserConfig.INSTANCE.getInstance().getHwVersion() + ".gif").fitCenter().diskCacheStrategy(DiskCacheStrategy.AUTOMATIC);
                    final ImageView imageView2 = imageView;
                    final ContactActivity contactActivity2 = contactActivity;
                    requestBuilderDiskCacheStrategy.into(new CustomTarget<GifDrawable>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.showContactDialog.2.1.1
                        @Override // com.bumptech.glide.request.target.Target
                        public void onLoadCleared(@Nullable Drawable placeholder) {
                        }

                        @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable errorDrawable) {
                            super.onLoadFailed(errorDrawable);
                            Integer num2 = num;
                            if (num2 != null && num2.intValue() == 1) {
                                final ContactActivity contactActivity3 = contactActivity2;
                                final ImageView imageView3 = imageView2;
                                ThreadExtKt.ktxRunOnUi(this, new Function1<C01301, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity$showContactDialog$2$1$1$onLoadFailed$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(ContactActivity.C06892.AnonymousClass1.C01301 c01301) {
                                        invoke2(c01301);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull ContactActivity.C06892.AnonymousClass1.C01301 ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        Glide.with((FragmentActivity) contactActivity3).asGif().load(Integer.valueOf(R.drawable.contact_guide)).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView3);
                                    }
                                });
                            } else {
                                final ContactActivity contactActivity4 = contactActivity2;
                                final ImageView imageView4 = imageView2;
                                ThreadExtKt.ktxRunOnUi(this, new Function1<C01301, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity$showContactDialog$2$1$1$onLoadFailed$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(ContactActivity.C06892.AnonymousClass1.C01301 c01301) {
                                        invoke2(c01301);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull ContactActivity.C06892.AnonymousClass1.C01301 ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        Glide.with((FragmentActivity) contactActivity4).asGif().load(Integer.valueOf(R.drawable.contact_guide_y)).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView4);
                                    }
                                });
                            }
                        }

                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(Object obj2, Transition transition) {
                            onResourceReady((GifDrawable) obj2, (Transition<? super GifDrawable>) transition);
                        }

                        public void onResourceReady(@NotNull GifDrawable resource, @Nullable Transition<? super GifDrawable> transition) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            resource.start();
                            imageView2.setImageDrawable(resource);
                        }
                    });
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
            return ((C06892) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public ContactActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<ContactViewModel>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity$special$$inlined$viewModel$default$1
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
        this.maxContacts = 500;
        this.baseGuideUrl = "https://qcwx.oss-us-west-1.aliyuncs.com/guide/";
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactViewModel getViewModel() {
        return (ContactViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getWholeText(String text, int byteCount) {
        try {
            Charset charsetForName = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = text.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length > byteCount) {
                char[] charArray = text.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                int length = charArray.length;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i >= length) {
                        i = 0;
                        break;
                    }
                    char c = charArray[i];
                    i2 += (c < 0 || c >= 128) ? (128 > c || c >= 2048) ? 3 : 2 : 1;
                    if (i2 > byteCount) {
                        break;
                    }
                    i++;
                }
                return new String(charArray, 0, i);
            }
        } catch (UnsupportedEncodingException unused) {
        }
        return text;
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
    public final void showContactDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_contact);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_confirm);
        final ImageView imageView = (ImageView) contentView.findViewById(R.id.image_notification);
        if (StringsKt.contains$default((CharSequence) UserConfig.INSTANCE.getInstance().getHwVersion(), (CharSequence) "A91", false, 2, (Object) null)) {
            ThreadExtKt.ktxRunOnUi(this, new Function1<ContactActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.showContactDialog.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ContactActivity contactActivity) {
                    invoke2(contactActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ContactActivity ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    Glide.with((FragmentActivity) ContactActivity.this).asGif().load(Integer.valueOf(R.drawable.a91)).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView);
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06892(imageView, null), 3, null);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l5.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                centerDialogCreate.dismiss();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.type = 2;
        XLog.i(Integer.valueOf(resultCode));
        ActivityContactBinding activityContactBinding = null;
        if (resultCode == 300) {
            ActivityContactBinding activityContactBinding2 = this.binding;
            if (activityContactBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding2 = null;
            }
            activityContactBinding2.c.setEnabled(false);
            ActivityContactBinding activityContactBinding3 = this.binding;
            if (activityContactBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityContactBinding3 = null;
            }
            activityContactBinding3.c.setButtonColor(false);
            ActivityContactBinding activityContactBinding4 = this.binding;
            if (activityContactBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityContactBinding = activityContactBinding4;
            }
            activityContactBinding.c.setText(getString(R.string.qc_text_465));
            getViewModel().queryLocalContactList();
            return;
        }
        if (resultCode != 500) {
            return;
        }
        ActivityContactBinding activityContactBinding5 = this.binding;
        if (activityContactBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding5 = null;
        }
        activityContactBinding5.c.setEnabled(true);
        ActivityContactBinding activityContactBinding6 = this.binding;
        if (activityContactBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding6 = null;
        }
        activityContactBinding6.c.setButtonColor(true);
        ActivityContactBinding activityContactBinding7 = this.binding;
        if (activityContactBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityContactBinding = activityContactBinding7;
        }
        activityContactBinding.c.setText(getString(R.string.qc_text_375));
        getViewModel().queryLocalContactList();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityContactBinding activityContactBindingInflate = ActivityContactBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityContactBindingInflate, "inflate(...)");
        this.binding = activityContactBindingInflate;
        if (activityContactBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBindingInflate = null;
        }
        ConstraintLayout root = activityContactBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getViewModel().deleteLocalContact();
    }

    @Override // com.qcwireless.smart.ui.device.contact.helper.OnStartDragListener
    public void onEndDrag(@NotNull List<ContactsEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ActivityContactBinding activityContactBinding = this.binding;
        ActivityContactBinding activityContactBinding2 = null;
        if (activityContactBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding = null;
        }
        activityContactBinding.c.setEnabled(true);
        ActivityContactBinding activityContactBinding3 = this.binding;
        if (activityContactBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding3 = null;
        }
        activityContactBinding3.c.setButtonColor(true);
        ActivityContactBinding activityContactBinding4 = this.binding;
        if (activityContactBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityContactBinding2 = activityContactBinding4;
        }
        activityContactBinding2.c.setText(getString(R.string.qc_text_375));
    }

    @Override // com.qcwireless.smart.ui.device.contact.helper.OnStartDragListener
    public void onStartDrag(@Nullable RecyclerView.ViewHolder viewHolder) {
        ItemTouchHelper itemTouchHelper = this.mItemTouchHelper;
        Intrinsics.checkNotNull(itemTouchHelper);
        Intrinsics.checkNotNull(viewHolder);
        itemTouchHelper.startDrag(viewHolder);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.maxContacts = UserConfig.INSTANCE.getInstance().getMaxContacts();
        getViewModel().queryDeviceContact();
        Bundle extras = getIntent().getExtras();
        DragRecyclerViewAdapter dragRecyclerViewAdapter = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("type")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.type = numValueOf.intValue();
        this.adapter = new DragRecyclerViewAdapter(getViewModel().getLocalList(), this);
        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.layout_contact_footer, (ViewGroup) null).findViewById(R.id.tv_total_contacts);
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.qc_text_467);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(getViewModel().getLocalList().size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        ActivityContactBinding activityContactBinding = this.binding;
        if (activityContactBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding = null;
        }
        activityContactBinding.h.h.setText(getString(R.string.qc_text_464));
        ViewKt.visible(activityContactBinding.h.g);
        activityContactBinding.h.g.setBackgroundResource(R.mipmap.contact_add);
        activityContactBinding.g.setLayoutManager(new LinearLayoutManager(this));
        MyRecycleView myRecycleView = activityContactBinding.g;
        DragRecyclerViewAdapter dragRecyclerViewAdapter2 = this.adapter;
        if (dragRecyclerViewAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dragRecyclerViewAdapter2 = null;
        }
        myRecycleView.setAdapter(dragRecyclerViewAdapter2);
        activityContactBinding.g.addOnItemTouchListener(new SwipeItemLayout.OnSwipeItemTouchListener(this));
        ActivityContactBinding activityContactBinding2 = this.binding;
        if (activityContactBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding2 = null;
        }
        TextView textView2 = activityContactBinding2.k;
        String string2 = getString(R.string.qc_text_467);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(getViewModel().getLocalList().size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView2.setText(str2);
        TextView textView3 = activityContactBinding.i;
        String string3 = getString(R.string.qc_text_4523);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(this.maxContacts)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView3.setText(str3);
        ActivityContactBinding activityContactBinding3 = this.binding;
        if (activityContactBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding3 = null;
        }
        activityContactBinding3.c.setEnabled(true);
        ActivityContactBinding activityContactBinding4 = this.binding;
        if (activityContactBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding4 = null;
        }
        Button button = activityContactBinding4.b;
        ActivityContactBinding activityContactBinding5 = this.binding;
        if (activityContactBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding5 = null;
        }
        TextView textView4 = activityContactBinding5.h.g;
        ActivityContactBinding activityContactBinding6 = this.binding;
        if (activityContactBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding6 = null;
        }
        ProgressButton progressButton = activityContactBinding6.c;
        ActivityContactBinding activityContactBinding7 = this.binding;
        if (activityContactBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding7 = null;
        }
        GlobalKt.setOnClickListener(new View[]{button, textView4, progressButton, activityContactBinding7.j}, new AnonymousClass2());
        LiveData<Boolean> textStatus = getViewModel().getTextStatus();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ActivityContactBinding activityContactBinding8 = ContactActivity.this.binding;
                ActivityContactBinding activityContactBinding9 = null;
                if (activityContactBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding8 = null;
                }
                activityContactBinding8.c.setEnabled(false);
                ActivityContactBinding activityContactBinding10 = ContactActivity.this.binding;
                if (activityContactBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding10 = null;
                }
                activityContactBinding10.c.setButtonColor(false);
                ActivityContactBinding activityContactBinding11 = ContactActivity.this.binding;
                if (activityContactBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityContactBinding9 = activityContactBinding11;
                }
                activityContactBinding9.c.setText(ContactActivity.this.getString(R.string.qc_text_465));
            }
        };
        textStatus.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l5.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContactActivity.setupViews$lambda$1(function1, obj);
            }
        });
        LiveData<ContactViewModel.LocalContactUI> localUiState = getViewModel().getLocalUiState();
        final Function1<ContactViewModel.LocalContactUI, Unit> function12 = new Function1<ContactViewModel.LocalContactUI, Unit>() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ContactViewModel.LocalContactUI localContactUI) {
                invoke2(localContactUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ContactViewModel.LocalContactUI localContactUI) {
                ContactActivity.this.getViewModel().getLocalList().clear();
                ActivityContactBinding activityContactBinding8 = null;
                if ((localContactUI.getList().size() > 0 || ContactActivity.this.type != 1) && !(ContactActivity.this.getViewModel().getDeviceContacts().size() == 0 && localContactUI.getList().size() == 0)) {
                    ActivityContactBinding activityContactBinding9 = ContactActivity.this.binding;
                    if (activityContactBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding9 = null;
                    }
                    ViewKt.gone(activityContactBinding9.e);
                    ActivityContactBinding activityContactBinding10 = ContactActivity.this.binding;
                    if (activityContactBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding10 = null;
                    }
                    ViewKt.visible(activityContactBinding10.g);
                    ActivityContactBinding activityContactBinding11 = ContactActivity.this.binding;
                    if (activityContactBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding11 = null;
                    }
                    ViewKt.visible(activityContactBinding11.d);
                    ContactActivity.this.getViewModel().getLocalList().addAll(localContactUI.getList());
                    ContactActivity.this.getViewModel().getTempList().clear();
                    for (ContactsEntity contactsEntity : localContactUI.getList()) {
                        contactsEntity.setStatus(1);
                        ContactActivity.this.getViewModel().getTempList().add(contactsEntity);
                    }
                    if (!CollectionUtils.isEqualCollection(ContactActivity.this.getViewModel().getDeviceContacts(), ContactActivity.this.getViewModel().getTempList()) || ContactActivity.this.type == 1) {
                        ActivityContactBinding activityContactBinding12 = ContactActivity.this.binding;
                        if (activityContactBinding12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding12 = null;
                        }
                        activityContactBinding12.c.setEnabled(true);
                        ActivityContactBinding activityContactBinding13 = ContactActivity.this.binding;
                        if (activityContactBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding13 = null;
                        }
                        activityContactBinding13.c.setButtonColor(true);
                        ActivityContactBinding activityContactBinding14 = ContactActivity.this.binding;
                        if (activityContactBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding14 = null;
                        }
                        activityContactBinding14.c.setText(ContactActivity.this.getString(R.string.qc_text_375));
                    } else {
                        ActivityContactBinding activityContactBinding15 = ContactActivity.this.binding;
                        if (activityContactBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding15 = null;
                        }
                        activityContactBinding15.c.setEnabled(false);
                        ActivityContactBinding activityContactBinding16 = ContactActivity.this.binding;
                        if (activityContactBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding16 = null;
                        }
                        activityContactBinding16.c.setButtonColor(false);
                        ActivityContactBinding activityContactBinding17 = ContactActivity.this.binding;
                        if (activityContactBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityContactBinding17 = null;
                        }
                        activityContactBinding17.c.setText(ContactActivity.this.getString(R.string.qc_text_465));
                    }
                } else {
                    ActivityContactBinding activityContactBinding18 = ContactActivity.this.binding;
                    if (activityContactBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding18 = null;
                    }
                    ViewKt.visible(activityContactBinding18.e);
                    ActivityContactBinding activityContactBinding19 = ContactActivity.this.binding;
                    if (activityContactBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding19 = null;
                    }
                    ViewKt.gone(activityContactBinding19.g);
                    ActivityContactBinding activityContactBinding20 = ContactActivity.this.binding;
                    if (activityContactBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityContactBinding20 = null;
                    }
                    ViewKt.gone(activityContactBinding20.d);
                }
                DragRecyclerViewAdapter dragRecyclerViewAdapter3 = ContactActivity.this.adapter;
                if (dragRecyclerViewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    dragRecyclerViewAdapter3 = null;
                }
                dragRecyclerViewAdapter3.notifyDataSetChanged();
                ActivityContactBinding activityContactBinding21 = ContactActivity.this.binding;
                if (activityContactBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityContactBinding8 = activityContactBinding21;
                }
                TextView textView5 = activityContactBinding8.k;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                String string4 = ContactActivity.this.getString(R.string.qc_text_467);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String str4 = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(ContactActivity.this.getViewModel().getLocalList().size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textView5.setText(str4);
            }
        };
        localUiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l5.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContactActivity.setupViews$lambda$2(function12, obj);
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
        ActivityContactBinding activityContactBinding8 = this.binding;
        if (activityContactBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContactBinding8 = null;
        }
        itemTouchHelper.attachToRecyclerView(activityContactBinding8.g);
        DragRecyclerViewAdapter dragRecyclerViewAdapter4 = this.adapter;
        if (dragRecyclerViewAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            dragRecyclerViewAdapter = dragRecyclerViewAdapter4;
        }
        dragRecyclerViewAdapter.setOnClickSwitchListener(new DragRecyclerViewAdapter.OnClickSwitchListener() { // from class: com.qcwireless.smart.ui.device.contact.ContactActivity.setupViews.5
            @Override // com.qcwireless.smart.ui.device.contact.helper.DragRecyclerViewAdapter.OnClickSwitchListener
            public void onDeleteItem(int position) {
                ContactActivity.this.type = 2;
                ActivityContactBinding activityContactBinding9 = ContactActivity.this.binding;
                ActivityContactBinding activityContactBinding10 = null;
                if (activityContactBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding9 = null;
                }
                activityContactBinding9.c.setEnabled(true);
                ActivityContactBinding activityContactBinding11 = ContactActivity.this.binding;
                if (activityContactBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding11 = null;
                }
                activityContactBinding11.c.setButtonColor(true);
                ActivityContactBinding activityContactBinding12 = ContactActivity.this.binding;
                if (activityContactBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding12 = null;
                }
                activityContactBinding12.c.setText(ContactActivity.this.getString(R.string.qc_text_375));
                ContactActivity.this.getViewModel().getLocalList().remove(position);
                DragRecyclerViewAdapter dragRecyclerViewAdapter5 = ContactActivity.this.adapter;
                if (dragRecyclerViewAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    dragRecyclerViewAdapter5 = null;
                }
                dragRecyclerViewAdapter5.notifyDataSetChanged();
                ActivityContactBinding activityContactBinding13 = ContactActivity.this.binding;
                if (activityContactBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding13 = null;
                }
                TextView textView5 = activityContactBinding13.k;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                String string4 = ContactActivity.this.getString(R.string.qc_text_467);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String str4 = String.format(string4, Arrays.copyOf(new Object[]{String.valueOf(ContactActivity.this.getViewModel().getLocalList().size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textView5.setText(str4);
                if (ContactActivity.this.getViewModel().getLocalList().size() > 0 || ContactActivity.this.type != 1) {
                    return;
                }
                ActivityContactBinding activityContactBinding14 = ContactActivity.this.binding;
                if (activityContactBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding14 = null;
                }
                ViewKt.visible(activityContactBinding14.e);
                ActivityContactBinding activityContactBinding15 = ContactActivity.this.binding;
                if (activityContactBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityContactBinding15 = null;
                }
                ViewKt.gone(activityContactBinding15.g);
                ActivityContactBinding activityContactBinding16 = ContactActivity.this.binding;
                if (activityContactBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityContactBinding10 = activityContactBinding16;
                }
                ViewKt.gone(activityContactBinding10.d);
            }
        });
    }
}
