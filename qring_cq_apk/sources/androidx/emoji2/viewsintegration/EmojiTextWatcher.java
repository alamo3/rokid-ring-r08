package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class EmojiTextWatcher implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public EmojiCompat.InitCallback c;
    public int d = Integer.MAX_VALUE;
    public int e = 0;
    public boolean f = true;

    @RequiresApi(19)
    public static class InitCallbackImpl extends EmojiCompat.InitCallback {
        public final Reference a;

        public InitCallbackImpl(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public void onInitialized() {
            super.onInitialized();
            EmojiTextWatcher.processTextOnEnablingEvent((EditText) this.a.get(), 1);
        }
    }

    public EmojiTextWatcher(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    private EmojiCompat.InitCallback getInitCallback() {
        if (this.c == null) {
            this.c = new InitCallbackImpl(this.a);
        }
        return this.c;
    }

    public static void processTextOnEnablingEvent(@Nullable EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.get().process(editableText);
            EmojiInputFilter.updateSelection(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean shouldSkipForDisabledOrNotConfigured() {
        return (this.f && (this.b || EmojiCompat.isConfigured())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public int getEmojiReplaceStrategy() {
        return this.e;
    }

    public int getMaxEmojiCount() {
        return this.d;
    }

    public boolean isEnabled() {
        return this.f;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.a.isInEditMode() || shouldSkipForDisabledOrNotConfigured() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int loadState = EmojiCompat.get().getLoadState();
        if (loadState != 0) {
            if (loadState == 1) {
                EmojiCompat.get().process((Spannable) charSequence, i, i + i3, this.d, this.e);
                return;
            } else if (loadState != 3) {
                return;
            }
        }
        EmojiCompat.get().registerInitCallback(getInitCallback());
    }

    public void setEmojiReplaceStrategy(int i) {
        this.e = i;
    }

    public void setEnabled(boolean z) {
        if (this.f != z) {
            if (this.c != null) {
                EmojiCompat.get().unregisterInitCallback(this.c);
            }
            this.f = z;
            if (z) {
                processTextOnEnablingEvent(this.a, EmojiCompat.get().getLoadState());
            }
        }
    }

    public void setMaxEmojiCount(int i) {
        this.d = i;
    }
}
