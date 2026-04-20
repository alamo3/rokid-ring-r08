package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class TopicsStore {
    public static WeakReference d;
    public final SharedPreferences a;
    public SharedPreferencesQueue b;
    public final Executor c;

    private TopicsStore(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    @VisibleForTesting
    public static synchronized void clearCaches() {
        WeakReference weakReference = d;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @WorkerThread
    public static synchronized TopicsStore getInstance(Context context, Executor executor) {
        TopicsStore topicsStore;
        try {
            WeakReference weakReference = d;
            topicsStore = weakReference != null ? (TopicsStore) weakReference.get() : null;
            if (topicsStore == null) {
                topicsStore = new TopicsStore(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                topicsStore.initStore();
                d = new WeakReference(topicsStore);
            }
        } catch (Throwable th) {
            throw th;
        }
        return topicsStore;
    }

    @WorkerThread
    private synchronized void initStore() {
        this.b = SharedPreferencesQueue.createInstance(this.a, "topic_operation_queue", ",", this.c);
    }

    public synchronized boolean addTopicOperation(TopicOperation topicOperation) {
        return this.b.add(topicOperation.serialize());
    }

    public synchronized void clearTopicOperations() {
        this.b.clear();
    }

    @Nullable
    public synchronized TopicOperation getNextTopicOperation() {
        return TopicOperation.from(this.b.peek());
    }

    @NonNull
    public synchronized List<TopicOperation> getOperations() {
        ArrayList arrayList;
        List<String> list = this.b.toList();
        arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TopicOperation.from(it.next()));
        }
        return arrayList;
    }

    @Nullable
    public synchronized TopicOperation pollTopicOperation() {
        try {
        } catch (NoSuchElementException unused) {
            Log.e("FirebaseMessaging", "Polling operation queue failed");
            return null;
        }
        return TopicOperation.from(this.b.remove());
    }

    public synchronized boolean removeTopicOperation(TopicOperation topicOperation) {
        return this.b.remove(topicOperation.serialize());
    }
}
