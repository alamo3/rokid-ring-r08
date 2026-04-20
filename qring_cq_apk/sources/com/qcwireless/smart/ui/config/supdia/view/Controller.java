package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.qcwireless.smart.ui.config.supdia.SuperDialog;
import com.qcwireless.smart.ui.config.supdia.callback.CreateLayout;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContent;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentProgress;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentSingle;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterNegative;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositiveInput;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.values.DimenRes;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class Controller {
    public Context a;
    public Params b;
    public CreateLayout c;

    public static class Params implements Serializable {
        public FragmentActivity mActivity;
        public int mAnimStyle;
        public SuperDialog.ConfigDialog mConfigDialog;
        public DialogFragment mDialogFragment;
        public ProviderFooterNegative mFooterNegative;
        public ProviderFooterPositive mFooterPositive;
        public int[] mPadding;
        public ProviderContent mProviderContent;
        public ProviderHeader mProviderHeader;
        public int x;
        public int y;
        public int mGravity = 17;
        public boolean mCanceledOnTouchOutside = true;
        public boolean mCancelable = true;
        public int mRadius = 30;
        public float mAlpha = 1.0f;
        public int mBackgroundColor = -460552;
        public float mWidth = 0.9f;
        public int mItemsBottomMargin = 10;
        public View mAsDropDownAnchor = null;
        public int mAtLocationGravity = 0;
        public boolean isDimEnabled = true;

        public Params(FragmentActivity fragmentActivity) {
            this.mActivity = fragmentActivity;
        }

        private void setProviderContent(ProviderContent providerContent) {
            this.mProviderContent = providerContent;
        }

        private void setProviderFooterNegative(ProviderFooterNegative providerFooterNegative) {
            this.mFooterNegative = providerFooterNegative;
        }

        private void setProviderFooterPositive(ProviderFooterPositive providerFooterPositive) {
            this.mFooterPositive = providerFooterPositive;
        }

        private void setProviderHeader(ProviderHeader providerHeader) {
            this.mProviderHeader = providerHeader;
        }

        public void setContentInput(final String str, final int i, final int i2, final int i3, final int[] iArr) {
            setProviderContent(new ProviderContentInput() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.4
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput
                public int getHintTextColor() {
                    return -7368817;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput
                public int getInputHeight() {
                    int i4 = i3;
                    if (i4 > 0) {
                        return i4;
                    }
                    return 340;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput
                public int[] getMargins() {
                    int[] iArr2 = iArr;
                    return iArr2 != null ? iArr2 : DimenRes.b;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextColor() {
                    int i4 = i;
                    if (i4 != 0) {
                        return i4;
                    }
                    return -16777216;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentInput, com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public String getItems() {
                    return str;
                }
            });
        }

        public void setContentMultiple(final Object obj, final int i, final int i2, final int i3, final SuperDialog.OnItemClickListener onItemClickListener) {
            setProviderContent(new ProviderContentMultiple() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.3
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple
                public void dismiss() {
                    DialogFragment dialogFragment = Params.this.mDialogFragment;
                    if (dialogFragment != null) {
                        dialogFragment.dismiss();
                    }
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple
                public SuperDialog.OnItemClickListener getItemClickListener() {
                    return onItemClickListener;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple
                public int getItemHeight() {
                    int i4 = i3;
                    if (i4 > 0) {
                        return i4;
                    }
                    return 170;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentMultiple, com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public Object getItems() {
                    return obj;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextColor() {
                    int i4 = i;
                    return i4 != 0 ? i4 : super.getTextColor();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }
            });
        }

        public void setContentProgress(@DrawableRes final int i, final int i2, final int[] iArr) {
            setProviderContent(new ProviderContentProgress() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.5
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentProgress
                public int getHeight() {
                    int i3 = i2;
                    if (i3 != 0) {
                        return i3;
                    }
                    return 10;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentProgress
                public int[] getMargins() {
                    int[] iArr2 = iArr;
                    return iArr2 != null ? iArr2 : DimenRes.c;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentProgress
                public Drawable getProgressDrawable() {
                    if (i != 0) {
                        return Params.this.mActivity.getResources().getDrawable(i);
                    }
                    return null;
                }
            });
        }

        public void setContentSingle(final String str, final int i, final int i2, final int[] iArr) {
            setProviderContent(new ProviderContentSingle() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.2
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentSingle
                public int[] getPadding() {
                    int[] iArr2 = iArr;
                    return iArr2 != null ? iArr2 : DimenRes.a;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextColor() {
                    int i3 = i;
                    return i3 != 0 ? i3 : super.getTextColor();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public int getTextSize() {
                    int i3 = i2;
                    return i3 > 0 ? i3 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderContentSingle, com.qcwireless.smart.ui.config.supdia.callback.ProviderContent
                public String getItems() {
                    return str;
                }
            });
        }

        public void setNegativeButton(final String str, final int i, final int i2, final int i3, final SuperDialog.OnClickNegativeListener onClickNegativeListener) {
            setProviderFooterNegative(new ProviderFooterNegative() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.6
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public void dismiss() {
                    DialogFragment dialogFragment = Params.this.mDialogFragment;
                    if (dialogFragment != null) {
                        dialogFragment.dismiss();
                    }
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getHeight() {
                    int i4 = i3;
                    return i4 > 0 ? i4 : super.getHeight();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterNegative
                public SuperDialog.OnClickNegativeListener getOnNegativeListener() {
                    return onClickNegativeListener;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextColor() {
                    int i4 = i;
                    if (i4 != 0) {
                        return i4;
                    }
                    return -16745729;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.Provider
                public String getTitle() {
                    return str;
                }
            });
        }

        public void setPositiveButton(final String str, final int i, final int i2, final int i3, final SuperDialog.OnClickPositiveListener onClickPositiveListener) {
            setProviderFooterPositive(new ProviderFooterPositive() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.7
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public void dismiss() {
                    DialogFragment dialogFragment = Params.this.mDialogFragment;
                    if (dialogFragment != null) {
                        dialogFragment.dismiss();
                    }
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getHeight() {
                    int i4 = i3;
                    return i4 > 0 ? i4 : super.getHeight();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive
                public SuperDialog.OnClickPositiveListener getOnPositiveListener() {
                    return onClickPositiveListener;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive, com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextColor() {
                    int i4 = i;
                    return i4 != 0 ? i4 : super.getTextColor();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.Provider
                public String getTitle() {
                    return str;
                }
            });
        }

        public void setPositiveInputButton(final String str, final int i, final int i2, final int i3, final SuperDialog.OnClickPositiveInputListener onClickPositiveInputListener) {
            setProviderFooterPositive(new ProviderFooterPositiveInput() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.8
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public void dismiss() {
                    DialogFragment dialogFragment = Params.this.mDialogFragment;
                    if (dialogFragment != null) {
                        dialogFragment.dismiss();
                    }
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getHeight() {
                    int i4 = i3;
                    return i4 > 0 ? i4 : super.getHeight();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositiveInput
                public SuperDialog.OnClickPositiveInputListener getOnPositiveInputListener() {
                    return onClickPositiveInputListener;
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooterPositive, com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextColor() {
                    int i4 = i;
                    return i4 != 0 ? i4 : super.getTextColor();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderFooter
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.Provider
                public String getTitle() {
                    return str;
                }
            });
        }

        public void setTitle(final String str, final int i, final int i2, final int i3) {
            setProviderHeader(new ProviderHeader() { // from class: com.qcwireless.smart.ui.config.supdia.view.Controller.Params.1
                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader
                public int getHeight() {
                    int i4 = i3;
                    return i4 > 0 ? i4 : super.getHeight();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader
                public int getTextColor() {
                    int i4 = i;
                    return i4 != 0 ? i4 : super.getTextColor();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader
                public int getTextSize() {
                    int i4 = i2;
                    return i4 > 0 ? i4 : super.getTextSize();
                }

                @Override // com.qcwireless.smart.ui.config.supdia.callback.Provider
                public String getTitle() {
                    return str;
                }
            });
        }
    }

    public Controller(Params params) {
        this.a = params.mActivity.getApplicationContext();
        this.b = params;
    }

    public void apply() {
        CreateLayoutImpl createLayoutImpl = new CreateLayoutImpl(this.a, this.b);
        this.c = createLayoutImpl;
        if (this.b.mProviderHeader != null) {
            createLayoutImpl.buildHead();
        }
        ProviderContent providerContent = this.b.mProviderContent;
        if (providerContent != null && providerContent.getMode() == ProviderContent.Mode.MULTIPLE) {
            this.c.buildMultipleBody();
            Params params = this.b;
            if (params.mFooterNegative == null && params.mFooterPositive == null) {
                return;
            }
            this.c.buildMultipleFooter();
            return;
        }
        if (providerContent != null && providerContent.getMode() == ProviderContent.Mode.SINGLE) {
            this.c.buildSingleBody();
            Params params2 = this.b;
            if (params2.mFooterNegative == null && params2.mFooterPositive == null) {
                return;
            }
            this.c.buildSingleFooter();
            return;
        }
        if (providerContent != null && providerContent.getMode() == ProviderContent.Mode.INPUT) {
            View viewBuildInputBody = this.c.buildInputBody();
            Params params3 = this.b;
            if (params3.mFooterNegative == null && params3.mFooterPositive == null) {
                return;
            }
            this.c.buildInputFooter(viewBuildInputBody);
            return;
        }
        if (providerContent == null || providerContent.getMode() != ProviderContent.Mode.PROGRESSBAR) {
            return;
        }
        this.c.buildProgressBody();
        if (this.b.mFooterNegative != null) {
            this.c.buildSingleFooter();
        }
    }

    public View createView() {
        return this.c.buildView();
    }

    public void refreshProviderContent(Animation animation) {
        BodySingleView bodySingleView;
        ProviderContent providerContent = this.b.mProviderContent;
        if (providerContent != null && providerContent.getMode() == ProviderContent.Mode.MULTIPLE) {
            BodyMultipleView bodyMultipleView = (BodyMultipleView) this.c.findMultipleBody();
            if (bodyMultipleView != null) {
                bodyMultipleView.refreshItems();
            }
        } else if (providerContent != null && providerContent.getMode() == ProviderContent.Mode.SINGLE && (bodySingleView = (BodySingleView) this.c.findSingleBody()) != null) {
            bodySingleView.refreshText();
        }
        if (animation != null) {
            createView().startAnimation(animation);
        }
    }

    public void refreshProviderContentProgress(int i, int i2) {
        BodyProgressView bodyProgressView;
        ProviderContent providerContent = this.b.mProviderContent;
        if (providerContent == null || providerContent.getMode() != ProviderContent.Mode.PROGRESSBAR || (bodyProgressView = (BodyProgressView) this.c.findProgressBody()) == null) {
            return;
        }
        bodyProgressView.setProgress(i, i2);
    }
}
