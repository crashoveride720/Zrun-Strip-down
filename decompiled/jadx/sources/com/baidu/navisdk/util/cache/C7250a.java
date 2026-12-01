package com.baidu.navisdk.util.cache;

import android.graphics.Bitmap;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.util.common.C7302z;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.StreamCorruptedException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.cache.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7250a extends LinkedHashMap<String, Bitmap> {

    /* JADX INFO: renamed from: a */
    private int f34670a;

    /* JADX INFO: renamed from: b */
    private boolean f34671b;

    /* JADX INFO: renamed from: c */
    protected Object f34672c;

    /* JADX INFO: renamed from: d */
    private String f34673d;

    public C7250a(String str, int i10) {
        super(i10, 0.75f, true);
        this.f34671b = true;
        this.f34672c = new Object();
        this.f34670a = i10;
        this.f34673d = str;
        File file = new File(this.f34673d);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public boolean m37966a(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        synchronized (this.f34672c) {
            File file = new File(str);
            if (file.exists() && file.length() > 0) {
                return true;
            }
            try {
                file.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byteArrayOutputStream.writeTo(fileOutputStream);
                try {
                    byteArrayOutputStream.close();
                    fileOutputStream.close();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return true;
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
                return false;
            } catch (IOException e12) {
                e12.printStackTrace();
                return false;
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap put(String str, Bitmap bitmap) {
        Bitmap bitmap2;
        synchronized (this.f34672c) {
            bitmap2 = (Bitmap) super.put(str, bitmap);
        }
        return bitmap2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00da A[Catch: all -> 0x0011, IOException -> 0x00d6, TRY_LEAVE, TryCatch #17 {IOException -> 0x00d6, blocks: (B:101:0x00d2, B:105:0x00da), top: B:159:0x00d2, outer: #22 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x00f3 A[Catch: all -> 0x0011, IOException -> 0x00ef, TRY_LEAVE, TryCatch #6 {IOException -> 0x00ef, blocks: (B:112:0x00eb, B:116:0x00f3), top: B:146:0x00eb, outer: #22 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x010c A[Catch: all -> 0x0011, IOException -> 0x0108, TRY_LEAVE, TryCatch #7 {IOException -> 0x0108, blocks: (B:123:0x0104, B:127:0x010c), top: B:148:0x0104, outer: #22 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0121 A[Catch: all -> 0x0011, IOException -> 0x011d, TRY_LEAVE, TryCatch #27 {IOException -> 0x011d, blocks: (B:134:0x0119, B:138:0x0121), top: B:164:0x0119, outer: #22 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: c */
    public Bitmap m37969c(String str) {
        Throwable th2;
        FileInputStream fileInputStream;
        Bitmap bitmapM37971a;
        IOException e10;
        ByteArrayOutputStream byteArrayOutputStream;
        StreamCorruptedException e11;
        FileNotFoundException e12;
        Object obj;
        ObjectInputStream objectInputStream;
        Exception e13;
        synchronized (this.f34672c) {
            ?? r10 = 0;
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        return null;
                    }
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                fileInputStream.close();
                            } catch (Exception e14) {
                                e14.printStackTrace();
                            }
                            bitmapM37971a = C7251b.m37971a(byteArray);
                            try {
                                try {
                                    if (bitmapM37971a == null) {
                                        try {
                                            objectInputStream = new ObjectInputStream(new FileInputStream(file));
                                            try {
                                                try {
                                                    bitmapM37971a = C7251b.m37971a((byte[]) objectInputStream.readObject());
                                                    objectInputStream.close();
                                                } catch (Exception e15) {
                                                    e13 = e15;
                                                    e13.printStackTrace();
                                                    if (objectInputStream != null) {
                                                        objectInputStream.close();
                                                    }
                                                    byteArrayOutputStream.close();
                                                    fileInputStream.close();
                                                    return bitmapM37971a;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                objectInputStream2 = objectInputStream;
                                                if (objectInputStream2 != null) {
                                                    try {
                                                        objectInputStream2.close();
                                                    } catch (IOException e16) {
                                                        e16.printStackTrace();
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e17) {
                                            objectInputStream = null;
                                            e13 = e17;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            if (objectInputStream2 != null) {
                                                objectInputStream2.close();
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                }
                                try {
                                    byteArrayOutputStream.close();
                                    fileInputStream.close();
                                } catch (IOException e19) {
                                    e19.printStackTrace();
                                }
                            } catch (FileNotFoundException e20) {
                                e12 = e20;
                                e12.printStackTrace();
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e21) {
                                        e21.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            } catch (StreamCorruptedException e22) {
                                e11 = e22;
                                e11.printStackTrace();
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e23) {
                                        e23.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            } catch (IOException e24) {
                                e10 = e24;
                                e10.printStackTrace();
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e25) {
                                        e25.printStackTrace();
                                    }
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            }
                        } catch (FileNotFoundException e26) {
                            e = e26;
                            bitmapM37971a = null;
                            e12 = e;
                        } catch (StreamCorruptedException e27) {
                            e = e27;
                            bitmapM37971a = null;
                            e11 = e;
                            e11.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return bitmapM37971a;
                        } catch (IOException e28) {
                            e = e28;
                            bitmapM37971a = null;
                            e10 = e;
                            e10.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return bitmapM37971a;
                        }
                    } catch (FileNotFoundException e29) {
                        e = e29;
                        fileInputStream = null;
                        bitmapM37971a = null;
                    } catch (StreamCorruptedException e30) {
                        e = e30;
                        fileInputStream = null;
                        bitmapM37971a = null;
                    } catch (IOException e31) {
                        e = e31;
                        fileInputStream = null;
                        bitmapM37971a = null;
                    } catch (Throwable th5) {
                        th2 = th5;
                        obj = byteArrayOutputStream;
                        r10 = obj;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (IOException e32) {
                                e32.printStackTrace();
                                throw th2;
                            }
                        }
                        if (r10 != 0) {
                            r10.close();
                        }
                        throw th2;
                    }
                    return bitmapM37971a;
                } catch (Throwable th6) {
                    th2 = th6;
                    obj = str;
                }
            } catch (FileNotFoundException e33) {
                fileInputStream = null;
                bitmapM37971a = null;
                e12 = e33;
                byteArrayOutputStream = null;
            } catch (StreamCorruptedException e34) {
                fileInputStream = null;
                bitmapM37971a = null;
                e11 = e34;
                byteArrayOutputStream = null;
            } catch (IOException e35) {
                fileInputStream = null;
                bitmapM37971a = null;
                e10 = e35;
                byteArrayOutputStream = null;
            } catch (Throwable th7) {
                th2 = th7;
                if (r10 != 0) {
                    r10.close();
                }
                if (r10 != 0) {
                    r10.close();
                }
                throw th2;
            }
            e12.printStackTrace();
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return bitmapM37971a;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        synchronized (this.f34672c) {
            try {
                if (this.f34671b) {
                    Iterator<Map.Entry<String, Bitmap>> it = entrySet().iterator();
                    while (it.hasNext()) {
                        Bitmap value = it.next().getValue();
                        if (C4823k.f22765a && value != null && !value.isRecycled()) {
                            value.recycle();
                        }
                    }
                }
                super.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Bitmap get(Object obj) {
        try {
            return (Bitmap) super.get(obj);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, Bitmap> entry) {
        if (size() <= this.f34670a) {
            return false;
        }
        if (!this.f34671b) {
            return true;
        }
        Bitmap value = entry.getValue();
        if (!C4823k.f22765a || value == null || value.isRecycled()) {
            return true;
        }
        value.recycle();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m37968b(String str) {
        return C7302z.m38345b(str);
    }

    /* JADX INFO: renamed from: a */
    public String m37965a(String str) {
        return this.f34673d + File.separator + m37968b(str);
    }
}
