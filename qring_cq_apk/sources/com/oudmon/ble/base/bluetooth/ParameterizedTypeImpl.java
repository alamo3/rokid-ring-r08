package com.oudmon.ble.base.bluetooth;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ParameterizedTypeImpl implements ParameterizedType {
    public final Type a;
    public final Type[] b;

    private ParameterizedTypeImpl(Type type, Type... typeArr) {
        this.a = type;
        this.b = canonicalize((Type[]) typeArr.clone());
    }

    private Type[] canonicalize(Type[] typeArr) {
        if (typeArr == null || typeArr.length <= 1) {
            return typeArr;
        }
        Type[] typeArr2 = new Type[typeArr.length - 1];
        for (int i = 0; i < typeArr.length; i++) {
            if (i > 0) {
                typeArr2[i - 1] = typeArr[i];
            }
        }
        return new Type[]{new ParameterizedTypeImpl(typeArr[0], typeArr2)};
    }

    public static ParameterizedTypeImpl get(Type type, Type... typeArr) {
        return new ParameterizedTypeImpl(type, typeArr);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return (Type[]) this.b.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return null;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.b.length + 1) * 30);
        sb.append(typeToString(this.a));
        if (this.b.length == 0) {
            return sb.toString();
        }
        sb.append("<");
        sb.append(typeToString(this.b[0]));
        for (int i = 1; i < this.b.length; i++) {
            sb.append(", ");
            sb.append(typeToString(this.b[i]));
        }
        sb.append(">");
        return sb.toString();
    }

    public String typeToString(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
