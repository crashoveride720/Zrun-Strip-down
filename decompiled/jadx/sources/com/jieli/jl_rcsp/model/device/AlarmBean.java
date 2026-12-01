package com.jieli.jl_rcsp.model.device;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmBean {
    private int bellCluster;
    private String bellName;
    private byte bellType;
    private byte devIndex;
    private byte hour;
    private byte index;
    private byte min;
    private String name;
    private boolean open;
    private byte repeatMode;
    private String reserved;
    private int version;

    public static AttrBean toAttrbean(List<AlarmBean> list, boolean z10) {
        byte[] bArr;
        AttrBean attrBean = new AttrBean();
        attrBean.setType((byte) 1);
        int i10 = 2;
        if (z10) {
            bArr = new byte[list.size() + 2];
            bArr[0] = 1;
            bArr[1] = (byte) list.size();
            Iterator<AlarmBean> it = list.iterator();
            while (it.hasNext()) {
                bArr[i10] = it.next().getIndex();
                i10++;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (AlarmBean alarmBean : list) {
                arrayList.add(Byte.valueOf(alarmBean.getIndex()));
                arrayList.add(Byte.valueOf(alarmBean.isOpen() ? (byte) 1 : (byte) 0));
                arrayList.add(Byte.valueOf(alarmBean.getRepeatMode()));
                arrayList.add(Byte.valueOf(alarmBean.getHour()));
                arrayList.add(Byte.valueOf(alarmBean.getMin()));
                byte[] bytes = alarmBean.getName().getBytes();
                arrayList.add(Byte.valueOf((byte) bytes.length));
                for (byte b10 : bytes) {
                    arrayList.add(Byte.valueOf(b10));
                }
                if (alarmBean.version == 1) {
                    arrayList.add(Byte.valueOf(alarmBean.bellType));
                    arrayList.add(Byte.valueOf(alarmBean.devIndex));
                    arrayList.add(Byte.valueOf((byte) (alarmBean.bellCluster >> 24)));
                    arrayList.add(Byte.valueOf((byte) ((alarmBean.bellCluster >> 16) & 255)));
                    arrayList.add(Byte.valueOf((byte) ((alarmBean.bellCluster >> 8) & 255)));
                    arrayList.add(Byte.valueOf((byte) (alarmBean.bellCluster & 255)));
                    byte[] bytes2 = alarmBean.getBellName().getBytes();
                    arrayList.add(Byte.valueOf((byte) bytes2.length));
                    for (byte b11 : bytes2) {
                        arrayList.add(Byte.valueOf(b11));
                    }
                }
            }
            byte[] bArr2 = new byte[arrayList.size() + 2];
            bArr2[0] = 0;
            bArr2[1] = (byte) list.size();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                bArr2[i11 + 2] = ((Byte) arrayList.get(i11)).byteValue();
            }
            bArr = bArr2;
        }
        attrBean.setAttrData(bArr);
        return attrBean;
    }

    public AlarmBean copy() {
        return new AlarmBean().setIndex(getIndex()).setHour(getHour()).setMin(getMin()).setName(getName()).setRepeatMode(getRepeatMode()).setReserved(getReserved()).setBellType(this.bellType).setBellName(this.bellName).setBellCluster(this.bellCluster).setVersion(this.version).setDevIndex(this.devIndex).setOpen(isOpen());
    }

    public int getBellCluster() {
        return this.bellCluster;
    }

    public String getBellName() {
        return this.bellName;
    }

    public byte getBellType() {
        return this.bellType;
    }

    public byte getDevIndex() {
        return this.devIndex;
    }

    public byte getHour() {
        return this.hour;
    }

    public byte getIndex() {
        return this.index;
    }

    public byte getMin() {
        return this.min;
    }

    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public byte getRepeatMode() {
        return this.repeatMode;
    }

    public String getReserved() {
        return this.reserved;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isOpen() {
        return this.open;
    }

    public AlarmBean setBellCluster(int i10) {
        this.bellCluster = i10;
        return this;
    }

    public AlarmBean setBellName(String str) {
        this.bellName = str;
        return this;
    }

    public AlarmBean setBellType(byte b10) {
        this.bellType = b10;
        return this;
    }

    public AlarmBean setDevIndex(byte b10) {
        this.devIndex = b10;
        return this;
    }

    public AlarmBean setHour(byte b10) {
        this.hour = b10;
        return this;
    }

    public AlarmBean setIndex(byte b10) {
        this.index = b10;
        return this;
    }

    public AlarmBean setMin(byte b10) {
        this.min = b10;
        return this;
    }

    public AlarmBean setName(String str) {
        this.name = str;
        return this;
    }

    public AlarmBean setOpen(boolean z10) {
        this.open = z10;
        return this;
    }

    public AlarmBean setRepeatMode(byte b10) {
        this.repeatMode = b10;
        return this;
    }

    public AlarmBean setReserved(String str) {
        this.reserved = str;
        return this;
    }

    public AlarmBean setVersion(int i10) {
        this.version = i10;
        return this;
    }

    public String toString() {
        return "AlarmBean{index=" + ((int) this.index) + ", name='" + this.name + "', hour=" + ((int) this.hour) + ", min=" + ((int) this.min) + ", repeatMode=" + ((int) this.repeatMode) + ", reserved='" + this.reserved + "', open=" + this.open + ", bellType=" + ((int) this.bellType) + ", bellCluster=" + this.bellCluster + ", bellName='" + this.bellName + "', devIndex='" + ((int) this.devIndex) + "', version='" + this.version + "'}";
    }

    public static AttrBean toAttrbean(AlarmBean alarmBean, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(alarmBean);
        return toAttrbean(arrayList, z10);
    }
}
