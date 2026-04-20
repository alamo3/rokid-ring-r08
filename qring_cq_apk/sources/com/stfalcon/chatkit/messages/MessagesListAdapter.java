package com.stfalcon.chatkit.messages;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.commons.ImageLoader;
import com.stfalcon.chatkit.commons.ViewHolder;
import com.stfalcon.chatkit.commons.models.IMessage;
import com.stfalcon.chatkit.messages.MessageHolders;
import com.stfalcon.chatkit.messages.RecyclerScrollMoreListener;
import com.stfalcon.chatkit.utils.DateFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MessagesListAdapter<MESSAGE extends IMessage> extends RecyclerView.Adapter<ViewHolder> implements RecyclerScrollMoreListener.OnLoadMoreListener {
    public static boolean p;
    public List a;
    public MessageHolders b;
    public String c;
    public int d;
    public SelectionListener e;
    public OnLoadMoreListener f;
    public OnMessageClickListener g;
    public OnMessageViewClickListener h;
    public OnMessageLongClickListener i;
    public OnMessageViewLongClickListener j;
    public ImageLoader k;
    public RecyclerView.LayoutManager l;
    public MessagesListStyle m;
    public DateFormatter.Formatter n;
    public SparseArray o;

    @Deprecated
    public static abstract class BaseMessageViewHolder<MESSAGE extends IMessage> extends MessageHolders.BaseMessageViewHolder<MESSAGE> {
        public boolean d;
        public ImageLoader e;

        public BaseMessageViewHolder(View view) {
            super(view);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseMessageViewHolder
        public void configureLinksBehavior(TextView textView) {
            textView.setLinksClickable(false);
            textView.setMovementMethod(new LinkMovementMethod() { // from class: com.stfalcon.chatkit.messages.MessagesListAdapter.BaseMessageViewHolder.1
                @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                public boolean onTouchEvent(TextView textView2, Spannable spannable, MotionEvent motionEvent) {
                    boolean zOnTouchEvent = !MessagesListAdapter.p ? super.onTouchEvent(textView2, spannable, motionEvent) : false;
                    BaseMessageViewHolder.this.itemView.onTouchEvent(motionEvent);
                    return zOnTouchEvent;
                }
            });
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseMessageViewHolder
        public ImageLoader getImageLoader() {
            return this.e;
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseMessageViewHolder
        public boolean isSelected() {
            return this.d;
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.BaseMessageViewHolder
        public boolean isSelectionModeEnabled() {
            return MessagesListAdapter.p;
        }
    }

    @Deprecated
    public static class DefaultDateHeaderViewHolder extends ViewHolder<Date> implements MessageHolders.DefaultMessageViewHolder {
        public TextView a;
        public String b;
        public DateFormatter.Formatter c;

        public DefaultDateHeaderViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.messageText);
        }

        @Override // com.stfalcon.chatkit.messages.MessageHolders.DefaultMessageViewHolder
        @SuppressLint({"WrongConstant"})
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

    public interface Formatter<MESSAGE> {
        String format(MESSAGE message);
    }

    @Deprecated
    public static class HoldersConfig extends MessageHolders {
        @Deprecated
        public void setDateHeader(Class<? extends ViewHolder<Date>> cls, @LayoutRes int i) {
            super.setDateHeaderConfig(cls, i);
        }

        @Deprecated
        public void setIncoming(Class<? extends MessageHolders.BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i) {
            super.setIncomingTextConfig(cls, i);
        }

        @Deprecated
        public void setIncomingHolder(Class<? extends MessageHolders.BaseMessageViewHolder<? extends IMessage>> cls) {
            super.setIncomingTextHolder(cls);
        }

        @Deprecated
        public void setIncomingLayout(@LayoutRes int i) {
            super.setIncomingTextLayout(i);
        }

        @Deprecated
        public void setOutcoming(Class<? extends MessageHolders.BaseMessageViewHolder<? extends IMessage>> cls, @LayoutRes int i) {
            super.setOutcomingTextConfig(cls, i);
        }

        @Deprecated
        public void setOutcomingHolder(Class<? extends MessageHolders.BaseMessageViewHolder<? extends IMessage>> cls) {
            super.setOutcomingTextHolder(cls);
        }

        @Deprecated
        public void setOutcomingLayout(@LayoutRes int i) {
            setOutcomingTextLayout(i);
        }
    }

    @Deprecated
    public static class IncomingMessageViewHolder<MESSAGE extends IMessage> extends MessageHolders.IncomingTextMessageViewHolder<MESSAGE> implements MessageHolders.DefaultMessageViewHolder {
        public IncomingMessageViewHolder(View view) {
            super(view);
        }
    }

    public interface OnLoadMoreListener {
        void onLoadMore(int i, int i2);
    }

    public interface OnMessageClickListener<MESSAGE extends IMessage> {
        void onMessageClick(MESSAGE message);
    }

    public interface OnMessageLongClickListener<MESSAGE extends IMessage> {
        void onMessageLongClick(MESSAGE message);
    }

    public interface OnMessageViewClickListener<MESSAGE extends IMessage> {
        void onMessageViewClick(View view, MESSAGE message);
    }

    public interface OnMessageViewLongClickListener<MESSAGE extends IMessage> {
        void onMessageViewLongClick(View view, MESSAGE message);
    }

    @Deprecated
    public static class OutcomingMessageViewHolder<MESSAGE extends IMessage> extends MessageHolders.OutcomingTextMessageViewHolder<MESSAGE> {
        public OutcomingMessageViewHolder(View view) {
            super(view);
        }
    }

    public interface SelectionListener {
        void onSelectionChanged(int i);
    }

    public static class Wrapper<DATA> {
        public Object a;
        public boolean b;

        public Wrapper(DATA data) {
            this.a = data;
        }
    }

    public MessagesListAdapter(String str, ImageLoader imageLoader) {
        this(str, new MessageHolders(), imageLoader);
    }

    private void copyToClipboard(Context context, String str) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str));
    }

    private void decrementSelectedItemsCount() {
        int i = this.d - 1;
        this.d = i;
        p = i > 0;
        notifySelectionChanged();
    }

    private View.OnClickListener getMessageClickListener(final Wrapper<MESSAGE> wrapper) {
        return new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t8.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$getMessageClickListener$0(wrapper, view);
            }
        };
    }

    private View.OnLongClickListener getMessageLongClickListener(final Wrapper<MESSAGE> wrapper) {
        return new View.OnLongClickListener() { // from class: com.realsil.sdk.bbpro.t8.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.a.lambda$getMessageLongClickListener$1(wrapper, view);
            }
        };
    }

    private int getMessagePositionById(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            Object obj = ((Wrapper) this.a.get(i)).a;
            if ((obj instanceof IMessage) && ((IMessage) obj).getId().contentEquals(str)) {
                return i;
            }
        }
        return -1;
    }

    private String getSelectedText(Formatter<MESSAGE> formatter, boolean z) {
        StringBuilder sb = new StringBuilder();
        ArrayList<MESSAGE> selectedMessages = getSelectedMessages();
        if (z) {
            Collections.reverse(selectedMessages);
        }
        for (MESSAGE message : selectedMessages) {
            sb.append(formatter == null ? message.toString() : formatter.format(message));
            sb.append("\n\n");
        }
        sb.replace(sb.length() - 2, sb.length(), "");
        return sb.toString();
    }

    private void incrementSelectedItemsCount() {
        this.d++;
        notifySelectionChanged();
    }

    private boolean isPreviousSameAuthor(String str, int i) {
        int i2 = i + 1;
        if (this.a.size() <= i2) {
            return false;
        }
        return (((Wrapper) this.a.get(i2)).a instanceof IMessage) && ((IMessage) ((Wrapper) this.a.get(i2)).a).getUser().getId().contentEquals(str);
    }

    private boolean isPreviousSameDate(int i, Date date) {
        if (this.a.size() > i && (((Wrapper) this.a.get(i)).a instanceof IMessage)) {
            return DateFormatter.isSameDay(date, ((IMessage) ((Wrapper) this.a.get(i)).a).getCreatedAt());
        }
        return false;
    }

    private boolean isRecyclerViewFull() {
        RecyclerView.LayoutManager layoutManager = this.l;
        if (layoutManager == null) {
            return false;
        }
        return (((LinearLayoutManager) this.l).findLastVisibleItemPosition() - ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) + 1 >= getItemCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMessageClickListener$0(Wrapper wrapper, View view) {
        if (this.e == null || !p) {
            notifyMessageClicked((IMessage) wrapper.a);
            notifyMessageViewClicked(view, (IMessage) wrapper.a);
            return;
        }
        boolean z = wrapper.b;
        wrapper.b = !z;
        if (z) {
            decrementSelectedItemsCount();
        } else {
            incrementSelectedItemsCount();
        }
        notifyItemChanged(getMessagePositionById(((IMessage) wrapper.a).getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getMessageLongClickListener$1(Wrapper wrapper, View view) {
        if (this.e == null) {
            notifyMessageLongClicked((IMessage) wrapper.a);
            notifyMessageViewLongClicked(view, (IMessage) wrapper.a);
        } else {
            p = true;
            view.performClick();
        }
        return true;
    }

    private void notifyMessageClicked(MESSAGE message) {
        OnMessageClickListener onMessageClickListener = this.g;
        if (onMessageClickListener != null) {
            onMessageClickListener.onMessageClick(message);
        }
    }

    private void notifyMessageLongClicked(MESSAGE message) {
        OnMessageLongClickListener onMessageLongClickListener = this.i;
        if (onMessageLongClickListener != null) {
            onMessageLongClickListener.onMessageLongClick(message);
        }
    }

    private void notifyMessageViewClicked(View view, MESSAGE message) {
        OnMessageViewClickListener onMessageViewClickListener = this.h;
        if (onMessageViewClickListener != null) {
            onMessageViewClickListener.onMessageViewClick(view, message);
        }
    }

    private void notifyMessageViewLongClicked(View view, MESSAGE message) {
        OnMessageViewLongClickListener onMessageViewLongClickListener = this.j;
        if (onMessageViewLongClickListener != null) {
            onMessageViewLongClickListener.onMessageViewLongClick(view, message);
        }
    }

    private void notifySelectionChanged() {
        SelectionListener selectionListener = this.e;
        if (selectionListener != null) {
            selectionListener.onSelectionChanged(this.d);
        }
    }

    private void recountDateHeaders() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            if (((Wrapper) this.a.get(i)).a instanceof Date) {
                if (i == 0) {
                    arrayList.add(Integer.valueOf(i));
                } else if (((Wrapper) this.a.get(i - 1)).a instanceof Date) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        Collections.reverse(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            this.a.remove(iIntValue);
            notifyItemRemoved(iIntValue);
        }
    }

    public void addToEnd(List<MESSAGE> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        if (z) {
            Collections.reverse(list);
        }
        if (!this.a.isEmpty()) {
            int size = this.a.size() - 1;
            if (DateFormatter.isSameDay(list.get(0).getCreatedAt(), (Date) ((Wrapper) this.a.get(size)).a)) {
                this.a.remove(size);
                notifyItemRemoved(size);
            }
        }
        int size2 = this.a.size();
        generateDateHeaders(list);
        notifyItemRangeInserted(size2, this.a.size() - size2);
    }

    public void addToStart(MESSAGE message, boolean z) {
        boolean zIsPreviousSameDate = isPreviousSameDate(0, message.getCreatedAt());
        if (!zIsPreviousSameDate) {
            this.a.add(0, new Wrapper(message.getCreatedAt()));
        }
        this.a.add(0, new Wrapper(message));
        notifyItemRangeInserted(0, !zIsPreviousSameDate ? 2 : 1);
        RecyclerView.LayoutManager layoutManager = this.l;
        if (layoutManager == null || !z) {
            return;
        }
        layoutManager.scrollToPosition(0);
    }

    public void clear() {
        clear(true);
    }

    public String copySelectedMessagesText(Context context, Formatter<MESSAGE> formatter, boolean z) {
        String selectedText = getSelectedText(formatter, z);
        copyToClipboard(context, selectedText);
        unselectAllItems();
        return selectedText;
    }

    public void delete(MESSAGE message) {
        deleteById(message.getId());
    }

    public void deleteById(String str) {
        int messagePositionById = getMessagePositionById(str);
        if (messagePositionById >= 0) {
            this.a.remove(messagePositionById);
            notifyItemRemoved(messagePositionById);
            recountDateHeaders();
        }
    }

    public void deleteByIds(String[] strArr) {
        boolean z = false;
        for (String str : strArr) {
            int messagePositionById = getMessagePositionById(str);
            if (messagePositionById >= 0) {
                this.a.remove(messagePositionById);
                notifyItemRemoved(messagePositionById);
                z = true;
            }
        }
        if (z) {
            recountDateHeaders();
        }
    }

    public void deleteSelectedMessages() {
        delete(getSelectedMessages());
        unselectAllItems();
    }

    public void disableSelectionMode() {
        this.e = null;
        unselectAllItems();
    }

    public void enableSelectionMode(SelectionListener selectionListener) {
        if (selectionListener == null) {
            throw new IllegalArgumentException("SelectionListener must not be null. Use `disableSelectionMode()` if you want tp disable selection mode");
        }
        this.e = selectionListener;
    }

    public void generateDateHeaders(List<MESSAGE> list) {
        int i = 0;
        while (i < list.size()) {
            MESSAGE message = list.get(i);
            this.a.add(new Wrapper(message));
            i++;
            if (list.size() > i) {
                if (!DateFormatter.isSameDay(message.getCreatedAt(), list.get(i).getCreatedAt())) {
                    this.a.add(new Wrapper(message.getCreatedAt()));
                }
            } else {
                this.a.add(new Wrapper(message.getCreatedAt()));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.b.getViewType(((Wrapper) this.a.get(i)).a, this.c);
    }

    @Override // com.stfalcon.chatkit.messages.RecyclerScrollMoreListener.OnLoadMoreListener
    public int getMessagesCount() {
        Iterator it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((Wrapper) it.next()).a instanceof IMessage) {
                i++;
            }
        }
        return i;
    }

    public ArrayList<MESSAGE> getSelectedMessages() {
        ObservableArrayList observableArrayList = (ArrayList<MESSAGE>) new ArrayList();
        for (Wrapper wrapper : this.a) {
            Object obj = wrapper.a;
            if ((obj instanceof IMessage) && wrapper.b) {
                observableArrayList.add((IMessage) obj);
            }
        }
        return observableArrayList;
    }

    public String getSelectedMessagesText(Formatter<MESSAGE> formatter, boolean z) {
        String selectedText = getSelectedText(formatter, z);
        unselectAllItems();
        return selectedText;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // com.stfalcon.chatkit.messages.RecyclerScrollMoreListener.OnLoadMoreListener
    public void onLoadMore(int i, int i2) {
        OnLoadMoreListener onLoadMoreListener = this.f;
        if (onLoadMoreListener != null) {
            onLoadMoreListener.onLoadMore(i, i2);
        }
    }

    public void registerViewClickListener(int i, OnMessageViewClickListener<MESSAGE> onMessageViewClickListener) {
        this.o.append(i, onMessageViewClickListener);
    }

    public void setDateHeadersFormatter(DateFormatter.Formatter formatter) {
        this.n = formatter;
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.l = layoutManager;
    }

    public void setLoadMoreListener(OnLoadMoreListener onLoadMoreListener) {
        this.f = onLoadMoreListener;
    }

    public void setOnMessageClickListener(OnMessageClickListener<MESSAGE> onMessageClickListener) {
        this.g = onMessageClickListener;
    }

    public void setOnMessageLongClickListener(OnMessageLongClickListener<MESSAGE> onMessageLongClickListener) {
        this.i = onMessageLongClickListener;
    }

    public void setOnMessageViewClickListener(OnMessageViewClickListener<MESSAGE> onMessageViewClickListener) {
        this.h = onMessageViewClickListener;
    }

    public void setOnMessageViewLongClickListener(OnMessageViewLongClickListener<MESSAGE> onMessageViewLongClickListener) {
        this.j = onMessageViewLongClickListener;
    }

    public void setStyle(MessagesListStyle messagesListStyle) {
        this.m = messagesListStyle;
    }

    public void unselectAllItems() {
        for (int i = 0; i < this.a.size(); i++) {
            Wrapper wrapper = (Wrapper) this.a.get(i);
            if (wrapper.b) {
                wrapper.b = false;
                notifyItemChanged(i);
            }
        }
        p = false;
        this.d = 0;
        notifySelectionChanged();
    }

    public boolean update(MESSAGE message) {
        return update(message.getId(), message);
    }

    public void updateAndMoveToStart(MESSAGE message) {
        int messagePositionById = getMessagePositionById(message.getId());
        if (messagePositionById >= 0) {
            Wrapper wrapper = new Wrapper(message);
            this.a.remove(messagePositionById);
            this.a.add(0, wrapper);
            notifyItemMoved(messagePositionById, 0);
            notifyItemChanged(0);
        }
    }

    public void upsert(MESSAGE message) {
        if (update(message)) {
            return;
        }
        addToStart(message, false);
    }

    public MessagesListAdapter(String str, MessageHolders messageHolders, ImageLoader imageLoader) {
        this.o = new SparseArray();
        this.c = str;
        this.b = messageHolders;
        this.k = imageLoader;
        this.a = new ArrayList();
    }

    public void clear(boolean z) {
        List list = this.a;
        if (list != null) {
            list.clear();
            if (z) {
                notifyDataSetChanged();
            }
        }
    }

    public void delete(List<MESSAGE> list) {
        Iterator<MESSAGE> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            int messagePositionById = getMessagePositionById(it.next().getId());
            if (messagePositionById >= 0) {
                this.a.remove(messagePositionById);
                notifyItemRemoved(messagePositionById);
                z = true;
            }
        }
        if (z) {
            recountDateHeaders();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Wrapper<MESSAGE> wrapper = (Wrapper) this.a.get(i);
        this.b.bind(viewHolder, wrapper.a, wrapper.b, this.k, getMessageClickListener(wrapper), getMessageLongClickListener(wrapper), this.n, this.o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.b.getHolder(viewGroup, i, this.m);
    }

    public boolean update(String str, MESSAGE message) {
        int messagePositionById = getMessagePositionById(str);
        if (messagePositionById < 0) {
            return false;
        }
        this.a.set(messagePositionById, new Wrapper(message));
        notifyItemChanged(messagePositionById);
        return true;
    }

    public void upsert(MESSAGE message, boolean z) {
        if (z) {
            if (getMessagePositionById(message.getId()) > 0) {
                updateAndMoveToStart(message);
                return;
            } else {
                upsert(message);
                return;
            }
        }
        upsert(message);
    }
}
