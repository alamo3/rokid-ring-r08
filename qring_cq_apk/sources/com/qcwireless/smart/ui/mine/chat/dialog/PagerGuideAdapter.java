package com.qcwireless.smart.ui.mine.chat.dialog;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qcwireless.smart.ui.base.BaseFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/dialog/PagerGuideAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "", "showBtn", "", "setData", "(Z)V", "", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getFragmentAtPosition", "getItemCount", "()I", "", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "i", "Ljava/util/List;", "getFragmentList", "()Ljava/util/List;", "setFragmentList", "(Ljava/util/List;)V", "fragmentList", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PagerGuideAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List fragmentList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerGuideAdapter(@NotNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.fragmentList = CollectionsKt.listOf((Object[]) new BaseFragment[]{new Guide1Page1Fragment(), new Guide2Page1Fragment(), new Guide3Page2Fragment(), new Guide4Page1Fragment(), new Guide5Page1Fragment(), new Guide6Page1Fragment()});
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        return (Fragment) this.fragmentList.get(position);
    }

    @Nullable
    public final Fragment getFragmentAtPosition(int position) {
        return (Fragment) CollectionsKt.getOrNull(this.fragmentList, position);
    }

    @NotNull
    public final List<BaseFragment> getFragmentList() {
        return this.fragmentList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 6;
    }

    public final void setData(boolean showBtn) {
        if (showBtn) {
            return;
        }
        this.fragmentList = CollectionsKt.listOf((Object[]) new BaseFragment[]{new Guide1Page1Fragment(), new Guide2Page1Fragment(), new Guide3Page1Fragment(), new Guide4Page1Fragment(), new Guide5Page1Fragment(), new Guide7Page1Fragment()});
    }

    public final void setFragmentList(@NotNull List<? extends BaseFragment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fragmentList = list;
    }
}
