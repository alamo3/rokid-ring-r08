package com.stfalcon.chatkit.messages;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.qcwireless.smart.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class MessageInput extends RelativeLayout implements View.OnClickListener, TextWatcher, View.OnFocusChangeListener {
    public EditText a;
    public ImageButton b;
    public ImageButton c;
    public Space d;
    public Space e;
    public CharSequence f;
    public InputListener g;
    public AttachmentsListener h;
    public boolean i;
    public TypingListener j;
    public int k;
    public Runnable l;
    public boolean m;

    public interface AttachmentsListener {
        void onAddAttachments();
    }

    public interface InputListener {
        boolean onSubmit(CharSequence charSequence);
    }

    public interface TypingListener {
        void onStartTyping();

        void onStopTyping();
    }

    public MessageInput(Context context) {
        super(context);
        this.l = new Runnable() { // from class: com.stfalcon.chatkit.messages.MessageInput.1
            @Override // java.lang.Runnable
            public void run() {
                if (MessageInput.this.i) {
                    MessageInput.this.i = false;
                    if (MessageInput.this.j != null) {
                        MessageInput.this.j.onStopTyping();
                    }
                }
            }
        };
        init(context);
    }

    private void init(Context context, AttributeSet attributeSet) {
        init(context);
        MessageInputStyle messageInputStyle = MessageInputStyle.parse(context, attributeSet);
        this.a.setMaxLines(messageInputStyle.getInputMaxLines());
        this.a.setHint(messageInputStyle.getInputHint());
        this.a.setText(messageInputStyle.getInputText());
        this.a.setTextSize(0, messageInputStyle.getInputTextSize());
        this.a.setTextColor(messageInputStyle.getInputTextColor());
        this.a.setHintTextColor(messageInputStyle.getInputHintColor());
        ViewCompat.setBackground(this.a, messageInputStyle.getInputBackground());
        setCursor(messageInputStyle.getInputCursorDrawable());
        this.c.setVisibility(messageInputStyle.showAttachmentButton() ? 0 : 8);
        this.c.setImageDrawable(messageInputStyle.getAttachmentButtonIcon());
        this.c.getLayoutParams().width = messageInputStyle.getAttachmentButtonWidth();
        this.c.getLayoutParams().height = messageInputStyle.getAttachmentButtonHeight();
        ViewCompat.setBackground(this.c, messageInputStyle.getAttachmentButtonBackground());
        this.e.setVisibility(messageInputStyle.showAttachmentButton() ? 0 : 8);
        this.e.getLayoutParams().width = messageInputStyle.getAttachmentButtonMargin();
        this.b.setImageDrawable(messageInputStyle.getInputButtonIcon());
        this.b.getLayoutParams().width = messageInputStyle.getInputButtonWidth();
        this.b.getLayoutParams().height = messageInputStyle.getInputButtonHeight();
        ViewCompat.setBackground(this.b, messageInputStyle.getInputButtonBackground());
        this.d.getLayoutParams().width = messageInputStyle.getInputButtonMargin();
        if (getPaddingLeft() == 0 && getPaddingRight() == 0 && getPaddingTop() == 0 && getPaddingBottom() == 0) {
            setPadding(messageInputStyle.getInputDefaultPaddingLeft(), messageInputStyle.getInputDefaultPaddingTop(), messageInputStyle.getInputDefaultPaddingRight(), messageInputStyle.getInputDefaultPaddingBottom());
        }
        this.k = messageInputStyle.getDelayTypingStatus();
    }

    private void onAddAttachments() {
        AttachmentsListener attachmentsListener = this.h;
        if (attachmentsListener != null) {
            attachmentsListener.onAddAttachments();
        }
    }

    private boolean onSubmit() {
        InputListener inputListener = this.g;
        return inputListener != null && inputListener.onSubmit(this.f);
    }

    private void setCursor(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        try {
            TextView.class.getDeclaredField("mCursorDrawableRes").setAccessible(true);
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this.a);
            Field declaredField2 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, new Drawable[]{drawable, drawable});
        } catch (Exception unused) {
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public ImageButton getButton() {
        return this.b;
    }

    public EditText getInputEditText() {
        return this.a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.messageSendButton) {
            if (id == R.id.attachmentButton) {
                onAddAttachments();
            }
        } else {
            if (onSubmit()) {
                this.a.setText("");
            }
            removeCallbacks(this.l);
            post(this.l);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        TypingListener typingListener;
        if (this.m && !z && (typingListener = this.j) != null) {
            typingListener.onStopTyping();
        }
        this.m = z;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f = charSequence;
        this.b.setEnabled(charSequence.length() > 0);
        if (charSequence.length() > 0) {
            if (!this.i) {
                this.i = true;
                TypingListener typingListener = this.j;
                if (typingListener != null) {
                    typingListener.onStartTyping();
                }
            }
            removeCallbacks(this.l);
            postDelayed(this.l, this.k);
        }
    }

    public void setAttachmentsListener(AttachmentsListener attachmentsListener) {
        this.h = attachmentsListener;
    }

    public void setInputListener(InputListener inputListener) {
        this.g = inputListener;
    }

    public void setInputTextColor(int i) {
        this.a.setTextColor(i);
        this.a.setHintTextColor(i);
    }

    public void setTypingListener(TypingListener typingListener) {
        this.j = typingListener;
    }

    public MessageInput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Runnable() { // from class: com.stfalcon.chatkit.messages.MessageInput.1
            @Override // java.lang.Runnable
            public void run() {
                if (MessageInput.this.i) {
                    MessageInput.this.i = false;
                    if (MessageInput.this.j != null) {
                        MessageInput.this.j.onStopTyping();
                    }
                }
            }
        };
        init(context, attributeSet);
    }

    public MessageInput(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new Runnable() { // from class: com.stfalcon.chatkit.messages.MessageInput.1
            @Override // java.lang.Runnable
            public void run() {
                if (MessageInput.this.i) {
                    MessageInput.this.i = false;
                    if (MessageInput.this.j != null) {
                        MessageInput.this.j.onStopTyping();
                    }
                }
            }
        };
        init(context, attributeSet);
    }

    private void init(Context context) {
        View.inflate(context, R.layout.view_message_input, this);
        this.a = (EditText) findViewById(R.id.messageInput);
        this.b = (ImageButton) findViewById(R.id.messageSendButton);
        this.c = (ImageButton) findViewById(R.id.attachmentButton);
        this.d = (Space) findViewById(R.id.sendButtonSpace);
        this.e = (Space) findViewById(R.id.attachmentButtonSpace);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.a.addTextChangedListener(this);
        this.a.setText("");
        this.a.setOnFocusChangeListener(this);
    }
}
