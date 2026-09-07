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
    private BigDecimal value;

    public IBigDecimal(BigDecimal value) {
        this.value = value;
    }

    @ZenMethod
    public static IBigDecimal zero() {
        return new IBigDecimal(BigDecimal.ZERO);
    }

    @ZenMethod
    public static IBigDecimal one() {
        return new IBigDecimal(BigDecimal.ONE);
    }

    @ZenMethod
    public static IBigDecimal ten() {
        return new IBigDecimal(BigDecimal.TEN);
    }

    @ZenMethod
    public static IBigDecimal create(String value) {
        return new IBigDecimal(new BigDecimal(value));
    }

    @ZenMethod
    public String toString() {
        return this.value.toString();
    }

    @ZenMethod
    public String toStringScale0() {
        return this.value.setScale(0,RoundingMode.DOWN).stripTrailingZeros().toPlainString();
    }

    @ZenOperator(OperatorType.ADD)
    public IBigDecimal add(IBigDecimal other) {
        return new IBigDecimal(this.value.add(other.value));
    }

    @ZenOperator(OperatorType.SUB)
    public IBigDecimal subtract(IBigDecimal other) {
        return new IBigDecimal(this.value.subtract(other.value));
    }

    @ZenOperator(OperatorType.MUL)
    public IBigDecimal multiply(IBigDecimal other) {
        return new IBigDecimal(this.value.multiply(other.value));
    }

    @ZenOperator(OperatorType.DIV)
    public IBigDecimal divide(IBigDecimal other) {
        return new IBigDecimal(this.value.divide(other.value, 0, RoundingMode.DOWN));
    }

    @ZenOperator(OperatorType.EQUALS)
    public boolean equals(IBigDecimal other) {
        return Objects.equals(this.value, other.value);
    }

    @ZenMethod
    public IBigDecimal pow(int aaa) {
        return new IBigDecimal(this.value.pow(aaa));
    }

    @ZenMethod
    public IBigDecimal max(IBigDecimal other) {
        return new IBigDecimal(this.value.max(other.value));
    }

    @ZenMethod
    public IBigDecimal min(IBigDecimal other) {
        return new IBigDecimal(this.value.min(other.value));
    }
}
