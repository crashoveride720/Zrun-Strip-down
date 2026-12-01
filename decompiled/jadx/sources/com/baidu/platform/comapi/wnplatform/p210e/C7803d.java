package com.baidu.platform.comapi.wnplatform.p210e;

import android.text.TextUtils;
import com.baidu.entity.p068pb.BuildConfig;
import com.baidu.entity.p068pb.RepHead;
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

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7803d {

    /* JADX INFO: renamed from: a */
    private static Map<String, Method> f38044a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static List<MessageMicro> m42024a(byte[] bArr, String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int i10 = ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getInt();
            RepHead from = RepHead.parseFrom(m42026a(new ByteArrayInputStream(bArr, 4, i10)));
            int messageHeadCount = from.getMessageHeadCount();
            int i11 = i10 + 4;
            for (int i12 = 0; i12 < messageHeadCount; i12++) {
                RepHead.MessageHead messageHead = from.getMessageHead(i12);
                String name = messageHead.getName();
                int length = messageHead.getLength();
                int offset = messageHead.getOffset() + i11;
                if (name.equals("M")) {
                    C7801b c7801b = new C7801b();
                    c7801b.f38040a = m42026a(new ByteArrayInputStream(bArr, offset, length));
                    arrayList.add(c7801b);
                } else {
                    MessageMicro messageMicroM42021a = m42021a(str, name, bArr, offset, length);
                    if (messageMicroM42021a != null) {
                        arrayList.add(messageMicroM42021a);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static MessageMicro m42021a(String str, String str2, byte[] bArr, int i10, int i11) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) m42022a(C7803d.class.getClassLoader(), str + "." + str2.replace("\\.", "\\$")).invoke(null, m42026a(new ByteArrayInputStream(bArr, i10, i11)));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Method m42022a(ClassLoader classLoader, String str) throws NoSuchMethodException, ClassNotFoundException {
        String str2 = str + "@" + classLoader.hashCode();
        Method method = f38044a.get(str2);
        if (method != null) {
            return method;
        }
        Method declaredMethod = Class.forName(str, true, classLoader).getDeclaredMethod("parseFrom", byte[].class);
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            f38044a.put(str2, declaredMethod);
        }
        return declaredMethod;
    }

    /* JADX INFO: renamed from: a */
    public static List<MessageMicro> m42023a(byte[] bArr) throws IOException {
        return m42024a(bArr, BuildConfig.APPLICATION_ID);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42026a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m42025a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    private static void m42025a(InputStream inputStream, OutputStream outputStream) throws IOException {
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
