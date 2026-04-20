package com.qcwireless.smart.ui.mine.chat.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/dialog/GuideDialogPager;", "Landroidx/fragment/app/DialogFragment;", "Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;", "<init>", "()V", "", "setupIndicators", "", "index", "setCurrentIndicator", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "position", "Landroidx/fragment/app/Fragment;", "getFragmentAt", "(I)Landroidx/fragment/app/Fragment;", "onNavigate", "onClose", "Landroidx/viewpager2/widget/ViewPager2;", "a", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lcom/qcwireless/smart/ui/mine/chat/dialog/PagerGuideAdapter;", "b", "Lcom/qcwireless/smart/ui/mine/chat/dialog/PagerGuideAdapter;", "pagerAdapter", "Landroid/widget/LinearLayout;", "c", "Landroid/widget/LinearLayout;", "indicatorContainer", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GuideDialogPager extends DialogFragment implements OnPage2InteractionListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PagerGuideAdapter pagerAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public LinearLayout indicatorContainer;

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentIndicator(int index) {
        LinearLayout linearLayout = this.indicatorContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LinearLayout linearLayout2 = this.indicatorContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                linearLayout2 = null;
            }
            View childAt = linearLayout2.getChildAt(i);
            if (i == index) {
                childAt.setBackground(SkinCompatResources.getDrawable(getContext(), R.mipmap.bg_guide_1));
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.width = 60;
                childAt.setLayoutParams(layoutParams2);
            } else {
                childAt.setBackground(SkinCompatResources.getDrawable(getContext(), R.mipmap.bg_guide_2));
                ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.width = 20;
                childAt.setLayoutParams(layoutParams4);
            }
        }
    }

    private final void setupIndicators() {
        LinearLayout linearLayout = this.indicatorContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.chat.dialog.PagerGuideAdapter");
        int itemCount = ((PagerGuideAdapter) adapter).getItemCount();
        for (int i = 0; i < itemCount; i++) {
            View view = new View(getActivity());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(20, 20);
            layoutParams.setMarginEnd(20);
            view.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = this.indicatorContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(view);
        }
    }

    @Nullable
    public final Fragment getFragmentAt(int position) {
        PagerGuideAdapter pagerGuideAdapter = this.pagerAdapter;
        if (pagerGuideAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerGuideAdapter = null;
        }
        return pagerGuideAdapter.getFragmentAtPosition(position);
    }

    @Override // com.qcwireless.smart.ui.mine.chat.dialog.OnPage2InteractionListener
    public void onClose() {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        dialogOnCreateDialog.setContentView(R.layout.dialog_pager_guide);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_pager_guide, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.indicatorContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.indicatorContainer = (LinearLayout) viewFindViewById2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.pagerAdapter = new PagerGuideAdapter(fragmentActivityRequireActivity);
        ViewPager2 viewPager2 = this.viewPager;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        PagerGuideAdapter pagerGuideAdapter = this.pagerAdapter;
        if (pagerGuideAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            pagerGuideAdapter = null;
        }
        viewPager2.setAdapter(pagerGuideAdapter);
        setupIndicators();
        setCurrentIndicator(0);
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager22 = viewPager23;
        }
        viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.qcwireless.smart.ui.mine.chat.dialog.GuideDialogPager.onCreateView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                LinearLayout linearLayout = null;
                if (state > 0) {
                    LinearLayout linearLayout2 = GuideDialogPager.this.indicatorContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    ViewKt.visible(linearLayout);
                    return;
                }
                LinearLayout linearLayout3 = GuideDialogPager.this.indicatorContainer;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                } else {
                    linearLayout = linearLayout3;
                }
                ViewKt.gone(linearLayout);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                GuideDialogPager.this.setCurrentIndicator(position);
            }
        });
        Fragment fragmentAt = getFragmentAt(5);
        Intrinsics.checkNotNull(fragmentAt, "null cannot be cast to non-null type com.qcwireless.smart.ui.mine.chat.dialog.Guide6Page1Fragment");
        ((Guide6Page1Fragment) fragmentAt).setListener(this);
        return viewInflate;
    }

    @Override // com.qcwireless.smart.ui.mine.chat.dialog.OnPage2InteractionListener
    public void onNavigate() {
    }
}
