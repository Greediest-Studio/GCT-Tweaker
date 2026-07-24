package com.smd.gctweaker.integrations.crafttweaker;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenOperator;

import java.math.BigInteger;
import java.util.Objects;

@ZenRegister
@ZenClass("mods.gctweaker.IBigInteger")
public class IBigInteger {
    private String value;

    public IBigInteger(String value) {
        this.value = value;
    }

    @ZenMethod
    public static IBigInteger zero() {
        return new IBigInteger("0");
    }

    @ZenMethod
    public static IBigInteger one() {
        return new IBigInteger("1");
    }

    @ZenMethod
    public static IBigInteger ten() {
        return new IBigInteger("10");
    }

    @ZenMethod
    public static IBigInteger create(String value) {
        return new IBigInteger(value);
    }

    @ZenMethod
    public static String toString(IBigInteger aaa) {
        return aaa.value;
    }

    @ZenOperator(OperatorType.ADD)
    public IBigInteger add(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).add(new BigInteger(other.value)).toString());
    }

    @ZenOperator(OperatorType.SUB)
    public IBigInteger subtract(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).subtract(new BigInteger(other.value)).toString());
    }

    @ZenOperator(OperatorType.MUL)
    public IBigInteger multiply(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).multiply(new BigInteger(other.value)).toString());
    }

    @ZenOperator(OperatorType.DIV)
    public IBigInteger divide(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).divide(new BigInteger(other.value)).toString());
    }

    @ZenOperator(OperatorType.EQUALS)
    public boolean equals(IBigInteger other) {
        return Objects.equals(this.value, other.value);
    }

    @ZenMethod
    public IBigInteger pow(int aaa) {
        return new IBigInteger(new BigInteger(this.value).pow(aaa).toString());
    }

    @ZenMethod
    public IBigInteger max(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).max(new BigInteger(other.value)).toString());
    }

    @ZenMethod
    public IBigInteger min(IBigInteger other) {
        return new IBigInteger(new BigInteger(this.value).min(new BigInteger(other.value)).toString());
    }
}
