package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSportItemView;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewItemGpsDetailBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSportItemView b;
    public final QSportItemView c;
    public final QSportItemView d;
    public final Group e;
    public final ImageView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final TextView i;
    public final QSportItemView j;
    public final TextView k;
    public final TextView l;

    private RecycleviewItemGpsDetailBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSportItemView qSportItemView, @NonNull QSportItemView qSportItemView2, @NonNull QSportItemView qSportItemView3, @NonNull Group group, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull QSportItemView qSportItemView4, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = constraintLayout;
        this.b = qSportItemView;
        this.c = qSportItemView2;
        this.d = qSportItemView3;
        this.e = group;
        this.f = imageView;
        this.g = constraintLayout2;
        this.h = textView;
        this.i = textView2;
        this.j = qSportItemView4;
        this.k = textView3;
        this.l = textView4;
    }

    @NonNull
    public static RecycleviewItemGpsDetailBinding bind(@NonNull View view) {
        int i = R.id.detail_0;
        QSportItemView qSportItemView = (QSportItemView) ViewBindings.findChildViewById(view, i);
        if (qSportItemView != null) {
            i = R.id.detail_1;
            QSportItemView qSportItemView2 = (QSportItemView) ViewBindings.findChildViewById(view, i);
            if (qSportItemView2 != null) {
                i = R.id.detail_2;
                QSportItemView qSportItemView3 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                if (qSportItemView3 != null) {
                    i = R.id.group_sport_detail;
                    Group group = (Group) ViewBindings.findChildViewById(view, i);
                    if (group != null) {
                        i = R.id.image_click;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R.id.line_1;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.sport_type_image;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.total_days;
                                    QSportItemView qSportItemView4 = (QSportItemView) ViewBindings.findChildViewById(view, i);
                                    if (qSportItemView4 != null) {
                                        i = R.id.tv_gps_start_time;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_title_1;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                return new RecycleviewItemGpsDetailBinding(constraintLayout, qSportItemView, qSportItemView2, qSportItemView3, group, imageView, constraintLayout, textView, textView2, qSportItemView4, textView3, textView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewItemGpsDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewItemGpsDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_item_gps_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
