// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantEnumKindOfInt16FW extends Flyweight {
  public static final EnumWithInt16 KIND_ZERO = EnumWithInt16.ONE;

  private static final int FIELD_VALUE_ZERO = 0;

  public static final EnumWithInt16 KIND_INT8 = EnumWithInt16.TWO;

  private static final int FIELD_SIZE_INT8 = BitUtil.SIZE_OF_BYTE;

  private static final int BIT_MASK_INT8 = -128;

  public static final EnumWithInt16 KIND_INT16 = EnumWithInt16.THREE;

  private static final int FIELD_SIZE_INT16 = BitUtil.SIZE_OF_SHORT;

  private static final int BIT_MASK_INT16 = -32768;

  private final EnumWithInt16FW enumWithInt16RO = new EnumWithInt16FW();

  public int getAsZero() {
    return FIELD_VALUE_ZERO;
  }

  public int getAsInt8() {
    return buffer().getByte(enumWithInt16RO.limit());
  }

  public int getAsInt16() {
    return buffer().getShort(enumWithInt16RO.limit());
  }

  public EnumWithInt16 kind() {
    return enumWithInt16RO.get();
  }

  public int get() {
    switch (kind()) {
      case ONE: {
        return getAsZero();
      }
      case TWO: {
        return getAsInt8();
      }
      case THREE: {
        return getAsInt16();
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
  }

  @Override
  public VariantEnumKindOfInt16FW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    final EnumWithInt16FW enumWithInt16 = enumWithInt16RO.tryWrap(buffer, offset, maxLimit);
    if (enumWithInt16 == null) {
      return null;
    }
    if (kind() == null) {
      return null;
    }
    switch (kind()) {
      case ONE: {
        break;
      }
      case TWO: {
        break;
      }
      case THREE: {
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
  public VariantEnumKindOfInt16FW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final EnumWithInt16FW enumWithInt16 = enumWithInt16RO.wrap(buffer, offset, maxLimit);
    switch (enumWithInt16.get()) {
      case ONE: {
        break;
      }
      case TWO: {
        break;
      }
      case THREE: {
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
        return String.format("VARIANT_ENUM_KIND_OF_INT16 [zero=%d]", getAsZero());
      }
      case TWO: {
        return String.format("VARIANT_ENUM_KIND_OF_INT16 [int8=%d]", getAsInt8());
      }
      case THREE: {
        return String.format("VARIANT_ENUM_KIND_OF_INT16 [int16=%d]", getAsInt16());
      }
      default: {
        return String.format("VARIANT_ENUM_KIND_OF_INT16 [unknown]");
      }
    }
  }

  @Override
  public int limit() {
    switch (kind()) {
      case ONE: {
        return enumWithInt16RO.limit();
      }
      case TWO: {
        return enumWithInt16RO.limit() + FIELD_SIZE_INT8;
      }
      case THREE: {
        return enumWithInt16RO.limit() + FIELD_SIZE_INT16;
      }
      default: {
        return enumWithInt16RO.limit();
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<VariantEnumKindOfInt16FW> {
    private final EnumWithInt16FW.Builder enumWithInt16RW = new EnumWithInt16FW.Builder();

    public Builder() {
      super(new VariantEnumKindOfInt16FW());
    }

    public Builder setAsZero() {
      kind(KIND_ZERO);
      return this;
    }

    public Builder setAsInt8(int value) {
      kind(KIND_INT8);
      int newLimit = limit() + FIELD_SIZE_INT8;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte) value);
      limit(newLimit);
      return this;
    }

    public Builder setAsInt16(int value) {
      kind(KIND_INT16);
      int newLimit = limit() + FIELD_SIZE_INT16;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short) value);
      limit(newLimit);
      return this;
    }

    public Builder set(int value) {
      int highestByteIndex = (Integer.numberOfTrailingZeros(Integer.highestOneBit(value)) + 1)  >> 3;
      switch (highestByteIndex) {
        case 0: {
          setAsInt8(value);
          break;
        }
        case 1: {
          setAsInt16(value);
          break;
        }
        case 4: {
          if (value == 0) {
            setAsZero();
          }
          else if ((value & BIT_MASK_INT8) == BIT_MASK_INT8) {
            setAsInt8(value);
          }
          else {
            setAsInt16(value);
          }
          break;
        }
        default: {
          throw new IllegalArgumentException("Illegal value: " + value);
        }
      }
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    private Builder kind(EnumWithInt16 value) {
      enumWithInt16RW.wrap(buffer(), offset(), maxLimit());
      enumWithInt16RW.set(value);
      limit(enumWithInt16RW.build().limit());
      return this;
    }
  }
}
