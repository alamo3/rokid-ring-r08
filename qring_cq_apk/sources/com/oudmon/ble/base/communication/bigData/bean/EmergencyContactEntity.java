package com.oudmon.ble.base.communication.bigData.bean;

import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EmergencyContactEntity {
    public boolean a;
    public List b;
    public int c;
    public int d;

    public static class EmergencyContact {
        public String a;
        public int b;
        public String c;

        public String getName() {
            return this.c;
        }

        public String getNumber() {
            return this.a;
        }

        public int getType() {
            return this.b;
        }

        public void setName(String str) {
            this.c = str;
        }

        public void setNumber(String str) {
            this.a = str;
        }

        public void setType(int i) {
            this.b = i;
        }
    }

    private String cleanPhoneNumber(String str) {
        return str == null ? "" : str.replaceAll("[\\s\\-()]+", "");
    }

    public static EmergencyContactEntity fromByteArray(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        EmergencyContactEntity emergencyContactEntity = new EmergencyContactEntity();
        if (bArr != null) {
            int i6 = 5;
            if (bArr.length >= 5) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                boolean z = bArr[2] == 1;
                byte b3 = bArr[3];
                int i7 = bArr[4] & 255;
                emergencyContactEntity.a = z;
                emergencyContactEntity.c = b;
                emergencyContactEntity.d = b3 & 255;
                if (i7 > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i8 = 0; i8 < i7 && i6 < bArr.length; i8++) {
                        EmergencyContact emergencyContact = new EmergencyContact();
                        if (i6 >= bArr.length || (i3 = (i = i6 + 1) + (i2 = bArr[i6] & 255)) > bArr.length) {
                            break;
                        }
                        if (i2 > 0) {
                            byte[] bArr2 = new byte[i2];
                            System.arraycopy(bArr, i, bArr2, 0, i2);
                            emergencyContact.a = new String(bArr2, StandardCharsets.UTF_8);
                            i = i3;
                        }
                        if (i >= bArr.length || (i5 = (i6 = i + 1) + (i4 = bArr[i] & 255)) > bArr.length) {
                            break;
                        }
                        if (i4 > 0) {
                            byte[] bArr3 = new byte[i4];
                            System.arraycopy(bArr, i6, bArr3, 0, i4);
                            emergencyContact.c = new String(bArr3, StandardCharsets.UTF_8);
                            i6 = i5;
                        }
                        arrayList.add(emergencyContact);
                    }
                    emergencyContactEntity.b = arrayList;
                }
            }
        }
        return emergencyContactEntity;
    }

    public List<EmergencyContact> getContacts() {
        return this.b;
    }

    public int getSelectIndex() {
        return this.d;
    }

    public int getType() {
        return this.c;
    }

    public boolean isEnable() {
        return this.a;
    }

    public void readEmergencyContact(ILargeDataResponse iLargeDataResponse) {
        LargeDataHandler.getInstance().readEmergencyContact(1, iLargeDataResponse);
    }

    public void setContacts(List<EmergencyContact> list) {
        this.b = list;
    }

    public void setEnable(boolean z) {
        this.a = z;
    }

    public void setSelectIndex(int i) {
        this.d = i;
    }

    public void setType(int i) {
        this.c = i;
    }

    public byte[] toByteArray() {
        int length = 5;
        List list = this.b;
        if (list == null || list.isEmpty()) {
            return new byte[]{1, 2, this.a ? (byte) 1 : (byte) 0, 0, 0};
        }
        int iMin = 5;
        for (EmergencyContact emergencyContact : this.b) {
            String strCleanPhoneNumber = cleanPhoneNumber(emergencyContact.getNumber());
            Charset charset = StandardCharsets.UTF_8;
            iMin += Math.min(strCleanPhoneNumber.getBytes(charset).length, 18) + 2 + Math.min(emergencyContact.getName() != null ? emergencyContact.getName().getBytes(charset).length : 0, 18);
        }
        byte[] bArr = new byte[iMin];
        bArr[0] = 1;
        bArr[1] = 2;
        bArr[2] = this.a ? (byte) 1 : (byte) 0;
        int i = this.d;
        bArr[3] = (byte) ((i < 0 || i >= this.b.size()) ? 0 : this.d);
        bArr[4] = (byte) this.b.size();
        for (EmergencyContact emergencyContact2 : this.b) {
            String strCleanPhoneNumber2 = cleanPhoneNumber(emergencyContact2.getNumber());
            String name = emergencyContact2.getName() != null ? emergencyContact2.getName() : "";
            if (strCleanPhoneNumber2.length() > 18) {
                strCleanPhoneNumber2 = strCleanPhoneNumber2.substring(0, 18);
            }
            if (name.length() > 18) {
                name = name.substring(0, 18);
            }
            Charset charset2 = StandardCharsets.UTF_8;
            byte[] bytes = strCleanPhoneNumber2.getBytes(charset2);
            int i2 = length + 1;
            bArr[length] = (byte) bytes.length;
            System.arraycopy(bytes, 0, bArr, i2, bytes.length);
            int length2 = i2 + bytes.length;
            byte[] bytes2 = name.getBytes(charset2);
            int i3 = length2 + 1;
            bArr[length2] = (byte) bytes2.length;
            System.arraycopy(bytes2, 0, bArr, i3, bytes2.length);
            length = i3 + bytes2.length;
        }
        return bArr;
    }

    public void writeEmergencyContact(ILargeDataResponse iLargeDataResponse) {
        LargeDataHandler.getInstance().writeEmergencyContact(toByteArray(), iLargeDataResponse);
    }
}
