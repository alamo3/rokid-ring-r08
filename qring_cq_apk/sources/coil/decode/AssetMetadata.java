package coil.decode;

import coil.annotation.ExperimentalCoilApi;
import coil.decode.ImageSource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcoil/decode/AssetMetadata;", "Lcoil/decode/ImageSource$Metadata;", "", "fileName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "coil-base_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@ExperimentalCoilApi
public final class AssetMetadata extends ImageSource.Metadata {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String fileName;

    public AssetMetadata(@NotNull String str) {
        this.fileName = str;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }
}
