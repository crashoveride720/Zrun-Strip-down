package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.umeng.analytics.pro.C11807bt;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LocationOverlay extends InnerOverlay {

    /* JADX INFO: renamed from: d */
    private AppBaseMap f36822d;

    public LocationOverlay(AppBaseMap appBaseMap) {
        super(7, appBaseMap);
        this.f36822d = appBaseMap;
    }

    public void beginLocationLayerAnimation() {
        this.f36822d.BeginLocationLayerAnimation();
    }

    public void clearLocationLayerData(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("locationaddr", this.mLayerID);
        this.f36822d.ClearLocationLayerData(bundle);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public boolean getDefaultShowStatus() {
        return true;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getLayerTag() {
        return "location";
    }

    public void setLocationLayerData(List<OverlayLocationData> list) {
        int i10;
        List<OverlayLocationData> list2 = list;
        if (list2 == null || list2.size() <= 0 || this.mLayerID == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("locationaddr", this.mLayerID);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < list2.size()) {
            OverlayLocationData overlayLocationData = list2.get(i11);
            if (overlayLocationData.getImgType() != "arrowicon") {
                if (overlayLocationData.getImgType() != "icon") {
                    i10 = i11;
                    if (overlayLocationData.getImgType() != "gificon") {
                        if (overlayLocationData.getImage() == null) {
                            return;
                        }
                        ParcelItem parcelItem = new ParcelItem();
                        Bitmap image = overlayLocationData.getImage();
                        Bundle bundle2 = new Bundle();
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(image.getWidth() * image.getHeight() * 4);
                        image.copyPixelsToBuffer(byteBufferAllocate);
                        byte[] bArrArray = byteBufferAllocate.array();
                        bundle2.putByteArray("imgbin", bArrArray);
                        bundle2.putInt("w", overlayLocationData.getImgWidth());
                        bundle2.putInt(C11807bt.f67029aM, overlayLocationData.getImgHeight());
                        bundle2.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, overlayLocationData.isRotation());
                        bundle2.putString("name", overlayLocationData.getImgName() + JNISearchConst.LAYER_ID_DIVIDER + Arrays.hashCode(bArrArray));
                        parcelItem.setBundle(bundle2);
                        arrayList.add(parcelItem);
                    } else if (overlayLocationData.getGIFImgPath() != null) {
                        ParcelItem parcelItem2 = new ParcelItem();
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, overlayLocationData.isRotation());
                        bundle3.putInt("animation", overlayLocationData.isAnimation());
                        bundle3.putString("gifpath", overlayLocationData.getGIFImgPath());
                        bundle3.putString("imgtype", overlayLocationData.getImgType());
                        bundle3.putString("name", overlayLocationData.getImgName());
                        bundle3.putFloat("markersize", overlayLocationData.getMarkerSize());
                        parcelItem2.setBundle(bundle3);
                        arrayList.add(parcelItem2);
                    }
                } else if (overlayLocationData.getImage() != null) {
                    ParcelItem parcelItem3 = new ParcelItem();
                    Bitmap image2 = overlayLocationData.getImage();
                    i10 = i11;
                    Bundle bundle4 = new Bundle();
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(image2.getWidth() * image2.getHeight() * 4);
                    image2.copyPixelsToBuffer(byteBufferAllocate2);
                    bundle4.putByteArray("imgbin", byteBufferAllocate2.array());
                    bundle4.putInt("w", overlayLocationData.getImgWidth());
                    bundle4.putInt(C11807bt.f67029aM, overlayLocationData.getImgHeight());
                    bundle4.putInt("len", image2.getWidth() * image2.getHeight() * 4);
                    bundle4.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, overlayLocationData.isRotation());
                    bundle4.putInt("animation", overlayLocationData.isAnimation());
                    bundle4.putString("imgtype", overlayLocationData.getImgType());
                    bundle4.putString("name", overlayLocationData.getImgName());
                    bundle4.putFloat("markersize", overlayLocationData.getMarkerSize());
                    parcelItem3.setBundle(bundle4);
                    arrayList.add(parcelItem3);
                }
                i11 = i10 + 1;
                list2 = list;
            } else if (overlayLocationData.getImage() != null) {
                ParcelItem parcelItem4 = new ParcelItem();
                Bitmap image3 = overlayLocationData.getImage();
                Bundle bundle5 = new Bundle();
                ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(image3.getWidth() * image3.getHeight() * 4);
                image3.copyPixelsToBuffer(byteBufferAllocate3);
                bundle5.putByteArray("imgbin", byteBufferAllocate3.array());
                bundle5.putInt("w", overlayLocationData.getImgWidth());
                bundle5.putInt(C11807bt.f67029aM, overlayLocationData.getImgHeight());
                bundle5.putInt("len", image3.getWidth() * image3.getHeight() * 4);
                bundle5.putInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, 1);
                bundle5.putString("imgtype", overlayLocationData.getImgType());
                bundle5.putString("name", overlayLocationData.getImgName());
                bundle5.putFloat("arrowsize", overlayLocationData.getArrowSize());
                parcelItem4.setBundle(bundle5);
                arrayList.add(parcelItem4);
            }
            i10 = i11;
            i11 = i10 + 1;
            list2 = list;
        }
        if (arrayList.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList.size()];
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                parcelItemArr[i12] = (ParcelItem) arrayList.get(i12);
            }
            bundle.putParcelableArray("imagedata", parcelItemArr);
        }
        this.f36822d.SetLocationLayerData(bundle);
    }

    public LocationOverlay() {
        super(7);
    }
}
