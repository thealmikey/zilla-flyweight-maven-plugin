// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ListFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.StringFW;
import java.text.MessageFormat;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithArrayFW extends ListFW {
  private static final int INDEX_FIELD1 = 0;

  private static final long MASK_FIELD1 = 1 << INDEX_FIELD1;

  private static final int INDEX_ARRAY_OF_STRING = 1;

  private static final long MASK_ARRAY_OF_STRING = 1 << INDEX_ARRAY_OF_STRING;

  private static final byte MISSING_FIELD_BYTE = VariantOfListFW.MISSING_FIELD_PLACEHOLDER;

  private static final int MISSING_FIELD_BYTE_SIZE = BitUtil.SIZE_OF_BYTE;

  private VariantEnumKindOfStringFW field1RO = new VariantEnumKindOfStringFW();

  private VariantOfArrayFW<VariantEnumKindOfStringFW> arrayOfStringRO = new VariantOfArrayFW<>(new VariantEnumKindOfStringFW());

  private VariantOfListFW variantOfListRO = new VariantOfListFW();

  private long bitmask;

  public StringFW field1() {
    assert (bitmask & MASK_FIELD1) != 0L : "Field \"field1\" is not set";
    return field1RO.get();
  }

  public boolean hasField1() {
    return (bitmask & MASK_FIELD1) != 0L;
  }

  public ArrayFW<VariantEnumKindOfStringFW> arrayOfString() {
    assert (bitmask & MASK_ARRAY_OF_STRING) != 0L : "Field \"arrayOfString\" is not set";
    return arrayOfStringRO.get();
  }

  public boolean hasArrayOfString() {
    return (bitmask & MASK_ARRAY_OF_STRING) != 0L;
  }

  @Override
  public int length() {
    return variantOfListRO.get().length();
  }

  @Override
  public int fieldCount() {
    return variantOfListRO.get().fieldCount();
  }

  @Override
  public DirectBuffer fields() {
    return variantOfListRO.get().fields();
  }

  @Override
  public ListWithArrayFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    variantOfListRO.wrap(buffer, offset, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final int fieldCount = fieldCount();
    bitmask = 0;
    DirectBuffer fieldsBuffer = fields();
    int fieldLimit = 0;
    for (int field = INDEX_FIELD1; field < fieldCount; field++) {
      checkLimit(fieldLimit + BitUtil.SIZE_OF_BYTE, limit);
      switch (field) {
        case INDEX_FIELD1: {
          field1RO.wrap(fieldsBuffer, fieldLimit, maxLimit);
          fieldLimit = field1RO.limit();
          bitmask |= 1 << INDEX_FIELD1;
          break;
        }
        case INDEX_ARRAY_OF_STRING: {
          if (fieldsBuffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            arrayOfStringRO.wrap(fieldsBuffer, fieldLimit, maxLimit);
            fieldLimit = arrayOfStringRO.limit();
            bitmask |= 1 << INDEX_ARRAY_OF_STRING;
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
  public ListWithArrayFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    if (variantOfListRO.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    final int limit = limit();
    if (limit > maxLimit) {
      return null;
    }
    final int fieldCount = fieldCount();
    bitmask = 0;
    DirectBuffer fieldsBuffer = fields();
    int fieldLimit = 0;
    for (int field = INDEX_FIELD1; field < fieldCount; field++) {
      if (fieldLimit + BitUtil.SIZE_OF_BYTE > limit) {
        return null;
      }
      switch (field) {
        case INDEX_FIELD1: {
          if (field1RO.tryWrap(fieldsBuffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = field1RO.limit();
          bitmask |= 1 << INDEX_FIELD1;
          break;
        }
        case INDEX_ARRAY_OF_STRING: {
          if (fieldsBuffer.getByte(fieldLimit) != MISSING_FIELD_BYTE) {
            if (arrayOfStringRO.tryWrap(fieldsBuffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = arrayOfStringRO.limit();
            bitmask |= 1 << INDEX_ARRAY_OF_STRING;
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
    return variantOfListRO.limit();
  }

  @Override
  public String toString() {
    Object arrayOfString = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_ARRAY [bitmask={0}");
    format.append(", field1={1}");
    if (hasArrayOfString()) {
      format.append(", arrayOfString={2}");
      arrayOfString = arrayOfString();
    }
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), field1(), arrayOfString);
  }

  public static final class Builder extends ListFW.Builder<ListWithArrayFW> {
    private final VariantEnumKindOfStringFW.Builder field1RW = new VariantEnumKindOfStringFW.Builder();

    private final VariantOfArrayFW.Builder<VariantEnumKindOfStringFW.Builder, VariantEnumKindOfStringFW> arrayOfStringRW = new VariantOfArrayFW.Builder<>(new VariantEnumKindOfStringFW.Builder(), new VariantEnumKindOfStringFW());

    private int lastFieldSet = -1;

    private final VariantOfListFW.Builder variantOfListRW = new VariantOfListFW.Builder();

    public Builder() {
      super(new ListWithArrayFW());
    }

    public Builder field1(StringFW value) {
      assert lastFieldSet < INDEX_FIELD1 : "Field \"field1\" cannot be set out of order";
      variantOfListRW.field((b, o, m) -> field1RW.wrap(b, o, m).set(value).build().sizeof());
      lastFieldSet = INDEX_FIELD1;
      return this;
    }

    public Builder arrayOfString(ArrayFW<VariantEnumKindOfStringFW> value) {
      assert lastFieldSet < INDEX_ARRAY_OF_STRING : "Field \"arrayOfString\" cannot be set out of order";
      assert lastFieldSet == INDEX_FIELD1 : "Prior required field \"field1\" is not set";
      variantOfListRW.field((b, o, m) ->
          arrayOfStringRW.wrap(b, o, m)
              .items(value.items(), 0, value.items().capacity(), value.fieldCount(), value.maxLength())
              .build()
              .sizeof());;
      lastFieldSet = INDEX_ARRAY_OF_STRING;
      return this;
    }

    private static int missingField(MutableDirectBuffer buffer, int offset, int maxLimit) {
      buffer.putByte(offset, MISSING_FIELD_BYTE);
      return MISSING_FIELD_BYTE_SIZE;
    }

    @Override
    public Builder field(Flyweight.Builder.Visitor visitor) {
      variantOfListRW.field(visitor);
      lastFieldSet = INDEX_ARRAY_OF_STRING;
      return this;
    }

    @Override
    public Builder fields(int fieldCount, Flyweight.Builder.Visitor visitor) {
      variantOfListRW.fields(fieldCount, visitor);
      lastFieldSet = INDEX_ARRAY_OF_STRING;
      return this;
    }

    @Override
    public Builder fields(int fieldCount, DirectBuffer buffer, int index, int length) {
      variantOfListRW.fields(fieldCount, buffer, index, length);
      lastFieldSet = INDEX_ARRAY_OF_STRING;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      variantOfListRW.wrap(buffer, offset, maxLimit);
      return this;
    }

    @Override
    public ListWithArrayFW build() {
      assert lastFieldSet >= INDEX_FIELD1 : "Required field \"field1\" is not set";
      limit(variantOfListRW.build().limit());
      return super.build();
    }
  }
}
