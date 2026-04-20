package androidx.core.view.autofill;

import android.view.autofill.AutofillId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.realsil.sdk.bbpro.vendor.VendorConstants;

/* JADX INFO: loaded from: classes.dex */
public class AutofillIdCompat {
    public final Object a;

    @RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
    private AutofillIdCompat(@NonNull AutofillId autofillId) {
        this.a = autofillId;
    }

    @NonNull
    @RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
    public static AutofillIdCompat toAutofillIdCompat(@NonNull AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    @NonNull
    @RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
    public AutofillId toAutofillId() {
        return (AutofillId) this.a;
    }
}
