package com.smd.gctweaker.integrations.crafttweaker;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenOperator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@ZenRegister
@ZenClass("mods.gctweaker.IBigDecimal")
public class IBigDecimal {
    private final String value;

    public IBigDecimal(String value) {
        this.value = value;
    }

    @ZenMethod
    public static IBigDecimal zero() {
        return new IBigDecimal("0");
    }

    @ZenMethod
    public static IBigDecimal one() {
        return new IBigDecimal("1");
    }

    @ZenMethod
    public static IBigDecimal ten() {
        return new IBigDecimal("10");
    }

    @ZenMethod
    public static IBigDecimal create(String value) {
        return new IBigDecimal(value);
    }

    @ZenMethod
    public String toString() {
        return this.value;
    }

    @ZenMethod
    public String toStringScale0() {
        return new BigDecimal(this.value).setScale(0,RoundingMode.DOWN).stripTrailingZeros().toPlainString();
    }

    @ZenOperator(OperatorType.ADD)
    public IBigDecimal add(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).add(new BigDecimal(other.value)).stripTrailingZeros().toPlainString());
    }

    @ZenOperator(OperatorType.SUB)
    public IBigDecimal subtract(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).subtract(new BigDecimal(other.value)).stripTrailingZeros().toPlainString());
    }

    @ZenOperator(OperatorType.MUL)
    public IBigDecimal multiply(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).multiply(new BigDecimal(other.value)).stripTrailingZeros().toPlainString());
    }

    @ZenOperator(OperatorType.DIV)
    public IBigDecimal divide(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).divide(new BigDecimal(other.value), 0, RoundingMode.DOWN).stripTrailingZeros().toPlainString());
    }

    @ZenOperator(OperatorType.EQUALS)
    public boolean equals(IBigDecimal other) {
        return Objects.equals(this.value, other.value);
    }

    @ZenMethod
    public IBigDecimal pow(int aaa) {
        return new IBigDecimal(new BigDecimal(this.value).pow(aaa).stripTrailingZeros().toPlainString());
    }

    @ZenMethod
    public IBigDecimal max(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).max(new BigDecimal(other.value)).stripTrailingZeros().toPlainString());
    }

    @ZenMethod
    public IBigDecimal min(IBigDecimal other) {
        return new IBigDecimal(new BigDecimal(this.value).min(new BigDecimal(other.value)).stripTrailingZeros().toPlainString());
    }
}
