package com.qcwireless.smart.ui.device.more.ecard;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.king.zxing.util.CodeUtils;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.bean.ECardEntity;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataQrCodeResponse;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityCardBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.more.ecard.CardActivity;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J)\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R+\u0010+\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u00102\u001a\u00020,2\u0006\u0010$\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/CardActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "parsePhoto", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "requestCode", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/graphics/Bitmap;", "inImage", "Landroid/net/Uri;", "getImageUri", "(Landroid/graphics/Bitmap;)Landroid/net/Uri;", "onResume", "a", "I", "REQUEST_CODE_PHOTO", "Lcom/qcwireless/smart/databinding/ActivityCardBinding;", "b", "Lcom/qcwireless/smart/databinding/ActivityCardBinding;", "binding", "", "c", "Ljava/lang/String;", "link", "<set-?>", "d", "Lkotlin/properties/ReadWriteProperty;", "getType", "()I", "setType", "(I)V", "type", "", "e", "getSupportCard", "()Z", "setSupportCard", "(Z)V", "supportCard", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CardActivity extends BaseActivity {
    public static final /* synthetic */ KProperty[] f = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CardActivity.class, "type", "getType()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CardActivity.class, "supportCard", "getSupportCard()Z", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int REQUEST_CODE_PHOTO = 2;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityCardBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String link;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ReadWriteProperty type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ReadWriteProperty supportCard;

    public CardActivity() {
        Delegates delegates = Delegates.a;
        this.type = delegates.notNull();
        this.supportCard = delegates.notNull();
    }

    private final boolean getSupportCard() {
        return ((Boolean) this.supportCard.getValue(this, f[1])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getType() {
        return ((Number) this.type.getValue(this, f[0])).intValue();
    }

    private final void parsePhoto(Intent data) {
        XLog.i(String.valueOf(data.getData()));
        if (data.getData() != null) {
            Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(data.getData()).signature(new ObjectKey(new DateUtil().getY_M_D_H_M())).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.more.ecard.CardActivity.parsePhoto.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                    super.onLoadFailed(errorDrawable);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull final Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    final CardActivity cardActivity = CardActivity.this;
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.device.more.ecard.CardActivity$parsePhoto$1$onResourceReady$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CardActivity.AnonymousClass1 anonymousClass1) {
                            invoke2(anonymousClass1);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CardActivity.AnonymousClass1 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            try {
                                Matrix matrix = new Matrix();
                                matrix.setScale(0.5f, 0.5f);
                                Bitmap bitmap = resource;
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), resource.getHeight(), matrix, true);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                final String strValueOf = String.valueOf(CodeUtils.parseQRCode(bitmapCreateBitmap));
                                XLog.i(strValueOf);
                                final Bitmap bitmapCreateQRCode = CodeUtils.createQRCode(strValueOf, 400, (Bitmap) null);
                                final CardActivity cardActivity2 = cardActivity;
                                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<CardActivity.AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.device.more.ecard.CardActivity$parsePhoto$1$onResourceReady$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(CardActivity.AnonymousClass1 anonymousClass1) {
                                        invoke2(anonymousClass1);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull CardActivity.AnonymousClass1 ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        ActivityCardBinding activityCardBinding = cardActivity2.binding;
                                        ActivityCardBinding activityCardBinding2 = null;
                                        if (activityCardBinding == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityCardBinding = null;
                                        }
                                        ViewKt.gone(activityCardBinding.e);
                                        ActivityCardBinding activityCardBinding3 = cardActivity2.binding;
                                        if (activityCardBinding3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityCardBinding3 = null;
                                        }
                                        activityCardBinding3.i.setBackground(new BitmapDrawable(cardActivity2.getResources(), bitmapCreateQRCode));
                                        cardActivity2.link = strValueOf;
                                        ActivityCardBinding activityCardBinding4 = cardActivity2.binding;
                                        if (activityCardBinding4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityCardBinding4 = null;
                                        }
                                        activityCardBinding4.b.setText(cardActivity2.getString(R.string.qc_text_4502));
                                        ActivityCardBinding activityCardBinding5 = cardActivity2.binding;
                                        if (activityCardBinding5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityCardBinding5 = null;
                                        }
                                        activityCardBinding5.b.setEnabled(true);
                                        ActivityCardBinding activityCardBinding6 = cardActivity2.binding;
                                        if (activityCardBinding6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            activityCardBinding6 = null;
                                        }
                                        ViewKt.visible(activityCardBinding6.b);
                                        ActivityCardBinding activityCardBinding7 = cardActivity2.binding;
                                        if (activityCardBinding7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        } else {
                                            activityCardBinding2 = activityCardBinding7;
                                        }
                                        ViewKt.gone(activityCardBinding2.c);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                final CardActivity cardActivity3 = cardActivity;
                                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<CardActivity.AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.device.more.ecard.CardActivity$parsePhoto$1$onResourceReady$1.2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(CardActivity.AnonymousClass1 anonymousClass1) {
                                        invoke2(anonymousClass1);
                                        return Unit.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull CardActivity.AnonymousClass1 ktxRunOnUi) {
                                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                        String string = cardActivity3.getString(R.string.qc_text_4504);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        GlobalKt.showToast$default(string, 0, 1, null);
                                    }
                                });
                            }
                        }
                    });
                }
            });
        } else {
            String string = getString(R.string.qc_text_4504);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    private final void setSupportCard(boolean z) {
        this.supportCard.setValue(this, f[1], Boolean.valueOf(z));
    }

    private final void setType(int i) {
        this.type.setValue(this, f[0], Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(CardActivity this$0, ECardEntity eCardEntity) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(eCardEntity);
        ActivityCardBinding activityCardBinding = null;
        if (eCardEntity.getDeviceError() == 1) {
            ActivityCardBinding activityCardBinding2 = this$0.binding;
            if (activityCardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding2 = null;
            }
            activityCardBinding2.b.setText(this$0.getString(R.string.qc_text_4502));
            ActivityCardBinding activityCardBinding3 = this$0.binding;
            if (activityCardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding3 = null;
            }
            activityCardBinding3.b.setEnabled(true);
            ActivityCardBinding activityCardBinding4 = this$0.binding;
            if (activityCardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding4 = null;
            }
            ViewKt.visible(activityCardBinding4.b);
            ActivityCardBinding activityCardBinding5 = this$0.binding;
            if (activityCardBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding5 = null;
            }
            ViewKt.gone(activityCardBinding5.c);
            String string = this$0.getString(R.string.qc_text_4504);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (eCardEntity.getDeviceError() == 0) {
            ActivityCardBinding activityCardBinding6 = this$0.binding;
            if (activityCardBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding6 = null;
            }
            activityCardBinding6.b.setEnabled(false);
            if (this$0.getSupportCard() && eCardEntity.getReadOrWrite() == 2 && eCardEntity.getType() < 128) {
                ActivityCardBinding activityCardBinding7 = this$0.binding;
                if (activityCardBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding7 = null;
                }
                ViewKt.gone(activityCardBinding7.b);
                ActivityCardBinding activityCardBinding8 = this$0.binding;
                if (activityCardBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityCardBinding = activityCardBinding8;
                }
                ViewKt.visible(activityCardBinding.c);
                return;
            }
            if (eCardEntity.getType() >= 128) {
                ActivityCardBinding activityCardBinding9 = this$0.binding;
                if (activityCardBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding9 = null;
                }
                activityCardBinding9.b.setText(this$0.getString(R.string.qc_text_4502));
                ActivityCardBinding activityCardBinding10 = this$0.binding;
                if (activityCardBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding10 = null;
                }
                activityCardBinding10.b.setEnabled(true);
            } else {
                ActivityCardBinding activityCardBinding11 = this$0.binding;
                if (activityCardBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding11 = null;
                }
                activityCardBinding11.b.setText(this$0.getString(R.string.qc_text_4508));
                ActivityCardBinding activityCardBinding12 = this$0.binding;
                if (activityCardBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding12 = null;
                }
                activityCardBinding12.b.setEnabled(false);
            }
            ActivityCardBinding activityCardBinding13 = this$0.binding;
            if (activityCardBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding13 = null;
            }
            ViewKt.visible(activityCardBinding13.b);
            ActivityCardBinding activityCardBinding14 = this$0.binding;
            if (activityCardBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCardBinding = activityCardBinding14;
            }
            ViewKt.gone(activityCardBinding.c);
            return;
        }
        if (eCardEntity.getType() == 255) {
            this$0.setSupportCard(eCardEntity.isSupport());
            if (eCardEntity.getType() != 255 || !eCardEntity.isSupport()) {
                ActivityCardBinding activityCardBinding15 = this$0.binding;
                if (activityCardBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding15 = null;
                }
                ViewKt.gone(activityCardBinding15.c);
                ActivityCardBinding activityCardBinding16 = this$0.binding;
                if (activityCardBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityCardBinding = activityCardBinding16;
                }
                ViewKt.visible(activityCardBinding.b);
                return;
            }
            String str = this$0.link;
            if (str == null || str.length() == 0) {
                ActivityCardBinding activityCardBinding17 = this$0.binding;
                if (activityCardBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding17 = null;
                }
                ViewKt.visible(activityCardBinding17.b);
                ActivityCardBinding activityCardBinding18 = this$0.binding;
                if (activityCardBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityCardBinding = activityCardBinding18;
                }
                ViewKt.gone(activityCardBinding.c);
                return;
            }
            ActivityCardBinding activityCardBinding19 = this$0.binding;
            if (activityCardBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding19 = null;
            }
            ViewKt.visible(activityCardBinding19.c);
            ActivityCardBinding activityCardBinding20 = this$0.binding;
            if (activityCardBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCardBinding = activityCardBinding20;
            }
            ViewKt.gone(activityCardBinding.b);
            return;
        }
        String url = eCardEntity.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (url.length() == 0) {
            ActivityCardBinding activityCardBinding21 = this$0.binding;
            if (activityCardBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding21 = null;
            }
            ViewKt.visible(activityCardBinding21.e);
            ActivityCardBinding activityCardBinding22 = this$0.binding;
            if (activityCardBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCardBinding22 = null;
            }
            ViewKt.visible(activityCardBinding22.b);
            ActivityCardBinding activityCardBinding23 = this$0.binding;
            if (activityCardBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCardBinding = activityCardBinding23;
            }
            ViewKt.gone(activityCardBinding.c);
            this$0.link = "";
            return;
        }
        Bitmap bitmapCreateQRCode = CodeUtils.createQRCode(eCardEntity.getUrl(), 400, (Bitmap) null);
        ActivityCardBinding activityCardBinding24 = this$0.binding;
        if (activityCardBinding24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding24 = null;
        }
        ViewKt.gone(activityCardBinding24.e);
        ActivityCardBinding activityCardBinding25 = this$0.binding;
        if (activityCardBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding25 = null;
        }
        activityCardBinding25.i.setBackground(new BitmapDrawable(this$0.getResources(), bitmapCreateQRCode));
        this$0.link = eCardEntity.getUrl();
        ActivityCardBinding activityCardBinding26 = this$0.binding;
        if (activityCardBinding26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding26 = null;
        }
        ViewKt.gone(activityCardBinding26.b);
        ActivityCardBinding activityCardBinding27 = this$0.binding;
        if (activityCardBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCardBinding = activityCardBinding27;
        }
        ViewKt.visible(activityCardBinding.c);
    }

    @NotNull
    public final Uri getImageUri(@NotNull Bitmap inImage) {
        Intrinsics.checkNotNullParameter(inImage, "inImage");
        inImage.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
        Uri uri = Uri.parse(MediaStore.Images.Media.insertImage(getContentResolver(), inImage, "Title", (String) null));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && data != null && requestCode == this.REQUEST_CODE_PHOTO) {
            parsePhoto(data);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCardBinding activityCardBindingInflate = ActivityCardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCardBindingInflate, "inflate(...)");
        this.binding = activityCardBindingInflate;
        if (activityCardBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBindingInflate = null;
        }
        ConstraintLayout root = activityCardBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BleOperateManager.getInstance().isConnected()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ActivityCardBinding activityCardBinding = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("type")) : null;
        Intrinsics.checkNotNull(numValueOf);
        setType(numValueOf.intValue());
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString("name") : null;
        ActivityCardBinding activityCardBinding2 = this.binding;
        if (activityCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding2 = null;
        }
        TextView textView = activityCardBinding2.f.h;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string2 = getString(R.string.qc_text_4503);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        ActivityCardBinding activityCardBinding3 = this.binding;
        if (activityCardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding3 = null;
        }
        TextView textView2 = activityCardBinding3.i;
        ActivityCardBinding activityCardBinding4 = this.binding;
        if (activityCardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding4 = null;
        }
        ImageView imageView = activityCardBinding4.e;
        ActivityCardBinding activityCardBinding5 = this.binding;
        if (activityCardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding5 = null;
        }
        Button button = activityCardBinding5.b;
        ActivityCardBinding activityCardBinding6 = this.binding;
        if (activityCardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding6 = null;
        }
        TextView textView3 = activityCardBinding6.j;
        ActivityCardBinding activityCardBinding7 = this.binding;
        if (activityCardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCardBinding7 = null;
        }
        GlobalKt.setOnClickListener(new View[]{textView2, imageView, button, textView3, activityCardBinding7.c}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.more.ecard.CardActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityCardBinding activityCardBinding8 = CardActivity.this.binding;
                ActivityCardBinding activityCardBinding9 = null;
                if (activityCardBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding8 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCardBinding8.i)) {
                    zAreEqual = true;
                } else {
                    ActivityCardBinding activityCardBinding10 = CardActivity.this.binding;
                    if (activityCardBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityCardBinding10 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(setOnClickListener, activityCardBinding10.e);
                }
                if (zAreEqual) {
                    Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    Intent intent = new Intent("android.intent.action.PICK", uri);
                    intent.setDataAndType(uri, "image/*");
                    CardActivity cardActivity = CardActivity.this;
                    cardActivity.startActivityForResult(intent, cardActivity.REQUEST_CODE_PHOTO);
                    return;
                }
                ActivityCardBinding activityCardBinding11 = CardActivity.this.binding;
                if (activityCardBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding11 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCardBinding11.b)) {
                    String str2 = CardActivity.this.link;
                    if (str2 == null || str2.length() == 0) {
                        String string3 = CardActivity.this.getString(R.string.qc_text_4505);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        return;
                    }
                    String str3 = CardActivity.this.link;
                    Intrinsics.checkNotNull(str3);
                    byte[] bytes = str3.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    if (bytes.length >= 160) {
                        String string4 = CardActivity.this.getString(R.string.qc_text_4504);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    } else {
                        ECardEntity eCardEntity = new ECardEntity();
                        eCardEntity.setType(CardActivity.this.getType());
                        eCardEntity.setUrl(CardActivity.this.link);
                        LargeDataHandler.getInstance().writeQrCode(eCardEntity);
                        return;
                    }
                }
                ActivityCardBinding activityCardBinding12 = CardActivity.this.binding;
                if (activityCardBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCardBinding12 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCardBinding12.c)) {
                    if (!BleOperateManager.getInstance().isConnected()) {
                        String string5 = CardActivity.this.getString(R.string.qc_text_75);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        GlobalKt.showToast$default(string5, 0, 1, null);
                    }
                    try {
                        CardActivity.this.link = "";
                        ECardEntity eCardEntity2 = new ECardEntity();
                        eCardEntity2.setType(CardActivity.this.getType() + 128);
                        eCardEntity2.setUrl("");
                        LargeDataHandler.getInstance().writeQrCode(eCardEntity2);
                        ActivityCardBinding activityCardBinding13 = CardActivity.this.binding;
                        if (activityCardBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityCardBinding13 = null;
                        }
                        ViewKt.visible(activityCardBinding13.e);
                        ActivityCardBinding activityCardBinding14 = CardActivity.this.binding;
                        if (activityCardBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityCardBinding14 = null;
                        }
                        activityCardBinding14.i.setBackground(SkinCompatResources.getDrawable(CardActivity.this, R.drawable.bg_rect_ffffff_corner_12));
                        ActivityCardBinding activityCardBinding15 = CardActivity.this.binding;
                        if (activityCardBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityCardBinding15 = null;
                        }
                        ViewKt.visible(activityCardBinding15.b);
                        ActivityCardBinding activityCardBinding16 = CardActivity.this.binding;
                        if (activityCardBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityCardBinding16 = null;
                        }
                        ViewKt.gone(activityCardBinding16.c);
                        ActivityCardBinding activityCardBinding17 = CardActivity.this.binding;
                        if (activityCardBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityCardBinding9 = activityCardBinding17;
                        }
                        activityCardBinding9.b.setEnabled(true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                ActivityCardBinding activityCardBinding18 = CardActivity.this.binding;
                if (activityCardBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityCardBinding9 = activityCardBinding18;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCardBinding9.j)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("type", CardActivity.this.getType());
                    CardActivity cardActivity2 = CardActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent2 = new Intent(cardActivity2, (Class<?>) ECardGuideActivity.class);
                    intent2.setFlags(1);
                    intent2.putExtras(bundle);
                    for (Pair pair : arrayList) {
                        if (pair != null) {
                            String str4 = (String) pair.getFirst();
                            Object second = pair.getSecond();
                            if (second instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).intValue()), "putExtra(...)");
                            } else if (second instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).byteValue()), "putExtra(...)");
                            } else if (second instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Character) second).charValue()), "putExtra(...)");
                            } else if (second instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).shortValue()), "putExtra(...)");
                            } else if (second instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Boolean) second).booleanValue()), "putExtra(...)");
                            } else if (second instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).longValue()), "putExtra(...)");
                            } else if (second instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).floatValue()), "putExtra(...)");
                            } else if (second instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, ((Number) second).doubleValue()), "putExtra(...)");
                            } else if (second instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (String) second), "putExtra(...)");
                            } else if (second instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (CharSequence) second), "putExtra(...)");
                            } else if (second instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Parcelable) second), "putExtra(...)");
                            } else if (second instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (boolean[]) second), "putExtra(...)");
                            } else if (second instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (byte[]) second), "putExtra(...)");
                            } else if (second instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (short[]) second), "putExtra(...)");
                            } else if (second instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (char[]) second), "putExtra(...)");
                            } else if (second instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (int[]) second), "putExtra(...)");
                            } else if (second instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (long[]) second), "putExtra(...)");
                            } else if (second instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (float[]) second), "putExtra(...)");
                            } else if (second instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (double[]) second), "putExtra(...)");
                            } else if (second instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Bundle) second), "putExtra(...)");
                            } else if (second instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str4, (Parcelable) second), "putExtra(...)");
                            } else {
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    cardActivity2.startActivity(intent2);
                }
            }
        });
        LargeDataHandler.getInstance().readQrCode(getType(), new ILargeDataQrCodeResponse() { // from class: com.realsil.sdk.bbpro.s5.a
            @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataQrCodeResponse
            public final void qrCode(ECardEntity eCardEntity) {
                CardActivity.setupViews$lambda$1(this.a, eCardEntity);
            }
        });
        LargeDataHandler.getInstance().writeQrCodeWithType();
        ActivityCardBinding activityCardBinding8 = this.binding;
        if (activityCardBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCardBinding = activityCardBinding8;
        }
        activityCardBinding.b.setEnabled(true);
    }
}
