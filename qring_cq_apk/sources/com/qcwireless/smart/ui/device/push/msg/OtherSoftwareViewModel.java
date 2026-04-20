package com.qcwireless.smart.ui.device.push.msg;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.MessagePushEntity;
import com.qcwireless.smart.ui.device.push.MessagePushRepository;
import com.qcwireless.smart.ui.device.push.msg.MessagePushViewModel;
import com.qcwireless.smart.ui.me.push.bean.SoftwarePush;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/device/push/msg/OtherSoftwareViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;", "mpRepository", "<init>", "(Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;)V", "Landroid/app/Activity;", "activity", "", "queryOpenSoftWare", "(Landroid/app/Activity;)V", "Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;", "entity", "saveBean", "(Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;)V", "a", "Lcom/qcwireless/smart/ui/device/push/MessagePushRepository;", "", "b", "Ljava/util/List;", "getSoftList", "()Ljava/util/List;", "softList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/push/msg/MessagePushViewModel$MessagePushUI;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OtherSoftwareViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MessagePushRepository mpRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List softList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    public OtherSoftwareViewModel(@NotNull MessagePushRepository mpRepository) {
        Intrinsics.checkNotNullParameter(mpRepository, "mpRepository");
        this.mpRepository = mpRepository;
        this.softList = new ArrayList();
        this._uiState = new MutableLiveData();
    }

    @NotNull
    public final List<SoftwarePush> getSoftList() {
        return this.softList;
    }

    @NotNull
    public final LiveData<MessagePushViewModel.MessagePushUI> getUiState() {
        return this._uiState;
    }

    public final void queryOpenSoftWare(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<OtherSoftwareViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.OtherSoftwareViewModel.queryOpenSoftWare.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OtherSoftwareViewModel otherSoftwareViewModel) {
                invoke2(otherSoftwareViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull OtherSoftwareViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                PackageManager packageManager = activity.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.LAUNCHER");
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    String string = resolveInfo.activityInfo.loadLabel(packageManager).toString();
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    String str = activityInfo.packageName;
                    Drawable drawableLoadIcon = activityInfo.loadIcon(packageManager);
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(drawableLoadIcon);
                    arrayList2.add(new SoftwarePush(string, str, false, drawableLoadIcon));
                }
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ktxRunOnBgSingle._uiState.postValue(new MessagePushViewModel.MessagePushUI(true, arrayList));
                        return;
                    }
                    SoftwarePush softwarePush = (SoftwarePush) it.next();
                    MessagePushEntity messagePushEntityQueryByPackageName = ktxRunOnBgSingle.mpRepository.queryByPackageName(softwarePush.getPackageName());
                    if (messagePushEntityQueryByPackageName == null) {
                        arrayList.add(new SoftwarePush(softwarePush.getName(), softwarePush.getPackageName(), false, softwarePush.getIcon()));
                    } else if (messagePushEntityQueryByPackageName.getOpen() == 3) {
                        arrayList.add(new SoftwarePush(softwarePush.getName(), softwarePush.getPackageName(), messagePushEntityQueryByPackageName.getOpen() == 3, softwarePush.getIcon()));
                    }
                }
            }
        });
    }

    public final void saveBean(@NotNull final SoftwarePush entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<OtherSoftwareViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.push.msg.OtherSoftwareViewModel.saveBean.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OtherSoftwareViewModel otherSoftwareViewModel) {
                invoke2(otherSoftwareViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull OtherSoftwareViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (entity.getSwitch()) {
                    ktxRunOnBgSingle.mpRepository.saveData(new MessagePushEntity(entity.getPackageName(), 3));
                } else {
                    ktxRunOnBgSingle.mpRepository.deleteByPackageName(entity.getPackageName());
                }
            }
        });
    }
}
