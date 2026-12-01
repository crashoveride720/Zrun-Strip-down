package com.artillery.wechat.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import p687vo.C19605c;

/* JADX INFO: renamed from: com.artillery.wechat.utils.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2865b {

    /* JADX INFO: renamed from: a */
    public static final a f13549a = new a(null);

    /* JADX INFO: renamed from: com.artillery.wechat.utils.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m12560a(String str) {
            if (str == null || str.length() == 0 || C15526s.m79938b("string", str)) {
                str = m12559a(15);
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bytes = str.getBytes(C19605c.f98122b);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                StringBuilder sb2 = new StringBuilder();
                for (byte b10 : bArrDigest) {
                    C15518n0 c15518n0 = C15518n0.f83341a;
                    sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
                }
                return "49" + sb2.toString().substring(2);
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final String m12559a(int i10) {
            StringBuilder sb2 = new StringBuilder(i10);
            Random random = new Random();
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
            }
            return sb2.toString();
        }
    }
}
