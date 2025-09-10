// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantWithFourTypesFW extends Flyweight {
  public static final EnumWithInt8 KIND_ONE = EnumWithInt8.ONE;

  public static final EnumWithInt8 KIND_TWO = EnumWithInt8.TWO;

  public static final EnumWithInt8 KIND_THREE = EnumWithInt8.THREE;

  public static final EnumWithInt8 KIND_FOUR = EnumWithInt8.FOUR;

  public static final EnumWithInt8 KIND_FIVE = EnumWithInt8.FIVE;

  public static final EnumWithInt8 KIND_SIX = EnumWithInt8.SIX;

  public static final EnumWithInt8 KIND_NINE = EnumWithInt8.NINE;

  public static final EnumWithInt8 KIND_TEN = EnumWithInt8.TEN;

  public static final EnumWithInt8 KIND_ELEVEN = EnumWithInt8.ELEVEN;

  private final EnumWithInt8FW enumWithInt8RO = new EnumWithInt8FW();

  private final VariantOfListFW variantOfListRO = new VariantOfListFW();

  private VariantOfMapFW<VariantWithFourTypesFW, VariantWithFourTypesFW> variantOfMapRO;

  private final VariantEnumKindOfStringFW variantEnumKindOfStringRO = new VariantEnumKindOfStringFW();

  public VariantOfListFW getAsVariantOfList() {
    return variantOfListRO;
  }

  public VariantOfMapFW<VariantWithFourTypesFW, VariantWithFourTypesFW> variantOfMap() {
    if (variantOfMapRO == null) {
      variantOfMapRO = new VariantOfMapFW<>(new VariantWithFourTypesFW(), new VariantWithFourTypesFW());
    }
    return variantOfMapRO;
  }

  public VariantEnumKindOfStringFW getAsVariantEnumKindOfString() {
    return variantEnumKindOfStringRO;
  }

  public EnumWithInt8 kind() {
    return enumWithInt8RO.get();
  }

  @Override
  public VariantWithFourTypesFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
      case ONE: {
      }
      case TWO: {
      }
      case THREE: {
        if (variantOfListRO.tryWrap(buffer, offset, maxLimit) == null) {
          return null;
        }
        break;
      }
      case FOUR: {
      }
      case FIVE: {
      }
      case SIX: {
        if (variantOfMap().tryWrap(buffer, offset, maxLimit) == null) {
          return null;
        }
        break;
      }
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
  public VariantWithFourTypesFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final EnumWithInt8FW enumWithInt8 = enumWithInt8RO.wrap(buffer, offset, maxLimit);
    switch (enumWithInt8.get()) {
      case ONE: {
      }
      case TWO: {
      }
      case THREE: {
        variantOfListRO.wrap(buffer, offset, maxLimit);
        break;
      }
      case FOUR: {
      }
      case FIVE: {
      }
      case SIX: {
        variantOfMap().wrap(buffer, offset, maxLimit);
        break;
      }
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        variantEnumKindOfStringRO.wrap(buffer, offset, maxLimit);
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
      case ONE: {
      }
      case TWO: {
      }
      case THREE: {
        return variantOfListRO.toString();
      }
      case FOUR: {
      }
      case FIVE: {
      }
      case SIX: {
        return variantOfMap().toString();
      }
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        return variantEnumKindOfStringRO.toString();
      }
      default: {
        return String.format("VARIANT_WITH_FOUR_TYPES [unknown]");
      }
    }
  }

  @Override
  public int limit() {
    switch (kind()) {
      case ONE: {
      }
      case TWO: {
      }
      case THREE: {
        return variantOfListRO.limit();
      }
      case FOUR: {
      }
      case FIVE: {
      }
      case SIX: {
        return variantOfMap().limit();
      }
      case NINE: {
      }
      case TEN: {
      }
      case ELEVEN: {
        return variantEnumKindOfStringRO.limit();
      }
      default: {
        return offset();
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<VariantWithFourTypesFW> {
    private final VariantOfListFW.Builder variantOfListRW = new VariantOfListFW.Builder();

    private VariantOfMapFW.Builder<VariantWithFourTypesFW, VariantWithFourTypesFW, Builder, Builder> variantOfMapRW;

    private final VariantEnumKindOfStringFW.Builder variantEnumKindOfStringRW = new VariantEnumKindOfStringFW.Builder();

    public Builder() {
      super(new VariantWithFourTypesFW());
    }

    public Builder setAsVariantOfList(VariantOfListFW value) {
      VariantOfListFW.Builder variantOfList = variantOfListRW.wrap(buffer(), offset(), maxLimit());
      variantOfList.set(value.get());
      limit(variantOfList.build().limit());
      return this;
    }

    public Builder setAsVariantOfMap(VariantOfMapFW value) {
      VariantOfMapFW.Builder<VariantWithFourTypesFW, VariantWithFourTypesFW, Builder, Builder> variantOfMap = variantOfMapRW().wrap(buffer(), offset(), maxLimit());
      variantOfMap.entries(value.entries(), 0, value.entries().capacity(), value.fieldCount());
      limit(variantOfMap.build().limit());
      return this;
    }

    private VariantOfMapFW.Builder<VariantWithFourTypesFW, VariantWithFourTypesFW, Builder, Builder> variantOfMapRW(
        ) {
      if (variantOfMapRW == null) {
        variantOfMapRW = new VariantOfMapFW.Builder<>(new VariantWithFourTypesFW(), new VariantWithFourTypesFW(), new VariantWithFourTypesFW.Builder(), new VariantWithFourTypesFW.Builder());
      }
      return variantOfMapRW;
    }

    public Builder setAsVariantEnumKindOfString(VariantEnumKindOfStringFW value) {
      VariantEnumKindOfStringFW.Builder variantEnumKindOfString = variantEnumKindOfStringRW.wrap(buffer(), offset(), maxLimit());
      variantEnumKindOfString.set(value.get());
      limit(variantEnumKindOfString.build().limit());
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }
  }
}
