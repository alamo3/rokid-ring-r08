package com.liulishuo.okdownload.core.breakpoint;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.download.DownloadStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BreakpointInfo {
    public final int a;
    public final String b;
    public String c;
    public final File d;
    public File e;
    public final DownloadStrategy.FilenameHolder f;
    public final List g = new ArrayList();
    public final boolean h;
    public boolean i;

    public BreakpointInfo(int i, @NonNull String str, @NonNull File file, @Nullable String str2) {
        this.a = i;
        this.b = str;
        this.d = file;
        if (Util.isEmpty(str2)) {
            this.f = new DownloadStrategy.FilenameHolder();
            this.h = true;
        } else {
            this.f = new DownloadStrategy.FilenameHolder(str2);
            this.h = false;
            this.e = new File(file, str2);
        }
    }

    public void addBlock(BlockInfo blockInfo) {
        this.g.add(blockInfo);
    }

    public BreakpointInfo copy() {
        BreakpointInfo breakpointInfo = new BreakpointInfo(this.a, this.b, this.d, this.f.get(), this.h);
        breakpointInfo.i = this.i;
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            breakpointInfo.g.add(((BlockInfo) it.next()).copy());
        }
        return breakpointInfo;
    }

    public BreakpointInfo copyWithReplaceId(int i) {
        BreakpointInfo breakpointInfo = new BreakpointInfo(i, this.b, this.d, this.f.get(), this.h);
        breakpointInfo.i = this.i;
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            breakpointInfo.g.add(((BlockInfo) it.next()).copy());
        }
        return breakpointInfo;
    }

    public BreakpointInfo copyWithReplaceIdAndUrl(int i, String str) {
        BreakpointInfo breakpointInfo = new BreakpointInfo(i, str, this.d, this.f.get(), this.h);
        breakpointInfo.i = this.i;
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            breakpointInfo.g.add(((BlockInfo) it.next()).copy());
        }
        return breakpointInfo;
    }

    public BlockInfo getBlock(int i) {
        return (BlockInfo) this.g.get(i);
    }

    public int getBlockCount() {
        return this.g.size();
    }

    @Nullable
    public String getEtag() {
        return this.c;
    }

    @Nullable
    public File getFile() {
        String str = this.f.get();
        if (str == null) {
            return null;
        }
        if (this.e == null) {
            this.e = new File(this.d, str);
        }
        return this.e;
    }

    @Nullable
    public String getFilename() {
        return this.f.get();
    }

    public DownloadStrategy.FilenameHolder getFilenameHolder() {
        return this.f;
    }

    public int getId() {
        return this.a;
    }

    public long getTotalLength() {
        if (isChunked()) {
            return getTotalOffset();
        }
        Object[] array = this.g.toArray();
        long contentLength = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof BlockInfo) {
                    contentLength += ((BlockInfo) obj).getContentLength();
                }
            }
        }
        return contentLength;
    }

    public long getTotalOffset() {
        Object[] array = this.g.toArray();
        long currentOffset = 0;
        if (array != null) {
            for (Object obj : array) {
                if (obj instanceof BlockInfo) {
                    currentOffset += ((BlockInfo) obj).getCurrentOffset();
                }
            }
        }
        return currentOffset;
    }

    public String getUrl() {
        return this.b;
    }

    public boolean isChunked() {
        return this.i;
    }

    public boolean isLastBlock(int i) {
        return i == this.g.size() - 1;
    }

    public boolean isSameFrom(DownloadTask downloadTask) {
        if (!this.d.equals(downloadTask.getParentFile()) || !this.b.equals(downloadTask.getUrl())) {
            return false;
        }
        String filename = downloadTask.getFilename();
        if (filename != null && filename.equals(this.f.get())) {
            return true;
        }
        if (this.h && downloadTask.isFilenameFromResponse()) {
            return filename == null || filename.equals(this.f.get());
        }
        return false;
    }

    public boolean isSingleBlock() {
        return this.g.size() == 1;
    }

    public boolean isTaskOnlyProvidedParentPath() {
        return this.h;
    }

    public void resetBlockInfos() {
        this.g.clear();
    }

    public void resetInfo() {
        this.g.clear();
        this.c = null;
    }

    public void reuseBlocks(BreakpointInfo breakpointInfo) {
        this.g.clear();
        this.g.addAll(breakpointInfo.g);
    }

    public void setChunked(boolean z) {
        this.i = z;
    }

    public void setEtag(String str) {
        this.c = str;
    }

    public String toString() {
        return "id[" + this.a + "] url[" + this.b + "] etag[" + this.c + "] taskOnlyProvidedParentPath[" + this.h + "] parent path[" + this.d + "] filename[" + this.f.get() + "] block(s):" + this.g.toString();
    }

    public BreakpointInfo(int i, @NonNull String str, @NonNull File file, @Nullable String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.d = file;
        if (Util.isEmpty(str2)) {
            this.f = new DownloadStrategy.FilenameHolder();
        } else {
            this.f = new DownloadStrategy.FilenameHolder(str2);
        }
        this.h = z;
    }
}
