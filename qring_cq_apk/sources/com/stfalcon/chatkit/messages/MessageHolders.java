package com.stfalcon.chatkit.messages;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.qcwireless.smart.R;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import com.stfalcon.chatkit.commons.ImageLoader;
import com.stfalcon.chatkit.commons.ViewHolder;
import com.stfalcon.chatkit.commons.models.IMessage;
import com.stfalcon.chatkit.commons.models.MessageContentType;
import com.stfalcon.chatkit.messages.MessageHolders;
import com.stfalcon.chatkit.messages.MessagesListAdapter;
import com.stfalcon.chatkit.utils.DateFormatter;
import com.stfalcon.chatkit.utils.RoundedImageView;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class MessageHolders {
    public ContentChecker k;
    public List j = new ArrayList();
    public Class a = DefaultDateHeaderViewHolder.class;
    public int b = R.layout.item_date_header;
    public HolderConfig f = new HolderConfig(DefaultIncomingTextLocalQuDaoMessageViewHolder.class, R.layout.item_incoming_text_message_local_qudao);
    public HolderConfig e = new HolderConfig(DefaultIncomingTextLocalRespMessageViewHolder.class, R.layout.item_incoming_text_message_local_tocs);
    public HolderConfig d = new HolderConfig(DefaultIncomingTextLocalMessageViewHolder.class, R.layout.item_incoming_text_message_local);
    public HolderConfig c = new HolderConfig(DefaultIncomingTextMessageViewHolder.class, R.layout.item_incoming_text_message);
    public HolderConfig g = new HolderConfig(DefaultOutcomingTextMessageViewHolder.class, R.layout.item_outcoming_text_message);
    public HolderConfig h = new HolderConfig(DefaultIncomingImageMessageViewHolder.class, R.layout.item_incoming_image_message);
    public HolderConfig i = new HolderConfig(DefaultOutcomingImageMessageViewHolder.class, R.layout.item_outcoming_image_message);

    public static abstract class BaseIncomingMessageViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements DefaultMessageViewHolder {
        public TextView d;
        public ImageView e;

        @Deprecated
        public BaseIncomingMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.d = (TextView) view.findViewById(R.id.messageTime);
            this.e = (ImageView) view.findViewById(R.id.messageUserAvatar);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingTimeTextColor());
                this.d.setTextSize(0, messagesListStyle.getIncomingTimeTextSize());
                TextView textView2 = this.d;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingTimeTextStyle());
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.getLayoutParams().width = messagesListStyle.getIncomingAvatarWidth();
                this.e.getLayoutParams().height = messagesListStyle.getIncomingAvatarHeight();
            }
        }

        @Override // com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(DateFormatter.format(message.getCreatedAt(), DateFormatter.Template.TIME));
            }
            if (this.e != null) {
                boolean z = (this.c == null || message.getUser().getAvatar() == null || message.getUser().getAvatar().isEmpty()) ? false : true;
                this.e.setVisibility(z ? 0 : 8);
                if (z) {
                    this.c.loadImage(this.e, message.getUser().getAvatar(), null);
                }
            }
        }

        public BaseIncomingMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public static abstract class BaseMessageViewHolder<MESSAGE extends IMessage> extends ViewHolder<MESSAGE> {
        public boolean a;
        public Object b;
        public ImageLoader c;

        @Deprecated
        public BaseMessageViewHolder(View view) {
            super(view);
        }

        public void configureLinksBehavior(TextView textView) {
            textView.setLinksClickable(false);
            textView.setMovementMethod(new LinkMovementMethod() { // from class: com.stfalcon.chatkit.messages.MessageHolders.BaseMessageViewHolder.1
                @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                public boolean onTouchEvent(TextView textView2, Spannable spannable, MotionEvent motionEvent) {
                    boolean zOnTouchEvent = !MessagesListAdapter.p ? super.onTouchEvent(textView2, spannable, motionEvent) : false;
                    BaseMessageViewHolder.this.itemView.onTouchEvent(motionEvent);
                    return zOnTouchEvent;
                }
            });
        }

        public ImageLoader getImageLoader() {
            return this.c;
        }

        public boolean isSelected() {
            return this.a;
        }

        public boolean isSelectionModeEnabled() {
            return MessagesListAdapter.p;
        }

        public BaseMessageViewHolder(View view, Object obj) {
            super(view);
            this.b = obj;
        }
    }

    public static abstract class BaseOutcomingMessageViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements DefaultMessageViewHolder {
        public TextView d;

        @Deprecated
        public BaseOutcomingMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.d = (TextView) view.findViewById(R.id.messageTime);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getOutcomingTimeTextColor());
                this.d.setTextSize(0, messagesListStyle.getOutcomingTimeTextSize());
                TextView textView2 = this.d;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getOutcomingTimeTextStyle());
            }
        }

        @Override // com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(DateFormatter.format(message.getCreatedAt(), DateFormatter.Template.TIME));
            }
        }

        public BaseOutcomingMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public interface ContentChecker<MESSAGE extends IMessage> {
        boolean hasContentFor(MESSAGE message, byte b);
    }

    public static class ContentTypeConfig<TYPE extends MessageContentType> {
        public byte a;
        public HolderConfig b;
        public HolderConfig c;

        private ContentTypeConfig(byte b, HolderConfig<TYPE> holderConfig, HolderConfig<TYPE> holderConfig2) {
            this.a = b;
            this.b = holderConfig;
            this.c = holderConfig2;
        }
    }

    public static class DefaultDateHeaderViewHolder extends ViewHolder<Date> implements DefaultMessageViewHolder {
        public TextView a;
        public String b;
        public DateFormatter.Formatter c;

        public DefaultDateHeaderViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.messageText);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getDateHeaderTextColor());
                this.a.setTextSize(0, messagesListStyle.getDateHeaderTextSize());
                TextView textView2 = this.a;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getDateHeaderTextStyle());
                this.a.setPadding(messagesListStyle.getDateHeaderPadding(), messagesListStyle.getDateHeaderPadding(), messagesListStyle.getDateHeaderPadding(), messagesListStyle.getDateHeaderPadding());
            }
            String dateHeaderFormat = messagesListStyle.getDateHeaderFormat();
            this.b = dateHeaderFormat;
            if (dateHeaderFormat == null) {
                dateHeaderFormat = DateFormatter.Template.STRING_DAY_MONTH_YEAR.get();
            }
            this.b = dateHeaderFormat;
        }

        @Override // com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(Date date) {
            if (this.a != null) {
                DateFormatter.Formatter formatter = this.c;
                String str = formatter != null ? formatter.format(date) : null;
                TextView textView = this.a;
                if (str == null) {
                    str = DateFormatter.format(date, this.b);
                }
                textView.setText(str);
            }
        }
    }

    public static class DefaultIncomingImageMessageViewHolder extends IncomingImageMessageViewHolder<MessageContentType.Image> {
        public DefaultIncomingImageMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class DefaultIncomingTextLocalMessageViewHolder extends IncomingLocalTextMessageViewHolder<IMessage> {
        public DefaultIncomingTextLocalMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class DefaultIncomingTextLocalQuDaoMessageViewHolder extends IncomingLocalQudaoTextMessageViewHolder<IMessage> {
        public DefaultIncomingTextLocalQuDaoMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class DefaultIncomingTextLocalRespMessageViewHolder extends IncomingLocalRespTextMessageViewHolder<IMessage> {
        public DefaultIncomingTextLocalRespMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class DefaultIncomingTextMessageViewHolder extends IncomingTextMessageViewHolder<IMessage> {
        public DefaultIncomingTextMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public interface DefaultMessageViewHolder {
        void applyStyle(MessagesListStyle messagesListStyle);
    }

    public static class DefaultOutcomingImageMessageViewHolder extends OutcomingImageMessageViewHolder<MessageContentType.Image> {
        public DefaultOutcomingImageMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class DefaultOutcomingTextMessageViewHolder extends OutcomingTextMessageViewHolder<IMessage> {
        public DefaultOutcomingTextMessageViewHolder(View view) {
            super(view, null);
        }
    }

    public static class IncomingLocalQudaoTextMessageViewHolder<MESSAGE extends IMessage> extends BaseIncomingMessageViewHolder<MESSAGE> {
        public ViewGroup f;
        public TextView g;
        public TextView h;
        public TextView i;
        public TextView j;
        public TextView k;

        @Deprecated
        public IncomingLocalQudaoTextMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.f = (ViewGroup) view.findViewById(R.id.bubble_2);
            this.g = (TextView) view.findViewById(R.id.qudao_messageText);
            this.h = (TextView) view.findViewById(R.id.qudao_messageText_1);
            this.i = (TextView) view.findViewById(R.id.qudao_messageText_2);
            this.j = (TextView) view.findViewById(R.id.qudao_messageText_3);
            this.k = (TextView) view.findViewById(R.id.qudao_toCs);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding(messagesListStyle.getIncomingDefaultBubblePaddingLeft(), messagesListStyle.getIncomingDefaultBubblePaddingTop(), messagesListStyle.getIncomingDefaultBubblePaddingRight(), messagesListStyle.getIncomingDefaultBubblePaddingBottom());
                ViewGroup viewGroup2 = this.f;
                viewGroup2.setBackground(SkinCompatResources.getDrawable(viewGroup2.getContext(), R.drawable.bg_rect_ffffff_corner_12));
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingTextColor());
                this.g.setTextSize(0, messagesListStyle.getIncomingTextSize());
                TextView textView2 = this.g;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingTextStyle());
                this.g.setAutoLinkMask(messagesListStyle.getTextAutoLinkMask());
                this.g.setLinkTextColor(messagesListStyle.getIncomingTextLinkColor());
                configureLinksBehavior(this.g);
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.i.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.j.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.k.setTextColor(messagesListStyle.getIncomingTextColor());
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind((IMessage) message);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setSelected(isSelected());
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(message.getText());
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText(message.getQ1());
            }
            TextView textView3 = this.i;
            if (textView3 != null) {
                textView3.setText(message.getQ2());
            }
            TextView textView4 = this.j;
            if (textView4 != null) {
                textView4.setText(message.getQ3());
            }
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setText(message.getCs());
            }
        }

        public IncomingLocalQudaoTextMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public static class IncomingLocalRespTextMessageViewHolder<MESSAGE extends IMessage> extends BaseIncomingMessageViewHolder<MESSAGE> {
        public ViewGroup f;
        public TextView g;
        public TextView h;
        public TextView i;

        @Deprecated
        public IncomingLocalRespTextMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.f = (ViewGroup) view.findViewById(R.id.bubble_3);
            this.g = (TextView) view.findViewById(R.id.q_messageText);
            this.h = (TextView) view.findViewById(R.id.q_messageText_1);
            this.i = (TextView) view.findViewById(R.id.q_toCs);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding(messagesListStyle.getIncomingDefaultBubblePaddingLeft(), messagesListStyle.getIncomingDefaultBubblePaddingTop(), messagesListStyle.getIncomingDefaultBubblePaddingRight(), messagesListStyle.getIncomingDefaultBubblePaddingBottom());
                ViewGroup viewGroup2 = this.f;
                viewGroup2.setBackground(SkinCompatResources.getDrawable(viewGroup2.getContext(), R.drawable.bg_rect_ffffff_corner_12));
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingTextColor());
                this.g.setTextSize(0, messagesListStyle.getIncomingTextSize());
                TextView textView2 = this.g;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingTextStyle());
                this.g.setAutoLinkMask(messagesListStyle.getTextAutoLinkMask());
                this.g.setLinkTextColor(messagesListStyle.getIncomingTextLinkColor());
                configureLinksBehavior(this.g);
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setTextColor(messagesListStyle.getIncomingTextColor());
                this.i.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind((IMessage) message);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setSelected(isSelected());
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(message.getText());
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText(message.getQ1());
            }
            TextView textView3 = this.i;
            if (textView3 != null) {
                textView3.setText(message.getCs());
            }
        }

        public IncomingLocalRespTextMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public static class IncomingLocalTextMessageViewHolder<MESSAGE extends IMessage> extends BaseIncomingMessageViewHolder<MESSAGE> {
        public ViewGroup f;
        public TextView g;
        public TextView h;
        public TextView i;
        public TextView j;
        public TextView k;
        public TextView l;

        @Deprecated
        public IncomingLocalTextMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.f = (ViewGroup) view.findViewById(R.id.bubble_1);
            this.g = (TextView) view.findViewById(R.id.messageText);
            this.h = (TextView) view.findViewById(R.id.messageText_1);
            this.i = (TextView) view.findViewById(R.id.messageText_2);
            this.j = (TextView) view.findViewById(R.id.messageText_3);
            this.k = (TextView) view.findViewById(R.id.messageText_4);
            this.l = (TextView) view.findViewById(R.id.toCs);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding(messagesListStyle.getIncomingDefaultBubblePaddingLeft(), messagesListStyle.getIncomingDefaultBubblePaddingTop(), messagesListStyle.getIncomingDefaultBubblePaddingRight(), messagesListStyle.getIncomingDefaultBubblePaddingBottom());
                ViewGroup viewGroup2 = this.f;
                viewGroup2.setBackground(SkinCompatResources.getDrawable(viewGroup2.getContext(), R.drawable.bg_rect_ffffff_corner_12));
                Log.i("-----1--", "设置成功了");
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingTextColor());
                this.g.setTextSize(0, messagesListStyle.getIncomingTextSize());
                TextView textView2 = this.g;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingTextStyle());
                this.g.setAutoLinkMask(messagesListStyle.getTextAutoLinkMask());
                this.g.setLinkTextColor(messagesListStyle.getIncomingTextLinkColor());
                configureLinksBehavior(this.g);
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.i.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.j.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                this.k.setTextColor(messagesListStyle.getIncomingTextColor());
                this.l.setTextColor(messagesListStyle.getIncomingQuestionTextColor());
                Log.i("-------", "设置成功了");
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind((IMessage) message);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setSelected(isSelected());
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(message.getText());
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setText(message.getQ1());
            }
            TextView textView3 = this.i;
            if (textView3 != null) {
                textView3.setText(message.getQ2());
            }
            TextView textView4 = this.j;
            if (textView4 != null) {
                textView4.setText(message.getQ3());
            }
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setText(message.getQ4());
            }
            TextView textView6 = this.l;
            if (textView6 != null) {
                textView6.setText(message.getCs());
            }
        }

        public IncomingLocalTextMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public static class IncomingTextMessageViewHolder<MESSAGE extends IMessage> extends BaseIncomingMessageViewHolder<MESSAGE> {
        public ViewGroup f;
        public TextView g;

        @Deprecated
        public IncomingTextMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.f = (ViewGroup) view.findViewById(R.id.bubble);
            this.g = (TextView) view.findViewById(R.id.messageText);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding(messagesListStyle.getIncomingDefaultBubblePaddingLeft(), messagesListStyle.getIncomingDefaultBubblePaddingTop(), messagesListStyle.getIncomingDefaultBubblePaddingRight(), messagesListStyle.getIncomingDefaultBubblePaddingBottom());
                ViewGroup viewGroup2 = this.f;
                viewGroup2.setBackground(SkinCompatResources.getDrawable(viewGroup2.getContext(), R.drawable.bg_rect_ffffff_corner_12));
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingTextColor());
                this.g.setTextSize(0, messagesListStyle.getIncomingTextSize());
                TextView textView2 = this.g;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingTextStyle());
                this.g.setAutoLinkMask(messagesListStyle.getTextAutoLinkMask());
                this.g.setLinkTextColor(messagesListStyle.getIncomingTextLinkColor());
                configureLinksBehavior(this.g);
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind((IMessage) message);
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setSelected(isSelected());
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(message.getText());
            }
        }

        public IncomingTextMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    public static class OutcomingTextMessageViewHolder<MESSAGE extends IMessage> extends BaseOutcomingMessageViewHolder<MESSAGE> {
        public ViewGroup e;
        public TextView f;

        @Deprecated
        public OutcomingTextMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.e = (ViewGroup) view.findViewById(R.id.bubble_4);
            this.f = (TextView) view.findViewById(R.id.messageText);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseOutcomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public final void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setPadding(messagesListStyle.getOutcomingDefaultBubblePaddingLeft(), messagesListStyle.getOutcomingDefaultBubblePaddingTop(), messagesListStyle.getOutcomingDefaultBubblePaddingRight(), messagesListStyle.getOutcomingDefaultBubblePaddingBottom());
                ViewGroup viewGroup2 = this.e;
                viewGroup2.setBackground(SkinCompatResources.getDrawable(viewGroup2.getContext(), R.drawable.bg_rect_ffffff_corner_12_1));
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getOutcomingTextColor());
                this.f.setTextSize(0, messagesListStyle.getOutcomingTextSize());
                TextView textView2 = this.f;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getOutcomingTextStyle());
                this.f.setAutoLinkMask(messagesListStyle.getTextAutoLinkMask());
                this.f.setLinkTextColor(messagesListStyle.getOutcomingTextLinkColor());
                configureLinksBehavior(this.f);
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseOutcomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind((IMessage) message);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setSelected(isSelected());
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setText(message.getText());
            }
        }

        public OutcomingTextMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }
    }

    private short getContentViewType(IMessage iMessage) {
        if ((iMessage instanceof MessageContentType.Image) && ((MessageContentType.Image) iMessage).getImageUrl() != null) {
            return (short) 132;
        }
        boolean z = iMessage instanceof MessageContentType.LocalMessage;
        if (z && ((MessageContentType.LocalMessage) iMessage).localMessage() == 1) {
            return (short) 133;
        }
        if (z && ((MessageContentType.LocalMessage) iMessage).localMessage() == 2) {
            return (short) 134;
        }
        if (z && ((MessageContentType.LocalMessage) iMessage).localMessage() == 3) {
            return (short) 135;
        }
        if (!(iMessage instanceof MessageContentType)) {
            return (short) 131;
        }
        for (int i = 0; i < this.j.size(); i++) {
            ContentTypeConfig contentTypeConfig = (ContentTypeConfig) this.j.get(i);
            ContentChecker contentChecker = this.k;
            if (contentChecker == null) {
                throw new IllegalArgumentException("ContentChecker cannot be null when using custom content types!");
            }
            if (contentChecker.hasContentFor(iMessage, contentTypeConfig.a)) {
                return contentTypeConfig.a;
            }
        }
        return (short) 131;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bind$0(SparseArray sparseArray, int i, View view, Object obj, View view2) {
        ((MessagesListAdapter.OnMessageViewClickListener) sparseArray.get(i)).onMessageViewClick(view, (IMessage) obj);
    }

    public void bind(ViewHolder viewHolder, final Object obj, boolean z, ImageLoader imageLoader, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, DateFormatter.Formatter formatter, final SparseArray<MessagesListAdapter.OnMessageViewClickListener> sparseArray) {
        if (obj instanceof IMessage) {
            BaseMessageViewHolder baseMessageViewHolder = (BaseMessageViewHolder) viewHolder;
            baseMessageViewHolder.a = z;
            baseMessageViewHolder.c = imageLoader;
            viewHolder.itemView.setOnLongClickListener(onLongClickListener);
            viewHolder.itemView.setOnClickListener(onClickListener);
            for (int i = 0; i < sparseArray.size(); i++) {
                final int iKeyAt = sparseArray.keyAt(i);
                final View viewFindViewById = viewHolder.itemView.findViewById(iKeyAt);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t8.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MessageHolders.lambda$bind$0(sparseArray, iKeyAt, viewFindViewById, obj, view);
                        }
                    });
                }
            }
        } else if (obj instanceof Date) {
            ((DefaultDateHeaderViewHolder) viewHolder).c = formatter;
        }
        viewHolder.onBind(obj);
    }

    public ViewHolder getHolder(ViewGroup viewGroup, int i, MessagesListStyle messagesListStyle) {
        if (i == -132) {
            return getHolder(viewGroup, this.i, messagesListStyle);
        }
        if (i == -131) {
            return getHolder(viewGroup, this.g, messagesListStyle);
        }
        switch (i) {
            case GattError.GATT_WRONG_STATE /* 130 */:
                return getHolder(viewGroup, this.b, this.a, messagesListStyle, null);
            case GattError.GATT_DB_FULL /* 131 */:
                return getHolder(viewGroup, this.c, messagesListStyle);
            case GattError.GATT_BUSY /* 132 */:
                return getHolder(viewGroup, this.h, messagesListStyle);
            case GattError.GATT_ERROR /* 133 */:
                return getHolder(viewGroup, this.d, messagesListStyle);
            case GattError.GATT_CMD_STARTED /* 134 */:
                return getHolder(viewGroup, this.e, messagesListStyle);
            case GattError.GATT_ILLEGAL_PARAMETER /* 135 */:
                return getHolder(viewGroup, this.f, messagesListStyle);
            default:
                for (ContentTypeConfig contentTypeConfig : this.j) {
                    if (Math.abs((int) contentTypeConfig.a) == Math.abs(i)) {
                        return i > 0 ? getHolder(viewGroup, contentTypeConfig.b, messagesListStyle) : getHolder(viewGroup, contentTypeConfig.c, messagesListStyle);
                    }
                }
                throw new IllegalStateException("Wrong message view type. Please, report this issue on GitHub with full stacktrace in description.");
        }
    }

    public int getViewType(Object obj, String str) {
        boolean zContentEquals;
        short contentViewType;
        if (obj instanceof IMessage) {
            IMessage iMessage = (IMessage) obj;
            zContentEquals = iMessage.getUser().getId().contentEquals(str);
            contentViewType = getContentViewType(iMessage);
        } else {
            zContentEquals = false;
            contentViewType = 130;
        }
        return zContentEquals ? contentViewType * (-1) : contentViewType;
    }

    public <TYPE extends MessageContentType> MessageHolders registerContentType(byte b, @NonNull Class<? extends BaseMessageViewHolder<TYPE>> cls, @LayoutRes int i, @LayoutRes int i2, @NonNull ContentChecker contentChecker) {
        return registerContentType(b, cls, i, cls, i2, contentChecker);
    }

    public MessageHolders setDateHeaderConfig(@NonNull Class<? extends ViewHolder<Date>> cls, @LayoutRes int i) {
        this.a = cls;
        this.b = i;
        return this;
    }

    public MessageHolders setDateHeaderHolder(@NonNull Class<? extends ViewHolder<Date>> cls) {
        this.a = cls;
        return this;
    }

    public MessageHolders setDateHeaderLayout(@LayoutRes int i) {
        this.b = i;
        return this;
    }

    public MessageHolders setIncomingImageConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, @LayoutRes int i) {
        HolderConfig holderConfig = this.h;
        holderConfig.a = cls;
        holderConfig.b = i;
        return this;
    }

    public MessageHolders setIncomingImageHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls) {
        this.h.a = cls;
        return this;
    }

    public MessageHolders setIncomingImageLayout(@LayoutRes int i) {
        this.h.b = i;
        return this;
    }

    public MessageHolders setIncomingTextConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i) {
        HolderConfig holderConfig = this.c;
        holderConfig.a = cls;
        holderConfig.b = i;
        return this;
    }

    public MessageHolders setIncomingTextHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls) {
        this.c.a = cls;
        return this;
    }

    public MessageHolders setIncomingTextLayout(@LayoutRes int i) {
        this.c.b = i;
        return this;
    }

    public MessageHolders setOutcomingImageConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, @LayoutRes int i) {
        HolderConfig holderConfig = this.i;
        holderConfig.a = cls;
        holderConfig.b = i;
        return this;
    }

    public MessageHolders setOutcomingImageHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls) {
        this.i.a = cls;
        return this;
    }

    public MessageHolders setOutcomingImageLayout(@LayoutRes int i) {
        this.i.b = i;
        return this;
    }

    public MessageHolders setOutcomingTextConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i) {
        HolderConfig holderConfig = this.g;
        holderConfig.a = cls;
        holderConfig.b = i;
        return this;
    }

    public MessageHolders setOutcomingTextHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls) {
        this.g.a = cls;
        return this;
    }

    public MessageHolders setOutcomingTextLayout(@LayoutRes int i) {
        this.g.b = i;
        return this;
    }

    public static class IncomingImageMessageViewHolder<MESSAGE extends MessageContentType.Image> extends BaseIncomingMessageViewHolder<MESSAGE> {
        public ImageView f;
        public View g;

        @Deprecated
        public IncomingImageMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.f = (ImageView) view.findViewById(R.id.image);
            this.g = view.findViewById(R.id.imageOverlay);
            ImageView imageView = this.f;
            if (imageView instanceof RoundedImageView) {
                int i = R.dimen.message_bubble_corners_radius;
                ((RoundedImageView) imageView).setCorners(i, i, i, 0);
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public final void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getIncomingImageTimeTextColor());
                this.d.setTextSize(0, messagesListStyle.getIncomingImageTimeTextSize());
                TextView textView2 = this.d;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getIncomingImageTimeTextStyle());
            }
        }

        public Object getPayloadForImageLoader(MESSAGE message) {
            return null;
        }

        public IncomingImageMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseIncomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind(message);
            if (this.f != null && this.c != null) {
                Log.i("chat", message.getImageUrl());
                this.c.loadImage(this.f, message.getImageUrl(), getPayloadForImageLoader(message));
            }
            View view = this.g;
            if (view != null) {
                view.setSelected(isSelected());
            }
        }
    }

    public static class OutcomingImageMessageViewHolder<MESSAGE extends MessageContentType.Image> extends BaseOutcomingMessageViewHolder<MESSAGE> {
        public ImageView e;
        public View f;

        @Deprecated
        public OutcomingImageMessageViewHolder(View view) {
            super(view);
            init(view);
        }

        private void init(View view) {
            this.e = (ImageView) view.findViewById(R.id.image);
            this.f = view.findViewById(R.id.imageOverlay);
            ImageView imageView = this.e;
            if (imageView instanceof RoundedImageView) {
                int i = R.dimen.message_bubble_corners_radius;
                ((RoundedImageView) imageView).setCorners(i, i, 0, i);
            }
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseOutcomingMessageViewHolder, com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        public final void applyStyle(MessagesListStyle messagesListStyle) {
            super.applyStyle(messagesListStyle);
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(messagesListStyle.getOutcomingImageTimeTextColor());
                this.d.setTextSize(0, messagesListStyle.getOutcomingImageTimeTextSize());
                TextView textView2 = this.d;
                textView2.setTypeface(textView2.getTypeface(), messagesListStyle.getOutcomingImageTimeTextStyle());
            }
        }

        public Object getPayloadForImageLoader(MESSAGE message) {
            return null;
        }

        public OutcomingImageMessageViewHolder(View view, Object obj) {
            super(view, obj);
            init(view);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseOutcomingMessageViewHolder, com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(MESSAGE message) {
            super.onBind(message);
            if (this.e != null && this.c != null) {
                Log.i("chat1", message.getImageUrl());
                this.c.loadImage(this.e, message.getImageUrl(), getPayloadForImageLoader(message));
            }
            View view = this.f;
            if (view != null) {
                view.setSelected(isSelected());
            }
        }
    }

    public <TYPE extends MessageContentType> MessageHolders registerContentType(byte b, @NonNull Class<? extends BaseMessageViewHolder<TYPE>> cls, @LayoutRes int i, @NonNull Class<? extends BaseMessageViewHolder<TYPE>> cls2, @LayoutRes int i2, @NonNull ContentChecker contentChecker) {
        if (b == 0) {
            throw new IllegalArgumentException("content type must be greater or less than '0'!");
        }
        this.j.add(new ContentTypeConfig(b, new HolderConfig(cls, i), new HolderConfig(cls2, i2)));
        this.k = contentChecker;
        return this;
    }

    public MessageHolders setIncomingImageHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, Object obj) {
        HolderConfig holderConfig = this.h;
        holderConfig.a = cls;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setIncomingImageLayout(@LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.h;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setIncomingTextHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, Object obj) {
        HolderConfig holderConfig = this.c;
        holderConfig.a = cls;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setIncomingTextLayout(@LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.c;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingImageHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, Object obj) {
        HolderConfig holderConfig = this.i;
        holderConfig.a = cls;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingImageLayout(@LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.i;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingTextHolder(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, Object obj) {
        HolderConfig holderConfig = this.g;
        holderConfig.a = cls;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingTextLayout(@LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.g;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public static class HolderConfig<T extends IMessage> {
        public Class a;
        public int b;
        public Object c;

        public HolderConfig(Class<? extends BaseMessageViewHolder<? extends T>> cls, int i) {
            this.a = cls;
            this.b = i;
        }

        public HolderConfig(Class<? extends BaseMessageViewHolder<? extends T>> cls, int i, Object obj) {
            this.a = cls;
            this.b = i;
            this.c = obj;
        }
    }

    public MessageHolders setIncomingImageConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, @LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.h;
        holderConfig.a = cls;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setIncomingTextConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.c;
        holderConfig.a = cls;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingImageConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends MessageContentType.Image>> cls, @LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.i;
        holderConfig.a = cls;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public MessageHolders setOutcomingTextConfig(@NonNull Class<? extends BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i, Object obj) {
        HolderConfig holderConfig = this.g;
        holderConfig.a = cls;
        holderConfig.b = i;
        holderConfig.c = obj;
        return this;
    }

    public <TYPE extends MessageContentType> MessageHolders registerContentType(byte b, @NonNull Class<? extends BaseMessageViewHolder<TYPE>> cls, Object obj, @LayoutRes int i, @NonNull Class<? extends BaseMessageViewHolder<TYPE>> cls2, Object obj2, @LayoutRes int i2, @NonNull ContentChecker contentChecker) {
        if (b != 0) {
            this.j.add(new ContentTypeConfig(b, new HolderConfig(cls, i, obj), new HolderConfig(cls2, i2, obj2)));
            this.k = contentChecker;
            return this;
        }
        throw new IllegalArgumentException("content type must be greater or less than '0'!");
    }

    private ViewHolder getHolder(ViewGroup viewGroup, HolderConfig holderConfig, MessagesListStyle messagesListStyle) {
        return getHolder(viewGroup, holderConfig.b, holderConfig.a, messagesListStyle, holderConfig.c);
    }

    private <HOLDER extends ViewHolder> ViewHolder getHolder(ViewGroup viewGroup, @LayoutRes int i, Class<HOLDER> cls, MessagesListStyle messagesListStyle, Object obj) {
        HOLDER holderNewInstance;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        try {
            try {
                Constructor<HOLDER> declaredConstructor = cls.getDeclaredConstructor(View.class, Object.class);
                declaredConstructor.setAccessible(true);
                holderNewInstance = declaredConstructor.newInstance(viewInflate, obj);
            } catch (NoSuchMethodException unused) {
                Constructor<HOLDER> declaredConstructor2 = cls.getDeclaredConstructor(View.class);
                declaredConstructor2.setAccessible(true);
                holderNewInstance = declaredConstructor2.newInstance(viewInflate);
            }
            if ((holderNewInstance instanceof DefaultMessageViewHolder) && messagesListStyle != null) {
                ((DefaultMessageViewHolder) holderNewInstance).applyStyle(messagesListStyle);
            }
            return holderNewInstance;
        } catch (Exception e) {
            throw new UnsupportedOperationException("Somehow we couldn't create the ViewHolder for message. Please, report this issue on GitHub with full stacktrace in description.", e);
        }
    }
}
