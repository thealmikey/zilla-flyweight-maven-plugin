// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Array32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ListWithArrayOfStructFW extends Flyweight {
  private static final int INDEX_REQUIRED_FIELD = 0;

  private static final long MASK_REQUIRED_FIELD = 1 << INDEX_REQUIRED_FIELD;

  private static final int INDEX_ARRAY_FIELD = 1;

  private static final long MASK_ARRAY_FIELD = 1 << INDEX_ARRAY_FIELD;

  private static final int LENGTH_SIZE = BitUtil.SIZE_OF_INT;

  private static final int FIELD_COUNT_SIZE = BitUtil.SIZE_OF_INT;

  private static final int BIT_MASK_SIZE = BitUtil.SIZE_OF_LONG;

  private static final int LENGTH_OFFSET = 0;

  private static final int FIELD_COUNT_OFFSET = LENGTH_OFFSET + LENGTH_SIZE;

  private static final int BIT_MASK_OFFSET = FIELD_COUNT_OFFSET + FIELD_COUNT_SIZE;

  private static final int FIRST_FIELD_OFFSET = BIT_MASK_OFFSET + BIT_MASK_SIZE;

  private String8FW requiredFieldRO = new String8FW();

  private Array32FW<FlatParentFW> arrayFieldRO = new Array32FW<FlatParentFW>(new FlatParentFW());

  private final int[] optionalOffsets = new int[INDEX_ARRAY_FIELD + 1];

  private long bitmask;

  public String8FW requiredField() {
    assert (bitmask() & MASK_REQUIRED_FIELD) != 0L : "Field \"requiredField\" is not set";
    return requiredFieldRO;
  }

  public boolean hasRequiredField() {
    return (bitmask() & MASK_REQUIRED_FIELD) != 0L;
  }

  public Array32FW<FlatParentFW> arrayField() {
    assert (bitmask() & MASK_ARRAY_FIELD) != 0L : "Field \"arrayField\" is not set";
    return arrayFieldRO;
  }

  public boolean hasArrayField() {
    return (bitmask() & MASK_ARRAY_FIELD) != 0L;
  }

  public int fieldCount() {
    return buffer().getInt(offset() + FIELD_COUNT_OFFSET);
  }

  private long bitmask() {
    return buffer().getLong(offset() + BIT_MASK_OFFSET);
  }

  @Override
  public ListWithArrayOfStructFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(offset + LENGTH_OFFSET + LENGTH_SIZE, maxLimit);
    final int limit = limit();
    checkLimit(limit, maxLimit);
    final long bitmask = bitmask();
    int fieldLimit = offset + BIT_MASK_OFFSET + BIT_MASK_SIZE;
    for (int field = INDEX_REQUIRED_FIELD; field < INDEX_ARRAY_FIELD + 1; field++) {
      switch (field) {
        case INDEX_REQUIRED_FIELD: {
          if ((bitmask & MASK_REQUIRED_FIELD) == 0) {
            throw new IllegalArgumentException("Field \"requiredField\" is required but not set");
          }
          requiredFieldRO.wrap(buffer, fieldLimit, maxLimit);
          fieldLimit = requiredFieldRO.limit();
          break;
        }
        case INDEX_ARRAY_FIELD: {
          if ((bitmask & MASK_ARRAY_FIELD) != 0) {
            arrayFieldRO.wrap(buffer, fieldLimit, maxLimit);
            fieldLimit = arrayFieldRO.limit();
          }
          break;
        }
      }
    }
    checkLimit(fieldLimit, limit);
    return this;
  }

  @Override
  public ListWithArrayOfStructFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    for (int field = INDEX_REQUIRED_FIELD; field < INDEX_ARRAY_FIELD + 1; field++) {
      switch (field) {
        case INDEX_REQUIRED_FIELD: {
          if ((bitmask & MASK_REQUIRED_FIELD) == 0) {
            return null;
          }
          if (requiredFieldRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
            return null;
          }
          fieldLimit = requiredFieldRO.limit();
          break;
        }
        case INDEX_ARRAY_FIELD: {
          if ((bitmask & MASK_ARRAY_FIELD) != 0) {
            if (arrayFieldRO.tryWrap(buffer, fieldLimit, maxLimit) == null) {
              return null;
            }
            fieldLimit = arrayFieldRO.limit();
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
    Object arrayField = null;
    StringBuilder format = new StringBuilder();
    format.append("LIST_WITH_ARRAY_OF_STRUCT [bitmask={0}");
    format.append(", requiredField={1}");
    if (hasArrayField()) {
      format.append(", arrayField={2}");
      arrayField = arrayField();
    }
    format.append("]");
    return MessageFormat.format(format.toString(), String.format("0x%16X", bitmask), requiredField(), arrayField);
  }

  public static final class Builder extends Flyweight.Builder<ListWithArrayOfStructFW> {
    private final String8FW.Builder requiredFieldRW = new String8FW.Builder();

    private final Array32FW.Builder<FlatParentFW.Builder, FlatParentFW> arrayFieldRW = new Array32FW.Builder<FlatParentFW.Builder, FlatParentFW>(new FlatParentFW.Builder(), new FlatParentFW());

    private long fieldsMask;

    public Builder() {
      super(new ListWithArrayOfStructFW());
    }

    private String8FW.Builder requiredField() {
      return requiredFieldRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder requiredField(String value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"requiredField\" is already set or subsequent fields are already set";
      String8FW.Builder requiredFieldRW = requiredField();
      requiredFieldRW.set(value, StandardCharsets.UTF_8);
      fieldsMask |= 1 << INDEX_REQUIRED_FIELD;
      limit(requiredFieldRW.build().limit());
      return this;
    }

    public Builder requiredField(String8FW value) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"requiredField\" is already set or subsequent fields are already set";
      String8FW.Builder requiredFieldRW = requiredField();
      requiredFieldRW.set(value);
      fieldsMask |= 1 << INDEX_REQUIRED_FIELD;
      limit(requiredFieldRW.build().limit());
      return this;
    }

    public Builder requiredField(DirectBuffer buffer, int offset, int length) {
      assert (fieldsMask & ~0x00) == 0 : "Field \"requiredField\" is already set or subsequent fields are already set";
      String8FW.Builder requiredFieldRW = requiredField();
      requiredFieldRW.set(buffer, offset, length);
      fieldsMask |= 1 << INDEX_REQUIRED_FIELD;
      limit(requiredFieldRW.build().limit());
      return this;
    }

    public Builder arrayField(
        Consumer<Array32FW.Builder<FlatParentFW.Builder, FlatParentFW>> mutator) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"arrayField\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"requiredField\" is not set";
      Array32FW.Builder<FlatParentFW.Builder, FlatParentFW> arrayFieldRW = this.arrayFieldRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(arrayFieldRW);
      limit(arrayFieldRW.build().limit());
      fieldsMask |= 1 << INDEX_ARRAY_FIELD;
      return this;
    }

    public Builder arrayField(Array32FW<FlatParentFW> field) {
      assert (fieldsMask & ~0x01) == 0 : "Field \"arrayField\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"requiredField\" is not set";
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      fieldsMask |= 1 << INDEX_ARRAY_FIELD;
      return this;
    }

    public Builder arrayFieldItem(Consumer<FlatParentFW.Builder> mutator) {
      assert (fieldsMask & ~0x01) >= 0 : "Field \"arrayField\" is already set or subsequent fields are already set";
      assert (fieldsMask & 0x01) != 0 : "Prior required field \"requiredField\" is not set";
      if ((fieldsMask & ~0x01) == 0) {
        arrayFieldRW.wrap(buffer(), limit(), maxLimit());
      }
      arrayFieldRW.item(mutator);
      limit(arrayFieldRW.build().limit());
      fieldsMask |= 1 << INDEX_ARRAY_FIELD;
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
    public ListWithArrayOfStructFW build() {
      assert (fieldsMask & 0x01) != 0 : "Required field \"requiredField\" is not set";
      buffer().putInt(offset() + LENGTH_OFFSET, limit() - offset());
      buffer().putInt(offset() + FIELD_COUNT_OFFSET, Long.bitCount(fieldsMask));
      buffer().putLong(offset() + BIT_MASK_OFFSET, fieldsMask);
      return super.build();
    }
  }
}
