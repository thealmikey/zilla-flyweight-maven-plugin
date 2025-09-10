// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntUnaryOperator;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class ContiguousSizeFieldsFW extends Flyweight {
  public static final int FIELD_OFFSET_LENGTH1 = 0;

  private static final int FIELD_SIZE_LENGTH1 = 1;

  public static final int FIELD_OFFSET_LENGTH2 = FIELD_OFFSET_LENGTH1 + FIELD_SIZE_LENGTH1;

  private static final int FIELD_SIZE_LENGTH2 = 1;

  public static final int FIELD_OFFSET_ARRAY1 = FIELD_OFFSET_LENGTH2 + FIELD_SIZE_LENGTH2;

  private static final int FIELD_SIZE_ARRAY1 = 1;

  public static final int FIELD_OFFSET_ARRAY2 = 0;

  private static final int FIELD_SIZE_ARRAY2 = 1;

  public static final int FIELD_OFFSET_STRING1 = 0;

  public static final int FIELD_OFFSET_LENGTH3 = 0;

  private static final int FIELD_SIZE_LENGTH3 = 1;

  public static final int FIELD_OFFSET_LENGTH4 = FIELD_OFFSET_LENGTH3 + FIELD_SIZE_LENGTH3;

  private static final int FIELD_SIZE_LENGTH4 = 1;

  public static final int FIELD_OFFSET_ARRAY3 = FIELD_OFFSET_LENGTH4 + FIELD_SIZE_LENGTH4;

  private static final int FIELD_SIZE_ARRAY3 = 1;

  public static final int FIELD_OFFSET_ARRAY4 = 0;

  private static final int FIELD_SIZE_ARRAY4 = 1;

  private int limitArray1;

  private IntPrimitiveIterator iteratorArray1;

  private int limitArray2;

  private IntPrimitiveIterator iteratorArray2;

  private final String8FW string1RO = new String8FW();

  private int limitArray3;

  private IntPrimitiveIterator iteratorArray3;

  private int limitArray4;

  private IntPrimitiveIterator iteratorArray4;

  public byte length1() {
    return buffer().getByte(offset() + FIELD_OFFSET_LENGTH1);
  }

  public byte length2() {
    return buffer().getByte(offset() + FIELD_OFFSET_LENGTH2);
  }

  public PrimitiveIterator.OfInt array1() {
    if (iteratorArray1 != null) {
      iteratorArray1.index = 0;
    }
    return iteratorArray1;
  }

  public PrimitiveIterator.OfInt array2() {
    if (iteratorArray2 != null) {
      iteratorArray2.index = 0;
    }
    return iteratorArray2;
  }

  public String8FW string1() {
    return string1RO;
  }

  public byte length3() {
    return buffer().getByte(string1RO.limit() + FIELD_OFFSET_LENGTH3);
  }

  public byte length4() {
    return buffer().getByte(string1RO.limit() + FIELD_OFFSET_LENGTH4);
  }

  public PrimitiveIterator.OfInt array3() {
    if (iteratorArray3 != null) {
      iteratorArray3.index = 0;
    }
    return iteratorArray3;
  }

  public PrimitiveIterator.OfInt array4() {
    if (iteratorArray4 != null) {
      iteratorArray4.index = 0;
    }
    return iteratorArray4;
  }

  @Override
  public ContiguousSizeFieldsFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final int offsetArray1 = offset + FIELD_OFFSET_ARRAY1;
    iteratorArray1 = length1() == -1 ? null :
        new IntPrimitiveIterator("array1", offsetArray1, FIELD_SIZE_ARRAY1, (int) length1(), o -> (int)(buffer().getByte(o)));
    limitArray1 = length1() == -1 ? offsetArray1 : offsetArray1 + FIELD_SIZE_ARRAY1 * (int) length1();
    final int offsetArray2 = limitArray1 + FIELD_OFFSET_ARRAY2;
    iteratorArray2 = length2() == -1 ? null :
        new IntPrimitiveIterator("array2", offsetArray2, FIELD_SIZE_ARRAY2, (int) length2(), o -> (int)(buffer().getByte(o)));
    limitArray2 = length2() == -1 ? offsetArray2 : offsetArray2 + FIELD_SIZE_ARRAY2 * (int) length2();
    string1RO.wrap(buffer, limitArray2 + FIELD_OFFSET_STRING1, maxLimit);
    final int offsetArray3 = string1RO.limit() + FIELD_OFFSET_ARRAY3;
    iteratorArray3 = length3() == -1 ? null :
        new IntPrimitiveIterator("array3", offsetArray3, FIELD_SIZE_ARRAY3, (int) length3(), o -> (int)(buffer().getByte(o)));
    limitArray3 = length3() == -1 ? offsetArray3 : offsetArray3 + FIELD_SIZE_ARRAY3 * (int) length3();
    final int offsetArray4 = limitArray3 + FIELD_OFFSET_ARRAY4;
    iteratorArray4 = length4() == -1 ? null :
        new IntPrimitiveIterator("array4", offsetArray4, FIELD_SIZE_ARRAY4, (int) length4(), o -> (int)(buffer().getByte(o)));
    limitArray4 = length4() == -1 ? offsetArray4 : offsetArray4 + FIELD_SIZE_ARRAY4 * (int) length4();
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public ContiguousSizeFieldsFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    final int offsetArray1 = offset + FIELD_OFFSET_ARRAY1;
    iteratorArray1 = length1() == -1 ? null :
        new IntPrimitiveIterator("array1", offsetArray1, FIELD_SIZE_ARRAY1, (int) length1(), o -> (int)(buffer().getByte(o)));
    limitArray1 = length1() == -1 ? offsetArray1 : offsetArray1 + FIELD_SIZE_ARRAY1 * (int) length1();
    final int offsetArray2 = limitArray1 + FIELD_OFFSET_ARRAY2;
    iteratorArray2 = length2() == -1 ? null :
        new IntPrimitiveIterator("array2", offsetArray2, FIELD_SIZE_ARRAY2, (int) length2(), o -> (int)(buffer().getByte(o)));
    limitArray2 = length2() == -1 ? offsetArray2 : offsetArray2 + FIELD_SIZE_ARRAY2 * (int) length2();
    if (null == string1RO.tryWrap(buffer, limitArray2 + FIELD_OFFSET_STRING1, maxLimit)) {
      return null;
    }
    final int offsetArray3 = string1RO.limit() + FIELD_OFFSET_ARRAY3;
    iteratorArray3 = length3() == -1 ? null :
        new IntPrimitiveIterator("array3", offsetArray3, FIELD_SIZE_ARRAY3, (int) length3(), o -> (int)(buffer().getByte(o)));
    limitArray3 = length3() == -1 ? offsetArray3 : offsetArray3 + FIELD_SIZE_ARRAY3 * (int) length3();
    final int offsetArray4 = limitArray3 + FIELD_OFFSET_ARRAY4;
    iteratorArray4 = length4() == -1 ? null :
        new IntPrimitiveIterator("array4", offsetArray4, FIELD_SIZE_ARRAY4, (int) length4(), o -> (int)(buffer().getByte(o)));
    limitArray4 = length4() == -1 ? offsetArray4 : offsetArray4 + FIELD_SIZE_ARRAY4 * (int) length4();
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return limitArray4;
  }

  @Override
  public String toString() {
    return String.format("CONTIGUOUS_SIZE_FIELDS [length1=%d, length2=%d, array1=%s, array2=%s, string1=%s, length3=%d, length4=%d, array3=%s, array4=%s]", length1(), length2(), array1(), array2(), string1RO.asString(), length3(), length4(), array3(), array4());
  }

  private final class IntPrimitiveIterator implements PrimitiveIterator.OfInt {
    private final String fieldName;

    private final int offset;

    private final int fieldSize;

    private final int count;

    private final IntUnaryOperator accessor;

    private int index;

    IntPrimitiveIterator(String fieldName, int offset, int fieldSize, int count,
        IntUnaryOperator accessor) {
      this.fieldName = fieldName;
      this.offset = offset;
      this.fieldSize = fieldSize;
      this.count = count;
      this.accessor = accessor;
    }

    @Override
    public boolean hasNext() {
      return index < count;
    }

    @Override
    public int nextInt() {
      if (!hasNext()) {
        throw new NoSuchElementException(fieldName + ": " + index);
      }
      return accessor.applyAsInt(offset + fieldSize * index++);
    }

    @Override
    public String toString() {
      StringBuffer result = new StringBuffer().append("[");
      boolean first = true;
      while(hasNext()) {
        if (!first) {
          result.append(", ");
        }
        result.append(nextInt());
        first = false;
      }
      result.append("]");
      return result.toString();
    }
  }

  public static final class Builder extends Flyweight.Builder<ContiguousSizeFieldsFW> {
    public static final byte DEFAULT_LENGTH1 = 0;

    public static final byte DEFAULT_LENGTH2 = 0;

    private static final int INDEX_ARRAY1 = 0;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY1 = null;

    private static final int INDEX_ARRAY2 = 1;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY2 = null;

    private static final int INDEX_STRING1 = 2;

    public static final byte DEFAULT_LENGTH3 = 0;

    public static final byte DEFAULT_LENGTH4 = 0;

    private static final int INDEX_ARRAY3 = 3;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY3 = null;

    private static final int INDEX_ARRAY4 = 4;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY4 = null;

    private static final int FIELD_COUNT = 5;

    private int dynamicOffsetLength1;

    private int dynamicOffsetLength2;

    private int dynamicOffsetArray1;

    private int dynamicOffsetArray2;

    private final String8FW.Builder string1RW = new String8FW.Builder();

    private int dynamicOffsetLength3;

    private int dynamicOffsetLength4;

    private int dynamicOffsetArray3;

    private int dynamicOffsetArray4;

    private int lastFieldSet = -1;

    public Builder() {
      super(new ContiguousSizeFieldsFW());
    }

    private Builder length1(byte value) {
      int newLimit = limit() + FIELD_SIZE_LENGTH1;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      dynamicOffsetLength1 = limit();
      limit(newLimit);
      return this;
    }

    private Builder length2(byte value) {
      if (dynamicOffsetLength1 == -1) {
        length1(DEFAULT_LENGTH1);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH2;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      dynamicOffsetLength2 = limit();
      limit(newLimit);
      return this;
    }

    public Builder array1(PrimitiveIterator.OfInt values) {
      assert lastFieldSet <= INDEX_ARRAY1;
      if (dynamicOffsetLength2 == -1) {
        length2(DEFAULT_LENGTH2);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLength1);
        length1(values == null ? (byte) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY1 - 1;
        lastFieldSet = INDEX_ARRAY1;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArray1((byte)value);
        }
      }
      return this;
    }

    public Builder appendArray1(byte value) {
      assert lastFieldSet <= INDEX_ARRAY1;
      if (lastFieldSet < INDEX_ARRAY1) {
        if (dynamicOffsetLength2 == -1) {
          length2(DEFAULT_LENGTH2);
        }
        assert lastFieldSet == INDEX_ARRAY1 - 1;
        dynamicOffsetArray1 = limit();
        lastFieldSet = INDEX_ARRAY1;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY1;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_ARRAY1;
      limit(dynamicOffsetLength1);
      int newSize = (newLimit - dynamicOffsetArray1) / FIELD_SIZE_ARRAY1;
      length1((byte) newSize);
      limit(newLimit);
      return this;
    }

    public Builder array2(PrimitiveIterator.OfInt values) {
      assert lastFieldSet <= INDEX_ARRAY2;
      if (lastFieldSet < INDEX_ARRAY1) {
        array1(DEFAULT_ARRAY1);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLength2);
        length2(values == null ? (byte) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY2 - 1;
        lastFieldSet = INDEX_ARRAY2;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArray2((byte)value);
        }
      }
      return this;
    }

    public Builder appendArray2(byte value) {
      assert lastFieldSet <= INDEX_ARRAY2;
      if (lastFieldSet < INDEX_ARRAY2) {
        if (lastFieldSet < INDEX_ARRAY1) {
          array1(DEFAULT_ARRAY1);
        }
        assert lastFieldSet == INDEX_ARRAY2 - 1;
        dynamicOffsetArray2 = limit();
        lastFieldSet = INDEX_ARRAY2;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY2;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_ARRAY2;
      limit(dynamicOffsetLength2);
      int newSize = (newLimit - dynamicOffsetArray2) / FIELD_SIZE_ARRAY2;
      length2((byte) newSize);
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string1() {
      if (lastFieldSet < INDEX_ARRAY2) {
        array2(DEFAULT_ARRAY2);
      }
      assert lastFieldSet == INDEX_STRING1 - 1;
      return string1RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder string1(String value) {
      String8FW.Builder string1RW = string1();
      string1RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_STRING1;
      limit(string1RW.build().limit());
      return this;
    }

    public Builder string1(String8FW value) {
      String8FW.Builder string1RW = string1();
      string1RW.set(value);
      lastFieldSet = INDEX_STRING1;
      limit(string1RW.build().limit());
      return this;
    }

    public Builder string1(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder string1RW = string1();
      string1RW.set(buffer, offset, length);
      lastFieldSet = INDEX_STRING1;
      limit(string1RW.build().limit());
      return this;
    }

    public Builder string1(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder string1RW = string1();
      mutator.accept(string1RW);
      limit(string1RW.build().limit());
      lastFieldSet = INDEX_STRING1;
      return this;
    }

    private Builder length3(byte value) {
      int newLimit = limit() + FIELD_SIZE_LENGTH3;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      dynamicOffsetLength3 = limit();
      limit(newLimit);
      return this;
    }

    private Builder length4(byte value) {
      if (dynamicOffsetLength3 == -1) {
        length3(DEFAULT_LENGTH3);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH4;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      dynamicOffsetLength4 = limit();
      limit(newLimit);
      return this;
    }

    public Builder array3(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_STRING1;
      assert lastFieldSet <= INDEX_ARRAY3;
      if (dynamicOffsetLength4 == -1) {
        length4(DEFAULT_LENGTH4);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLength3);
        length3(values == null ? (byte) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY3 - 1;
        lastFieldSet = INDEX_ARRAY3;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArray3((byte)value);
        }
      }
      return this;
    }

    public Builder appendArray3(byte value) {
      assert lastFieldSet >= INDEX_STRING1;
      assert lastFieldSet <= INDEX_ARRAY3;
      if (lastFieldSet < INDEX_ARRAY3) {
        if (dynamicOffsetLength4 == -1) {
          length4(DEFAULT_LENGTH4);
        }
        assert lastFieldSet == INDEX_ARRAY3 - 1;
        dynamicOffsetArray3 = limit();
        lastFieldSet = INDEX_ARRAY3;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY3;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_ARRAY3;
      limit(dynamicOffsetLength3);
      int newSize = (newLimit - dynamicOffsetArray3) / FIELD_SIZE_ARRAY3;
      length3((byte) newSize);
      limit(newLimit);
      return this;
    }

    public Builder array4(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_STRING1;
      assert lastFieldSet <= INDEX_ARRAY4;
      if (lastFieldSet < INDEX_ARRAY3) {
        array3(DEFAULT_ARRAY3);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLength4);
        length4(values == null ? (byte) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY4 - 1;
        lastFieldSet = INDEX_ARRAY4;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArray4((byte)value);
        }
      }
      return this;
    }

    public Builder appendArray4(byte value) {
      assert lastFieldSet >= INDEX_STRING1;
      assert lastFieldSet <= INDEX_ARRAY4;
      if (lastFieldSet < INDEX_ARRAY4) {
        if (lastFieldSet < INDEX_ARRAY3) {
          array3(DEFAULT_ARRAY3);
        }
        assert lastFieldSet == INDEX_ARRAY4 - 1;
        dynamicOffsetArray4 = limit();
        lastFieldSet = INDEX_ARRAY4;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY4;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_ARRAY4;
      limit(dynamicOffsetLength4);
      int newSize = (newLimit - dynamicOffsetArray4) / FIELD_SIZE_ARRAY4;
      length4((byte) newSize);
      limit(newLimit);
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      dynamicOffsetLength1 = -1;
      dynamicOffsetLength2 = -1;
      dynamicOffsetArray1 = -1;
      dynamicOffsetArray2 = -1;
      dynamicOffsetLength3 = -1;
      dynamicOffsetLength4 = -1;
      dynamicOffsetArray3 = -1;
      dynamicOffsetArray4 = -1;
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      dynamicOffsetLength1 = -1;
      dynamicOffsetLength2 = -1;
      dynamicOffsetArray1 = -1;
      dynamicOffsetArray2 = -1;
      dynamicOffsetLength3 = -1;
      dynamicOffsetLength4 = -1;
      dynamicOffsetArray3 = -1;
      dynamicOffsetArray4 = -1;
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(ContiguousSizeFieldsFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public ContiguousSizeFieldsFW build() {
      if (lastFieldSet < INDEX_ARRAY4) {
        array4(DEFAULT_ARRAY4);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
