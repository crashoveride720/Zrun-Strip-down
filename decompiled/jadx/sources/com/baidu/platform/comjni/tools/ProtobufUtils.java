package com.baidu.platform.comjni.tools;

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

/* JADX INFO: loaded from: classes3.dex */
public class ProtobufUtils {
    private static final boolean DEBUG = false;
    static final String TAG = "ProtobufUtils";
    private static Map<String, Method> cachedMethodMap = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.comjni.tools.ProtobufUtils$a */
    public static class C7899a {
        public C7899a(MessageMicro messageMicro) {
            messageMicro.getClass();
        }
    }

    private static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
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
                if (i10 == -1) {
                    outputStream.flush();
                    inputStream.close();
                    outputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            } catch (Throwable th2) {
                inputStream.close();
                outputStream.close();
                throw th2;
            }
        }
    }

    public static C7899a fromMessageLite(MessageMicro messageMicro) {
        return new C7899a(messageMicro);
    }

    public static MessageMicro getMessageLite(String str, String str2, byte[] bArr, int i10, int i11) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) getParseFromMethod(ProtobufUtils.class.getClassLoader(), str + "." + str2.replace("\\.", "\\$")).invoke(null, readStream(new ByteArrayInputStream(bArr, i10, i11)));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static List<MessageMicro> getMessageLiteList(byte[] bArr, String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int i10 = ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getInt();
            RepHead from = RepHead.parseFrom(readStream(new ByteArrayInputStream(bArr, 4, i10)));
            int messageHeadCount = from.getMessageHeadCount();
            int i11 = i10 + 4;
            for (int i12 = 0; i12 < messageHeadCount; i12++) {
                RepHead.MessageHead messageHead = from.getMessageHead(i12);
                String name = messageHead.getName();
                int length = messageHead.getLength();
                int offset = messageHead.getOffset() + i11;
                if (name.equals("M")) {
                    MagicMsg magicMsg = new MagicMsg();
                    magicMsg.buffer = readStream(new ByteArrayInputStream(bArr, offset, length));
                    arrayList.add(magicMsg);
                } else {
                    MessageMicro messageLite = getMessageLite(str, name, bArr, offset, length);
                    if (messageLite != null) {
                        arrayList.add(messageLite);
                    }
                }
            }
        }
        return arrayList;
    }

    private static Method getParseFromMethod(ClassLoader classLoader, String str) throws NoSuchMethodException, ClassNotFoundException {
        String str2 = str + "@" + classLoader.hashCode();
        Method method = cachedMethodMap.get(str2);
        if (method != null) {
            return method;
        }
        Method declaredMethod = Class.forName(str, true, classLoader).getDeclaredMethod("parseFrom", byte[].class);
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            cachedMethodMap.put(str2, declaredMethod);
        }
        return declaredMethod;
    }

    public static byte[] readStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyStream(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static MessageMicro getMessageLite(ClassLoader classLoader, String str, String str2, byte[] bArr, int i10, int i11) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) getParseFromMethod(classLoader, str + "." + str2.replace("\\.", "\\$")).invoke(null, readStream(new ByteArrayInputStream(bArr, i10, i11)));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static MessageMicro getMessageLite(ClassLoader classLoader, String str, byte[] bArr, int i10, int i11) {
        return getMessageLite(classLoader, BuildConfig.APPLICATION_ID, str, bArr, i10, i11);
    }

    public static MessageMicro getMessageLite(String str, byte[] bArr, int i10, int i11) {
        return getMessageLite(BuildConfig.APPLICATION_ID, str, bArr, i10, i11);
    }

    public static MessageMicro getMessageLite(ClassLoader classLoader, String str, String str2, byte[] bArr) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) getParseFromMethod(classLoader, str + "." + str2.replace("\\.", "\\$")).invoke(null, bArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static MessageMicro getMessageLite(String str, String str2, byte[] bArr) {
        if (bArr != null && !TextUtils.isEmpty(str2)) {
            try {
                return (MessageMicro) getParseFromMethod(ProtobufUtils.class.getClassLoader(), str + "." + str2.replace("\\.", "\\$")).invoke(null, bArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static MessageMicro getMessageLite(ClassLoader classLoader, String str, byte[] bArr) {
        return getMessageLite(classLoader, BuildConfig.APPLICATION_ID, str, bArr);
    }

    public static MessageMicro getMessageLite(String str, byte[] bArr) {
        return getMessageLite(BuildConfig.APPLICATION_ID, str, bArr);
    }

    public static List<MessageMicro> getMessageLiteList(ClassLoader classLoader, byte[] bArr, String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int i10 = 0;
            int i11 = ByteBuffer.wrap(bArr, 0, 4).order(ByteOrder.BIG_ENDIAN).getInt();
            RepHead from = RepHead.parseFrom(readStream(new ByteArrayInputStream(bArr, 4, i11)));
            int messageHeadCount = from.getMessageHeadCount();
            int i12 = i11 + 4;
            while (i10 < messageHeadCount) {
                RepHead.MessageHead messageHead = from.getMessageHead(i10);
                ClassLoader classLoader2 = classLoader;
                byte[] bArr2 = bArr;
                String str2 = str;
                MessageMicro messageLite = getMessageLite(classLoader2, str2, messageHead.getName(), bArr2, i12 + messageHead.getOffset(), messageHead.getLength());
                if (messageLite != null) {
                    arrayList.add(messageLite);
                }
                i10++;
                classLoader = classLoader2;
                str = str2;
                bArr = bArr2;
            }
        }
        return arrayList;
    }

    public static List<MessageMicro> getMessageLiteList(ClassLoader classLoader, byte[] bArr) throws IOException {
        return getMessageLiteList(classLoader, bArr, BuildConfig.APPLICATION_ID);
    }

    public static List<MessageMicro> getMessageLiteList(byte[] bArr) throws IOException {
        return getMessageLiteList(bArr, BuildConfig.APPLICATION_ID);
    }
}
