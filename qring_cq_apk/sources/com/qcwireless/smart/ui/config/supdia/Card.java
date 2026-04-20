package com.qcwireless.smart.ui.config.supdia;

import android.widget.Toolbar;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface Card {
    OptionView build();

    Card colorTitle(@ColorRes int i);

    Card menuItem(@AnyRes int i);

    Card setAdditionalItem(@NotNull OptionViewAdditional optionViewAdditional);

    Card setAutoAnimation(boolean z);

    Card setCardRadius(float f);

    Card setDuration(long j);

    Card setSwipeToDismiss(boolean z);

    Card subTitle(@NotNull String str);

    Card title(@NotNull String str);

    Card toolbarColor(@ColorRes int i);

    Card toolbarListener(@NotNull Toolbar.OnMenuItemClickListener onMenuItemClickListener);
}
