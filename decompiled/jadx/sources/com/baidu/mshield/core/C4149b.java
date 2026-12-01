package com.baidu.mshield.core;

import com.baidu.mshield.utility.C4162a;
import java.util.Random;

/* JADX INFO: renamed from: com.baidu.mshield.core.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4149b {

    /* JADX INFO: renamed from: a */
    public static String f20688a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: a */
    public static byte[] m18035a() {
        try {
            char[] charArray = f20688a.toCharArray();
            char[] cArr = new char[16];
            for (int i10 = 0; i10 < 16; i10++) {
                cArr[i10] = charArray[new Random().nextInt(62)];
            }
            return new String(cArr).getBytes();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return new byte[0];
        }
    }
}
