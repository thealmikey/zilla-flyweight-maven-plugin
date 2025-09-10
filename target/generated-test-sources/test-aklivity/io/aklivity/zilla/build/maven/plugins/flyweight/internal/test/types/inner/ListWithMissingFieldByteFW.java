// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.StringFW;
import java.text.MessageFormat;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithMissingFieldByteFW extends Flyweight {
  private static final int INDEX_VARIANT_OF_STRING1 = 0;

  private static final long MASK_VARIANT_OF_STRING1 = 1 << INDEX_VARIANT_OF_STRING1;

  private static final int INDEX_VARIANT_OF_STRING2 = 1;

  private static final long MASK_VARIANT_OF_STRING2 = 1 << INDEX_VARIANT_OF_STRING2;

  private static final int INDEX_VARIANT_OF_UINT = 2;

  private static final long MASK_VARIANT_OF_UINT = 1 << INDEX_VARIANT_OF_UINT;

  public static final long DEFAULT_VALUE_VARIANT_OF_UINT = 4000000000L;

  private static final int INDEX_VARIANT_OF_INT = 3;

  private static final long MASK_VARIANT_OF_INT = 1 << INDEX_VARIANT_OF_INT;

  private static final int LENGTH_SIZE = BitUtil.SIZE_OF_INT;

  private static final int FIELD_COUNT_SIZE = BitUtil.SIZE_OF_INT;

  private static final int LENGTH_OFFSET = 0;

  private static final int FIELD_COUNT_OFFSET = LENGTH_OFFSET + LENGTH_SIZE;

  private static final int FIRST_FIELD_OFFSET = FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;

  private static final byte MISSING_FIELD_BYTE = 64;

  private static final int MISSING_FIELD_BYTE_SIZE = BitUtil.SIZE_OF_BYTE;

  private VariantEnumKindOfStringFW variantOfString1RO = new VariantEnumKindOfStringFW();

  private VariantEnumKindOfStringFW variantOfString2RO = new VariantEnumKindOfStringFW();

  private VariantEnumKindOfUint32FW variantOfUintRO = new VariantEnumKindOfUint32FW();

  private VariantEnumKindWithInt32FW variantOfIntRO = new VariantEnumKindWithInt32FW();

  private long bitmask;

  public StringFW variantOfString1() {
    assert (bitmask & MASK_VARIANT_OF_STRING1) != 0L : "Field \"variantOfString1\" is not set";
    return variantOfString1RO.get();
  }

  public boolean hasVariantOfString1() {
    return (bitmask & MASK_VARIANT_OF_STRING1) != 0L;
  }

  public StringFW variantOfString2() {
    assert (bitmask & MASK_VARIANT_OF_STRING2) != 0L : "Field \"variantOfString2\" is not set";
    return variantOfString2RO.get();
  }

  public boolean hasVariantOfString2() {
    return (bitmask & MASK_VARIANT_OF_STRING2) != 0L;
  }

  public long variantOfUint() {
    return (bitmask & MASK_VARIANT_OF_UINT) != 0L ? variantOfUintRO.get() : DEFAULT_VALUE_VARIANT_OF_UINT;
  }

  public boolean hasVariantOfUint() {
    return (bitmask & MASK_VARIANT_OF_UINT) != 0L;
  }

  public int variantOfInt() {
    assert (bitmask & MASK_VARIANT_OF_INT) != 0L : "Field \"variantOfInt\" is not set";
    return variantOfIntRO.get();
  }

  public boolean hasVariantOfInt() {
    return (bitmask & MASK_VARIANT_OF_INT) != 0L;
  }

  public int fieldCount() {
    return buffer().getInt(offset() + FIELD_COUNT_OFFSET);
  }

  @Override
  public ListWithMissingFieldByteFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(offset + LENGTH_OFFSET + LENGTH_SIZE, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final int fieldCount = fieldCount();
    bitmask = 0;
    int fieldLimit = offset + FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;
    for (int field = INDEX_VARIANT_OF_STRING1; field < fieldCount; field++) {
      checkLimit(fieldLimit + BitUtil.SIZE_OF_BYTE, limit);
      switch (field) {
        case INDEX_VARIANT_OF_STRING1: {
          variantOfString1RO.wrap(buffer, fieldLimit, maxLimit);
          fieldLimit = variantOfString1RO.limit();
          bitmask |= 1 << INDEX_VARIANT_OF_STRING1;
          break;
        }
        case INDEX_VARIANT_OF_STRING2: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            variantOfString2RO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = variantOfString2RO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_STRING2;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
          }
          break;
        }
        case INDEX_VARIANT_OF_UINT: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            variantOfUintRO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = variantOfUintRO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_UINT;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
          }
          break;
        }
        case INDEX_VARIANT_OF_INT: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            variantOfIntRO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = variantOfIntRO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_INT;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
          }
          break;
        }
      }
    }
    checkLimit(fieldLimit, limit);
    return this;
  }

  @Override
  public ListWithMissingFieldByteFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    final int fieldCount = fieldCount();
    bitmask = 0;
    int fieldLimit = offset + FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;
    for (int field = INDEX_VARIANT_OF_STRING1; field < fieldCount; field++) {
      if (fieldLimit + BitUtil.SIZE_OF_BYTE > limit) {
        return null;
      }
      switch (field) {
        case INDEX_VARIANT_OF_STRING1: {
          if (variantOfString1RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = variantOfString1RO.limit();
          bitmask |= 1 << INDEX_VARIANT_OF_STRING1;
          break;
        }
        case INDEX_VARIANT_OF_STRING2: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            if (variantOfString2RO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = variantOfString2RO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_STRING2;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
          }
          break;
        }
        case INDEX_VARIANT_OF_UINT: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            if (variantOfUintRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = variantOfUintRO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_UINT;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
          }
          break;
        }
        case INDEX_VARIANT_OF_INT: {
          if (buffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            if (variantOfIntRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = variantOfIntRO.limit();
            bitmask |= 1 << INDEX_VARIANT_OF_INT;
          }
          else {
            fieldLimit += MISSING_FIELD_BYTE_SIZE;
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
    Object variantOfString2 = null;
    Object variantOfInt = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_MISSING_FIELD_BYTE [bitmask={0}");
    format.append(", variantOfString1={1}");
    if (hasVariantOfString2()) {
      format.append(", variantOfString2={2}");
      variantOfString2 = variantOfString2();
    }
    format.append(", variantOfUint={3}");
    if (hasVariantOfInt()) {
      format.append(", variantOfInt={4}");
      variantOfInt = variantOfInt();
    }
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), variantOfString1(), variantOfString2, variantOfUint(), variantOfInt);
  }

  public static final class Builder extends Flyweight.Builder<ListWithMissingFieldByteFW> {
    private final VariantEnumKindOfStringFW.Builder variantOfString1RW = new VariantEnumKindOfStringFW.Builder();

    private final VariantEnumKindOfStringFW.Builder variantOfString2RW = new VariantEnumKindOfStringFW.Builder();

    private final VariantEnumKindOfUint32FW.Builder variantOfUintRW = new VariantEnumKindOfUint32FW.Builder();

    private final VariantEnumKindWithInt32FW.Builder variantOfIntRW = new VariantEnumKindWithInt32FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new ListWithMissingFieldByteFW());
    }

    private VariantEnumKindOfStringFW.Builder variantOfString1() {
      assert lastFieldSet < INDEX_VARIANT_OF_STRING1 : "Field \"variantOfString1\" cannot be set out of order";
      return variantOfString1RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder variantOfString1(StringFW value) {
      VariantEnumKindOfStringFW.Builder variantOfString1RW = variantOfString1();
      variantOfString1RW.set(value);
      lastFieldSet = INDEX_VARIANT_OF_STRING1;
      limit(variantOfString1RW.build().limit());
      return this;
    }

    private VariantEnumKindOfStringFW.Builder variantOfString2() {
      assert lastFieldSet < INDEX_VARIANT_OF_STRING2 : "Field \"variantOfString2\" cannot be set out of order";
      assert lastFieldSet == INDEX_VARIANT_OF_STRING1 : "Prior required field \"variantOfString1\" is not set";
      return variantOfString2RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder variantOfString2(StringFW value) {
      VariantEnumKindOfStringFW.Builder variantOfString2RW = variantOfString2();
      variantOfString2RW.set(value);
      lastFieldSet = INDEX_VARIANT_OF_STRING2;
      limit(variantOfString2RW.build().limit());
      return this;
    }

    private VariantEnumKindOfUint32FW.Builder variantOfUint() {
      assert lastFieldSet < INDEX_VARIANT_OF_UINT : "Field \"variantOfUint\" cannot be set out of order";
      if (lastFieldSet < INDEX_VARIANT_OF_STRING2) {
        defaultVariantOfString2();
      }
      return variantOfUintRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder variantOfUint(long value) {
      VariantEnumKindOfUint32FW.Builder variantOfUintRW = variantOfUint();
      variantOfUintRW.set(value);
      lastFieldSet = INDEX_VARIANT_OF_UINT;
      limit(variantOfUintRW.build().limit());
      return this;
    }

    private VariantEnumKindWithInt32FW.Builder variantOfInt() {
      assert lastFieldSet < INDEX_VARIANT_OF_INT : "Field \"variantOfInt\" cannot be set out of order";
      if (lastFieldSet < INDEX_VARIANT_OF_UINT) {
        defaultVariantOfUint();
      }
      return variantOfIntRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder variantOfInt(int value) {
      VariantEnumKindWithInt32FW.Builder variantOfIntRW = variantOfInt();
      variantOfIntRW.set(value);
      lastFieldSet = INDEX_VARIANT_OF_INT;
      limit(variantOfIntRW.build().limit());
      return this;
    }

    private Builder defaultVariantOfString2() {
      assert lastFieldSet == INDEX_VARIANT_OF_STRING1 : "Prior required field \"variantOfString1\" is not set";;
      int newLimit = limit() + BitUtil.SIZE_OF_BYTE;
      checkLimit(limit(), newLimit);
      buffer().putByte(limit(), MISSING_FIELD_BYTE);
      lastFieldSet = INDEX_VARIANT_OF_STRING2;
      limit(newLimit);
      return this;
    }

    private Builder defaultVariantOfUint() {
      if (lastFieldSet < INDEX_VARIANT_OF_STRING2) {
        defaultVariantOfString2();
      }
      int newLimit = limit() + BitUtil.SIZE_OF_BYTE;
      checkLimit(limit(), newLimit);
      buffer().putByte(limit(), MISSING_FIELD_BYTE);
      lastFieldSet = INDEX_VARIANT_OF_UINT;
      limit(newLimit);
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      int newLimit = limit() + FIRST_FIELD_OFFSET;
      checkLimit(newLimit, maxLimit());
      limit(newLimit);
      return this;
    }

    @Override
    public ListWithMissingFieldByteFW build() {
      assert lastFieldSet >= INDEX_VARIANT_OF_STRING1 : "Required field \"variantOfString1\" is not set";
      buffer().putInt(offset() + LENGTH_OFFSET, limit() - offset());
      buffer().putInt(offset() + FIELD_COUNT_OFFSET, lastFieldSet + 1);
      return super.build();
    }
  }
}
