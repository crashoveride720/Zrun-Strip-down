package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ey */
/* JADX INFO: loaded from: classes4.dex */
public final class C8947ey {

    /* JADX INFO: renamed from: a */
    public final AbstractC9468sx f47214a;

    /* JADX INFO: renamed from: b */
    public final int f47215b;

    /* JADX INFO: renamed from: c */
    public final int f47216c;

    public C8947ey(int i10, int i11, int i12) {
        this.f47215b = i10;
        i11 = (i11 > 64 || i11 < 0) ? 64 : i11;
        if (i12 <= 0) {
            this.f47216c = 1;
        } else {
            this.f47216c = i12;
        }
        this.f47214a = new C8873cy(i11);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX INFO: renamed from: a */
    public final String m48960a(ArrayList arrayList, ArrayList arrayList2) {
        Collections.sort(arrayList2, new C8910dy(this));
        HashSet hashSet = new HashSet();
        loop0: for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((C9431rx) arrayList2.get(i10)).m55332e()), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (String str : strArrSplit) {
                    if (str.contains("'")) {
                        StringBuilder sb2 = new StringBuilder(str);
                        int i11 = 1;
                        boolean z10 = false;
                        while (true) {
                            int i12 = i11 + 2;
                            if (i12 > sb2.length()) {
                                break;
                            }
                            if (sb2.charAt(i11) == '\'') {
                                if (sb2.charAt(i11 - 1) != ' ') {
                                    int i13 = i11 + 1;
                                    if ((sb2.charAt(i13) == 's' || sb2.charAt(i13) == 'S') && (i12 == sb2.length() || sb2.charAt(i12) == ' ')) {
                                        sb2.insert(i11, ' ');
                                        i11 = i12;
                                    } else {
                                        sb2.setCharAt(i11, ' ');
                                    }
                                } else {
                                    sb2.setCharAt(i11, ' ');
                                }
                                z10 = true;
                            }
                            i11++;
                        }
                        String string = z10 ? sb2.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    }
                    String[] strArrM57627b = C9618wx.m57627b(str, true);
                    int length = strArrM57627b.length;
                    int i14 = this.f47216c;
                    if (length >= i14) {
                        for (int i15 = 0; i15 < strArrM57627b.length; i15++) {
                            String strConcat = "";
                            for (int i16 = 0; i16 < i14; i16++) {
                                int i17 = i15 + i16;
                                if (i17 >= strArrM57627b.length) {
                                    break;
                                }
                                if (i16 > 0) {
                                    strConcat = strConcat.concat(" ");
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrM57627b[i17]));
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= this.f47215b) {
                                break loop0;
                            }
                        }
                        if (hashSet.size() >= this.f47215b) {
                            break loop0;
                        }
                    }
                }
            }
        }
        C9543ux c9543ux = new C9543ux();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                c9543ux.f58217b.write(this.f47214a.mo47980a((String) it.next()));
            } catch (IOException e10) {
                int i18 = C21183m1.f102850b;
                C0195o.m905d("Error while writing hash to byteStream", e10);
            }
        }
        return c9543ux.toString();
    }
}
