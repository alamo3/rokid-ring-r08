package net.sourceforge.pinyin4j.multipinyin;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class Trie {
    public Hashtable a = new Hashtable();
    public String b;
    public Trie c;

    public Trie get(String str) {
        return (Trie) this.a.get(str);
    }

    public Trie getNextTire() {
        return this.c;
    }

    public String getPinyin() {
        return this.b;
    }

    public synchronized void load(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            inputStreamReader = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            String[] strArrSplit = line.split(" ");
                            if (strArrSplit.length == 2) {
                                Trie trie = new Trie();
                                trie.b = strArrSplit[1];
                                put(strArrSplit[0], trie);
                            }
                        } else {
                            inputStreamReader.close();
                            bufferedReader.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            inputStreamReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public synchronized void loadMultiPinyin(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            inputStreamReader = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            String[] strArrSplit = line.split(" ");
                            if (strArrSplit.length == 2) {
                                int i = 0;
                                String str = strArrSplit[0];
                                String str2 = strArrSplit[1];
                                char[] charArray = str.toCharArray();
                                Trie trie = this;
                                while (true) {
                                    if (i >= charArray.length) {
                                        break;
                                    }
                                    String upperCase = Integer.toHexString(charArray[i]).toUpperCase();
                                    Trie trie2 = trie.get(upperCase);
                                    if (trie2 == null) {
                                        trie.put(upperCase, new Trie());
                                        trie2 = trie.get(upperCase);
                                    }
                                    Trie nextTire = trie2.getNextTire();
                                    if (charArray.length - 1 == i) {
                                        trie2.b = str2;
                                        break;
                                    }
                                    if (nextTire != null) {
                                        trie = nextTire;
                                    } else if (charArray.length - 1 != i) {
                                        trie = new Trie();
                                        trie2.setNextTire(trie);
                                        trie.put(Integer.toHexString(charArray[i + 1]).toUpperCase(), new Trie());
                                    }
                                    i++;
                                }
                            }
                        } else {
                            inputStreamReader.close();
                            bufferedReader.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader == null) {
                            throw th;
                        }
                        bufferedReader.close();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            inputStreamReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public void loadMultiPinyinExtend() throws IOException {
        String str = MultiPinyinConfig.a;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                loadMultiPinyin(new FileInputStream(file));
            }
        }
    }

    public void put(String str, Trie trie) {
        this.a.put(str, trie);
    }

    public void setNextTire(Trie trie) {
        this.c = trie;
    }

    public void setPinyin(String str) {
        this.b = str;
    }
}
