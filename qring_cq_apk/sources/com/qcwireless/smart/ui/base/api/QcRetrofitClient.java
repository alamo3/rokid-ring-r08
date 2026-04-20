package com.qcwireless.smart.ui.base.api;

import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0014J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/base/api/QcRetrofitClient;", "Lcom/qcwireless/smart/ui/base/api/BaseRetrofitClient;", "()V", "handleBuilder", "", "builder", "Lokhttp3/OkHttpClient$Builder;", "serverSwitching", "Lcom/qcwireless/smart/ui/base/api/QcService;", "hw", "", "service", "isUploadPhoto", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQcRetrofitClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QcRetrofitClient.kt\ncom/qcwireless/smart/ui/base/api/QcRetrofitClient\n+ 2 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n*L\n1#1,65:1\n563#2:66\n*S KotlinDebug\n*F\n+ 1 QcRetrofitClient.kt\ncom/qcwireless/smart/ui/base/api/QcRetrofitClient\n*L\n50#1:66\n*E\n"})
public final class QcRetrofitClient extends BaseRetrofitClient {
    public static final QcRetrofitClient b = new QcRetrofitClient();

    private QcRetrofitClient() {
    }

    private final QcService serverSwitching(boolean hw) {
        return hw ? (QcService) getService(QcService.class, "https://api1.qcwxkjvip.com/qcwx/") : (QcService) getService(QcService.class, "https://china.qcwxwire.com/qcwx/");
    }

    public static /* synthetic */ QcService service$default(QcRetrofitClient qcRetrofitClient, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return qcRetrofitClient.service(z);
    }

    @Override // com.qcwireless.smart.ui.base.api.BaseRetrofitClient
    public void handleBuilder(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            builder.addInterceptor(new Interceptor() { // from class: com.qcwireless.smart.ui.base.api.QcRetrofitClient$handleBuilder$$inlined$-addInterceptor$1
                @Override // okhttp3.Interceptor
                @NotNull
                public final Response intercept(@NotNull Interceptor.Chain chain) {
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    return chain.proceed(chain.request().newBuilder().addHeader("token", UserConfig.INSTANCE.getInstance().getUserToken()).build());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final QcService service(boolean isUploadPhoto) {
        return isUploadPhoto ? (QcService) getService(QcService.class, "https://api2.qcwxkjvip.com/qcwx/") : QCApplication.INSTANCE.getGetInstance().getPingHwServer() ? serverSwitching(true) : serverSwitching(false);
    }
}
