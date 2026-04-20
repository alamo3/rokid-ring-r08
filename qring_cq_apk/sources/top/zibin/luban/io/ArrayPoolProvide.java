package top.zibin.luban.io;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ArrayPoolProvide {
    public static ArrayPoolProvide d;
    public final HashSet a = new HashSet();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final LruArrayPool c = new LruArrayPool(4194304);

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static ArrayPoolProvide getInstance() {
        if (d == null) {
            synchronized (ArrayPoolProvide.class) {
                try {
                    if (d == null) {
                        d = new ArrayPoolProvide();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private BufferedInputStreamWrap wrapInputStream(ContentResolver contentResolver, Uri uri) {
        BufferedInputStreamWrap bufferedInputStreamWrap = null;
        try {
            BufferedInputStreamWrap bufferedInputStreamWrap2 = new BufferedInputStreamWrap(contentResolver.openInputStream(uri));
            try {
                int iAvailable = bufferedInputStreamWrap2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                bufferedInputStreamWrap2.mark(iAvailable);
                this.b.put(uri.toString(), bufferedInputStreamWrap2);
                this.a.add(uri.toString());
                return bufferedInputStreamWrap2;
            } catch (Exception e) {
                e = e;
                bufferedInputStreamWrap = bufferedInputStreamWrap2;
                e.printStackTrace();
                return bufferedInputStreamWrap;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void clearMemory() {
        for (String str : this.a) {
            close((BufferedInputStreamWrap) this.b.get(str));
            this.b.remove(str);
        }
        this.a.clear();
        this.c.clearMemory();
    }

    public byte[] get(int i) {
        return (byte[]) this.c.get(i, byte[].class);
    }

    public InputStream openInputStream(ContentResolver contentResolver, Uri uri) {
        try {
            try {
                BufferedInputStreamWrap bufferedInputStreamWrapWrapInputStream = (BufferedInputStreamWrap) this.b.get(uri.toString());
                if (bufferedInputStreamWrapWrapInputStream != null) {
                    bufferedInputStreamWrapWrapInputStream.reset();
                } else {
                    bufferedInputStreamWrapWrapInputStream = wrapInputStream(contentResolver, uri);
                }
                return bufferedInputStreamWrapWrapInputStream;
            } catch (Exception unused) {
                return contentResolver.openInputStream(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return wrapInputStream(contentResolver, uri);
        }
    }

    public void put(byte[] bArr) {
        this.c.put(bArr);
    }

    private BufferedInputStreamWrap wrapInputStream(String str) {
        BufferedInputStreamWrap bufferedInputStreamWrap = null;
        try {
            BufferedInputStreamWrap bufferedInputStreamWrap2 = new BufferedInputStreamWrap(new FileInputStream(str));
            try {
                int iAvailable = bufferedInputStreamWrap2.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                bufferedInputStreamWrap2.mark(iAvailable);
                this.b.put(str, bufferedInputStreamWrap2);
                this.a.add(str);
                return bufferedInputStreamWrap2;
            } catch (Exception e) {
                e = e;
                bufferedInputStreamWrap = bufferedInputStreamWrap2;
                e.printStackTrace();
                return bufferedInputStreamWrap;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public InputStream openInputStream(String str) {
        try {
            BufferedInputStreamWrap bufferedInputStreamWrapWrapInputStream = (BufferedInputStreamWrap) this.b.get(str);
            if (bufferedInputStreamWrapWrapInputStream != null) {
                bufferedInputStreamWrapWrapInputStream.reset();
            } else {
                bufferedInputStreamWrapWrapInputStream = wrapInputStream(str);
            }
            return bufferedInputStreamWrapWrapInputStream;
        } catch (Exception unused) {
            return wrapInputStream(str);
        }
    }
}
