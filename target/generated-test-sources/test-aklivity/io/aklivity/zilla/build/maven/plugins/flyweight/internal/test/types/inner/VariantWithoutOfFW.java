// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantWithoutOfFW extends Flyweight {
  public static final EnumWithInt8 KIND_NINE = EnumWithInt8.NINE;

  public static final EnumWithInt8 KIND_TEN = EnumWithInt8.TEN;

  public static final EnumWithInt8 KIND_ELEVEN = EnumWithInt8.ELEVEN;

  public static final EnumWithInt8 KIND_FOUR = EnumWithInt8.FOUR;

  public static final EnumWithInt8 KIND_FIVE = EnumWithInt8.FIVE;

  private final EnumWithInt8FW enumWithInt8RO = new EnumWithInt8FW();

  private final VariantEnumKindOfStringFW variantEnumKindOfStringRO = new VariantEnumKindOfStringFW();

  private final VariantOfInt32FW variantOfInt32RO = new VariantOfInt32FW();

  public VariantEnumKindOfStringFW getAsVariantEnumKindOfString() {
    return variantEnumKindOfStringRO;
  }

  public VariantOfInt32FW getAsVariantOfInt32() {
    return variantOfInt32RO;
  }

  public EnumWithInt8 kind() {
    return enumWithInt8RO.get();
  }

  @Override
  public VariantWithoutOfFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    final EnumWithInt8FW enumWithInt8 = enumWithInt8RO.tryWrap(buffer, offset, maxLimit);
    if (enumWithInt8 == null) {
      return null;
    }
    if (kind() == null) {
      return null;
    }
    switch (kind()) {
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        if (variantEnumKindOfStringRO.tryWrap(buffer, offset, maxLimit) == null) {
          return null;
        }
        break;
      }
      case FOUR: {
      }
      case FIVE: {
        if (variantOfInt32RO.tryWrap(buffer, offset, maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        return null;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public VariantWithoutOfFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final EnumWithInt8FW enumWithInt8 = enumWithInt8RO.wrap(buffer, offset, maxLimit);
    switch (enumWithInt8.get()) {
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        variantEnumKindOfStringRO.wrap(buffer, offset, maxLimit);
        break;
      }
      case FOUR: {
      }
      case FIVE: {
        variantOfInt32RO.wrap(buffer, offset, maxLimit);
        break;
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    switch (kind()) {
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        return variantEnumKindOfStringRO.toString();
      }
      case FOUR: {
      }
      case FIVE: {
        return variantOfInt32RO.toString();
      }
      default: {
        return String.format("VARIANT_WITHOUT_OF [unknown]");
      }
    }
  }

  @Override
  public int limit() {
    switch (kind()) {
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        return variantEnumKindOfStringRO.limit();
      }
      case FOUR: {
      }
      case FIVE: {
        return variantOfInt32RO.limit();
      }
      default: {
        return offset();
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<VariantWithoutOfFW> {
    private final VariantEnumKindOfStringFW.Builder variantEnumKindOfStringRW = new VariantEnumKindOfStringFW.Builder();

    private final VariantOfInt32FW.Builder variantOfInt32RW = new VariantOfInt32FW.Builder();

    public Builder() {
      super(new VariantWithoutOfFW());
    }

    public Builder setAsVariantEnumKindOfString(VariantEnumKindOfStringFW value) {
      VariantEnumKindOfStringFW.Builder variantEnumKindOfString = variantEnumKindOfStringRW.wrap(buffer(), offset(), maxLimit());
      variantEnumKindOfString.set(value.get());
      limit(variantEnumKindOfString.build().limit());
      return this;
    }

    public Builder setAsVariantOfInt32(VariantOfInt32FW value) {
      VariantOfInt32FW.Builder variantOfInt32 = variantOfInt32RW.wrap(buffer(), offset(), maxLimit());
      variantOfInt32.set(value.get());
      limit(variantOfInt32.build().limit());
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }
  }
}
