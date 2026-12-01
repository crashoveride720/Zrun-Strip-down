package com.umeng.analytics.filter;

import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.filter.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11757d {

    /* JADX INFO: renamed from: b */
    private static final String f66763b = "Ă";

    /* JADX INFO: renamed from: c */
    private MessageDigest f66765c;

    /* JADX INFO: renamed from: e */
    private boolean f66767e;

    /* JADX INFO: renamed from: a */
    private final String f66764a = "MD5";

    /* JADX INFO: renamed from: d */
    private Set<Object> f66766d = new HashSet();

    public C11757d(boolean z10, String str) {
        this.f66767e = z10;
        try {
            this.f66765c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        if (str != null) {
            int i10 = 0;
            if (!z10) {
                String[] strArrSplit = str.split(f66763b);
                int length = strArrSplit.length;
                while (i10 < length) {
                    this.f66766d.add(strArrSplit[i10]);
                    i10++;
                }
                return;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                while (i10 < bArrDecode.length / 4) {
                    int i11 = i10 * 4;
                    this.f66766d.add(Integer.valueOf(((bArrDecode[i11] & 255) << 24) + ((bArrDecode[i11 + 1] & 255) << 16) + ((bArrDecode[i11 + 2] & 255) << 8) + (bArrDecode[i11 + 3] & 255)));
                    i10++;
                }
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private Integer m64495c(String str) {
        try {
            this.f66765c.update(str.getBytes());
            byte[] bArrDigest = this.f66765c.digest();
            return Integer.valueOf(((bArrDigest[0] & 255) << 24) + ((bArrDigest[1] & 255) << 16) + ((bArrDigest[2] & 255) << 8) + (bArrDigest[3] & 255));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64496a() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Object> it = this.f66766d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (sb2.length() > 0) {
                sb2.append(SystemInfoUtil.COMMA);
            }
        }
        System.out.println(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public void m64498b(String str) {
        boolean z10 = this.f66767e;
        Set<Object> set = this.f66766d;
        if (z10) {
            set.add(m64495c(str));
        } else {
            set.add(str);
        }
    }

    public String toString() {
        boolean z10 = this.f66767e;
        Set<Object> set = this.f66766d;
        if (!z10) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : set) {
                if (sb2.length() > 0) {
                    sb2.append(f66763b);
                }
                sb2.append(obj.toString());
            }
            return sb2.toString();
        }
        byte[] bArr = new byte[set.size() * 4];
        Iterator<Object> it = this.f66766d.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            bArr[i10] = (byte) (((-16777216) & iIntValue) >> 24);
            bArr[i10 + 1] = (byte) ((16711680 & iIntValue) >> 16);
            int i11 = i10 + 3;
            bArr[i10 + 2] = (byte) ((65280 & iIntValue) >> 8);
            i10 += 4;
            bArr[i11] = (byte) (iIntValue & 255);
        }
        return new String(Base64.encode(bArr, 0));
    }

    /* JADX INFO: renamed from: a */
    public boolean m64497a(String str) {
        boolean z10 = this.f66767e;
        Set<Object> set = this.f66766d;
        if (z10) {
            return set.contains(m64495c(str));
        }
        return set.contains(str);
    }
}
