package com.artillery.ctc.uitls;

import android.util.Log;
import androidx.annotation.Keep;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FileIOUtils {
    private static int sBufferSize = 524288;

    /* JADX INFO: renamed from: com.artillery.ctc.uitls.FileIOUtils$a */
    public interface InterfaceC2719a {
        /* JADX INFO: renamed from: a */
        void m11713a(double d10);
    }

    private FileIOUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    public static byte[] readFile2BytesByChannel(File file) throws Throwable {
        FileChannel channel;
        ?? r10 = 0;
        try {
            if (!FileUtils.isFileExists(file)) {
                return null;
            }
            try {
                channel = new RandomAccessFile(file, "r").getChannel();
                try {
                    if (channel == null) {
                        Log.e("FileIOUtils", "fc is null.");
                        byte[] bArr = new byte[0];
                        if (channel != null) {
                            try {
                                channel.close();
                                return bArr;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        return bArr;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) channel.size());
                    while (channel.read(byteBufferAllocate) > 0) {
                    }
                    byte[] bArrArray = byteBufferAllocate.array();
                    try {
                        channel.close();
                        return bArrArray;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return bArrArray;
                    }
                } catch (IOException e12) {
                    e = e12;
                    e.printStackTrace();
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e14) {
                e = e14;
                channel = null;
            } catch (Throwable th2) {
                th = th2;
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = file;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x002c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:16:0x002b */
    public static byte[] readFile2BytesByMap(File file) throws Throwable {
        Throwable th2;
        AbstractInterruptibleChannel abstractInterruptibleChannel;
        IOException iOException;
        FileChannel channel;
        AbstractInterruptibleChannel abstractInterruptibleChannel2 = null;
        try {
            if (!FileUtils.isFileExists(file)) {
                return null;
            }
            try {
                channel = new RandomAccessFile(file, "r").getChannel();
                try {
                    if (channel == null) {
                        Log.e("FileIOUtils", "fc is null.");
                        byte[] bArr = new byte[0];
                        if (channel != null) {
                            try {
                                channel.close();
                                return bArr;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        return bArr;
                    }
                    int size = (int) channel.size();
                    byte[] bArr2 = new byte[size];
                    channel.map(FileChannel.MapMode.READ_ONLY, 0L, size).load().get(bArr2, 0, size);
                    try {
                        channel.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return bArr2;
                    }
                } catch (IOException e12) {
                    iOException = e12;
                    iOException.printStackTrace();
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e14) {
                iOException = e14;
                channel = null;
            } catch (Throwable th3) {
                th2 = th3;
                if (abstractInterruptibleChannel2 == null) {
                    throw th2;
                }
                try {
                    abstractInterruptibleChannel2.close();
                    throw th2;
                } catch (IOException e15) {
                    e15.printStackTrace();
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            abstractInterruptibleChannel2 = abstractInterruptibleChannel;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[Catch: FileNotFoundException -> 0x0063, SYNTHETIC, TRY_LEAVE, TryCatch #4 {FileNotFoundException -> 0x0063, blocks: (B:5:0x0008, B:28:0x005f, B:24:0x0057, B:56:0x0093, B:55:0x0090, B:50:0x0086, B:45:0x007d, B:40:0x0073, B:47:0x0081, B:21:0x0052, B:37:0x006e, B:52:0x008b, B:25:0x005a, B:42:0x0078), top: B:63:0x0008, inners: #1, #2, #5, #6, #8, #10 }] */
    public static byte[] readFile2BytesByStream(File file, InterfaceC2719a interfaceC2719a) throws Throwable {
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        if (!FileUtils.isFileExists(file)) {
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), sBufferSize);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[sBufferSize];
                        if (interfaceC2719a != null) {
                            double dAvailable = bufferedInputStream.available();
                            interfaceC2719a.m11713a(0.0d);
                            int i10 = 0;
                            while (true) {
                                int i11 = bufferedInputStream.read(bArr, 0, sBufferSize);
                                if (i11 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i11);
                                i10 += i11;
                                interfaceC2719a.m11713a(((double) i10) / dAvailable);
                            }
                        } else {
                            while (true) {
                                int i12 = bufferedInputStream.read(bArr, 0, sBufferSize);
                                if (i12 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i12);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        return byteArray;
                    } catch (IOException e12) {
                        e = e12;
                        e.printStackTrace();
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                    if (byteArrayOutputStream != null) {
                        throw th2;
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th2;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th2;
                    }
                }
            } catch (IOException e17) {
                e = e17;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th2 = th4;
                byteArrayOutputStream = null;
                bufferedInputStream.close();
                if (byteArrayOutputStream != null) {
                    throw th2;
                }
                byteArrayOutputStream.close();
                throw th2;
            }
        } catch (FileNotFoundException e18) {
            e18.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static List<String> readFile2List(File file, int i10, int i11, String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (!FileUtils.isFileExists(file) || i10 > i11) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int i12 = 1;
            bufferedReader = StringUtils.isSpace(str) ? new BufferedReader(new InputStreamReader(new FileInputStream(file))) : new BufferedReader(new InputStreamReader(new FileInputStream(file), str));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null || i12 > i11) {
                            break;
                            break;
                        }
                        if (i10 <= i12 && i12 <= i11) {
                            arrayList.add(line);
                        }
                        i12++;
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            try {
                bufferedReader.close();
                return arrayList;
            } catch (IOException e13) {
                e13.printStackTrace();
                return arrayList;
            }
        } catch (IOException e14) {
            e = e14;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
    }

    public static String readFile2String(File file, String str) {
        byte[] file2BytesByStream = readFile2BytesByStream(file);
        if (file2BytesByStream == null) {
            return null;
        }
        if (StringUtils.isSpace(str)) {
            return new String(file2BytesByStream);
        }
        try {
            return new String(file2BytesByStream, str);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static void setBufferSize(int i10) {
        sBufferSize = i10;
    }

    public static boolean writeFileFromBytesByChannel(File file, byte[] bArr, boolean z10, boolean z11) {
        if (bArr == null) {
            Log.e("FileIOUtils", "bytes is null.");
            return false;
        }
        if (!FileUtils.createOrExistsFile(file)) {
            Log.e("FileIOUtils", "create file <" + file + "> failed.");
            return false;
        }
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            try {
                FileChannel channel = new FileOutputStream(file, z10).getChannel();
                if (channel == null) {
                    Log.e("FileIOUtils", "fc is null.");
                    if (channel != null) {
                        try {
                            channel.close();
                            return false;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return false;
                }
                channel.position(channel.size());
                channel.write(ByteBuffer.wrap(bArr));
                if (z11) {
                    channel.force(true);
                }
                try {
                    channel.close();
                    return true;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return true;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
                if (0 != 0) {
                    try {
                        abstractInterruptibleChannel.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    abstractInterruptibleChannel.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th2;
        }
    }

    public static boolean writeFileFromBytesByMap(File file, byte[] bArr, boolean z10, boolean z11) throws Throwable {
        IOException iOException;
        Throwable th2;
        if (bArr == null || !FileUtils.createOrExistsFile(file)) {
            Log.e("FileIOUtils", "create file <" + file + "> failed.");
            return false;
        }
        FileChannel fileChannel = null;
        try {
            try {
                FileChannel channel = new FileOutputStream(file, z10).getChannel();
                try {
                    if (channel == null) {
                        Log.e("FileIOUtils", "fc is null.");
                        if (channel != null) {
                            try {
                                channel.close();
                                return false;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        return false;
                    }
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, channel.size(), bArr.length);
                    map.put(bArr);
                    if (z11) {
                        map.force();
                    }
                    try {
                        channel.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                } catch (IOException e12) {
                    iOException = e12;
                    fileChannel = channel;
                    iOException.printStackTrace();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel;
                    if (fileChannel == null) {
                        throw th2;
                    }
                    try {
                        fileChannel.close();
                        throw th2;
                    } catch (IOException e14) {
                        e14.printStackTrace();
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (IOException e15) {
            iOException = e15;
        }
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, boolean z10, InterfaceC2719a interfaceC2719a) {
        if (bArr == null) {
            return false;
        }
        return writeFileFromIS(file, new ByteArrayInputStream(bArr), z10, interfaceC2719a);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z10, InterfaceC2719a interfaceC2719a) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        if (inputStream == null || !FileUtils.createOrExistsFile(file)) {
            Log.e("FileIOUtils", "create file <" + file + "> failed.");
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z10), sBufferSize);
                try {
                    try {
                        try {
                            if (interfaceC2719a == null) {
                                byte[] bArr = new byte[sBufferSize];
                                while (true) {
                                    int i10 = inputStream.read(bArr);
                                    if (i10 == -1) {
                                        break;
                                    }
                                    bufferedOutputStream.write(bArr, 0, i10);
                                }
                                inputStream.close();
                                bufferedOutputStream.close();
                                return true;
                            }
                            double dAvailable = inputStream.available();
                            interfaceC2719a.m11713a(0.0d);
                            byte[] bArr2 = new byte[sBufferSize];
                            int i11 = 0;
                            while (true) {
                                int i12 = inputStream.read(bArr2);
                                if (i12 == -1) {
                                    break;
                                }
                                bufferedOutputStream.write(bArr2, 0, i12);
                                i11 += i12;
                                interfaceC2719a.m11713a(((double) i11) / dAvailable);
                            }
                            inputStream.close();
                            bufferedOutputStream.close();
                            return true;
                            inputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        bufferedOutputStream.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bufferedOutputStream2 = bufferedOutputStream;
                    e.printStackTrace();
                    try {
                        inputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    if (bufferedOutputStream2 != null) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        inputStream.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                    if (bufferedOutputStream == null) {
                        throw th;
                    }
                    try {
                        bufferedOutputStream.close();
                        throw th;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = bufferedOutputStream2;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    public static boolean writeFileFromString(File file, String str, boolean z10) throws Throwable {
        BufferedWriter bufferedWriter;
        if (file == null || str == null) {
            return false;
        }
        if (!FileUtils.createOrExistsFile(file)) {
            Log.e("FileIOUtils", "create file <" + file + "> failed.");
            return false;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file, z10));
                try {
                    bufferedWriter.write(str);
                    try {
                        bufferedWriter.close();
                        return true;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return true;
                    }
                } catch (IOException e11) {
                    e = e11;
                    bufferedWriter2 = bufferedWriter;
                    e.printStackTrace();
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = bufferedWriter2;
            }
        } catch (IOException e14) {
            e = e14;
        }
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, boolean z10) {
        return writeFileFromBytesByStream(FileUtils.getFileByPath(str), bArr, z10, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr) {
        return writeFileFromBytesByStream(file, bArr, false, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, boolean z10) {
        return writeFileFromBytesByStream(file, bArr, z10, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, InterfaceC2719a interfaceC2719a) {
        return writeFileFromBytesByStream(FileUtils.getFileByPath(str), bArr, false, interfaceC2719a);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, boolean z10, InterfaceC2719a interfaceC2719a) {
        return writeFileFromBytesByStream(FileUtils.getFileByPath(str), bArr, z10, interfaceC2719a);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, InterfaceC2719a interfaceC2719a) {
        return writeFileFromBytesByStream(file, bArr, false, interfaceC2719a);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr) {
        return writeFileFromBytesByStream(FileUtils.getFileByPath(str), bArr, false, (InterfaceC2719a) null);
    }

    public static String readFile2String(String str, String str2) {
        return readFile2String(FileUtils.getFileByPath(str), str2);
    }

    public static String readFile2String(File file) {
        return readFile2String(file, (String) null);
    }

    public static String readFile2String(String str) {
        return readFile2String(FileUtils.getFileByPath(str), (String) null);
    }

    public static boolean writeFileFromString(String str, String str2, boolean z10) {
        return writeFileFromString(FileUtils.getFileByPath(str), str2, z10);
    }

    public static boolean writeFileFromString(File file, String str) {
        return writeFileFromString(file, str, false);
    }

    public static boolean writeFileFromString(String str, String str2) {
        return writeFileFromString(FileUtils.getFileByPath(str), str2, false);
    }

    public static byte[] readFile2BytesByChannel(String str) {
        return readFile2BytesByChannel(FileUtils.getFileByPath(str));
    }

    public static byte[] readFile2BytesByMap(String str) {
        return readFile2BytesByMap(FileUtils.getFileByPath(str));
    }

    public static List<String> readFile2List(String str, String str2) {
        return readFile2List(FileUtils.getFileByPath(str), str2);
    }

    public static List<String> readFile2List(File file) {
        return readFile2List(file, 0, Integer.MAX_VALUE, (String) null);
    }

    public static List<String> readFile2List(File file, String str) {
        return readFile2List(file, 0, Integer.MAX_VALUE, str);
    }

    public static List<String> readFile2List(String str, int i10, int i11) {
        return readFile2List(FileUtils.getFileByPath(str), i10, i11, (String) null);
    }

    public static List<String> readFile2List(String str, int i10, int i11, String str2) {
        return readFile2List(FileUtils.getFileByPath(str), i10, i11, str2);
    }

    public static List<String> readFile2List(File file, int i10, int i11) {
        return readFile2List(file, i10, i11, (String) null);
    }

    public static List<String> readFile2List(String str) {
        return readFile2List(FileUtils.getFileByPath(str), (String) null);
    }

    public static boolean writeFileFromBytesByChannel(String str, byte[] bArr, boolean z10, boolean z11) {
        return writeFileFromBytesByChannel(FileUtils.getFileByPath(str), bArr, z10, z11);
    }

    public static boolean writeFileFromBytesByChannel(File file, byte[] bArr, boolean z10) {
        return writeFileFromBytesByChannel(file, bArr, false, z10);
    }

    public static boolean writeFileFromBytesByChannel(String str, byte[] bArr, boolean z10) {
        return writeFileFromBytesByChannel(FileUtils.getFileByPath(str), bArr, false, z10);
    }

    public static boolean writeFileFromBytesByMap(String str, byte[] bArr, boolean z10, boolean z11) {
        return writeFileFromBytesByMap(FileUtils.getFileByPath(str), bArr, z10, z11);
    }

    public static boolean writeFileFromBytesByMap(File file, byte[] bArr, boolean z10) {
        return writeFileFromBytesByMap(file, bArr, false, z10);
    }

    public static boolean writeFileFromBytesByMap(String str, byte[] bArr, boolean z10) {
        return writeFileFromBytesByMap(str, bArr, false, z10);
    }

    public static byte[] readFile2BytesByStream(File file) {
        return readFile2BytesByStream(file, (InterfaceC2719a) null);
    }

    public static byte[] readFile2BytesByStream(String str, InterfaceC2719a interfaceC2719a) {
        return readFile2BytesByStream(FileUtils.getFileByPath(str), interfaceC2719a);
    }

    public static byte[] readFile2BytesByStream(String str) {
        return readFile2BytesByStream(FileUtils.getFileByPath(str), (InterfaceC2719a) null);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, boolean z10) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, z10, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream) {
        return writeFileFromIS(file, inputStream, false, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z10) {
        return writeFileFromIS(file, inputStream, z10, (InterfaceC2719a) null);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, InterfaceC2719a interfaceC2719a) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, false, interfaceC2719a);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, boolean z10, InterfaceC2719a interfaceC2719a) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, z10, interfaceC2719a);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, InterfaceC2719a interfaceC2719a) {
        return writeFileFromIS(file, inputStream, false, interfaceC2719a);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, false, (InterfaceC2719a) null);
    }
}
