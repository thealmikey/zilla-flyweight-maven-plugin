// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithPhysicalAndLogicalLengthFW extends Flyweight {
  private static final int INDEX_FIELD0 = 0;

  private static final long MASK_FIELD0 = 1 << INDEX_FIELD0;

  private static final int INDEX_FIELD1 = 1;

  private static final long MASK_FIELD1 = 1 << INDEX_FIELD1;

  private static final int INDEX_FIELD2 = 2;

  private static final long MASK_FIELD2 = 1 << INDEX_FIELD2;

  private static final int LENGTH_SIZE = BitUtil.SIZE_OF_INT;

  private static final int FIELD_COUNT_SIZE = BitUtil.SIZE_OF_INT;

  private static final int BIT_MASK_SIZE = BitUtil.SIZE_OF_LONG;

  private static final int FIELD_SIZE_FIELD1 = BitUtil.SIZE_OF_INT;

  private static final int LENGTH_OFFSET = 0;

  private static final int FIELD_COUNT_OFFSET = LENGTH_OFFSET + LENGTH_SIZE;

  private static final int BIT_MASK_OFFSET = FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;

  private static final int FIRST_FIELD_OFFSET = BIT_MASK_OFFSET + BIT_MASK_SIZE;

  private String8FW field0RO = new String8FW();

  private String8FW field2RO = new String8FW();

  private final int[] optionalOffsets = new int[INDEX_FIELD2 + 1];

  private long bitmask;

  public String8FW field0() {
    assert (bitmask() & MASK_FIELD0) != 0L : "Field \"field0\" is not set";
    return field0RO;
  }

  public boolean hasField0() {
    return (bitmask() & MASK_FIELD0) != 0L;
  }

  public long field1() {
    assert (bitmask() & (1 << INDEX_FIELD1)) != 0 : "Field \"field1\" is not set";
    return (long)(buffer().getInt(optionalOffsets[INDEX_FIELD1]) & 0xFFFF_FFFFL);
  }

  public boolean hasField1() {
    return (bitmask() & MASK_FIELD1) != 0L;
  }

  public String8FW field2() {
    assert (bitmask() & MASK_FIELD2) != 0L : "Field \"field2\" is not set";
    return field2RO;
  }

  public boolean hasField2() {
    return (bitmask() & MASK_FIELD2) != 0L;
  }

  public int fieldCount() {
    return buffer().getInt(offset() + FIELD_COUNT_OFFSET);
  }

  private long bitmask() {
    return buffer().getLong(offset() + BIT_MASK_OFFSET);
  }

  @Override
  public ListWithPhysicalAndLogicalLengthFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(offset + LENGTH_OFFSET + LENGTH_SIZE, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final long bitmask = bitmask();
    int fieldLimit = offset + BIT_MASK_OFFSET + BIT_MASK_SIZE;
    for (int field = INDEX_FIELD0; field < INDEX_FIELD2 + 1; field++) {
      switch (field) {
        case INDEX_FIELD0: {
          if ((bitmask & MASK_FIELD0) == 0) {
            throw new IllegalArgumentException("Field \"field0\" is required but not set");
          }
          field0RO.wrap(buffer, fieldLimit, maxLimit);
          fieldLimit = field0RO.limit();
          break;
        }
        case INDEX_FIELD1: {
          if ((bitmask & MASK_FIELD1) != 0) {
            optionalOffsets[INDEX_FIELD1] = fieldLimit;
            fieldLimit += FIELD_SIZE_FIELD1;
          }
          break;
        }
        case INDEX_FIELD2: {
          if ((bitmask & MASK_FIELD2) != 0) {
            field2RO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = field2RO.limit();
          }
          break;
        }
      }
    }
    checkLimit(fieldLimit, limit);
    return this;
  }

  @Override
  public ListWithPhysicalAndLogicalLengthFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    for (int field = INDEX_FIELD0; field < INDEX_FIELD2 + 1; field++) {
      switch (field) {
        case INDEX_FIELD0: {
          if ((bitmask & MASK_FIELD0) == 0) {
            return null;
          }
          if (field0RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = field0RO.limit();
          break;
        }
        case INDEX_FIELD1: {
          if ((bitmask & MASK_FIELD1) != 0) {
            optionalOffsets[INDEX_FIELD1] = fieldLimit;
            fieldLimit += FIELD_SIZE_FIELD1;
          }
          break;
        }
        case INDEX_FIELD2: {
          if ((bitmask & MASK_FIELD2) != 0) {
            if (field2RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = field2RO.limit();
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
    return offset() + buffer().getInt(offset() + LENGTH_OFFSET);
  }

  @Override
  public String toString() {
    final long bitmask = bitmask();
    Object field1 = null;
    Object field2 = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_PHYSICAL_AND_LOGICAL_LENGTH [bitmask={0}");
    format.append(", field0={1}");
    if (hasField1()) {
      format.append(", field1={2}");
      field1 = field1();
    }
    if (hasField2()) {
      format.append(", field2={3}");
      field2 = field2();
    }
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), field0(), field1, field2);
  }

  public static final class Builder extends Flyweight.Builder<ListWithPhysicalAndLogicalLengthFW> {
    private final String8FW.Builder field0RW = new String8FW.Builder();

    private final String8FW.Builder field2RW = new String8FW.Builder();

    private long fieldsMask;

    public Builder() {
      super(new ListWithPhysicalAndLogicalLengthFW());
    }

    private String8FW.Builder field0() {
      return field0RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field0(String value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"field0\" is already set or subsequent fields are already set";
      String8FW.Builder field0RW = field0();
      field0RW.set(value, StandardCharsets.UTF_8);
      fieldsMask |= 1 << INDEX_FIELD0;
      limit(field0RW.build().limit());
      return this;
    }

    public Builder field0(String8FW value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"field0\" is already set or subsequent fields are already set";
      String8FW.Builder field0RW = field0();
      field0RW.set(value);
      fieldsMask |= 1 << INDEX_FIELD0;
      limit(field0RW.build().limit());
      return this;
    }

    public Builder field0(DirectBuffer buffer, int offset, int length) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"field0\" is already set or subsequent fields are already set";
      String8FW.Builder field0RW = field0();
      field0RW.set(buffer, offset, length);
      fieldsMask |= 1 << INDEX_FIELD0;
      limit(field0RW.build().limit());
      return this;
    }

    public Builder field1(long value) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"field1\" cannot be set out of order";
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"field1\"", value));
      }
      assert (value & 0xFFFF_FFFF_0000_0000L) == 0L : "Value out of range for field \"field1\"";
      int newLimit = limit() + FIELD_SIZE_FIELD1;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), (int)(value & 0xFFFF_FFFFL));
      fieldsMask |= 1 << INDEX_FIELD1;
      limit(newLimit);
      return this;
    }

    private String8FW.Builder field2() {
      return field2RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder field2(String value) {
      assert (fieldsMask & ~0x03) == 0 : "Field \"field2\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"field0\" is not set";
      String8FW.Builder field2RW = field2();
      field2RW.set(value, StandardCharsets.UTF_8);
      fieldsMask |= 1 << INDEX_FIELD2;
      limit(field2RW.build().limit());
      return this;
    }

    public Builder field2(String8FW value) {
      assert (fieldsMask & ~0x03) == 0 : "Field \"field2\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"field0\" is not set";
      String8FW.Builder field2RW = field2();
      field2RW.set(value);
      fieldsMask |= 1 << INDEX_FIELD2;
      limit(field2RW.build().limit());
      return this;
    }

    public Builder field2(DirectBuffer buffer, int offset, int length) {
      assert (fieldsMask & ~0x03) == 0 : "Field \"field2\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"field0\" is not set";
      String8FW.Builder field2RW = field2();
      field2RW.set(buffer, offset, length);
      fieldsMask |= 1 << INDEX_FIELD2;
      limit(field2RW.build().limit());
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
    public ListWithPhysicalAndLogicalLengthFW build() {
      assert (fieldsMask & 0x01) != 0 : "Required field \"field0\" is not set";
      buffer().putInt(offset() + LENGTH_OFFSET, limit() - offset());
      buffer().putInt(offset() + FIELD_COUNT_OFFSET, Long.bitCount(fieldsMask));
      buffer().putLong(offset() + BIT_MASK_OFFSET, fieldsMask);
      return super.build();
    }
  }
}
