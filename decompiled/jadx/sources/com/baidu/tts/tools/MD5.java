package com.baidu.tts.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public class MD5 {

    /* JADX INFO: renamed from: b */
    public static volatile MD5 f39268b;

    /* JADX INFO: renamed from: a */
    public char[] f39269a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static MD5 getInstance() {
        if (f39268b == null) {
            synchronized (MD5.class) {
                try {
                    if (f39268b == null) {
                        f39268b = new MD5();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39268b;
    }

    /* JADX INFO: renamed from: a */
    public final String m43035a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b10 : bArr) {
            char[] cArr = this.f39269a;
            char c10 = cArr[(b10 & 240) >> 4];
            char c11 = cArr[b10 & 15];
            stringBuffer.append(c10);
            stringBuffer.append(c11);
        }
        return stringBuffer.toString();
    }

    public String getBigFileMd5(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (file != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 == -1) {
                            String strM43035a = m43035a(messageDigest.digest());
                            try {
                                fileInputStream.close();
                                return strM43035a;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                return strM43035a;
                            }
                        }
                        messageDigest.update(bArr, 0, i10);
                    }
                } catch (Exception unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0066 A[Catch: IOException -> 0x0061, TRY_LEAVE, TryCatch #4 {IOException -> 0x0061, blocks: (B:29:0x005d, B:33:0x0066), top: B:40:0x005d }] */
    public String getFileMd5(String str) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileChannel channel;
        FileChannel fileChannel = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            File file = new File(str);
            fileInputStream2 = new FileInputStream(file);
            try {
                channel = fileInputStream2.getChannel();
                try {
                    messageDigest.update(channel.map(FileChannel.MapMode.READ_ONLY, 0L, file.length()));
                    String strM43035a = m43035a(messageDigest.digest());
                    try {
                        channel.close();
                        fileInputStream2.close();
                        return strM43035a;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return strM43035a;
                    }
                } catch (Exception unused) {
                    if (channel != null) {
                        try {
                            channel.close();
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return null;
                        }
                    } else if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = channel;
                    Throwable th4 = th;
                    fileInputStream = fileInputStream2;
                    th2 = th4;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            throw th2;
                        }
                    }
                    if (fileInputStream == null) {
                        throw th2;
                    }
                    fileInputStream.close();
                    throw th2;
                }
            } catch (Exception unused2) {
                channel = null;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception unused3) {
            fileInputStream2 = null;
            channel = null;
        } catch (Throwable th6) {
            th2 = th6;
            fileInputStream = null;
        }
    }

    public String getMD5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[bArrDigest.length * 2];
            int i10 = 0;
            for (byte b10 : bArrDigest) {
                int i11 = i10 + 1;
                char[] cArr2 = this.f39269a;
                cArr[i10] = cArr2[(b10 >>> 4) & 15];
                i10 += 2;
                cArr[i11] = cArr2[b10 & 15];
            }
            return new String(cArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public String getBigFileMd5(String str) {
        return getBigFileMd5(new File(str));
    }
}
