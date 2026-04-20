package com.qcwireless.smart.ui.home.muslim;

import android.view.View;
import android.widget.ImageView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityQuranChapterDetailBinding;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.home.muslim.vm.LanguageUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "chapter", "Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuranChapterDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuranChapterDetailActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranChapterDetailActivity$observer$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,79:1\n1872#2,3:80\n262#3,2:83\n*S KotlinDebug\n*F\n+ 1 QuranChapterDetailActivity.kt\ncom/qcwireless/smart/ui/home/muslim/QuranChapterDetailActivity$observer$1$1\n*L\n41#1:80,3\n48#1:83,2\n*E\n"})
public final class QuranChapterDetailActivity$observer$1$1 extends Lambda implements Function1<QuranEntity, Unit> {
    final /* synthetic */ QuranChapterDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuranChapterDetailActivity$observer$1$1(QuranChapterDetailActivity quranChapterDetailActivity) {
        super(1);
        this.this$0 = quranChapterDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(QuranEntity model, QuranChapterDetailActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(model, "$model");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (model.isCollection()) {
            model.setCollection(false);
            this$0.getMViewModel().updateQuranCollectionStatus(model.getContentUUid(), false);
        } else {
            model.setCollection(true);
            this$0.getMViewModel().updateQuranCollectionStatus(model.getContentUUid(), true);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QuranEntity quranEntity) {
        invoke2(quranEntity);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable final QuranEntity quranEntity) {
        if (quranEntity != null) {
            final QuranChapterDetailActivity quranChapterDetailActivity = this.this$0;
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding = quranChapterDetailActivity.binding;
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding2 = null;
            if (activityQuranChapterDetailBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityQuranChapterDetailBinding = null;
            }
            activityQuranChapterDetailBinding.e.h.setText(LanguageUtilsKt.getQuranTitleByLanguage(quranEntity));
            List<String> quranContentByLanguage = LanguageUtilsKt.getQuranContentByLanguage(quranEntity);
            if (!quranContentByLanguage.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (Object obj : quranContentByLanguage) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    sb.append(i2);
                    sb.append(".");
                    sb.append((String) obj);
                    sb.append("\n");
                    i = i2;
                }
                ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding3 = quranChapterDetailActivity.binding;
                if (activityQuranChapterDetailBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityQuranChapterDetailBinding3 = null;
                }
                activityQuranChapterDetailBinding3.f.setText(sb.toString());
            }
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding4 = quranChapterDetailActivity.binding;
            if (activityQuranChapterDetailBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityQuranChapterDetailBinding4 = null;
            }
            ImageView ivCollection = activityQuranChapterDetailBinding4.c;
            Intrinsics.checkNotNullExpressionValue(ivCollection, "ivCollection");
            ivCollection.setVisibility(quranEntity.isCollection() ? 0 : 8);
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding5 = quranChapterDetailActivity.binding;
            if (activityQuranChapterDetailBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityQuranChapterDetailBinding5 = null;
            }
            activityQuranChapterDetailBinding5.e.f.setImageResource(quranEntity.isCollection() ? R.mipmap.ic_quran_delete_collection : R.mipmap.ic_quran_add_collection);
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding6 = quranChapterDetailActivity.binding;
            if (activityQuranChapterDetailBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityQuranChapterDetailBinding6 = null;
            }
            ViewKt.visible(activityQuranChapterDetailBinding6.e.f);
            ActivityQuranChapterDetailBinding activityQuranChapterDetailBinding7 = quranChapterDetailActivity.binding;
            if (activityQuranChapterDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityQuranChapterDetailBinding2 = activityQuranChapterDetailBinding7;
            }
            activityQuranChapterDetailBinding2.e.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.home.muslim.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuranChapterDetailActivity$observer$1$1.invoke$lambda$2$lambda$1(quranEntity, quranChapterDetailActivity, view);
                }
            });
        }
    }
}
