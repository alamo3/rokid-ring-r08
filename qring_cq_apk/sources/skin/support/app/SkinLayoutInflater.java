package skin.support.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import skin.support.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface SkinLayoutInflater {
    View createView(@NonNull Context context, String str, @NonNull AttributeSet attributeSet);
}
