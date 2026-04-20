package com.elvishew.xlog.printer.file;

import com.elvishew.xlog.flattener.Flattener;
import com.elvishew.xlog.flattener.Flattener2;
import com.elvishew.xlog.internal.DefaultsFactory;
import com.elvishew.xlog.internal.Platform;
import com.elvishew.xlog.internal.printer.file.backup.BackupStrategyWrapper;
import com.elvishew.xlog.internal.printer.file.backup.BackupUtil;
import com.elvishew.xlog.printer.Printer;
import com.elvishew.xlog.printer.file.backup.BackupStrategy;
import com.elvishew.xlog.printer.file.backup.BackupStrategy2;
import com.elvishew.xlog.printer.file.clean.CleanStrategy;
import com.elvishew.xlog.printer.file.naming.FileNameGenerator;
import com.elvishew.xlog.printer.file.writer.Writer;
import java.io.File;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public class FilePrinter implements Printer {
    public final String a;
    public final FileNameGenerator b;
    public final BackupStrategy2 c;
    public final CleanStrategy d;
    public final boolean e;
    public Flattener2 f;
    public Writer g;
    public volatile Worker h = new Worker();

    public static class Builder {
        public String a;
        public FileNameGenerator b;
        public BackupStrategy2 c;
        public CleanStrategy d;
        public boolean e;
        public Flattener2 f;
        public Writer g;

        public Builder(String str) {
            this.a = str;
        }

        private void fillEmptyFields() {
            if (this.b == null) {
                this.b = DefaultsFactory.createFileNameGenerator();
            }
            if (this.c == null) {
                this.c = DefaultsFactory.createBackupStrategy();
            }
            if (this.d == null) {
                this.d = DefaultsFactory.createCleanStrategy();
            }
            if (this.f == null) {
                this.f = DefaultsFactory.createFlattener2();
            }
            if (this.g == null) {
                this.g = DefaultsFactory.createWriter();
            }
        }

        public Builder backupStrategy(BackupStrategy backupStrategy) {
            if (!(backupStrategy instanceof BackupStrategy2)) {
                backupStrategy = new BackupStrategyWrapper(backupStrategy);
            }
            BackupStrategy2 backupStrategy2 = (BackupStrategy2) backupStrategy;
            this.c = backupStrategy2;
            BackupUtil.verifyBackupStrategy(backupStrategy2);
            return this;
        }

        public FilePrinter build() {
            fillEmptyFields();
            return new FilePrinter(this);
        }

        public Builder cleanStrategy(CleanStrategy cleanStrategy) {
            this.d = cleanStrategy;
            return this;
        }

        public Builder fileNameGenerator(FileNameGenerator fileNameGenerator) {
            this.b = fileNameGenerator;
            return this;
        }

        public Builder flattener(Flattener2 flattener2) {
            this.f = flattener2;
            return this;
        }

        @Deprecated
        public Builder logFlattener(final Flattener flattener) {
            return flattener(new Flattener2() { // from class: com.elvishew.xlog.printer.file.FilePrinter.Builder.1
                @Override // com.elvishew.xlog.flattener.Flattener2
                public CharSequence flatten(long j, int i, String str, String str2) {
                    return flattener.flatten(i, str, str2);
                }
            });
        }

        public Builder writer(Writer writer) {
            this.g = writer;
            return this;
        }

        public Builder cleanStrategy(CleanStrategy cleanStrategy, boolean z) {
            this.d = cleanStrategy;
            this.e = z;
            return this;
        }
    }

    public static class LogItem {
        public long a;
        public int b;
        public String c;
        public String d;

        public LogItem(long j, int i, String str, String str2) {
            this.a = j;
            this.b = i;
            this.c = str;
            this.d = str2;
        }
    }

    public class Worker implements Runnable {
        public BlockingQueue a;
        public volatile boolean b;

        private Worker() {
            this.a = new LinkedBlockingQueue();
        }

        public void enqueue(LogItem logItem) {
            try {
                this.a.put(logItem);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public boolean isStarted() {
            boolean z;
            synchronized (this) {
                z = this.b;
            }
            return z;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    LogItem logItem = (LogItem) this.a.take();
                    if (logItem == null) {
                        return;
                    } else {
                        FilePrinter.this.doPrintln(logItem.a, logItem.b, logItem.c, logItem.d);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    synchronized (this) {
                        this.b = false;
                        return;
                    }
                }
            }
        }

        public void start() {
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    new Thread(this).start();
                    this.b = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public FilePrinter(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        checkLogFolder();
    }

    private void checkLogFolder() {
        File file = new File(this.a);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private void cleanLogFilesIfNecessary(String str) {
        File[] fileArrListFiles = new File(this.a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if ((str == null || !str.equals(file.getName())) && this.d.shouldClean(file)) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPrintln(long j, int i, String str, String str2) {
        String openedFileName = this.g.getOpenedFileName();
        boolean zIsOpened = this.g.isOpened();
        if (openedFileName == null || !zIsOpened || this.b.isFileNameChangeable()) {
            String strGenerateFileName = this.b.generateFileName(i, System.currentTimeMillis());
            if (strGenerateFileName == null || strGenerateFileName.trim().length() == 0) {
                Platform.get().error("File name should not be empty, ignore log: " + str2);
                return;
            }
            if (!strGenerateFileName.equals(openedFileName) || !zIsOpened) {
                this.g.close();
                cleanLogFilesIfNecessary(null);
                if (!this.g.open(new File(this.a, strGenerateFileName))) {
                    return;
                } else {
                    openedFileName = strGenerateFileName;
                }
            }
        }
        File openedFile = this.g.getOpenedFile();
        if (this.c.shouldBackup(openedFile)) {
            this.g.close();
            BackupUtil.backup(openedFile, this.c);
            if (!this.g.open(new File(this.a, openedFileName))) {
                return;
            }
        }
        this.g.appendLog(this.f.flatten(j, i, str, str2).toString());
    }

    @Override // com.elvishew.xlog.printer.Printer
    public void println(int i, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.h.isStarted()) {
            this.h.start();
        }
        this.h.enqueue(new LogItem(jCurrentTimeMillis, i, str, str2));
    }
}
