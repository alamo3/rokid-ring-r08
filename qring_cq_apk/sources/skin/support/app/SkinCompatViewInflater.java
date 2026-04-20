package skin.support.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import skin.support.SkinCompatManager;
import skin.support.annotation.NonNull;
import skin.support.annotation.Nullable;
import skin.support.collection.ArrayMap;
import skin.support.view.ViewCompat;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatViewInflater {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final String[] d = {"android.widget.", "android.view.", "android.webkit."};
    public static final Map e = new ArrayMap();
    public final Object[] a = new Object[2];

    public static class DeclaredOnClickListener implements View.OnClickListener {
        public final View a;
        public final String b;
        public Method c;
        public Context d;

        public DeclaredOnClickListener(@NonNull View view, @NonNull String str) {
            this.a = view;
            this.b = str;
        }

        @NonNull
        private void resolveMethod(@Nullable Context context, @NonNull String str) {
            String str2;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.b, View.class)) != null) {
                        this.c = method;
                        this.d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.a.getId();
            if (id == -1) {
                str2 = "";
            } else {
                str2 = " with id '" + this.a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.a.getClass() + str2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NonNull View view) {
            if (this.c == null) {
                resolveMethod(this.a.getContext(), this.b);
            }
            try {
                this.c.invoke(this.d, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    private void checkOnClickListener(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && ViewCompat.hasOnClickListeners(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new DeclaredOnClickListener(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private View createViewFromHackInflater(Context context, String str, AttributeSet attributeSet) {
        Iterator<SkinLayoutInflater> it = SkinCompatManager.getInstance().getHookInflaters().iterator();
        View viewCreateView = null;
        while (it.hasNext() && (viewCreateView = it.next().createView(context, str, attributeSet)) == null) {
        }
        return viewCreateView;
    }

    private View createViewFromInflater(Context context, String str, AttributeSet attributeSet) {
        Iterator<SkinLayoutInflater> it = SkinCompatManager.getInstance().getInflaters().iterator();
        View viewCreateView = null;
        while (it.hasNext() && (viewCreateView = it.next().createView(context, str, attributeSet)) == null) {
        }
        return viewCreateView;
    }

    public final View createView(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewCreateViewFromHackInflater = createViewFromHackInflater(context, str, attributeSet);
        if (viewCreateViewFromHackInflater == null) {
            viewCreateViewFromHackInflater = createViewFromInflater(context, str, attributeSet);
        }
        if (viewCreateViewFromHackInflater == null) {
            viewCreateViewFromHackInflater = createViewFromTag(context, str, attributeSet);
        }
        if (viewCreateViewFromHackInflater != null) {
            checkOnClickListener(viewCreateViewFromHackInflater, attributeSet);
        }
        return viewCreateViewFromHackInflater;
    }

    public View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if ("view".equals(str)) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return createView(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = d;
                if (i >= strArr.length) {
                    return null;
                }
                View viewCreateView = createView(context, str, strArr[i]);
                if (viewCreateView != null) {
                    return viewCreateView;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private View createView(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        Map map = e;
        Constructor constructor = (Constructor) map.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(b);
                map.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
