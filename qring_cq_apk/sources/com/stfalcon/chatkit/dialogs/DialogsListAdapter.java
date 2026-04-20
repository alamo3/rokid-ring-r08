package com.stfalcon.chatkit.dialogs;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.stfalcon.chatkit.commons.ImageLoader;
import com.stfalcon.chatkit.commons.ViewHolder;
import com.stfalcon.chatkit.commons.models.IDialog;
import com.stfalcon.chatkit.commons.models.IMessage;
import com.stfalcon.chatkit.dialogs.DialogsListAdapter;
import com.stfalcon.chatkit.utils.DateFormatter;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DialogsListAdapter<DIALOG extends IDialog> extends RecyclerView.Adapter<BaseDialogViewHolder> {
    public List a;
    public int b;
    public Class c;
    public ImageLoader d;
    public OnDialogClickListener e;
    public OnDialogViewClickListener f;
    public OnDialogLongClickListener g;
    public OnDialogViewLongClickListener h;
    public DialogListStyle i;
    public DateFormatter.Formatter j;

    public static abstract class BaseDialogViewHolder<DIALOG extends IDialog> extends ViewHolder<DIALOG> {
        public ImageLoader a;
        public OnDialogClickListener b;
        public OnDialogLongClickListener c;
        public OnDialogViewClickListener d;
        public OnDialogViewLongClickListener e;
        public DateFormatter.Formatter f;

        public BaseDialogViewHolder(View view) {
            super(view);
        }

        public void setDatesFormatter(DateFormatter.Formatter formatter) {
            this.f = formatter;
        }

        public void setImageLoader(ImageLoader imageLoader) {
            this.a = imageLoader;
        }

        public void setOnDialogClickListener(OnDialogClickListener<DIALOG> onDialogClickListener) {
            this.b = onDialogClickListener;
        }

        public void setOnDialogViewClickListener(OnDialogViewClickListener<DIALOG> onDialogViewClickListener) {
            this.d = onDialogViewClickListener;
        }

        public void setOnDialogViewLongClickListener(OnDialogViewLongClickListener<DIALOG> onDialogViewLongClickListener) {
            this.e = onDialogViewLongClickListener;
        }

        public void setOnLongItemClickListener(OnDialogLongClickListener<DIALOG> onDialogLongClickListener) {
            this.c = onDialogLongClickListener;
        }
    }

    public static class DialogViewHolder<DIALOG extends IDialog> extends BaseDialogViewHolder<DIALOG> {
        public DialogListStyle g;
        public ViewGroup h;
        public ViewGroup i;
        public TextView j;
        public TextView k;
        public ImageView l;
        public ImageView m;
        public TextView n;
        public TextView o;
        public ViewGroup p;
        public View q;

        public DialogViewHolder(View view) {
            super(view);
            this.i = (ViewGroup) view.findViewById(R.id.dialogRootLayout);
            this.h = (ViewGroup) view.findViewById(R.id.dialogContainer);
            this.j = (TextView) view.findViewById(R.id.dialogName);
            this.k = (TextView) view.findViewById(R.id.dialogDate);
            this.n = (TextView) view.findViewById(R.id.dialogLastMessage);
            this.o = (TextView) view.findViewById(R.id.dialogUnreadBubble);
            this.m = (ImageView) view.findViewById(R.id.dialogLastMessageUserAvatar);
            this.l = (ImageView) view.findViewById(R.id.dialogAvatar);
            this.p = (ViewGroup) view.findViewById(R.id.dialogDividerContainer);
            this.q = view.findViewById(R.id.dialogDivider);
        }

        private void applyDefaultStyle() {
            DialogListStyle dialogListStyle = this.g;
            if (dialogListStyle != null) {
                ViewGroup viewGroup = this.i;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(dialogListStyle.getDialogItemBackground());
                }
                TextView textView = this.j;
                if (textView != null) {
                    textView.setTextColor(this.g.getDialogTitleTextColor());
                    this.j.setTypeface(Typeface.DEFAULT, this.g.getDialogTitleTextStyle());
                }
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setTextColor(this.g.getDialogDateColor());
                    this.k.setTypeface(Typeface.DEFAULT, this.g.getDialogDateStyle());
                }
                TextView textView3 = this.n;
                if (textView3 != null) {
                    textView3.setTextColor(this.g.getDialogMessageTextColor());
                    this.n.setTypeface(Typeface.DEFAULT, this.g.getDialogMessageTextStyle());
                }
            }
        }

        private void applyStyle() {
            if (this.g != null) {
                TextView textView = this.j;
                if (textView != null) {
                    textView.setTextSize(0, r0.getDialogTitleTextSize());
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    textView2.setTextSize(0, this.g.getDialogMessageTextSize());
                }
                TextView textView3 = this.k;
                if (textView3 != null) {
                    textView3.setTextSize(0, this.g.getDialogDateSize());
                }
                View view = this.q;
                if (view != null) {
                    view.setBackgroundColor(this.g.getDialogDividerColor());
                }
                ViewGroup viewGroup = this.p;
                if (viewGroup != null) {
                    viewGroup.setPadding(this.g.getDialogDividerLeftPadding(), 0, this.g.getDialogDividerRightPadding(), 0);
                }
                ImageView imageView = this.l;
                if (imageView != null) {
                    imageView.getLayoutParams().width = this.g.getDialogAvatarWidth();
                    this.l.getLayoutParams().height = this.g.getDialogAvatarHeight();
                }
                ImageView imageView2 = this.m;
                if (imageView2 != null) {
                    imageView2.getLayoutParams().width = this.g.getDialogMessageAvatarWidth();
                    this.m.getLayoutParams().height = this.g.getDialogMessageAvatarHeight();
                }
                TextView textView4 = this.o;
                if (textView4 != null) {
                    ((GradientDrawable) textView4.getBackground()).setColor(this.g.getDialogUnreadBubbleBackgroundColor());
                    this.o.setVisibility(this.g.isDialogDividerEnabled() ? 0 : 8);
                    this.o.setTextSize(0, this.g.getDialogUnreadBubbleTextSize());
                    this.o.setTextColor(this.g.getDialogUnreadBubbleTextColor());
                    TextView textView5 = this.o;
                    textView5.setTypeface(textView5.getTypeface(), this.g.getDialogUnreadBubbleTextStyle());
                }
            }
        }

        private void applyUnreadStyle() {
            DialogListStyle dialogListStyle = this.g;
            if (dialogListStyle != null) {
                ViewGroup viewGroup = this.i;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(dialogListStyle.getDialogUnreadItemBackground());
                }
                TextView textView = this.j;
                if (textView != null) {
                    textView.setTextColor(this.g.getDialogUnreadTitleTextColor());
                    this.j.setTypeface(Typeface.DEFAULT, this.g.getDialogUnreadTitleTextStyle());
                }
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setTextColor(this.g.getDialogUnreadDateColor());
                    this.k.setTypeface(Typeface.DEFAULT, this.g.getDialogUnreadDateStyle());
                }
                TextView textView3 = this.n;
                if (textView3 != null) {
                    textView3.setTextColor(this.g.getDialogUnreadMessageTextColor());
                    this.n.setTypeface(Typeface.DEFAULT, this.g.getDialogUnreadMessageTextStyle());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBind$0(IDialog iDialog, View view) {
            OnDialogClickListener onDialogClickListener = this.b;
            if (onDialogClickListener != null) {
                onDialogClickListener.onDialogClick(iDialog);
            }
            OnDialogViewClickListener onDialogViewClickListener = this.d;
            if (onDialogViewClickListener != null) {
                onDialogViewClickListener.onDialogViewClick(view, iDialog);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$onBind$1(IDialog iDialog, View view) {
            OnDialogLongClickListener onDialogLongClickListener = this.c;
            if (onDialogLongClickListener != null) {
                onDialogLongClickListener.onDialogLongClick(iDialog);
            }
            OnDialogViewLongClickListener onDialogViewLongClickListener = this.e;
            if (onDialogViewLongClickListener != null) {
                onDialogViewLongClickListener.onDialogViewLongClick(view, iDialog);
            }
            return (this.c == null && this.e == null) ? false : true;
        }

        public String getDateString(Date date) {
            return DateFormatter.format(date, DateFormatter.Template.TIME);
        }

        public DialogListStyle getDialogStyle() {
            return this.g;
        }

        public void setDialogStyle(DialogListStyle dialogListStyle) {
            this.g = dialogListStyle;
            applyStyle();
        }

        @Override // com.stfalcon.chatkit.commons.ViewHolder
        public void onBind(final DIALOG dialog) {
            if (dialog.getUnreadCount() > 0) {
                applyUnreadStyle();
            } else {
                applyDefaultStyle();
            }
            this.j.setText(dialog.getDialogName());
            if (dialog.getLastMessage() != null) {
                Date createdAt = dialog.getLastMessage().getCreatedAt();
                DateFormatter.Formatter formatter = this.f;
                String dateString = formatter != null ? formatter.format(createdAt) : null;
                TextView textView = this.k;
                if (dateString == null) {
                    dateString = getDateString(createdAt);
                }
                textView.setText(dateString);
            } else {
                this.k.setText((CharSequence) null);
            }
            ImageLoader imageLoader = this.a;
            if (imageLoader != null) {
                imageLoader.loadImage(this.l, dialog.getDialogPhoto(), null);
            }
            if (this.a != null && dialog.getLastMessage() != null) {
                this.a.loadImage(this.m, dialog.getLastMessage().getUser().getAvatar(), null);
            }
            int i = 8;
            this.m.setVisibility((!this.g.isDialogMessageAvatarEnabled() || dialog.getUsers().size() <= 1 || dialog.getLastMessage() == null) ? 8 : 0);
            if (dialog.getLastMessage() != null) {
                this.n.setText(dialog.getLastMessage().getText());
            } else {
                this.n.setText((CharSequence) null);
            }
            this.o.setText(String.valueOf(dialog.getUnreadCount()));
            TextView textView2 = this.o;
            if (this.g.isDialogUnreadBubbleEnabled() && dialog.getUnreadCount() > 0) {
                i = 0;
            }
            textView2.setVisibility(i);
            this.h.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s8.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBind$0(dialog, view);
                }
            });
            this.h.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.realsil.sdk.bbpro.s8.c
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.a.lambda$onBind$1(dialog, view);
                }
            });
        }
    }

    public interface OnDialogClickListener<DIALOG extends IDialog> {
        void onDialogClick(DIALOG dialog);
    }

    public interface OnDialogLongClickListener<DIALOG extends IDialog> {
        void onDialogLongClick(DIALOG dialog);
    }

    public interface OnDialogViewClickListener<DIALOG extends IDialog> {
        void onDialogViewClick(View view, DIALOG dialog);
    }

    public interface OnDialogViewLongClickListener<DIALOG extends IDialog> {
        void onDialogViewLongClick(View view, DIALOG dialog);
    }

    public DialogsListAdapter(ImageLoader imageLoader) {
        this(R.layout.item_dialog, DialogViewHolder.class, imageLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortByLastMessageDate$0(IDialog iDialog, IDialog iDialog2) {
        if (iDialog.getLastMessage().getCreatedAt().after(iDialog2.getLastMessage().getCreatedAt())) {
            return -1;
        }
        return iDialog.getLastMessage().getCreatedAt().before(iDialog2.getLastMessage().getCreatedAt()) ? 1 : 0;
    }

    public void addItem(DIALOG dialog) {
        this.a.add(dialog);
        notifyItemInserted(this.a.size() - 1);
    }

    public void addItems(List<DIALOG> list) {
        if (list != null) {
            if (this.a == null) {
                this.a = new ArrayList();
            }
            int size = this.a.size();
            this.a.addAll(list);
            notifyItemRangeInserted(size, this.a.size());
        }
    }

    public void clear() {
        List list = this.a;
        if (list != null) {
            list.clear();
        }
        notifyDataSetChanged();
    }

    public void deleteById(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            if (((IDialog) this.a.get(i)).getId().equals(str)) {
                this.a.remove(i);
                notifyItemRemoved(i);
            }
        }
    }

    public int getDialogPosition(DIALOG dialog) {
        return this.a.indexOf(dialog);
    }

    public ImageLoader getImageLoader() {
        return this.d;
    }

    @Nullable
    public DIALOG getItemById(String str) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        for (DIALOG dialog : this.a) {
            if (dialog.getId() == null && str == null) {
                return dialog;
            }
            if (dialog.getId() != null && dialog.getId().equals(str)) {
                return dialog;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public OnDialogClickListener getOnDialogClickListener() {
        return this.e;
    }

    public OnDialogViewClickListener getOnDialogViewClickListener() {
        return this.f;
    }

    public OnDialogViewLongClickListener<DIALOG> getOnDialogViewLongClickListener() {
        return this.h;
    }

    public OnDialogLongClickListener getOnLongItemClickListener() {
        return this.g;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public void moveItem(int i, int i2) {
        this.a.add(i2, (IDialog) this.a.remove(i));
        notifyItemMoved(i, i2);
    }

    public void setDatesFormatter(DateFormatter.Formatter formatter) {
        this.j = formatter;
    }

    public void setImageLoader(ImageLoader imageLoader) {
        this.d = imageLoader;
    }

    public void setItems(List<DIALOG> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    public void setOnDialogClickListener(OnDialogClickListener<DIALOG> onDialogClickListener) {
        this.e = onDialogClickListener;
    }

    public void setOnDialogLongClickListener(OnDialogLongClickListener<DIALOG> onDialogLongClickListener) {
        this.g = onDialogLongClickListener;
    }

    public void setOnDialogViewClickListener(OnDialogViewClickListener<DIALOG> onDialogViewClickListener) {
        this.f = onDialogViewClickListener;
    }

    public void setOnDialogViewLongClickListener(OnDialogViewLongClickListener<DIALOG> onDialogViewLongClickListener) {
        this.h = onDialogViewLongClickListener;
    }

    public void setStyle(DialogListStyle dialogListStyle) {
        this.i = dialogListStyle;
    }

    public void sort(Comparator<DIALOG> comparator) {
        Collections.sort(this.a, comparator);
        notifyDataSetChanged();
    }

    public void sortByLastMessageDate() {
        Collections.sort(this.a, new Comparator() { // from class: com.realsil.sdk.bbpro.s8.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DialogsListAdapter.lambda$sortByLastMessageDate$0((IDialog) obj, (IDialog) obj2);
            }
        });
        notifyDataSetChanged();
    }

    public boolean updateDialogWithMessage(String str, IMessage iMessage) {
        for (int i = 0; i < this.a.size(); i++) {
            if (((IDialog) this.a.get(i)).getId().equals(str)) {
                ((IDialog) this.a.get(i)).setLastMessage(iMessage);
                notifyItemChanged(i);
                if (i != 0) {
                    Collections.swap(this.a, i, 0);
                    notifyItemMoved(i, 0);
                }
                return true;
            }
        }
        return false;
    }

    public void updateItem(int i, DIALOG dialog) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.set(i, dialog);
        notifyItemChanged(i);
    }

    public void updateItemById(DIALOG dialog) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (((IDialog) this.a.get(i)).getId().equals(dialog.getId())) {
                this.a.set(i, dialog);
                notifyItemChanged(i);
                return;
            }
        }
    }

    public void upsertItem(DIALOG dialog) {
        for (int i = 0; i < this.a.size(); i++) {
            if (((IDialog) this.a.get(i)).getId().equals(dialog.getId())) {
                this.a.set(i, dialog);
                notifyItemChanged(i);
                return;
            }
        }
        addItem(dialog);
    }

    public DialogsListAdapter(@LayoutRes int i, ImageLoader imageLoader) {
        this(i, DialogViewHolder.class, imageLoader);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseDialogViewHolder baseDialogViewHolder, int i) {
        baseDialogViewHolder.setImageLoader(this.d);
        baseDialogViewHolder.setOnDialogClickListener(this.e);
        baseDialogViewHolder.setOnDialogViewClickListener(this.f);
        baseDialogViewHolder.setOnLongItemClickListener(this.g);
        baseDialogViewHolder.setOnDialogViewLongClickListener(this.h);
        baseDialogViewHolder.setDatesFormatter(this.j);
        baseDialogViewHolder.onBind(this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseDialogViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.b, viewGroup, false);
        try {
            Constructor declaredConstructor = this.c.getDeclaredConstructor(View.class);
            declaredConstructor.setAccessible(true);
            BaseDialogViewHolder baseDialogViewHolder = (BaseDialogViewHolder) declaredConstructor.newInstance(viewInflate);
            if (baseDialogViewHolder instanceof DialogViewHolder) {
                ((DialogViewHolder) baseDialogViewHolder).setDialogStyle(this.i);
            }
            return baseDialogViewHolder;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public DialogsListAdapter(@LayoutRes int i, Class<? extends BaseDialogViewHolder> cls, ImageLoader imageLoader) {
        this.a = new ArrayList();
        this.b = i;
        this.c = cls;
        this.d = imageLoader;
    }

    public void addItem(int i, DIALOG dialog) {
        this.a.add(i, dialog);
        notifyItemInserted(i);
    }
}
