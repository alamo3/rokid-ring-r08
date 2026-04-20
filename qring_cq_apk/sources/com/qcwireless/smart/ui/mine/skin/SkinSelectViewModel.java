package com.qcwireless.smart.ui.mine.skin;

import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.mine.skin.bean.SkinSelectBean;
import com.qcwireless.smart.ui.mine.skin.util.SkinType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/mine/skin/SkinSelectViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "<init>", "()V", "", "initData", "", "Lcom/qcwireless/smart/ui/mine/skin/bean/SkinSelectBean;", "a", "Ljava/util/List;", "getSkinList", "()Ljava/util/List;", "skinList", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SkinSelectViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List skinList = new ArrayList();

    @NotNull
    public final List<SkinSelectBean> getSkinList() {
        return this.skinList;
    }

    public final void initData() {
        this.skinList.clear();
        List list = this.skinList;
        SkinType.Companion companion = SkinType.INSTANCE;
        list.add(0, new SkinSelectBean(companion.getSkin_Default(), false));
        this.skinList.add(1, new SkinSelectBean(companion.getSkin_Pink(), false));
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        XLog.i(Integer.valueOf(companion2.getInstance().getSkinType()));
        int skinType = companion2.getInstance().getSkinType();
        if (skinType == companion.getSkin_Default()) {
            this.skinList.set(0, new SkinSelectBean(companion.getSkin_Default(), true));
        } else if (skinType == companion.getSkin_Pink()) {
            this.skinList.set(1, new SkinSelectBean(companion.getSkin_Pink(), true));
        }
    }
}
