package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.CircleFrameLayout;
import com.qcwireless.smart.ui.base.view.ColorPickerView;
import com.qcwireless.smart.ui.base.view.ConstraintRadioGroup;
import com.qcwireless.smart.ui.base.view.ProgressButton;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWatchFaceDiyBinding implements ViewBinding {
    public final RadioButton A;
    public final RadioButton B;
    public final SeekBar C;
    public final TextView D;
    public final View E;
    public final View F;
    public final ConstraintLayout a;
    public final ProgressButton b;
    public final ColorPickerView c;
    public final ConstraintRadioGroup d;
    public final ConstraintLayout e;
    public final RecyclerView f;
    public final RecyclerView g;
    public final ConstraintRadioGroup h;
    public final CircleFrameLayout i;
    public final Group j;
    public final Group k;
    public final ImageView l;
    public final ImageView m;
    public final ImageView n;
    public final TextView o;
    public final TextView p;
    public final TextView q;
    public final LinearLayout r;
    public final RadioButton s;
    public final RadioButton t;
    public final RadioButton u;
    public final RadioButton v;
    public final RadioButton w;
    public final RadioButton x;
    public final RadioButton y;
    public final RadioButton z;

    private FragmentWatchFaceDiyBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressButton progressButton, @NonNull ColorPickerView colorPickerView, @NonNull ConstraintRadioGroup constraintRadioGroup, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull ConstraintRadioGroup constraintRadioGroup2, @NonNull CircleFrameLayout circleFrameLayout, @NonNull Group group, @NonNull Group group2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull RadioButton radioButton, @NonNull RadioButton radioButton2, @NonNull RadioButton radioButton3, @NonNull RadioButton radioButton4, @NonNull RadioButton radioButton5, @NonNull RadioButton radioButton6, @NonNull RadioButton radioButton7, @NonNull RadioButton radioButton8, @NonNull RadioButton radioButton9, @NonNull RadioButton radioButton10, @NonNull SeekBar seekBar, @NonNull TextView textView4, @NonNull View view, @NonNull View view2) {
        this.a = constraintLayout;
        this.b = progressButton;
        this.c = colorPickerView;
        this.d = constraintRadioGroup;
        this.e = constraintLayout2;
        this.f = recyclerView;
        this.g = recyclerView2;
        this.h = constraintRadioGroup2;
        this.i = circleFrameLayout;
        this.j = group;
        this.k = group2;
        this.l = imageView;
        this.m = imageView2;
        this.n = imageView3;
        this.o = textView;
        this.p = textView2;
        this.q = textView3;
        this.r = linearLayout;
        this.s = radioButton;
        this.t = radioButton2;
        this.u = radioButton3;
        this.v = radioButton4;
        this.w = radioButton5;
        this.x = radioButton6;
        this.y = radioButton7;
        this.z = radioButton8;
        this.A = radioButton9;
        this.B = radioButton10;
        this.C = seekBar;
        this.D = textView4;
        this.E = view;
        this.F = view2;
    }

    @NonNull
    public static FragmentWatchFaceDiyBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.btn_diy_save;
        ProgressButton progressButton = (ProgressButton) ViewBindings.findChildViewById(view, i);
        if (progressButton != null) {
            i = R.id.color_picker;
            ColorPickerView colorPickerView = (ColorPickerView) ViewBindings.findChildViewById(view, i);
            if (colorPickerView != null) {
                i = R.id.color_radio_group;
                ConstraintRadioGroup constraintRadioGroup = (ConstraintRadioGroup) ViewBindings.findChildViewById(view, i);
                if (constraintRadioGroup != null) {
                    i = R.id.csl_diy;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.diy_face_recycler;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R.id.diy_needle_recycler;
                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView2 != null) {
                                i = R.id.diy_radio_group;
                                ConstraintRadioGroup constraintRadioGroup2 = (ConstraintRadioGroup) ViewBindings.findChildViewById(view, i);
                                if (constraintRadioGroup2 != null) {
                                    i = R.id.drag_layout;
                                    CircleFrameLayout circleFrameLayout = (CircleFrameLayout) ViewBindings.findChildViewById(view, i);
                                    if (circleFrameLayout != null) {
                                        i = R.id.group_1;
                                        Group group = (Group) ViewBindings.findChildViewById(view, i);
                                        if (group != null) {
                                            i = R.id.group_2;
                                            Group group2 = (Group) ViewBindings.findChildViewById(view, i);
                                            if (group2 != null) {
                                                i = R.id.image_camera;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView != null) {
                                                    i = R.id.image_watch_needle;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.image_watch_preview;
                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView3 != null) {
                                                            i = R.id.iv_image_light;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView != null) {
                                                                i = R.id.iv_image_show;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.iv_needle_show;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.layout_seekbar;
                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout != null) {
                                                                            i = R.id.rb_needle;
                                                                            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                            if (radioButton != null) {
                                                                                i = R.id.rb_number;
                                                                                RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                if (radioButton2 != null) {
                                                                                    i = R.id.rb_text1;
                                                                                    RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                    if (radioButton3 != null) {
                                                                                        i = R.id.rb_text2;
                                                                                        RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                        if (radioButton4 != null) {
                                                                                            i = R.id.rb_text3;
                                                                                            RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                            if (radioButton5 != null) {
                                                                                                i = R.id.rb_text4;
                                                                                                RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                if (radioButton6 != null) {
                                                                                                    i = R.id.rb_text5;
                                                                                                    RadioButton radioButton7 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                    if (radioButton7 != null) {
                                                                                                        i = R.id.rb_text6;
                                                                                                        RadioButton radioButton8 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (radioButton8 != null) {
                                                                                                            i = R.id.rb_text7;
                                                                                                            RadioButton radioButton9 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (radioButton9 != null) {
                                                                                                                i = R.id.rb_text8;
                                                                                                                RadioButton radioButton10 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                if (radioButton10 != null) {
                                                                                                                    i = R.id.seek_bar;
                                                                                                                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (seekBar != null) {
                                                                                                                        i = R.id.tv_color_title;
                                                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_out))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_out_camera))) != null) {
                                                                                                                            return new FragmentWatchFaceDiyBinding((ConstraintLayout) view, progressButton, colorPickerView, constraintRadioGroup, constraintLayout, recyclerView, recyclerView2, constraintRadioGroup2, circleFrameLayout, group, group2, imageView, imageView2, imageView3, textView, textView2, textView3, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6, radioButton7, radioButton8, radioButton9, radioButton10, seekBar, textView4, viewFindChildViewById, viewFindChildViewById2);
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
    public static FragmentWatchFaceDiyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentWatchFaceDiyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_watch_face_diy, viewGroup, false);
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
