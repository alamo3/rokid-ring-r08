package com.qcwireless.smart.ui.device.music.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.device.music.adapter.MusicManagerListAdapter;
import com.qcwireless.smart.ui.device.music.bean.Song;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003678B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020)008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020-008F¢\u0006\u0006\u001a\u0004\b4\u00102¨\u00069"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter;", "Lcom/qcwireless/smart/base/dialog/adapter/EasyAdapter;", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MyViewHolder;", "Landroid/content/Context;", "context", "", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "", "position", "", "getItemId", "(I)J", "getItemCount", "()I", "holder", "", "whenBindViewHolder", "(Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MyViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MyViewHolder;", "h", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "i", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "j", "Landroid/view/LayoutInflater;", "mInflater", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$PopWindowUI;", "k", "Landroidx/lifecycle/MutableLiveData;", "_itemState", "Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MusicUI;", "l", "_music", "Landroidx/lifecycle/LiveData;", "getItemState", "()Landroidx/lifecycle/LiveData;", "itemState", "getMusic", "music", "MusicUI", "MyViewHolder", "PopWindowUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicManagerListAdapter extends EasyAdapter<MyViewHolder> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List data;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public LayoutInflater mInflater;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MutableLiveData _itemState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final MutableLiveData _music;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "setName", "(Landroid/widget/TextView;)V", "name", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "getSelectImage", "()Landroid/widget/ImageView;", "setSelectImage", "(Landroid/widget/ImageView;)V", "selectImage", "c", "getShowPop", "setShowPop", "showPop", "d", "getLyrics", "setLyrics", "lyrics", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public TextView name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public ImageView selectImage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public ImageView showPop;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public TextView lyrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.rcv_device_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.name = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.image_select);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.selectImage = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.image_show_pop);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.showPop = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tv_lyrics);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.lyrics = (TextView) viewFindViewById4;
        }

        @NotNull
        public final TextView getLyrics() {
            return this.lyrics;
        }

        @NotNull
        public final TextView getName() {
            return this.name;
        }

        @NotNull
        public final ImageView getSelectImage() {
            return this.selectImage;
        }

        @NotNull
        public final ImageView getShowPop() {
            return this.showPop;
        }

        public final void setLyrics(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.lyrics = textView;
        }

        public final void setName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.name = textView;
        }

        public final void setSelectImage(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.selectImage = imageView;
        }

        public final void setShowPop(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.showPop = imageView;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$PopWindowUI;", "", "Landroid/view/View;", "view", "", "position", "<init>", "(Landroid/view/View;I)V", "component1", "()Landroid/view/View;", "component2", "()I", "copy", "(Landroid/view/View;I)Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$PopWindowUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/view/View;", "getView", "setView", "(Landroid/view/View;)V", "b", "I", "getPosition", "setPosition", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PopWindowUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int position;

        public PopWindowUI() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ PopWindowUI copy$default(PopWindowUI popWindowUI, View view, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                view = popWindowUI.view;
            }
            if ((i2 & 2) != 0) {
                i = popWindowUI.position;
            }
            return popWindowUI.copy(view, i);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final View getView() {
            return this.view;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        @NotNull
        public final PopWindowUI copy(@Nullable View view, int position) {
            return new PopWindowUI(view, position);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PopWindowUI)) {
                return false;
            }
            PopWindowUI popWindowUI = (PopWindowUI) other;
            return Intrinsics.areEqual(this.view, popWindowUI.view) && this.position == popWindowUI.position;
        }

        public final int getPosition() {
            return this.position;
        }

        @Nullable
        public final View getView() {
            return this.view;
        }

        public int hashCode() {
            View view = this.view;
            return ((view == null ? 0 : view.hashCode()) * 31) + Integer.hashCode(this.position);
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public final void setView(@Nullable View view) {
            this.view = view;
        }

        @NotNull
        public String toString() {
            return "PopWindowUI(view=" + this.view + ", position=" + this.position + ")";
        }

        public PopWindowUI(@Nullable View view, int i) {
            this.view = view;
            this.position = i;
        }

        public /* synthetic */ PopWindowUI(View view, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : view, (i2 & 2) != 0 ? 0 : i);
        }
    }

    public MusicManagerListAdapter(@NotNull Context context, @NotNull List<Song> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.data = data;
        this._itemState = new MutableLiveData();
        this._music = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void whenBindViewHolder$lambda$0(MusicManagerListAdapter this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0._itemState.postValue(new PopWindowUI(view, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void whenBindViewHolder$lambda$1(MusicManagerListAdapter this$0, Song bean, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bean, "$bean");
        this$0._music.postValue(new MusicUI(bean.getName(), i));
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final List<Song> getData() {
        return this.data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @NotNull
    public final LiveData<PopWindowUI> getItemState() {
        return this._itemState;
    }

    @NotNull
    public final LiveData<MusicUI> getMusic() {
        return this._music;
    }

    public final void setData(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.mInflater = layoutInflaterFrom;
        Intrinsics.checkNotNull(layoutInflaterFrom);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.recycleview_item_manager_music, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MyViewHolder(viewInflate);
    }

    @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter
    public void whenBindViewHolder(@NotNull MyViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Song song = (Song) this.data.get(position);
        holder.getName().setText(song.getName());
        if (song.getEditMusic()) {
            ViewKt.visible(holder.getSelectImage());
            ViewKt.gone(holder.getShowPop());
        } else {
            ViewKt.gone(holder.getSelectImage());
            ViewKt.visible(holder.getShowPop());
        }
        if (song.getSelect()) {
            holder.getSelectImage().setImageDrawable(SkinCompatResources.getDrawable(this.context, R.mipmap.music_select));
        } else {
            holder.getSelectImage().setImageDrawable(SkinCompatResources.getDrawable(this.context, R.mipmap.music_unselect));
        }
        if (UserConfig.INSTANCE.getInstance().getJieLiMusic()) {
            ViewKt.visible(holder.getLyrics());
        } else {
            ViewKt.gone(holder.getLyrics());
        }
        holder.getShowPop().setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicManagerListAdapter.whenBindViewHolder$lambda$0(this.a, position, view);
            }
        });
        holder.getLyrics().setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.u5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicManagerListAdapter.whenBindViewHolder$lambda$1(this.a, song, position, view);
            }
        });
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MusicUI;", "", "", "musicName", "", "position", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lcom/qcwireless/smart/ui/device/music/adapter/MusicManagerListAdapter$MusicUI;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMusicName", "setMusicName", "(Ljava/lang/String;)V", "b", "I", "getPosition", "setPosition", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MusicUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public String musicName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int position;

        public MusicUI(@NotNull String musicName, int i) {
            Intrinsics.checkNotNullParameter(musicName, "musicName");
            this.musicName = musicName;
            this.position = i;
        }

        public static /* synthetic */ MusicUI copy$default(MusicUI musicUI, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = musicUI.musicName;
            }
            if ((i2 & 2) != 0) {
                i = musicUI.position;
            }
            return musicUI.copy(str, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMusicName() {
            return this.musicName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        @NotNull
        public final MusicUI copy(@NotNull String musicName, int position) {
            Intrinsics.checkNotNullParameter(musicName, "musicName");
            return new MusicUI(musicName, position);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MusicUI)) {
                return false;
            }
            MusicUI musicUI = (MusicUI) other;
            return Intrinsics.areEqual(this.musicName, musicUI.musicName) && this.position == musicUI.position;
        }

        @NotNull
        public final String getMusicName() {
            return this.musicName;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return (this.musicName.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public final void setMusicName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.musicName = str;
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        @NotNull
        public String toString() {
            return "MusicUI(musicName=" + this.musicName + ", position=" + this.position + ")";
        }

        public /* synthetic */ MusicUI(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 0 : i);
        }
    }
}
