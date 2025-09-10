// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.BitUtil;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class VariantUint8KindWithInt64TypeFW extends Flyweight {
  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = 0;

  public static final int KIND_INT32 = 113;

  private static final int FIELD_OFFSET_INT32 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_INT32 = BitUtil.SIZE_OF_INT;

  private static final long BIT_MASK_INT32 = -2147483648L;

  public static final int KIND_INT64 = 129;

  private static final int FIELD_OFFSET_INT64 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_INT64 = BitUtil.SIZE_OF_LONG;

  public static final int KIND_INT24 = 80;

  private static final int FIELD_OFFSET_INT24 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_INT24 = BitUtil.SIZE_OF_INT;

  private static final long BIT_MASK_INT24 = -8388608L;

  public static final int KIND_INT8 = 81;

  private static final int FIELD_OFFSET_INT8 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_INT8 = BitUtil.SIZE_OF_BYTE;

  private static final long BIT_MASK_INT8 = -128L;

  public static final int KIND_INT16 = 97;

  private static final int FIELD_OFFSET_INT16 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private static final int FIELD_SIZE_INT16 = BitUtil.SIZE_OF_SHORT;

  private static final long BIT_MASK_INT16 = -32768L;

  public int getAsInt32() {
    return buffer().getInt(offset() + FIELD_OFFSET_INT32);
  }

  public long getAsInt64() {
    return buffer().getLong(offset() + FIELD_OFFSET_INT64);
  }

  public int getAsInt24() {
    int offset = offset() + FIELD_OFFSET_INT24;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = (buffer().getByte(offset) & 0xff) | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff) << 16;
    }
    return bits;
  }

  public int getAsInt8() {
    return buffer().getByte(offset() + FIELD_OFFSET_INT8);
  }

  public int getAsInt16() {
    return buffer().getShort(offset() + FIELD_OFFSET_INT16);
  }

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public long get() {
    switch (kind()) {
      case KIND_INT32: {
        return getAsInt32();
      }
      case KIND_INT64: {
        return getAsInt64();
      }
      case KIND_INT24: {
        return getAsInt24();
      }
      case KIND_INT8: {
        return getAsInt8();
      }
      case KIND_INT16: {
        return getAsInt16();
      }
      default: {
        throw new IllegalStateException("Unrecognized kind: " + kind());
      }
    }
  }

  @Override
  public VariantUint8KindWithInt64TypeFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_INT32: {
        break;
      }
      case KIND_INT64: {
        break;
      }
      case KIND_INT24: {
        break;
      }
      case KIND_INT8: {
        break;
      }
      case KIND_INT16: {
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
  public VariantUint8KindWithInt64TypeFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_INT32: {
        break;
      }
      case KIND_INT64: {
        break;
      }
      case KIND_INT24: {
        break;
      }
      case KIND_INT8: {
        break;
      }
      case KIND_INT16: {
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
      case KIND_INT32: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [int32=%d]", getAsInt32());
      }
      case KIND_INT64: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [int64=%d]", getAsInt64());
      }
      case KIND_INT24: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [int24=%d]", getAsInt24());
      }
      case KIND_INT8: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [int8=%d]", getAsInt8());
      }
      case KIND_INT16: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [int16=%d]", getAsInt16());
      }
      default: {
        return String.format("VARIANT_UINT8_KIND_WITH_INT64_TYPE [unknown]");
      }
    }
  }

  @Override
  public int limit() {
    switch (kind()) {
      case KIND_INT32: {
        return offset() + FIELD_OFFSET_INT32 + FIELD_SIZE_INT32;
      }
      case KIND_INT64: {
        return offset() + FIELD_OFFSET_INT64 + FIELD_SIZE_INT64;
      }
      case KIND_INT24: {
        return offset() + FIELD_OFFSET_INT24 + FIELD_SIZE_INT24;
      }
      case KIND_INT8: {
        return offset() + FIELD_OFFSET_INT8 + FIELD_SIZE_INT8;
      }
      case KIND_INT16: {
        return offset() + FIELD_OFFSET_INT16 + FIELD_SIZE_INT16;
      }
      default: {
        return offset();
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<VariantUint8KindWithInt64TypeFW> {
    public Builder() {
      super(new VariantUint8KindWithInt64TypeFW());
    }

    public Builder setAsInt32(int value) {
      kind(KIND_INT32);
      int newLimit = offset() + FIELD_OFFSET_INT32 + FIELD_SIZE_INT32;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(offset() + FIELD_OFFSET_INT32, value);
      limit(newLimit);
      return this;
    }

    public Builder setAsInt64(long value) {
      kind(KIND_INT64);
      int newLimit = offset() + FIELD_OFFSET_INT64 + FIELD_SIZE_INT64;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(offset() + FIELD_OFFSET_INT64, value);
      limit(newLimit);
      return this;
    }

    public Builder setAsInt24(int value) {
      kind(KIND_INT24);
      int newLimit = offset() + FIELD_OFFSET_INT24 + FIELD_SIZE_INT24;
      checkLimit(newLimit, maxLimit());
      int offset = offset() + FIELD_OFFSET_INT24;
      if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
        buffer().putByte(offset, (byte) (value >> 16));
        buffer().putByte(offset + 1, (byte) (value >> 8));
        buffer().putByte(offset + 2, (byte) value);
      }
      else {
        buffer().putByte(offset, (byte) value);
        buffer().putByte(offset + 1, (byte) (value >> 8));
        buffer().putByte(offset + 2, (byte) (value >> 16));
      }
      limit(newLimit);
      return this;
    }

    public Builder setAsInt8(int value) {
      kind(KIND_INT8);
      int newLimit = offset() + FIELD_OFFSET_INT8 + FIELD_SIZE_INT8;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(offset() + FIELD_OFFSET_INT8, (byte) value);
      limit(newLimit);
      return this;
    }

    public Builder setAsInt16(int value) {
      kind(KIND_INT16);
      int newLimit = offset() + FIELD_OFFSET_INT16 + FIELD_SIZE_INT16;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(offset() + FIELD_OFFSET_INT16, (short) value);
      limit(newLimit);
      return this;
    }

    public Builder set(long value) {
      int highestByteIndex = (Long.numberOfTrailingZeros(Long.highestOneBit(value)) + 1)  >> 3;
      switch (highestByteIndex) {
        case 0: {
          setAsInt8((int) value);
          break;
        }
        case 1: {
          setAsInt16((int) value);
          break;
        }
        case 2: {
        }
        case 3: {
          setAsInt32((int) value);
          break;
        }
        case 4: {
        }
        case 5: {
        }
        case 6: {
        }
        case 7: {
          setAsInt64(value);
          break;
        }
        case 8: {
          if ((value & BIT_MASK_INT8) == BIT_MASK_INT8 || value == 0) {
            setAsInt8((int) value);
          }
          else if ((value & BIT_MASK_INT16) == BIT_MASK_INT16) {
            setAsInt16((int) value);
          }
          else if ((value & BIT_MASK_INT24) == BIT_MASK_INT24) {
            setAsInt24((int) value);
          }
          else if ((value & BIT_MASK_INT32) == BIT_MASK_INT32) {
            setAsInt32((int) value);
          }
          else {
            setAsInt64(value);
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

    private Builder kind(int value) {
      buffer().putByte(offset() + FIELD_OFFSET_KIND, (byte)(value & 0xFF));
      return this;
    }
  }
}
