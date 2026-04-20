package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ucenter.MoneySelectRuleView;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewFirstGoalSettingBinding implements ViewBinding {
    public final TextView A;
    public final ConstraintLayout a;
    public final Button b;
    public final MoneySelectRuleView c;
    public final MoneySelectRuleView d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;
    public final View i;
    public final MoneySelectRuleView j;
    public final MoneySelectRuleView k;
    public final MoneySelectRuleView l;
    public final TextView m;
    public final TextView n;
    public final TextView o;
    public final TextView p;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    private RecycleviewFirstGoalSettingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MoneySelectRuleView moneySelectRuleView, @NonNull MoneySelectRuleView moneySelectRuleView2, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5, @NonNull MoneySelectRuleView moneySelectRuleView3, @NonNull MoneySelectRuleView moneySelectRuleView4, @NonNull MoneySelectRuleView moneySelectRuleView5, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15) {
        this.a = constraintLayout;
        this.b = button;
        this.c = moneySelectRuleView;
        this.d = moneySelectRuleView2;
        this.e = view;
        this.f = view2;
        this.g = view3;
        this.h = view4;
        this.i = view5;
        this.j = moneySelectRuleView3;
        this.k = moneySelectRuleView4;
        this.l = moneySelectRuleView5;
        this.m = textView;
        this.n = textView2;
        this.o = textView3;
        this.p = textView4;
        this.q = textView5;
        this.r = textView6;
        this.s = textView7;
        this.t = textView8;
        this.u = textView9;
        this.v = textView10;
        this.w = textView11;
        this.x = textView12;
        this.y = textView13;
        this.z = textView14;
        this.A = textView15;
    }

    @NonNull
    public static RecycleviewFirstGoalSettingBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        int i = R.id.btn_over;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.distance_goal_select;
            MoneySelectRuleView moneySelectRuleView = (MoneySelectRuleView) ViewBindings.findChildViewById(view, i);
            if (moneySelectRuleView != null) {
                i = R.id.kcal_goal_select;
                MoneySelectRuleView moneySelectRuleView2 = (MoneySelectRuleView) ViewBindings.findChildViewById(view, i);
                if (moneySelectRuleView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.line_2))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.line_3))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.line_4))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.line_5))) != null) {
                    i = R.id.sleep_goal_select;
                    MoneySelectRuleView moneySelectRuleView3 = (MoneySelectRuleView) ViewBindings.findChildViewById(view, i);
                    if (moneySelectRuleView3 != null) {
                        i = R.id.sport_goal_select;
                        MoneySelectRuleView moneySelectRuleView4 = (MoneySelectRuleView) ViewBindings.findChildViewById(view, i);
                        if (moneySelectRuleView4 != null) {
                            i = R.id.step_goal_select;
                            MoneySelectRuleView moneySelectRuleView5 = (MoneySelectRuleView) ViewBindings.findChildViewById(view, i);
                            if (moneySelectRuleView5 != null) {
                                i = R.id.tv_distance_goal_value;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.tv_distance_title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_distance_value_unit;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_kcal_goal_value;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_kcal_title;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_kcal_value_unit;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_sleep_goal_value;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView7 != null) {
                                                            i = R.id.tv_sleep_title;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView8 != null) {
                                                                i = R.id.tv_sleep_value_unit;
                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView9 != null) {
                                                                    i = R.id.tv_sport_goal_value;
                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView10 != null) {
                                                                        i = R.id.tv_sport_title;
                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView11 != null) {
                                                                            i = R.id.tv_sport_value_unit;
                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView12 != null) {
                                                                                i = R.id.tv_step_goal;
                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView13 != null) {
                                                                                    i = R.id.tv_step_goal_value;
                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView14 != null) {
                                                                                        i = R.id.tv_step_value_unit;
                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView15 != null) {
                                                                                            return new RecycleviewFirstGoalSettingBinding((ConstraintLayout) view, button, moneySelectRuleView, moneySelectRuleView2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, moneySelectRuleView3, moneySelectRuleView4, moneySelectRuleView5, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewFirstGoalSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewFirstGoalSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_first_goal_setting, viewGroup, false);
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
