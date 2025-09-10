// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class EnumWithVariantOfUint64FW extends Flyweight {
  private final VariantWithVariantCaseFW variantWithVariantCaseRO = new VariantWithVariantCaseFW();

  @Override
  public int limit() {
    return variantWithVariantCaseRO.limit();
  }

  public EnumWithVariantOfUint64 get() {
    return EnumWithVariantOfUint64.valueOf(variantWithVariantCaseRO.get());
  }

  @Override
  public EnumWithVariantOfUint64FW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (variantWithVariantCaseRO.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public EnumWithVariantOfUint64FW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    variantWithVariantCaseRO.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    return maxLimit() == offset() ? "null" : get().toString();
  }

  public static final class Builder extends Flyweight.Builder<EnumWithVariantOfUint64FW> {
    private boolean valueSet;

    private final VariantWithVariantCaseFW.Builder variantWithVariantCaseRW = new VariantWithVariantCaseFW.Builder();

    public Builder() {
      super(new EnumWithVariantOfUint64FW());
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      variantWithVariantCaseRW.wrap(buffer, offset, maxLimit);
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    public Builder set(EnumWithVariantOfUint64FW value) {
      variantWithVariantCaseRW.set(value.get().value());
      limit(variantWithVariantCaseRW.limit());
      valueSet = true;
      return this;
    }

    public Builder set(EnumWithVariantOfUint64 value) {
      variantWithVariantCaseRW.set(value.value());
      limit(variantWithVariantCaseRW.limit());
      valueSet = true;
      return this;
    }

    @Override
    public EnumWithVariantOfUint64FW build() {
      if (!valueSet) {
        throw new IllegalStateException("EnumWithVariantOfUint64 not set");
      }
      return super.build();
    }
  }
}
