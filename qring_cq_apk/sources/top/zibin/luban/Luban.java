package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import top.zibin.luban.io.ArrayPoolProvide;

/* JADX INFO: loaded from: classes5.dex */
public class Luban implements Handler.Callback {
    public String a;
    public boolean b;
    public boolean c;
    public int d;
    public OnRenameListener e;
    public OnCompressListener f;
    public OnNewCompressListener g;
    public CompressionPredicate h;
    public List i;
    public Handler j;

    public static class Builder {
        public Context a;
        public String b;
        public boolean c;
        public OnRenameListener f;
        public OnCompressListener g;
        public OnNewCompressListener h;
        public CompressionPredicate i;
        public boolean d = true;
        public int e = 100;
        public List j = new ArrayList();

        public Builder(Context context) {
            this.a = context;
        }

        private Luban build() {
            return new Luban(this);
        }

        public Builder filter(CompressionPredicate compressionPredicate) {
            this.i = compressionPredicate;
            return this;
        }

        public File get(String str) throws IOException {
            return get(str, 0);
        }

        public Builder ignoreBy(int i) {
            this.e = i;
            return this;
        }

        public Builder isUseIOBufferPool(boolean z) {
            this.d = z;
            return this;
        }

        public void launch() {
            build().launch(this.a);
        }

        public Builder load(InputStreamProvider inputStreamProvider) {
            this.j.add(inputStreamProvider);
            return this;
        }

        @Deprecated
        public Builder putGear(int i) {
            return this;
        }

        public Builder setCompressListener(OnCompressListener onCompressListener) {
            this.g = onCompressListener;
            return this;
        }

        @Deprecated
        public Builder setFocusAlpha(boolean z) {
            this.c = z;
            return this;
        }

        public Builder setRenameListener(OnRenameListener onRenameListener) {
            this.f = onRenameListener;
            return this;
        }

        public Builder setTargetDir(String str) {
            this.b = str;
            return this;
        }

        public File get(final String str, final int i) throws IOException {
            return build().get(new InputStreamAdapter() { // from class: top.zibin.luban.Luban.Builder.4
                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public int getIndex() {
                    return i;
                }

                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public String getPath() {
                    return str;
                }

                @Override // top.zibin.luban.InputStreamAdapter
                public InputStream openInternal() {
                    return ArrayPoolProvide.getInstance().openInputStream(str);
                }
            }, this.a);
        }

        public <T> Builder load(List<T> list) {
            int i = -1;
            for (T t : list) {
                i++;
                if (t instanceof String) {
                    load((String) t, i);
                } else if (t instanceof File) {
                    load((File) t, i);
                } else {
                    if (!(t instanceof Uri)) {
                        throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                    }
                    load((Uri) t, i);
                }
            }
            return this;
        }

        public Builder setCompressListener(OnNewCompressListener onNewCompressListener) {
            this.h = onNewCompressListener;
            return this;
        }

        public List<File> get() throws IOException {
            return build().get(this.a);
        }

        public Builder load(File file) {
            load(file, 0);
            return this;
        }

        private Builder load(final File file, final int i) {
            this.j.add(new InputStreamAdapter() { // from class: top.zibin.luban.Luban.Builder.1
                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public int getIndex() {
                    return i;
                }

                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public String getPath() {
                    return file.getAbsolutePath();
                }

                @Override // top.zibin.luban.InputStreamAdapter
                public InputStream openInternal() {
                    return ArrayPoolProvide.getInstance().openInputStream(file.getAbsolutePath());
                }
            });
            return this;
        }

        public Builder load(String str) {
            load(str, 0);
            return this;
        }

        private Builder load(final String str, final int i) {
            this.j.add(new InputStreamAdapter() { // from class: top.zibin.luban.Luban.Builder.2
                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public int getIndex() {
                    return i;
                }

                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public String getPath() {
                    return str;
                }

                @Override // top.zibin.luban.InputStreamAdapter
                public InputStream openInternal() {
                    return ArrayPoolProvide.getInstance().openInputStream(str);
                }
            });
            return this;
        }

        public Builder load(Uri uri) {
            load(uri, 0);
            return this;
        }

        private Builder load(final Uri uri, final int i) {
            this.j.add(new InputStreamAdapter() { // from class: top.zibin.luban.Luban.Builder.3
                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public int getIndex() {
                    return i;
                }

                @Override // top.zibin.luban.InputStreamAdapter, top.zibin.luban.InputStreamProvider
                public String getPath() {
                    return Checker.isContent(uri.toString()) ? uri.toString() : uri.getPath();
                }

                @Override // top.zibin.luban.InputStreamAdapter
                public InputStream openInternal() throws IOException {
                    return Builder.this.d ? ArrayPoolProvide.getInstance().openInputStream(Builder.this.a.getContentResolver(), uri) : Builder.this.a.getContentResolver().openInputStream(uri);
                }
            });
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File compress(Context context, InputStreamProvider inputStreamProvider) throws IOException {
        try {
            return compressReal(context, inputStreamProvider);
        } finally {
            inputStreamProvider.close();
        }
    }

    private File compressReal(Context context, InputStreamProvider inputStreamProvider) throws IOException {
        Checker checker = Checker.SINGLE;
        File imageCacheFile = getImageCacheFile(context, checker.extSuffix(inputStreamProvider));
        String path = Checker.isContent(inputStreamProvider.getPath()) ? LubanUtils.getPath(context, Uri.parse(inputStreamProvider.getPath())) : inputStreamProvider.getPath();
        OnRenameListener onRenameListener = this.e;
        if (onRenameListener != null) {
            imageCacheFile = getImageCustomFile(context, onRenameListener.rename(path));
        }
        CompressionPredicate compressionPredicate = this.h;
        return compressionPredicate != null ? (compressionPredicate.apply(path) && checker.needCompress(this.d, path)) ? new Engine(inputStreamProvider, imageCacheFile, this.b).compress() : new File(path) : checker.needCompress(this.d, path) ? new Engine(inputStreamProvider, imageCacheFile, this.b).compress() : new File(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File get(InputStreamProvider inputStreamProvider, Context context) throws IOException {
        try {
            return new Engine(inputStreamProvider, getImageCacheFile(context, Checker.SINGLE.extSuffix(inputStreamProvider)), this.b).compress();
        } finally {
            inputStreamProvider.close();
        }
    }

    private File getImageCacheDir(Context context) {
        return getImageCacheDir(context, "luban_disk_cache");
    }

    private File getImageCacheFile(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = getImageCacheDir(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    private File getImageCustomFile(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = getImageCacheDir(context).getAbsolutePath();
        }
        return new File(this.a + "/" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launch(final Context context) {
        List list = this.i;
        if (list != null && list.size() != 0) {
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                final InputStreamProvider inputStreamProvider = (InputStreamProvider) it.next();
                AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: top.zibin.luban.Luban.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Luban.this.j.sendMessage(Luban.this.j.obtainMessage(1));
                            File fileCompress = Luban.this.compress(context, inputStreamProvider);
                            Message messageObtainMessage = Luban.this.j.obtainMessage(0);
                            messageObtainMessage.arg1 = inputStreamProvider.getIndex();
                            messageObtainMessage.obj = fileCompress;
                            Bundle bundle = new Bundle();
                            bundle.putString("source", inputStreamProvider.getPath());
                            messageObtainMessage.setData(bundle);
                            Luban.this.j.sendMessage(messageObtainMessage);
                        } catch (Exception unused) {
                            Message messageObtainMessage2 = Luban.this.j.obtainMessage(2);
                            messageObtainMessage2.arg1 = inputStreamProvider.getIndex();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("source", inputStreamProvider.getPath());
                            messageObtainMessage2.setData(bundle2);
                            Luban.this.j.sendMessage(messageObtainMessage2);
                        }
                    }
                });
                it.remove();
            }
            return;
        }
        OnCompressListener onCompressListener = this.f;
        if (onCompressListener != null) {
            onCompressListener.onError(-1, new NullPointerException("image file cannot be null"));
        }
        OnNewCompressListener onNewCompressListener = this.g;
        if (onNewCompressListener != null) {
            onNewCompressListener.onError("", new NullPointerException("image file cannot be null"));
        }
    }

    public static Builder with(Context context) {
        return new Builder(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            OnCompressListener onCompressListener = this.f;
            if (onCompressListener != null) {
                onCompressListener.onSuccess(message.arg1, (File) message.obj);
            }
            OnNewCompressListener onNewCompressListener = this.g;
            if (onNewCompressListener == null) {
                return false;
            }
            onNewCompressListener.onSuccess(message.getData().getString("source"), (File) message.obj);
            return false;
        }
        if (i == 1) {
            OnCompressListener onCompressListener2 = this.f;
            if (onCompressListener2 != null) {
                onCompressListener2.onStart();
            }
            OnNewCompressListener onNewCompressListener2 = this.g;
            if (onNewCompressListener2 == null) {
                return false;
            }
            onNewCompressListener2.onStart();
            return false;
        }
        if (i != 2) {
            return false;
        }
        OnCompressListener onCompressListener3 = this.f;
        if (onCompressListener3 != null) {
            onCompressListener3.onError(message.arg1, (Throwable) message.obj);
        }
        OnNewCompressListener onNewCompressListener3 = this.g;
        if (onNewCompressListener3 == null) {
            return false;
        }
        onNewCompressListener3.onError(message.getData().getString("source"), (Throwable) message.obj);
        return false;
    }

    private Luban(Builder builder) {
        this.a = builder.b;
        this.b = builder.c;
        this.c = builder.d;
        this.e = builder.f;
        this.i = builder.j;
        this.f = builder.g;
        this.g = builder.h;
        this.d = builder.e;
        this.h = builder.i;
        this.j = new Handler(Looper.getMainLooper(), this);
    }

    private static File getImageCacheDir(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            if (Log.isLoggable("Luban", 6)) {
                Log.e("Luban", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(externalCacheDir, str);
        if (file.mkdirs() || (file.exists() && file.isDirectory())) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> get(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            arrayList.add(compress(context, (InputStreamProvider) it.next()));
            it.remove();
        }
        return arrayList;
    }
}
