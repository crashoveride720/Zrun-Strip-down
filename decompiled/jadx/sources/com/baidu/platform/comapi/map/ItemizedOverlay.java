package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.OverlayItem;
import com.baidu.platform.comapi.util.C7690c;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ItemizedOverlay<Item extends OverlayItem> extends Overlay implements Comparator<Integer> {

    /* JADX INFO: renamed from: a */
    protected ArrayList<OverlayItem> f36810a;

    /* JADX INFO: renamed from: b */
    protected ArrayList<Integer> f36811b;

    /* JADX INFO: renamed from: c */
    protected Drawable f36812c;

    /* JADX INFO: renamed from: d */
    protected MapSurfaceView f36813d;

    /* JADX INFO: renamed from: e */
    protected MapTextureView f36814e;

    /* JADX INFO: renamed from: f */
    protected boolean f36815f;

    /* JADX INFO: renamed from: g */
    protected Drawable f36816g;

    /* JADX INFO: renamed from: h */
    protected OverlayItem f36817h;

    /* JADX INFO: renamed from: i */
    protected int f36818i = 0;

    /* JADX INFO: renamed from: j */
    protected int f36819j;

    public ItemizedOverlay(Drawable drawable, MapSurfaceView mapSurfaceView) {
        this.mType = 27;
        this.f36812c = drawable;
        this.f36810a = new ArrayList<>();
        this.f36811b = new ArrayList<>();
        this.f36813d = mapSurfaceView;
        this.mLayerID = 0L;
    }

    /* JADX INFO: renamed from: a */
    private void m40729a(List<OverlayItem> list, boolean z10, boolean z11) {
        if (z11) {
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList = this.f36810a;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.mLayerID == 0) {
            if (z10) {
                return;
            }
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList2 = this.f36810a;
                    if (arrayList2 != null && list != null) {
                        arrayList2.addAll(list);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.clear();
        ArrayList arrayList3 = new ArrayList();
        bundle.putLong("itemaddr", this.mLayerID);
        bundle.putInt("bshow", 1);
        if (z10) {
            bundle.putString("extparam", "update");
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            OverlayItem overlayItem = list.get(i10);
            if (overlayItem.getMarker() == null) {
                overlayItem.setMarker(this.f36812c);
            }
            if (TextUtils.isEmpty(overlayItem.getId())) {
                overlayItem.setId(C7670o.m40914a());
            }
            ParcelItem parcelItem = new ParcelItem();
            Drawable marker = overlayItem.getMarker();
            byte[] gifData = overlayItem.getGifData();
            if (marker != null || gifData != null) {
                Bundle bundle2 = new Bundle();
                GeoPoint geoPointM40910a = overlayItem.getCoordType() == OverlayItem.CoordType.CoordType_BD09LL ? C7667l.m40910a(overlayItem.getPoint()) : overlayItem.getPoint();
                bundle2.putDouble("x", geoPointM40910a.getLongitude());
                bundle2.putDouble("y", geoPointM40910a.getLatitude());
                bundle2.putFloat(MapBundleKey.MapObjKey.OBJ_GEO_Z, overlayItem.getGeoZ());
                bundle2.putInt("indoorpoi", overlayItem.getIndoorPoi());
                bundle2.putInt("showLR", 1);
                bundle2.putInt("iconwidth", 0);
                bundle2.putInt("iconlayer", 1);
                bundle2.putFloat("ax", overlayItem.getAnchorX());
                bundle2.putFloat("ay", overlayItem.getAnchorY());
                bundle2.putInt(BluetoothConstant.BOUND_FUNCTION, overlayItem.getBound());
                bundle2.putInt(MapBundleKey.MapObjKey.OBJ_LEVEL, overlayItem.getLevel());
                bundle2.putInt("mask", overlayItem.getMask());
                bundle2.putString("popname", "" + overlayItem.getId());
                if (gifData != null) {
                    bundle2.putFloat("gifscale", overlayItem.getScale());
                    bundle2.putInt("gifsize", gifData.length);
                    bundle2.putByteArray("imgdata", gifData);
                    bundle2.putInt("imgindex", m40726a());
                } else {
                    Bitmap bitmapM40979a = C7690c.m40979a(marker);
                    if (bitmapM40979a != null) {
                        bundle2.putInt("imgindex", overlayItem.getResId());
                        bundle2.putInt("imgW", bitmapM40979a.getWidth());
                        bundle2.putInt("imgH", bitmapM40979a.getHeight());
                        if (z10 || !m40731a(overlayItem)) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapM40979a.getWidth() * bitmapM40979a.getHeight() * 4);
                            bitmapM40979a.copyPixelsToBuffer(byteBufferAllocate);
                            bundle2.putByteArray("imgdata", byteBufferAllocate.array());
                        } else {
                            bundle2.putByteArray("imgdata", null);
                        }
                    }
                }
                String[] strArrM40732a = m40732a(overlayItem.getClickRect());
                if (strArrM40732a != null && strArrM40732a.length > 0) {
                    bundle2.putStringArray("clickrect", strArrM40732a);
                }
                bundle2.putBundle("animate", overlayItem.getAnimate());
                bundle2.putBundle("delay", overlayItem.getDelay());
                parcelItem.setBundle(bundle2);
                arrayList3.add(parcelItem);
                if (!z10) {
                    this.f36810a.add(overlayItem);
                }
            }
        }
        if (arrayList3.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList3.size()];
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                parcelItemArr[i11] = (ParcelItem) arrayList3.get(i11);
            }
            bundle.putParcelableArray("itemdatas", parcelItemArr);
            this.f36813d.getController().getBaseMap().AddItemData(bundle, z11);
        }
        synchronized (this) {
            this.f36815f = true;
        }
    }

    public void addItem(OverlayItem overlayItem) {
        if (overlayItem != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(overlayItem);
            addItem(arrayList);
        }
    }

    public void addItemsByReplace(List<OverlayItem> list) {
        m40729a(list, false, true);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m40733b(boolean z10) {
        this.f36815f = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m40735c() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f36810a);
        }
        removeAll();
        addItem(arrayList);
    }

    @Override // java.util.Comparator
    public int compare(Integer num, Integer num2) {
        GeoPoint point;
        GeoPoint point2;
        synchronized (this) {
            point = this.f36810a.get(num.intValue()).getPoint();
            point2 = this.f36810a.get(num2.intValue()).getPoint();
        }
        if (point.getLatitude() > point2.getLatitude()) {
            return -1;
        }
        if (point.getLatitude() < point2.getLatitude()) {
            return 1;
        }
        if (point.getLongitude() < point2.getLongitude()) {
            return -1;
        }
        return point.getLongitude() == point2.getLongitude() ? 0 : 1;
    }

    public ArrayList<OverlayItem> getAllItem() {
        return this.f36810a;
    }

    public GeoPoint getCenter() {
        int iM40730a = m40730a(0);
        if (iM40730a == -1) {
            return null;
        }
        return getItem(iM40730a).getPoint();
    }

    public final OverlayItem getItem(int i10) {
        ArrayList arrayList;
        if (this.f36810a == null) {
            return null;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f36810a);
        }
        if (arrayList.size() <= i10 || i10 < 0) {
            return null;
        }
        return (OverlayItem) arrayList.get(i10);
    }

    public int getLatSpanE6() {
        return m40727a(true);
    }

    public int getLonSpanE6() {
        return m40727a(false);
    }

    public int getUpdateType() {
        return this.f36818i;
    }

    public void initLayer() {
        long jAddLayer = this.f36813d.getController().getBaseMap().AddLayer(0, 0, "item");
        this.mLayerID = jAddLayer;
        if (jAddLayer != 0) {
            return;
        }
        C3552j.m15396a("can not add new layer");
    }

    public boolean onTap(int i10) {
        return false;
    }

    public boolean removeAll() {
        synchronized (this) {
            try {
                if (this.f36810a.isEmpty()) {
                    return false;
                }
                if (this.f36813d.getController() != null && this.f36813d.getController().getBaseMap() != null) {
                    this.f36813d.getController().getBaseMap().ClearLayer(this.mLayerID);
                }
                synchronized (this) {
                    this.f36810a.clear();
                    this.f36815f = true;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean removeItem(OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f36813d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        synchronized (this) {
            this.f36810a.remove(overlayItem);
            this.f36815f = true;
        }
        return true;
    }

    public boolean removeOneItem(Iterator<OverlayItem> it, OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f36813d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        it.remove();
        synchronized (this) {
            this.f36815f = true;
        }
        return true;
    }

    public void setFocus(int i10, boolean z10) {
        OverlayItem item;
        ArrayList arrayList;
        if (this.f36817h == null || (item = getItem(i10)) == null) {
            return;
        }
        OverlayItem overlayItem = this.f36817h;
        if (z10) {
            overlayItem.setGeoPoint(new GeoPoint(item.getPoint().getLatitude(), item.getPoint().getLongitude()));
            synchronized (this) {
                arrayList = new ArrayList(this.f36810a);
            }
            boolean zContains = arrayList.contains(this.f36817h);
            OverlayItem overlayItem2 = this.f36817h;
            if (zContains) {
                updateItem(overlayItem2);
            } else {
                addItem(overlayItem2);
            }
        } else {
            removeItem(overlayItem);
        }
        MapSurfaceView mapSurfaceView = this.f36813d;
        if (mapSurfaceView != null) {
            mapSurfaceView.refresh(this);
        }
    }

    public void setFocusMarker(Drawable drawable, float f10, float f11) {
        this.f36816g = drawable;
        if (this.f36817h == null) {
            OverlayItem overlayItem = new OverlayItem(null, "", "");
            this.f36817h = overlayItem;
            overlayItem.setAnchor(f10, f11);
        }
        this.f36817h.setMarker(this.f36816g);
    }

    public void setUpdateType(int i10) {
        this.f36818i = i10;
    }

    public void setmMarker(Drawable drawable) {
        this.f36812c = drawable;
    }

    public synchronized int size() {
        ArrayList<OverlayItem> arrayList;
        arrayList = this.f36810a;
        return arrayList == null ? 0 : arrayList.size();
    }

    public boolean updateItem(OverlayItem overlayItem) {
        ArrayList arrayList;
        if (overlayItem == null || overlayItem.getId().equals("")) {
            return false;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f36810a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (overlayItem.getId().equals(((OverlayItem) it.next()).getId())) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(overlayItem);
                m40728a(arrayList2, true);
                return true;
            }
        }
        return false;
    }

    public boolean onTap(int i10, int i11, GeoPoint geoPoint) {
        return false;
    }

    public boolean onTap(GeoPoint geoPoint, MapSurfaceView mapSurfaceView) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40734b() {
        return this.f36815f;
    }

    public void addItem(List<OverlayItem> list) {
        m40729a(list, false, false);
    }

    public void setFocusMarker(Drawable drawable) {
        this.f36816g = drawable;
        if (this.f36817h == null) {
            this.f36817h = new OverlayItem(null, "", "");
        }
        this.f36817h.setMarker(this.f36816g);
    }

    public ItemizedOverlay(Drawable drawable, MapTextureView mapTextureView) {
        this.mType = 27;
        this.f36812c = drawable;
        this.f36810a = new ArrayList<>();
        this.f36811b = new ArrayList<>();
        this.f36814e = mapTextureView;
        this.mLayerID = 0L;
    }

    public boolean updateItem(List<OverlayItem> list) {
        if (list == null) {
            return false;
        }
        m40728a(list, true);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m40728a(List<OverlayItem> list, boolean z10) {
        m40729a(list, z10, false);
    }

    /* JADX INFO: renamed from: a */
    public String[] m40732a(ArrayList<Bundle> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = arrayList.get(i10);
            for (String str : bundle.keySet()) {
                try {
                    jSONObject.put(str, bundle.get(str));
                } catch (JSONException unused) {
                }
            }
            strArr[i10] = jSONObject.toString();
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    private int m40727a(boolean z10) {
        ArrayList arrayList;
        if (this.f36810a == null) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f36810a.size() == 0) {
                    return 0;
                }
                synchronized (this) {
                    arrayList = new ArrayList(this.f36810a);
                }
                Iterator it = arrayList.iterator();
                int i10 = Integer.MIN_VALUE;
                int i11 = Integer.MAX_VALUE;
                while (it.hasNext()) {
                    GeoPoint point = ((OverlayItem) it.next()).getPoint();
                    int latitude = (int) (z10 ? point.getLatitude() : point.getLongitude());
                    if (latitude > i10) {
                        i10 = latitude;
                    }
                    if (latitude < i11) {
                        i11 = latitude;
                    }
                }
                return i10 - i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m40730a(int i10) {
        synchronized (this) {
            try {
                ArrayList<OverlayItem> arrayList = this.f36810a;
                if (arrayList != null && arrayList.size() != 0) {
                    return i10;
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40731a(OverlayItem overlayItem) {
        ArrayList<OverlayItem> arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f36810a);
        }
        for (OverlayItem overlayItem2 : arrayList) {
            if (overlayItem.getResId() == -1) {
                return false;
            }
            if (overlayItem2.getResId() != -1 && overlayItem.getResId() == overlayItem2.getResId()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private int m40726a() {
        int i10 = this.f36819j;
        if (i10 >= Integer.MAX_VALUE) {
            return 0;
        }
        int i11 = i10 + 1;
        this.f36819j = i11;
        return i11;
    }
}
