package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.Bitmap;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.util.common.C7302z;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7451i extends LinkedHashMap<String, Bitmap> {

    /* JADX INFO: renamed from: a */
    private int f35679a;

    /* JADX INFO: renamed from: b */
    private boolean f35680b;

    /* JADX INFO: renamed from: c */
    protected Object f35681c;

    /* JADX INFO: renamed from: d */
    private String f35682d;

    public C7451i(String str, int i10) {
        super(i10, 0.75f, true);
        this.f35680b = true;
        this.f35681c = new Object();
        this.f35679a = i10;
        this.f35682d = str;
        File file = new File(this.f35682d);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public boolean m39218a(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        synchronized (this.f35681c) {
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
        synchronized (this.f35681c) {
            bitmap2 = (Bitmap) super.put(str, bitmap);
        }
        return bitmap2;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        synchronized (this.f35681c) {
            try {
                if (this.f35680b) {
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
        if (size() <= this.f35679a) {
            return false;
        }
        if (!this.f35680b) {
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
    public String m39220b(String str) {
        return C7302z.m38345b(str);
    }

    /* JADX INFO: renamed from: a */
    public String m39217a(String str) {
        return this.f35682d + File.separator + m39220b(str);
    }
}
