package com.baidu.navisdk.behavrules.data;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.data.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4483a {

    /* JADX INFO: renamed from: a */
    private List<InterfaceC4485c> f21604a;

    public C4483a(List<InterfaceC4485c> list) {
        this.f21604a = list;
    }

    /* JADX INFO: renamed from: a */
    public String m19805a(String str, String str2) throws C4484b {
        String[] strArrSplit;
        int length;
        String[] strArrSplit2;
        int length2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            strArrSplit = null;
            length = 0;
        } else {
            strArrSplit = (" " + str + " ").split("\\[\\[\\]\\]");
            length = strArrSplit.length;
        }
        if (TextUtils.isEmpty(str2)) {
            strArrSplit2 = null;
            length2 = 0;
        } else {
            strArrSplit2 = str2.split("&");
            length2 = strArrSplit2.length;
        }
        if (length2 + 1 != length) {
            throw new C4484b("dataIdCount don't match ttsCount");
        }
        if (strArrSplit == null || strArrSplit2 == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length2; i10++) {
            sb2.append(strArrSplit[i10]);
            String strM19804a = m19804a(strArrSplit2[i10]);
            if (strM19804a == null) {
                throw new C4484b("parsedString is null, id = " + strArrSplit2[i10]);
            }
            sb2.append(strM19804a);
        }
        sb2.append(strArrSplit[strArrSplit.length - 1]);
        return sb2.toString().trim();
    }

    /* JADX INFO: renamed from: a */
    private String m19804a(String str) {
        if (this.f21604a == null) {
            return null;
        }
        for (int i10 = 0; i10 < this.f21604a.size(); i10++) {
            String strMo19807a = this.f21604a.get(i10).mo19807a(str);
            if (!TextUtils.isEmpty(strMo19807a)) {
                return strMo19807a;
            }
        }
        return null;
    }
}
