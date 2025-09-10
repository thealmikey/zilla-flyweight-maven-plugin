// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithEnumFW extends Flyweight {
  private static final int INDEX_ROLL = 0;

  private static final long MASK_ROLL = 1 << INDEX_ROLL;

  private static final int INDEX_ENUM_WITH_INT8 = 1;

  private static final long MASK_ENUM_WITH_INT8 = 1 << INDEX_ENUM_WITH_INT8;

  private static final int INDEX_ENUM_WITH_INT64 = 2;

  private static final long MASK_ENUM_WITH_INT64 = 1 << INDEX_ENUM_WITH_INT64;

  public static final EnumWithInt64 DEFAULT_VALUE_ENUM_WITH_INT64 = EnumWithInt64.TEN;

  private static final int INDEX_ENUM_WITH_UINT16 = 3;

  private static final long MASK_ENUM_WITH_UINT16 = 1 << INDEX_ENUM_WITH_UINT16;

  private static final int INDEX_ENUM_WITH_UINT32 = 4;

  private static final long MASK_ENUM_WITH_UINT32 = 1 << INDEX_ENUM_WITH_UINT32;

  public static final EnumWithUint32 DEFAULT_VALUE_ENUM_WITH_UINT32 = EnumWithUint32.SAN;

  private static final int INDEX_ENUM_WITH_STRING = 5;

  private static final long MASK_ENUM_WITH_STRING = 1 << INDEX_ENUM_WITH_STRING;

  private static final int LENGTH_SIZE = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_COUNT_SIZE = BitUtil.SIZE_OF_BYTE;

  private static final int BIT_MASK_SIZE = BitUtil.SIZE_OF_LONG;

  private static final int LENGTH_OFFSET = 0;

  private static final int FIELD_COUNT_OFFSET = LENGTH_OFFSET + LENGTH_SIZE;

  private static final int BIT_MASK_OFFSET = FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;

  private static final int FIRST_FIELD_OFFSET = BIT_MASK_OFFSET + BIT_MASK_SIZE;

  private RollFW rollRO = new RollFW();

  private EnumWithInt8FW enumWithInt8RO = new EnumWithInt8FW();

  private EnumWithInt64FW enumWithInt64RO = new EnumWithInt64FW();

  private EnumWithUint16FW enumWithUint16RO = new EnumWithUint16FW();

  private EnumWithUint32FW enumWithUint32RO = new EnumWithUint32FW();

  private EnumWithStringFW enumWithStringRO = new EnumWithStringFW();

  private final int[] optionalOffsets = new int[INDEX_ENUM_WITH_STRING + 1];

  private long bitmask;

  public Roll roll() {
    assert (bitmask() & MASK_ROLL) != 0L : "Field \"roll\" is not set";
    return rollRO.get();
  }

  public boolean hasRoll() {
    return (bitmask() & MASK_ROLL) != 0L;
  }

  public EnumWithInt8 enumWithInt8() {
    assert (bitmask() & MASK_ENUM_WITH_INT8) != 0L : "Field \"enumWithInt8\" is not set";
    return enumWithInt8RO.get();
  }

  public boolean hasEnumWithInt8() {
    return (bitmask() & MASK_ENUM_WITH_INT8) != 0L;
  }

  public EnumWithInt64 enumWithInt64() {
    return (bitmask() & MASK_ENUM_WITH_INT64) != 0L ? enumWithInt64RO.get() : DEFAULT_VALUE_ENUM_WITH_INT64;
  }

  public boolean hasEnumWithInt64() {
    return (bitmask() & MASK_ENUM_WITH_INT64) != 0L;
  }

  public EnumWithUint16 enumWithUint16() {
    assert (bitmask() & MASK_ENUM_WITH_UINT16) != 0L : "Field \"enumWithUint16\" is not set";
    return enumWithUint16RO.get();
  }

  public boolean hasEnumWithUint16() {
    return (bitmask() & MASK_ENUM_WITH_UINT16) != 0L;
  }

  public EnumWithUint32 enumWithUint32() {
    return (bitmask() & MASK_ENUM_WITH_UINT32) != 0L ? enumWithUint32RO.get() : DEFAULT_VALUE_ENUM_WITH_UINT32;
  }

  public boolean hasEnumWithUint32() {
    return (bitmask() & MASK_ENUM_WITH_UINT32) != 0L;
  }

  public EnumWithString enumWithString() {
    assert (bitmask() & MASK_ENUM_WITH_STRING) != 0L : "Field \"enumWithString\" is not set";
    return enumWithStringRO.get();
  }

  public boolean hasEnumWithString() {
    return (bitmask() & MASK_ENUM_WITH_STRING) != 0L;
  }

  public int fieldCount() {
    return buffer().getByte(offset() + FIELD_COUNT_OFFSET);
  }

  private long bitmask() {
    return buffer().getLong(offset() + BIT_MASK_OFFSET);
  }

  @Override
  public ListWithEnumFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(offset + LENGTH_OFFSET + LENGTH_SIZE, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final long bitmask = bitmask();
    int fieldLimit = offset + BIT_MASK_OFFSET + BIT_MASK_SIZE;
    for (int field = INDEX_ROLL; field < INDEX_ENUM_WITH_STRING + 1; field++) {
      switch (field) {
        case INDEX_ROLL: {
          if ((bitmask & MASK_ROLL) == 0) {
            throw new IllegalArgumentException("Field \"roll\" is required but not set");
          }
          rollRO.wrap(buffer, fieldLimit, maxLimit);
          fieldLimit = rollRO.limit();
          break;
        }
        case INDEX_ENUM_WITH_INT8: {
          if ((bitmask & MASK_ENUM_WITH_INT8) != 0) {
            enumWithInt8RO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = enumWithInt8RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_INT64: {
          if ((bitmask & MASK_ENUM_WITH_INT64) != 0) {
            enumWithInt64RO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = enumWithInt64RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_UINT16: {
          if ((bitmask & MASK_ENUM_WITH_UINT16) == 0) {
            throw new IllegalArgumentException("Field \"enumWithUint16\" is required but not set");
          }
          enumWithUint16RO.wrap(buffer, fieldLimit, maxLimit);
          fieldLimit = enumWithUint16RO.limit();
          break;
        }
        case INDEX_ENUM_WITH_UINT32: {
          if ((bitmask & MASK_ENUM_WITH_UINT32) != 0) {
            enumWithUint32RO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = enumWithUint32RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_STRING: {
          if ((bitmask & MASK_ENUM_WITH_STRING) != 0) {
            enumWithStringRO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = enumWithStringRO.limit();
          }
          break;
        }
      }
    }
    checkLimit(fieldLimit, limit);
    return this;
  }

  @Override
  public ListWithEnumFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (offset + LENGTH_OFFSET + LENGTH_SIZE > maxLimit) {
      return null;
    }
    final int limit = limit();
    if (limit > maxLimit) {
      return null;
    }
    final long bitmask = bitmask();
    int fieldLimit = offset + BIT_MASK_OFFSET + BIT_MASK_SIZE;
    for (int field = INDEX_ROLL; field < INDEX_ENUM_WITH_STRING + 1; field++) {
      switch (field) {
        case INDEX_ROLL: {
          if ((bitmask & MASK_ROLL) == 0) {
            return null;
          }
          if (rollRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = rollRO.limit();
          break;
        }
        case INDEX_ENUM_WITH_INT8: {
          if ((bitmask & MASK_ENUM_WITH_INT8) != 0) {
            if (enumWithInt8RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = enumWithInt8RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_INT64: {
          if ((bitmask & MASK_ENUM_WITH_INT64) != 0) {
            if (enumWithInt64RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = enumWithInt64RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_UINT16: {
          if ((bitmask & MASK_ENUM_WITH_UINT16) == 0) {
            return null;
          }
          if (enumWithUint16RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = enumWithUint16RO.limit();
          break;
        }
        case INDEX_ENUM_WITH_UINT32: {
          if ((bitmask & MASK_ENUM_WITH_UINT32) != 0) {
            if (enumWithUint32RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = enumWithUint32RO.limit();
          }
          break;
        }
        case INDEX_ENUM_WITH_STRING: {
          if ((bitmask & MASK_ENUM_WITH_STRING) != 0) {
            if (enumWithStringRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = enumWithStringRO.limit();
          }
          break;
        }
      }
    }
    if (fieldLimit > limit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return offset() + buffer().getByte(offset() + LENGTH_OFFSET);
  }

  @Override
  public String toString() {
    final long bitmask = bitmask();
    Object enumWithInt8 = null;
    Object enumWithString = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_ENUM [bitmask={0}");
    format.append(", roll={1}");
    if (hasEnumWithInt8()) {
      format.append(", enumWithInt8={2}");
      enumWithInt8 = enumWithInt8();
    }
    format.append(", enumWithInt64={3}");
    format.append(", enumWithUint16={4}");
    format.append(", enumWithUint32={5}");
    if (hasEnumWithString()) {
      format.append(", enumWithString={6}");
      enumWithString = enumWithString();
    }
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), roll(), enumWithInt8, enumWithInt64(), enumWithUint16(), enumWithUint32(), enumWithString);
  }

  public static final class Builder extends Flyweight.Builder<ListWithEnumFW> {
    private final RollFW.Builder rollRW = new RollFW.Builder();

    private final EnumWithInt8FW.Builder enumWithInt8RW = new EnumWithInt8FW.Builder();

    private final EnumWithInt64FW.Builder enumWithInt64RW = new EnumWithInt64FW.Builder();

    private final EnumWithUint16FW.Builder enumWithUint16RW = new EnumWithUint16FW.Builder();

    private final EnumWithUint32FW.Builder enumWithUint32RW = new EnumWithUint32FW.Builder();

    private final EnumWithStringFW.Builder enumWithStringRW = new EnumWithStringFW.Builder();

    private long fieldsMask;

    public Builder() {
      super(new ListWithEnumFW());
    }

    public Builder roll(RollFW value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"roll\" cannot be set out of order";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ROLL;
      limit(newLimit);
      return this;
    }

    public Builder roll(Roll value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"roll\" cannot be set out of order";
      RollFW.Builder rollRW = this.rollRW.wrap(buffer(), limit(), maxLimit());
      rollRW.set(value);
      fieldsMask |= 1 << INDEX_ROLL;
      limit(rollRW.build().limit());
      return this;
    }

    public Builder enumWithInt8(EnumWithInt8FW value) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"enumWithInt8\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ENUM_WITH_INT8;
      limit(newLimit);
      return this;
    }

    public Builder enumWithInt8(EnumWithInt8 value) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"enumWithInt8\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      EnumWithInt8FW.Builder enumWithInt8RW = this.enumWithInt8RW.wrap(buffer(), limit(), maxLimit());
      enumWithInt8RW.set(value);
      fieldsMask |= 1 << INDEX_ENUM_WITH_INT8;
      limit(enumWithInt8RW.build().limit());
      return this;
    }

    public Builder enumWithInt64(EnumWithInt64FW value) {
      assert (fieldsMask & ~0x03) == 0 : "Field \"enumWithInt64\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ENUM_WITH_INT64;
      limit(newLimit);
      return this;
    }

    public Builder enumWithInt64(EnumWithInt64 value) {
      assert (fieldsMask & ~0x03) == 0 : "Field \"enumWithInt64\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      EnumWithInt64FW.Builder enumWithInt64RW = this.enumWithInt64RW.wrap(buffer(), limit(), maxLimit());
      enumWithInt64RW.set(value);
      fieldsMask |= 1 << INDEX_ENUM_WITH_INT64;
      limit(enumWithInt64RW.build().limit());
      return this;
    }

    public Builder enumWithUint16(EnumWithUint16FW value) {
      assert (fieldsMask & ~0x07) == 0 : "Field \"enumWithUint16\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ENUM_WITH_UINT16;
      limit(newLimit);
      return this;
    }

    public Builder enumWithUint16(EnumWithUint16 value) {
      assert (fieldsMask & ~0x07) == 0 : "Field \"enumWithUint16\" cannot be set out of order";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"roll\" is not set";
      EnumWithUint16FW.Builder enumWithUint16RW = this.enumWithUint16RW.wrap(buffer(), limit(), maxLimit());
      enumWithUint16RW.set(value);
      fieldsMask |= 1 << INDEX_ENUM_WITH_UINT16;
      limit(enumWithUint16RW.build().limit());
      return this;
    }

    public Builder enumWithUint32(EnumWithUint32FW value) {
      assert (fieldsMask & ~0x0F) == 0 : "Field \"enumWithUint32\" cannot be set out of order";
      assert (fieldsMask & 0x08) != 0 : "Prior required field \"enumWithUint16\" is not set";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ENUM_WITH_UINT32;
      limit(newLimit);
      return this;
    }

    public Builder enumWithUint32(EnumWithUint32 value) {
      assert (fieldsMask & ~0x0F) == 0 : "Field \"enumWithUint32\" cannot be set out of order";
      assert (fieldsMask & 0x08) != 0 : "Prior required field \"enumWithUint16\" is not set";
      EnumWithUint32FW.Builder enumWithUint32RW = this.enumWithUint32RW.wrap(buffer(), limit(), maxLimit());
      enumWithUint32RW.set(value);
      fieldsMask |= 1 << INDEX_ENUM_WITH_UINT32;
      limit(enumWithUint32RW.build().limit());
      return this;
    }

    public Builder enumWithString(EnumWithStringFW value) {
      assert (fieldsMask & ~0x1F) == 0 : "Field \"enumWithString\" cannot be set out of order";
      assert (fieldsMask & 0x08) != 0 : "Prior required field \"enumWithUint16\" is not set";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= MASK_ENUM_WITH_STRING;
      limit(newLimit);
      return this;
    }

    public Builder enumWithString(EnumWithString value) {
      assert (fieldsMask & ~0x1F) == 0 : "Field \"enumWithString\" cannot be set out of order";
      assert (fieldsMask & 0x08) != 0 : "Prior required field \"enumWithUint16\" is not set";
      EnumWithStringFW.Builder enumWithStringRW = this.enumWithStringRW.wrap(buffer(), limit(), maxLimit());
      enumWithStringRW.set(value, StandardCharsets.UTF_8);
      fieldsMask |= 1 << INDEX_ENUM_WITH_STRING;
      limit(enumWithStringRW.build().limit());
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      fieldsMask = 0;
      int newLimit = limit() + FIRST_FIELD_OFFSET;
      checkLimit(newLimit, maxLimit());
      limit(newLimit);
      return this;
    }

    @Override
    public ListWithEnumFW build() {
      assert (fieldsMask & 0x01) != 0 : "Required field \"roll\" is not set";
      assert (fieldsMask & 0x08) != 0 : "Required field \"enumWithUint16\" is not set";
      buffer().putByte(offset() + LENGTH_OFFSET, (byte) (limit() - offset()));
      buffer().putByte(offset() + FIELD_COUNT_OFFSET, (byte) (Long.bitCount(fieldsMask)));
      buffer().putLong(offset() + BIT_MASK_OFFSET, fieldsMask);
      return super.build();
    }
  }
}
