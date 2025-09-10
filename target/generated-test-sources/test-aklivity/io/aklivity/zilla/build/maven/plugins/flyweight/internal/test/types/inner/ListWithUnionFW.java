// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import java.text.MessageFormat;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithUnionFW extends Flyweight {
  private static final int INDEX_UNION_OCTETS = 0;

  private static final long MASK_UNION_OCTETS = 1 << INDEX_UNION_OCTETS;

  private static final int INDEX_FIELD1 = 1;

  private static final long MASK_FIELD1 = 1 << INDEX_FIELD1;

  public static final int DEFAULT_VALUE_FIELD1 = 1;

  private static final int LENGTH_SIZE = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_COUNT_SIZE = BitUtil.SIZE_OF_BYTE;

  private static final int BIT_MASK_SIZE = BitUtil.SIZE_OF_LONG;

  private static final int FIELD_SIZE_FIELD1 = BitUtil.SIZE_OF_BYTE;

  private static final int LENGTH_OFFSET = 0;

  private static final int FIELD_COUNT_OFFSET = LENGTH_OFFSET + LENGTH_SIZE;

  private static final int BIT_MASK_OFFSET = FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;

  private static final int FIRST_FIELD_OFFSET = BIT_MASK_OFFSET + BIT_MASK_SIZE;

  private UnionOctetsFW unionOctetsRO = new UnionOctetsFW();

  private final int[] optionalOffsets = new int[INDEX_FIELD1 + 1];

  private long bitmask;

  public UnionOctetsFW unionOctets() {
    assert (bitmask() & MASK_UNION_OCTETS) != 0L : "Field \"unionOctets\" is not set";
    return unionOctetsRO;
  }

  public boolean hasUnionOctets() {
    return (bitmask() & MASK_UNION_OCTETS) != 0L;
  }

  public int field1() {
    return (bitmask() & (1 << INDEX_FIELD1)) == 0 ? DEFAULT_VALUE_FIELD1 : (int)(buffer().getByte(optionalOffsets[INDEX_FIELD1]) & 0xFF);
  }

  public boolean hasField1() {
    return (bitmask() & MASK_FIELD1) != 0L;
  }

  public int fieldCount() {
    return buffer().getByte(offset() + FIELD_COUNT_OFFSET);
  }

  private long bitmask() {
    return buffer().getLong(offset() + BIT_MASK_OFFSET);
  }

  @Override
  public ListWithUnionFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(offset + LENGTH_OFFSET + LENGTH_SIZE, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final long bitmask = bitmask();
    int fieldLimit = offset + BIT_MASK_OFFSET + BIT_MASK_SIZE;
    for (int field = INDEX_UNION_OCTETS; field < INDEX_FIELD1 + 1; field++) {
      switch (field) {
        case INDEX_UNION_OCTETS: {
          if ((bitmask & MASK_UNION_OCTETS) != 0) {
            unionOctetsRO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = unionOctetsRO.limit();
          }
          break;
        }
        case INDEX_FIELD1: {
          if ((bitmask & MASK_FIELD1) != 0) {
            optionalOffsets[INDEX_FIELD1] = fieldLimit;
            fieldLimit += FIELD_SIZE_FIELD1;
          }
          break;
        }
      }
    }
    checkLimit(fieldLimit, limit);
    return this;
  }

  @Override
  public ListWithUnionFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    for (int field = INDEX_UNION_OCTETS; field < INDEX_FIELD1 + 1; field++) {
      switch (field) {
        case INDEX_UNION_OCTETS: {
          if ((bitmask & MASK_UNION_OCTETS) != 0) {
            if (unionOctetsRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = unionOctetsRO.limit();
          }
          break;
        }
        case INDEX_FIELD1: {
          if ((bitmask & MASK_FIELD1) != 0) {
            optionalOffsets[INDEX_FIELD1] = fieldLimit;
            fieldLimit += FIELD_SIZE_FIELD1;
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
    Object unionOctets = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_UNION [bitmask={0}");
    if (hasUnionOctets()) {
      format.append(", unionOctets={1}");
      unionOctets = unionOctets();
    }
    format.append(", field1={2}");
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), unionOctets, field1());
  }

  public static final class Builder extends Flyweight.Builder<ListWithUnionFW> {
    private final UnionOctetsFW.Builder unionOctetsRW = new UnionOctetsFW.Builder();

    private long fieldsMask;

    public Builder() {
      super(new ListWithUnionFW());
    }

    public Builder unionOctets(UnionOctetsFW value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"unionOctets\" cannot be set out of order";
      int newLimit = limit() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), value.buffer(), value.offset(), value.sizeof());
      fieldsMask |= 1 << INDEX_UNION_OCTETS;
      limit(newLimit);
      return this;
    }

    public Builder unionOctets(Consumer<UnionOctetsFW.Builder> mutator) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"unionOctets\" cannot be set out of order";
      UnionOctetsFW.Builder unionOctetsRW = this.unionOctetsRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(unionOctetsRW);
      fieldsMask |= 1 << INDEX_UNION_OCTETS;
      limit(unionOctetsRW.build().limit());
      fieldsMask |= MASK_UNION_OCTETS;
      return this;
    }

    public Builder field1(int value) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"field1\" cannot be set out of order";
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"field1\"", value));
      }
      assert (value & 0xFFFF_FFFF_FFFF_FF00L) == 0L : "Value out of range for field \"field1\"";
      int newLimit = limit() + FIELD_SIZE_FIELD1;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      fieldsMask |= 1 << INDEX_FIELD1;
      limit(newLimit);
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
    public ListWithUnionFW build() {
      buffer().putByte(offset() + LENGTH_OFFSET, (byte) (limit() - offset()));
      buffer().putByte(offset() + FIELD_COUNT_OFFSET, (byte) (Long.bitCount(fieldsMask)));
      buffer().putLong(offset() + BIT_MASK_OFFSET, fieldsMask);
      return super.build();
    }
  }
}
