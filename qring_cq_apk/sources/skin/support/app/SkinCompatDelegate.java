package skin.support.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import skin.support.SkinCompatManager;
import skin.support.annotation.NonNull;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatDelegate implements LayoutInflater.Factory2 {
    public final Context a;
    public SkinCompatViewInflater b;
    public List c = new CopyOnWriteArrayList();

    private SkinCompatDelegate(Context context) {
        this.a = context;
    }

    public static SkinCompatDelegate create(Context context) {
        return new SkinCompatDelegate(context);
    }

    public void applySkin() {
        List list = this.c;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : this.c) {
            if (weakReference != null && weakReference.get() != null) {
                ((SkinCompatSupportable) weakReference.get()).applySkin();
            }
        }
    }

    public View createView(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        if (this.b == null) {
            this.b = new SkinCompatViewInflater();
        }
        Iterator<SkinWrapper> it = SkinCompatManager.getInstance().getWrappers().iterator();
        while (it.hasNext()) {
            Context contextWrapContext = it.next().wrapContext(this.a, view, attributeSet);
            if (contextWrapContext != null) {
                context = contextWrapContext;
            }
        }
        return this.b.createView(view, str, context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewCreateView = createView(view, str, context, attributeSet);
        if (viewCreateView == 0) {
            return null;
        }
        if (viewCreateView instanceof SkinCompatSupportable) {
            this.c.add(new WeakReference((SkinCompatSupportable) viewCreateView));
        }
        return viewCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewCreateView = createView(null, str, context, attributeSet);
        if (viewCreateView == 0) {
            return null;
        }
        if (viewCreateView instanceof SkinCompatSupportable) {
            this.c.add(new WeakReference((SkinCompatSupportable) viewCreateView));
        }
        return viewCreateView;
    }
}
