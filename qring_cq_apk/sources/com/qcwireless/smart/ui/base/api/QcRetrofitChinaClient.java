package com.qcwireless.smart.ui.base.api;

import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/base/api/QcRetrofitChinaClient;", "Lcom/qcwireless/smart/ui/base/api/BaseRetrofitClient;", "<init>", "()V", "Lokhttp3/OkHttpClient$Builder;", "builder", "", "handleBuilder", "(Lokhttp3/OkHttpClient$Builder;)V", "Lcom/qcwireless/smart/ui/base/api/QcService;", "c", "Lkotlin/Lazy;", "getService", "()Lcom/qcwireless/smart/ui/base/api/QcService;", "service", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQcRetrofitChinaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QcRetrofitChinaClient.kt\ncom/qcwireless/smart/ui/base/api/QcRetrofitChinaClient\n+ 2 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n*L\n1#1,30:1\n563#2:31\n*S KotlinDebug\n*F\n+ 1 QcRetrofitChinaClient.kt\ncom/qcwireless/smart/ui/base/api/QcRetrofitChinaClient\n*L\n17#1:31\n*E\n"})
public final class QcRetrofitChinaClient extends BaseRetrofitClient {
    public static final QcRetrofitChinaClient b = new QcRetrofitChinaClient();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy service = LazyKt.lazy(new Function0<QcService>() { // from class: com.qcwireless.smart.ui.base.api.QcRetrofitChinaClient$service$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QcService invoke() {
            return (QcService) QcRetrofitChinaClient.b.getService(QcService.class, "https://china.qcwxwire.com/qcwx/");
        }
    });

    private QcRetrofitChinaClient() {
    }

    @NotNull
    public final QcService getService() {
        return (QcService) service.getValue();
    }

    @Override // com.qcwireless.smart.ui.base.api.BaseRetrofitClient
    public void handleBuilder(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            builder.addInterceptor(new Interceptor() { // from class: com.qcwireless.smart.ui.base.api.QcRetrofitChinaClient$handleBuilder$$inlined$-addInterceptor$1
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
}
