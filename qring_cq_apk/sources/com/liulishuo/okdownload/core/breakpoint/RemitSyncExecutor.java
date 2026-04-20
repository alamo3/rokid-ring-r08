package com.liulishuo.okdownload.core.breakpoint;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.Util;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class RemitSyncExecutor implements Handler.Callback {
    public final Handler a;
    public final Set b;
    public final RemitAgent c;

    public interface RemitAgent {
        void removeInfo(int i);

        void syncCacheToDB(int i) throws IOException;

        void syncCacheToDB(List<Integer> list) throws IOException;
    }

    public RemitSyncExecutor(@NonNull RemitAgent remitAgent) {
        this.c = remitAgent;
        this.b = new HashSet();
        HandlerThread handlerThread = new HandlerThread("OkDownload RemitHandoverToDB");
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == -3) {
            int i2 = message.arg1;
            this.b.remove(Integer.valueOf(i2));
            this.c.removeInfo(i2);
            Util.d("RemitSyncExecutor", "remove info " + i2);
            return true;
        }
        if (i == -2) {
            int i3 = message.arg1;
            this.b.remove(Integer.valueOf(i3));
            Util.d("RemitSyncExecutor", "remove free bunch id " + i3);
            return true;
        }
        if (i == -1) {
            List list = (List) message.obj;
            this.b.removeAll(list);
            Util.d("RemitSyncExecutor", "remove free bunch ids " + list);
            return true;
        }
        if (i != 0) {
            try {
                this.c.syncCacheToDB(i);
                this.b.add(Integer.valueOf(i));
                Util.d("RemitSyncExecutor", "sync info with id: " + i);
                return true;
            } catch (IOException unused) {
                Util.w("RemitSyncExecutor", "sync cache to db failed for id: " + i);
                return true;
            }
        }
        List<Integer> list2 = (List) message.obj;
        try {
            this.c.syncCacheToDB(list2);
            this.b.addAll(list2);
            Util.d("RemitSyncExecutor", "sync bunch info with ids: " + list2);
            return true;
        } catch (IOException unused2) {
            Util.w("RemitSyncExecutor", "sync info to db failed for ids: " + list2);
            return true;
        }
    }

    public boolean isFreeToDatabase(int i) {
        return this.b.contains(Integer.valueOf(i));
    }

    public void postRemoveFreeId(int i) {
        Message messageObtainMessage = this.a.obtainMessage(-2);
        messageObtainMessage.arg1 = i;
        this.a.sendMessage(messageObtainMessage);
    }

    public void postRemoveFreeIds(List<Integer> list) {
        Message messageObtainMessage = this.a.obtainMessage(-1);
        messageObtainMessage.obj = list;
        this.a.sendMessage(messageObtainMessage);
    }

    public void postRemoveInfo(int i) {
        Message messageObtainMessage = this.a.obtainMessage(-3);
        messageObtainMessage.arg1 = i;
        this.a.sendMessage(messageObtainMessage);
    }

    public void postSync(int i) {
        this.a.sendEmptyMessage(i);
    }

    public void postSyncInfoDelay(int i, long j) {
        this.a.sendEmptyMessageDelayed(i, j);
    }

    public void removePostWithId(int i) {
        this.a.removeMessages(i);
    }

    public void removePostWithIds(int[] iArr) {
        for (int i : iArr) {
            this.a.removeMessages(i);
        }
    }

    public void shutdown() {
        this.a.getLooper().quit();
    }

    public void postSync(List<Integer> list) {
        Message messageObtainMessage = this.a.obtainMessage(0);
        messageObtainMessage.obj = list;
        this.a.sendMessage(messageObtainMessage);
    }

    public RemitSyncExecutor(@NonNull RemitAgent remitAgent, @Nullable Handler handler, @NonNull Set<Integer> set) {
        this.c = remitAgent;
        this.a = handler;
        this.b = set;
    }
}
