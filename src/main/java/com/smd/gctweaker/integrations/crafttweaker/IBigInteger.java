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
    private BigInteger value;

    public IBigInteger(BigInteger value) {
        this.value = value;
    }

    @ZenMethod
    public static IBigInteger zero() {
        return new IBigInteger(BigInteger.ZERO);
    }

    @ZenMethod
    public static IBigInteger one() {
        return new IBigInteger(BigInteger.ONE);
    }

    @ZenMethod
    public static IBigInteger ten() {
        return new IBigInteger(BigInteger.TEN);
    }

    @ZenMethod
    public static IBigInteger create(String value) {
        return new IBigInteger(new BigInteger(value));
    }

    @ZenMethod
    public String toString() {
        return this.value.toString();
    }

    @ZenOperator(OperatorType.ADD)
    public IBigInteger add(IBigInteger other) {
        return new IBigInteger(this.value.add(other.value));
    }

    @ZenOperator(OperatorType.SUB)
    public IBigInteger subtract(IBigInteger other) {
        return new IBigInteger(this.value.subtract(other.value));
    }

    @ZenOperator(OperatorType.MUL)
    public IBigInteger multiply(IBigInteger other) {
        return new IBigInteger(this.value.multiply(other.value));
    }

    @ZenOperator(OperatorType.DIV)
    public IBigInteger divide(IBigInteger other) {
        return new IBigInteger(this.value.divide(other.value));
    }

    @ZenOperator(OperatorType.EQUALS)
    public boolean equals(IBigInteger other) {
        return Objects.equals(this.value, other.value);
    }

    @ZenMethod
    public IBigInteger pow(int aaa) {
        return new IBigInteger(this.value.pow(aaa));
    }

    @ZenMethod
    public IBigInteger max(IBigInteger other) {
        return new IBigInteger(this.value.max(other.value));
    }

    @ZenMethod
    public IBigInteger min(IBigInteger other) {
        return new IBigInteger(this.value.min(other.value));
    }
}
