package com.watchchat.whatsapp.sdk;

import com.baidu.p055ar.C3119f0;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public final class WaEmojiCatalog {
    public static final String CLDR_VERSION = "48.2";
    public static final int ENTRY_COUNT = 3944;
    public static final String UNICODE_VERSION = "17.0";

    /* JADX INFO: renamed from: a */
    public static volatile C12145r f68852a;

    public static final class Entry {
        public final String chineseName;
        public final String emoji;
        public final String group;
        public final String label;
        public final String nameSource;

        public Entry(String str, String str2, String str3, String str4) {
            this.emoji = str;
            this.chineseName = str2;
            this.label = "[" + str2 + "]";
            this.group = str3;
            this.nameSource = str4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m66197a(InputStream inputStream) {
        if (inputStream == null) {
            C18248r0.m88772a("Emoji catalog resource missing");
            return null;
        }
        try {
            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction)));
            try {
                if (!"# WatchChat Emoji catalog\tUnicode=17.0\tCLDR=48.2\tcount=3944".equals(bufferedReader.readLine())) {
                    throw new IOException("invalid emoji catalog header");
                }
                if (!"# emoji\tchineseName\tgroup\tnameSource".equals(bufferedReader.readLine())) {
                    throw new IOException("invalid emoji catalog columns");
                }
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        if (arrayList.size() != 3944) {
                            throw new IOException("incomplete emoji catalog");
                        }
                        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                        bufferedReader.close();
                        return listUnmodifiableList;
                    }
                    String[] strArrSplit = line.split("\t", -1);
                    if (line.length() <= 4096 && strArrSplit.length == 4) {
                        String str = strArrSplit[0];
                        if (!str.isEmpty()) {
                            int i10 = 0;
                            while (i10 < str.length()) {
                                char cCharAt = str.charAt(i10);
                                if (Character.isHighSurrogate(cCharAt)) {
                                    i10++;
                                    if (i10 < str.length() && Character.isLowSurrogate(str.charAt(i10))) {
                                        i10++;
                                    }
                                } else if (!Character.isLowSurrogate(cCharAt) && !Character.isISOControl(cCharAt)) {
                                    i10++;
                                }
                            }
                            if (!strArrSplit[1].isEmpty() && strArrSplit[1].indexOf(91) < 0 && strArrSplit[1].indexOf(93) < 0 && !strArrSplit[2].isEmpty() && (("zh".equals(strArrSplit[3]) || "zh-derived".equals(strArrSplit[3]) || "en".equals(strArrSplit[3]) || "en-derived".equals(strArrSplit[3]) || DataUtil.UNICODE.equals(strArrSplit[3])) && hashSet.add(strArrSplit[0]) && arrayList.size() < 3944)) {
                                arrayList.add(new Entry(strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3]));
                            }
                        }
                    }
                    throw new IOException("invalid emoji catalog row");
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            C3119f0.m13693a("Emoji catalog resource invalid", e10);
            return null;
        }
    }

    public static List<Entry> entries() {
        return m66196a().f69193a;
    }

    public static List<Entry> search(String str, int i10, int i11) {
        if (i10 < 0 || i11 <= 0) {
            C16412h0.m82600a("invalid emoji search page");
            return null;
        }
        C12145r c12145rM66196a = m66196a();
        String lowerCase = str == null ? "" : str.trim().toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (Entry entry : c12145rM66196a.f69193a) {
            if (m66198a(c12145rM66196a, entry, lowerCase)) {
                if (i12 >= i10) {
                    arrayList.add(entry);
                    if (arrayList.size() == i11) {
                        break;
                    }
                } else {
                    i12++;
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static int searchCount(String str) {
        C12145r c12145rM66196a = m66196a();
        String lowerCase = str == null ? "" : str.trim().toLowerCase(Locale.ROOT);
        Iterator it = c12145rM66196a.f69193a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (m66198a(c12145rM66196a, (Entry) it.next(), lowerCase)) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66198a(C12145r c12145r, Entry entry, String str) {
        if (str.isEmpty() || entry.emoji.contains(str)) {
            return true;
        }
        String str2 = entry.label;
        Locale locale = Locale.ROOT;
        return str2.toLowerCase(locale).contains(str) || entry.group.toLowerCase(locale).contains(str) || ((String) c12145r.f69195c.get(entry.emoji)).toLowerCase(locale).contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static C12145r m66196a() {
        C12145r c12145r;
        C12145r c12145r2 = f68852a;
        if (c12145r2 != null) {
            return c12145r2;
        }
        synchronized (WaEmojiCatalog.class) {
            try {
                c12145r = f68852a;
                if (c12145r == null) {
                    c12145r = new C12145r(m66197a(WaEmojiCatalog.class.getResourceAsStream("/com/watchchat/whatsapp/sdk/emoji/emoji-catalog.tsv")));
                    f68852a = c12145r;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12145r;
    }
}
