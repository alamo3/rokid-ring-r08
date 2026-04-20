package androidx.health.platform.client.request;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.impl.data.SharedMemory27Impl;
import androidx.health.platform.client.proto.InvalidProtocolBufferException;
import androidx.health.platform.client.proto.RequestProto;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\t\u0010\u0018R!\u0010\u001f\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Landroidx/health/platform/client/request/RequestContext;", "Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/RequestProto$RequestContext;", "", "callingPackage", "", "sdkVersion", "permissionToken", "", "isInForeground", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "c", "Ljava/lang/String;", "getCallingPackage", "()Ljava/lang/String;", "d", "I", "getSdkVersion", "()I", "e", "getPermissionToken", "f", "Z", "()Z", "g", "Lkotlin/Lazy;", "getProto", "()Landroidx/health/platform/client/proto/RequestProto$RequestContext;", "getProto$annotations", "()V", "proto", "h", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nRequestContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestContext.kt\nandroidx/health/platform/client/request/RequestContext\n+ 2 ProtoParcelable.kt\nandroidx/health/platform/client/impl/data/ProtoParcelable$Companion\n*L\n1#1,53:1\n72#2:54\n*S KotlinDebug\n*F\n+ 1 RequestContext.kt\nandroidx/health/platform/client/request/RequestContext\n*L\n46#1:54\n*E\n"})
public final class RequestContext extends ProtoParcelable<RequestProto.RequestContext> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String callingPackage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int sdkVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String permissionToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isInForeground;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy proto;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<RequestContext> CREATOR = new Parcelable.Creator<RequestContext>() { // from class: androidx.health.platform.client.request.RequestContext$special$$inlined$newCreator$connect_client_release$1
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r5v7, types: [androidx.health.platform.client.impl.data.ProtoParcelable, androidx.health.platform.client.request.RequestContext] */
        @Override // android.os.Parcelable.Creator
        @SuppressLint({"NewApi"})
        public RequestContext createFromParcel(Parcel source) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(source, "source");
            int i = source.readInt();
            if (i != 0) {
                if (i == 1) {
                    return (ProtoParcelable) SharedMemory27Impl.a.parseParcelUsingSharedMemory(source, new Function1<byte[], RequestContext>() { // from class: androidx.health.platform.client.request.RequestContext$special$$inlined$newCreator$connect_client_release$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final RequestContext invoke(byte[] it) throws InvalidProtocolBufferException {
                            Intrinsics.checkNotNullParameter(it, "it");
                            RequestProto.RequestContext from = RequestProto.RequestContext.parseFrom(it);
                            String callingPackage = from.getCallingPackage();
                            Intrinsics.checkNotNullExpressionValue(callingPackage, "callingPackage");
                            return new RequestContext(callingPackage, from.getSdkVersion(), from.getPermissionToken(), from.getIsInForeground());
                        }
                    });
                }
                throw new IllegalArgumentException("Unknown storage: " + i);
            }
            byte[] bArrCreateByteArray = source.createByteArray();
            if (bArrCreateByteArray == null) {
                return null;
            }
            RequestProto.RequestContext from = RequestProto.RequestContext.parseFrom(bArrCreateByteArray);
            String callingPackage = from.getCallingPackage();
            Intrinsics.checkNotNullExpressionValue(callingPackage, "callingPackage");
            return new RequestContext(callingPackage, from.getSdkVersion(), from.getPermissionToken(), from.getIsInForeground());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestContext[] newArray(int size) {
            return new RequestContext[size];
        }
    };

    public RequestContext(@NotNull String callingPackage, int i, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(callingPackage, "callingPackage");
        this.callingPackage = callingPackage;
        this.sdkVersion = i;
        this.permissionToken = str;
        this.isInForeground = z;
        this.proto = LazyKt.lazy(new Function0<RequestProto.RequestContext>() { // from class: androidx.health.platform.client.request.RequestContext$proto$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RequestProto.RequestContext invoke() {
                RequestContext requestContext = this.this$0;
                RequestProto.RequestContext.Builder sdkVersion = RequestProto.RequestContext.newBuilder().setCallingPackage(requestContext.getCallingPackage()).setSdkVersion(requestContext.getSdkVersion());
                String permissionToken = requestContext.getPermissionToken();
                if (permissionToken != null) {
                    sdkVersion.setPermissionToken(permissionToken);
                }
                return sdkVersion.setIsInForeground(requestContext.getIsInForeground()).build();
            }
        });
    }

    public static /* synthetic */ void getProto$annotations() {
    }

    @NotNull
    public final String getCallingPackage() {
        return this.callingPackage;
    }

    @Nullable
    public final String getPermissionToken() {
        return this.permissionToken;
    }

    public final int getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: isInForeground, reason: from getter */
    public final boolean getIsInForeground() {
        return this.isInForeground;
    }

    @Override // androidx.health.platform.client.impl.data.ProtoData
    @NotNull
    public RequestProto.RequestContext getProto() {
        Object value = this.proto.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-proto>(...)");
        return (RequestProto.RequestContext) value;
    }
}
