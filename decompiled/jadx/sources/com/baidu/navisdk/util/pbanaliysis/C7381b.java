package com.baidu.navisdk.util.pbanaliysis;

import android.text.TextUtils;
import com.baidu.entity.p068pb.BuildConfig;
import com.baidu.entity.p068pb.RepHead;
import com.baidu.navisdk.util.common.LogUtil;
import com.google.protobuf.micro.MessageMicro;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.pbanaliysis.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7381b {

    /* JADX INFO: renamed from: a */
    private static final String f35249a = "b";

    /* JADX INFO: renamed from: b */
    private static Map<String, Method> f35250b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static List<MessageMicro> m38863a(byte[] bArr, String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int i10 = ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getInt();
            RepHead from = RepHead.parseFrom(m38865a(new ByteArrayInputStream(bArr, 4, i10)));
            int messageHeadCount = from.getMessageHeadCount();
            int i11 = i10 + 4;
            for (int i12 = 0; i12 < messageHeadCount; i12++) {
                RepHead.MessageHead messageHead = from.getMessageHead(i12);
                String name = messageHead.getName();
                int length = messageHead.getLength();
                int offset = messageHead.getOffset() + i11;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(f35249a, "调试PB解析：\nname-> " + name + "\noffset-> " + offset + "\nlen-> " + length);
                }
                if (name.equals("M")) {
                    C7380a c7380a = new C7380a();
                    m38865a(new ByteArrayInputStream(bArr, offset, length));
                    arrayList.add(c7380a);
                } else {
                    MessageMicro messageMicroM38860a = m38860a(str, name, bArr, offset, length);
                    if (messageMicroM38860a != null) {
                        arrayList.add(messageMicroM38860a);
                    }
                }
            }
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35249a, "JNI获取引擎传递的PB数据失败！");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static MessageMicro m38860a(String str, String str2, byte[] bArr, int i10, int i11) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) m38861a(C7381b.class.getClassLoader(), str + "." + str2.replace("\\.", "\\$")).invoke(null, m38865a(new ByteArrayInputStream(bArr, i10, i11)));
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(f35249a, e10.toString());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Method m38861a(ClassLoader classLoader, String str) throws NoSuchMethodException, ClassNotFoundException {
        String str2 = str + "@" + classLoader.hashCode();
        Method method = f35250b.get(str2);
        if (method != null) {
            return method;
        }
        Method declaredMethod = Class.forName(str, true, classLoader).getDeclaredMethod("parseFrom", byte[].class);
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            f35250b.put(str2, declaredMethod);
        }
        return declaredMethod;
    }

    /* JADX INFO: renamed from: a */
    public static List<MessageMicro> m38862a(byte[] bArr) throws IOException {
        return m38863a(bArr, BuildConfig.APPLICATION_ID);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m38865a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m38864a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    private static void m38864a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        if (!(outputStream instanceof BufferedOutputStream)) {
            outputStream = new BufferedOutputStream(outputStream);
        }
        byte[] bArr = new byte[512];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 != -1) {
                    outputStream.write(bArr, 0, i10);
                } else {
                    outputStream.flush();
                    inputStream.close();
                    outputStream.close();
                    return;
                }
            } catch (Throwable th2) {
                inputStream.close();
                outputStream.close();
                throw th2;
            }
        }
    }
}
