// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Array32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varint32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varint64FW;
import java.nio.ByteOrder;
import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class IntegerVariableArraysFW extends Flyweight {
  public static final int FIELD_OFFSET_FIXED1 = 0;

  private static final int FIELD_SIZE_FIXED1 = 1;

  public static final int FIELD_OFFSET_LENGTH_UNSIGNED64 = FIELD_OFFSET_FIXED1 + FIELD_SIZE_FIXED1;

  private static final int FIELD_SIZE_LENGTH_UNSIGNED64 = 4;

  public static final int FIELD_OFFSET_FIXED2 = FIELD_OFFSET_LENGTH_UNSIGNED64 + FIELD_SIZE_LENGTH_UNSIGNED64;

  private static final int FIELD_SIZE_FIXED2 = 2;

  public static final int FIELD_OFFSET_VARINT32_ARRAY = FIELD_OFFSET_FIXED2 + FIELD_SIZE_FIXED2;

  public static final int FIELD_OFFSET_UNSIGNED64_ARRAY = 0;

  private static final int FIELD_SIZE_UNSIGNED64_ARRAY = 8;

  public static final int FIELD_OFFSET_LENGTH_SIGNED16 = 0;

  private static final int FIELD_SIZE_LENGTH_SIGNED16 = 1;

  public static final int FIELD_OFFSET_SIGNED16_ARRAY = FIELD_OFFSET_LENGTH_SIGNED16 + FIELD_SIZE_LENGTH_SIGNED16;

  private static final int FIELD_SIZE_SIGNED16_ARRAY = 2;

  public static final int FIELD_OFFSET_LENGTH_SIGNED24 = 0;

  private static final int FIELD_SIZE_LENGTH_SIGNED24 = 1;

  public static final int FIELD_OFFSET_SIGNED24_ARRAY = FIELD_OFFSET_LENGTH_SIGNED24 + FIELD_SIZE_LENGTH_SIGNED24;

  private static final int FIELD_SIZE_SIGNED24_ARRAY = 3;

  public static final int FIELD_OFFSET_VARINT64_ARRAY = 0;

  public static final int FIELD_OFFSET_LENGTH_INT8 = 0;

  private static final int FIELD_SIZE_LENGTH_INT8 = 1;

  public static final int FIELD_OFFSET_ARRAY_WITH_INT8_SIZE = FIELD_OFFSET_LENGTH_INT8 + FIELD_SIZE_LENGTH_INT8;

  private static final int FIELD_SIZE_ARRAY_WITH_INT8_SIZE = 4;

  public static final int FIELD_OFFSET_LENGTH_INT16 = 0;

  private static final int FIELD_SIZE_LENGTH_INT16 = 2;

  public static final int FIELD_OFFSET_ARRAY_WITH_INT16_SIZE = FIELD_OFFSET_LENGTH_INT16 + FIELD_SIZE_LENGTH_INT16;

  private static final int FIELD_SIZE_ARRAY_WITH_INT16_SIZE = 4;

  public static final int FIELD_OFFSET_LENGTH_INT24 = 0;

  private static final int FIELD_SIZE_LENGTH_INT24 = 3;

  public static final int FIELD_OFFSET_ARRAY_WITH_INT24_SIZE = FIELD_OFFSET_LENGTH_INT24 + FIELD_SIZE_LENGTH_INT24;

  private static final int FIELD_SIZE_ARRAY_WITH_INT24_SIZE = 4;

  private final Array32FW<Varint32FW> varint32ArrayRO = new Array32FW<Varint32FW>(new Varint32FW());

  private int limitUnsigned64Array;

  private LongPrimitiveIterator iteratorUnsigned64Array;

  private int limitSigned16Array;

  private IntPrimitiveIterator iteratorSigned16Array;

  private int limitSigned24Array;

  private IntPrimitiveIterator iteratorSigned24Array;

  private final Array32FW<Varint64FW> varint64ArrayRO = new Array32FW<Varint64FW>(new Varint64FW());

  private int limitArrayWithInt8Size;

  private IntPrimitiveIterator iteratorArrayWithInt8Size;

  private int limitArrayWithInt16Size;

  private IntPrimitiveIterator iteratorArrayWithInt16Size;

  private int limitArrayWithInt24Size;

  private IntPrimitiveIterator iteratorArrayWithInt24Size;

  public int fixed1() {
    return (int)(buffer().getByte(offset() + FIELD_OFFSET_FIXED1) & 0xFF);
  }

  public int lengthUnsigned64() {
    return buffer().getInt(offset() + FIELD_OFFSET_LENGTH_UNSIGNED64);
  }

  public short fixed2() {
    return buffer().getShort(offset() + FIELD_OFFSET_FIXED2);
  }

  public Array32FW<Varint32FW> varint32Array() {
    return varint32ArrayRO;
  }

  public PrimitiveIterator.OfLong unsigned64Array() {
    if (iteratorUnsigned64Array != null) {
      iteratorUnsigned64Array.index = 0;
    }
    return iteratorUnsigned64Array;
  }

  public int lengthSigned16() {
    return (int)(buffer().getByte(limitUnsigned64Array + FIELD_OFFSET_LENGTH_SIGNED16) & 0xFF);
  }

  public PrimitiveIterator.OfInt signed16Array() {
    if (iteratorSigned16Array != null) {
      iteratorSigned16Array.index = 0;
    }
    return iteratorSigned16Array;
  }

  public int lengthSigned24() {
    return (int)(buffer().getByte(limitSigned16Array + FIELD_OFFSET_LENGTH_SIGNED24) & 0xFF);
  }

  public PrimitiveIterator.OfInt signed24Array() {
    if (iteratorSigned24Array != null) {
      iteratorSigned24Array.index = 0;
    }
    return iteratorSigned24Array;
  }

  public Array32FW<Varint64FW> varint64Array() {
    return varint64ArrayRO;
  }

  public byte lengthInt8() {
    return buffer().getByte(varint64ArrayRO.limit() + FIELD_OFFSET_LENGTH_INT8);
  }

  public PrimitiveIterator.OfInt arrayWithInt8Size() {
    if (iteratorArrayWithInt8Size != null) {
      iteratorArrayWithInt8Size.index = 0;
    }
    return iteratorArrayWithInt8Size;
  }

  public short lengthInt16() {
    return buffer().getShort(limitArrayWithInt8Size + FIELD_OFFSET_LENGTH_INT16);
  }

  public PrimitiveIterator.OfInt arrayWithInt16Size() {
    if (iteratorArrayWithInt16Size != null) {
      iteratorArrayWithInt16Size.index = 0;
    }
    return iteratorArrayWithInt16Size;
  }

  public int lengthInt24() {
    int offset = limitArrayWithInt16Size + FIELD_OFFSET_LENGTH_INT24;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = Integer.reverseBytes(bits) >> 8;
    }
    return bits;
  }

  public PrimitiveIterator.OfInt arrayWithInt24Size() {
    if (iteratorArrayWithInt24Size != null) {
      iteratorArrayWithInt24Size.index = 0;
    }
    return iteratorArrayWithInt24Size;
  }

  @Override
  public IntegerVariableArraysFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    varint32ArrayRO.wrap(buffer, offset + FIELD_OFFSET_VARINT32_ARRAY, maxLimit);
    final int offsetUnsigned64Array = varint32ArrayRO.limit() + FIELD_OFFSET_UNSIGNED64_ARRAY;
    iteratorUnsigned64Array = lengthUnsigned64() == -1 ? null :
        new LongPrimitiveIterator("unsigned64Array", offsetUnsigned64Array, FIELD_SIZE_UNSIGNED64_ARRAY, (int) lengthUnsigned64(), o -> buffer().getLong(o));
    limitUnsigned64Array = lengthUnsigned64() == -1 ? offsetUnsigned64Array : offsetUnsigned64Array + FIELD_SIZE_UNSIGNED64_ARRAY * (int) lengthUnsigned64();
    final int offsetSigned16Array = limitUnsigned64Array + FIELD_OFFSET_SIGNED16_ARRAY;
    iteratorSigned16Array = lengthSigned16() == -1 ? null :
        new IntPrimitiveIterator("signed16Array", offsetSigned16Array, FIELD_SIZE_SIGNED16_ARRAY, (int) lengthSigned16(), o -> (int)(buffer().getShort(o)));
    limitSigned16Array = lengthSigned16() == -1 ? offsetSigned16Array : offsetSigned16Array + FIELD_SIZE_SIGNED16_ARRAY * (int) lengthSigned16();
    final int offsetSigned24Array = limitSigned16Array + FIELD_OFFSET_SIGNED24_ARRAY;
    iteratorSigned24Array = lengthSigned24() == -1 ? null :
        new IntPrimitiveIterator("signed24Array", offsetSigned24Array, FIELD_SIZE_SIGNED24_ARRAY, (int) lengthSigned24(), o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? buffer().getByte(o) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : buffer().getByte(o + 2) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    limitSigned24Array = lengthSigned24() == -1 ? offsetSigned24Array : offsetSigned24Array + FIELD_SIZE_SIGNED24_ARRAY * (int) lengthSigned24();
    varint64ArrayRO.wrap(buffer, limitSigned24Array + FIELD_OFFSET_VARINT64_ARRAY, maxLimit);
    final int offsetArrayWithInt8Size = varint64ArrayRO.limit() + FIELD_OFFSET_ARRAY_WITH_INT8_SIZE;
    iteratorArrayWithInt8Size = lengthInt8() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt8Size", offsetArrayWithInt8Size, FIELD_SIZE_ARRAY_WITH_INT8_SIZE, (int) lengthInt8(), o -> buffer().getInt(o));
    limitArrayWithInt8Size = lengthInt8() == -1 ? offsetArrayWithInt8Size : offsetArrayWithInt8Size + FIELD_SIZE_ARRAY_WITH_INT8_SIZE * (int) lengthInt8();
    final int offsetArrayWithInt16Size = limitArrayWithInt8Size + FIELD_OFFSET_ARRAY_WITH_INT16_SIZE;
    iteratorArrayWithInt16Size = lengthInt16() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt16Size", offsetArrayWithInt16Size, FIELD_SIZE_ARRAY_WITH_INT16_SIZE, (int) lengthInt16(), o -> buffer().getInt(o));
    limitArrayWithInt16Size = lengthInt16() == -1 ? offsetArrayWithInt16Size : offsetArrayWithInt16Size + FIELD_SIZE_ARRAY_WITH_INT16_SIZE * (int) lengthInt16();
    final int offsetArrayWithInt24Size = limitArrayWithInt16Size + FIELD_OFFSET_ARRAY_WITH_INT24_SIZE;
    iteratorArrayWithInt24Size = lengthInt24() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt24Size", offsetArrayWithInt24Size, FIELD_SIZE_ARRAY_WITH_INT24_SIZE, (int) lengthInt24(), o -> buffer().getInt(o));
    limitArrayWithInt24Size = lengthInt24() == -1 ? offsetArrayWithInt24Size : offsetArrayWithInt24Size + FIELD_SIZE_ARRAY_WITH_INT24_SIZE * (int) lengthInt24();
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public IntegerVariableArraysFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == varint32ArrayRO.tryWrap(buffer, offset + FIELD_OFFSET_VARINT32_ARRAY, maxLimit)) {
      return null;
    }
    final int offsetUnsigned64Array = varint32ArrayRO.limit() + FIELD_OFFSET_UNSIGNED64_ARRAY;
    iteratorUnsigned64Array = lengthUnsigned64() == -1 ? null :
        new LongPrimitiveIterator("unsigned64Array", offsetUnsigned64Array, FIELD_SIZE_UNSIGNED64_ARRAY, (int) lengthUnsigned64(), o -> buffer().getLong(o));
    limitUnsigned64Array = lengthUnsigned64() == -1 ? offsetUnsigned64Array : offsetUnsigned64Array + FIELD_SIZE_UNSIGNED64_ARRAY * (int) lengthUnsigned64();
    final int offsetSigned16Array = limitUnsigned64Array + FIELD_OFFSET_SIGNED16_ARRAY;
    iteratorSigned16Array = lengthSigned16() == -1 ? null :
        new IntPrimitiveIterator("signed16Array", offsetSigned16Array, FIELD_SIZE_SIGNED16_ARRAY, (int) lengthSigned16(), o -> (int)(buffer().getShort(o)));
    limitSigned16Array = lengthSigned16() == -1 ? offsetSigned16Array : offsetSigned16Array + FIELD_SIZE_SIGNED16_ARRAY * (int) lengthSigned16();
    final int offsetSigned24Array = limitSigned16Array + FIELD_OFFSET_SIGNED24_ARRAY;
    iteratorSigned24Array = lengthSigned24() == -1 ? null :
        new IntPrimitiveIterator("signed24Array", offsetSigned24Array, FIELD_SIZE_SIGNED24_ARRAY, (int) lengthSigned24(), o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? buffer().getByte(o) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : buffer().getByte(o + 2) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    limitSigned24Array = lengthSigned24() == -1 ? offsetSigned24Array : offsetSigned24Array + FIELD_SIZE_SIGNED24_ARRAY * (int) lengthSigned24();
    if (null == varint64ArrayRO.tryWrap(buffer, limitSigned24Array + FIELD_OFFSET_VARINT64_ARRAY, maxLimit)) {
      return null;
    }
    final int offsetArrayWithInt8Size = varint64ArrayRO.limit() + FIELD_OFFSET_ARRAY_WITH_INT8_SIZE;
    iteratorArrayWithInt8Size = lengthInt8() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt8Size", offsetArrayWithInt8Size, FIELD_SIZE_ARRAY_WITH_INT8_SIZE, (int) lengthInt8(), o -> buffer().getInt(o));
    limitArrayWithInt8Size = lengthInt8() == -1 ? offsetArrayWithInt8Size : offsetArrayWithInt8Size + FIELD_SIZE_ARRAY_WITH_INT8_SIZE * (int) lengthInt8();
    final int offsetArrayWithInt16Size = limitArrayWithInt8Size + FIELD_OFFSET_ARRAY_WITH_INT16_SIZE;
    iteratorArrayWithInt16Size = lengthInt16() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt16Size", offsetArrayWithInt16Size, FIELD_SIZE_ARRAY_WITH_INT16_SIZE, (int) lengthInt16(), o -> buffer().getInt(o));
    limitArrayWithInt16Size = lengthInt16() == -1 ? offsetArrayWithInt16Size : offsetArrayWithInt16Size + FIELD_SIZE_ARRAY_WITH_INT16_SIZE * (int) lengthInt16();
    final int offsetArrayWithInt24Size = limitArrayWithInt16Size + FIELD_OFFSET_ARRAY_WITH_INT24_SIZE;
    iteratorArrayWithInt24Size = lengthInt24() == -1 ? null :
        new IntPrimitiveIterator("arrayWithInt24Size", offsetArrayWithInt24Size, FIELD_SIZE_ARRAY_WITH_INT24_SIZE, (int) lengthInt24(), o -> buffer().getInt(o));
    limitArrayWithInt24Size = lengthInt24() == -1 ? offsetArrayWithInt24Size : offsetArrayWithInt24Size + FIELD_SIZE_ARRAY_WITH_INT24_SIZE * (int) lengthInt24();
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return limitArrayWithInt24Size;
  }

  @Override
  public String toString() {
    return String.format("INTEGER_VARIABLE_ARRAYS [fixed1=%d, lengthUnsigned64=%d, fixed2=%d, varint32Array=%s, unsigned64Array=%s, lengthSigned16=%d, signed16Array=%s, lengthSigned24=%d, signed24Array=%s, varint64Array=%s, lengthInt8=%d, arrayWithInt8Size=%s, lengthInt16=%d, arrayWithInt16Size=%s, lengthInt24=%d, arrayWithInt24Size=%s]", fixed1(), lengthUnsigned64(), fixed2(), varint32Array(), unsigned64Array(), lengthSigned16(), signed16Array(), lengthSigned24(), signed24Array(), varint64Array(), lengthInt8(), arrayWithInt8Size(), lengthInt16(), arrayWithInt16Size(), lengthInt24(), arrayWithInt24Size());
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

  private final class LongPrimitiveIterator implements PrimitiveIterator.OfLong {
    private final String fieldName;

    private final int offset;

    private final int fieldSize;

    private final int count;

    private final IntToLongFunction accessor;

    private int index;

    LongPrimitiveIterator(String fieldName, int offset, int fieldSize, int count,
        IntToLongFunction accessor) {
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
    public long nextLong() {
      if (!hasNext()) {
        throw new NoSuchElementException(fieldName + ": " + index);
      }
      return accessor.applyAsLong(offset + fieldSize * index++);
    }

    @Override
    public String toString() {
      StringBuffer result = new StringBuffer().append("[");
      boolean first = true;
      while(hasNext()) {
        if (!first) {
          result.append(", ");
        }
        result.append(nextLong());
        first = false;
      }
      result.append("]");
      return result.toString();
    }
  }

  public static final class Builder extends Flyweight.Builder<IntegerVariableArraysFW> {
    private static final int INDEX_FIXED1 = 0;

    public static final int DEFAULT_FIXED1 = 0;

    public static final int DEFAULT_LENGTH_UNSIGNED64 = 0;

    private static final int INDEX_FIXED2 = 1;

    public static final short DEFAULT_FIXED2 = 0;

    private static final int INDEX_VARINT32_ARRAY = 2;

    private static final int INDEX_UNSIGNED64_ARRAY = 3;

    public static final PrimitiveIterator.OfLong DEFAULT_UNSIGNED64_ARRAY = null;

    public static final int DEFAULT_LENGTH_SIGNED16 = 0;

    private static final int INDEX_SIGNED16_ARRAY = 4;

    public static final int DEFAULT_LENGTH_SIGNED24 = 0;

    private static final int INDEX_SIGNED24_ARRAY = 5;

    private static final int INDEX_VARINT64_ARRAY = 6;

    public static final byte DEFAULT_LENGTH_INT8 = 0;

    private static final int INDEX_ARRAY_WITH_INT8_SIZE = 7;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY_WITH_INT8_SIZE = null;

    public static final short DEFAULT_LENGTH_INT16 = 0;

    private static final int INDEX_ARRAY_WITH_INT16_SIZE = 8;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY_WITH_INT16_SIZE = null;

    public static final int DEFAULT_LENGTH_INT24 = 0;

    private static final int INDEX_ARRAY_WITH_INT24_SIZE = 9;

    public static final PrimitiveIterator.OfInt DEFAULT_ARRAY_WITH_INT24_SIZE = null;

    private static final int FIELD_COUNT = 10;

    private int dynamicOffsetLengthUnsigned64;

    private final Array32FW.Builder<Varint32FW.Builder, Varint32FW> varint32ArrayRW = new Array32FW.Builder<Varint32FW.Builder, Varint32FW>(new Varint32FW.Builder(), new Varint32FW());

    private int dynamicOffsetUnsigned64Array;

    private int dynamicOffsetLengthSigned16;

    private int dynamicOffsetSigned16Array;

    private int dynamicOffsetLengthSigned24;

    private int dynamicOffsetSigned24Array;

    private final Array32FW.Builder<Varint64FW.Builder, Varint64FW> varint64ArrayRW = new Array32FW.Builder<Varint64FW.Builder, Varint64FW>(new Varint64FW.Builder(), new Varint64FW());

    private int dynamicOffsetLengthInt8;

    private int dynamicOffsetArrayWithInt8Size;

    private int dynamicOffsetLengthInt16;

    private int dynamicOffsetArrayWithInt16Size;

    private int dynamicOffsetLengthInt24;

    private int dynamicOffsetArrayWithInt24Size;

    private int lastFieldSet = -1;

    public Builder() {
      super(new IntegerVariableArraysFW());
    }

    public Builder fixed1(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed1\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"fixed1\"", value));
      }
      assert lastFieldSet == INDEX_FIXED1 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED1;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      lastFieldSet = INDEX_FIXED1;
      limit(newLimit);
      return this;
    }

    private Builder lengthUnsigned64(int value) {
      if (lastFieldSet < INDEX_FIXED1) {
        fixed1(DEFAULT_FIXED1);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_UNSIGNED64;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      dynamicOffsetLengthUnsigned64 = limit();
      limit(newLimit);
      return this;
    }

    public Builder fixed2(short value) {
      if (dynamicOffsetLengthUnsigned64 == -1) {
        lengthUnsigned64(DEFAULT_LENGTH_UNSIGNED64);
      }
      assert lastFieldSet == INDEX_FIXED2 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED2;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      lastFieldSet = INDEX_FIXED2;
      limit(newLimit);
      return this;
    }

    public Builder varint32Array(
        Consumer<Array32FW.Builder<Varint32FW.Builder, Varint32FW>> mutator) {
      if (lastFieldSet < INDEX_FIXED2) {
        fixed2(DEFAULT_FIXED2);
      }
      assert lastFieldSet == INDEX_VARINT32_ARRAY - 1;
      Array32FW.Builder<Varint32FW.Builder, Varint32FW> varint32ArrayRW = this.varint32ArrayRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(varint32ArrayRW);
      limit(varint32ArrayRW.build().limit());
      lastFieldSet = INDEX_VARINT32_ARRAY;
      return this;
    }

    public Builder varint32Array(Array32FW<Varint32FW> field) {
      if (lastFieldSet < INDEX_FIXED2) {
        fixed2(DEFAULT_FIXED2);
      }
      assert lastFieldSet == INDEX_VARINT32_ARRAY - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARINT32_ARRAY;
      return this;
    }

    public Builder varint32ArrayItem(Consumer<Varint32FW.Builder> mutator) {
      if (lastFieldSet < INDEX_FIXED2) {
        fixed2(DEFAULT_FIXED2);
      }
      assert lastFieldSet >= INDEX_VARINT32_ARRAY - 1;
      if (lastFieldSet < INDEX_VARINT32_ARRAY) {
        varint32ArrayRW.wrap(buffer(), limit(), maxLimit());
      }
      varint32ArrayRW.item(mutator);
      limit(varint32ArrayRW.build().limit());
      lastFieldSet = INDEX_VARINT32_ARRAY;
      return this;
    }

    public Builder unsigned64Array(PrimitiveIterator.OfLong values) {
      assert lastFieldSet <= INDEX_UNSIGNED64_ARRAY;
      if (lastFieldSet < INDEX_VARINT32_ARRAY) {
        varint32Array(b -> { });
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthUnsigned64);
        lengthUnsigned64(values == null ? -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_UNSIGNED64_ARRAY - 1;
        lastFieldSet = INDEX_UNSIGNED64_ARRAY;
      } else {
        while (values.hasNext()) {
          long value = values.nextLong();
          appendUnsigned64Array(value);
        }
      }
      return this;
    }

    public Builder appendUnsigned64Array(long value) {
      assert lastFieldSet <= INDEX_UNSIGNED64_ARRAY;
      if (value < 0L) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned64Array\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED64_ARRAY) {
        if (lastFieldSet < INDEX_VARINT32_ARRAY) {
          varint32Array(b -> { });
        }
        assert lastFieldSet == INDEX_UNSIGNED64_ARRAY - 1;
        dynamicOffsetUnsigned64Array = limit();
        lastFieldSet = INDEX_UNSIGNED64_ARRAY;
      }
      int newLimit = limit() + FIELD_SIZE_UNSIGNED64_ARRAY;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_UNSIGNED64_ARRAY;
      limit(dynamicOffsetLengthUnsigned64);
      int newSize = (newLimit - dynamicOffsetUnsigned64Array) / FIELD_SIZE_UNSIGNED64_ARRAY;
      lengthUnsigned64(newSize);
      limit(newLimit);
      return this;
    }

    private Builder lengthSigned16(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"lengthSigned16\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"lengthSigned16\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED64_ARRAY) {
        unsigned64Array(DEFAULT_UNSIGNED64_ARRAY);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_SIGNED16;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      dynamicOffsetLengthSigned16 = limit();
      limit(newLimit);
      return this;
    }

    public Builder signed16Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet <= INDEX_SIGNED16_ARRAY;
      if (dynamicOffsetLengthSigned16 == -1) {
        lengthSigned16(DEFAULT_LENGTH_SIGNED16);
      }
      if (values == null) {
        throw new IllegalArgumentException("signed16Array" + " does not default to null so cannot be set to null");
      }
      if (!values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthSigned16);
        lengthSigned16(0);
        limit(limit);
        assert lastFieldSet == INDEX_SIGNED16_ARRAY - 1;
        lastFieldSet = INDEX_SIGNED16_ARRAY;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendSigned16Array((short)value);
        }
      }
      return this;
    }

    public Builder appendSigned16Array(short value) {
      assert lastFieldSet <= INDEX_SIGNED16_ARRAY;
      if (lastFieldSet < INDEX_SIGNED16_ARRAY) {
        if (dynamicOffsetLengthSigned16 == -1) {
          lengthSigned16(DEFAULT_LENGTH_SIGNED16);
        }
        assert lastFieldSet == INDEX_SIGNED16_ARRAY - 1;
        dynamicOffsetSigned16Array = limit();
        lastFieldSet = INDEX_SIGNED16_ARRAY;
      }
      int newLimit = limit() + FIELD_SIZE_SIGNED16_ARRAY;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      lastFieldSet = INDEX_SIGNED16_ARRAY;
      limit(dynamicOffsetLengthSigned16);
      int newSize = (newLimit - dynamicOffsetSigned16Array) / FIELD_SIZE_SIGNED16_ARRAY;
      lengthSigned16(newSize);
      limit(newLimit);
      return this;
    }

    private Builder lengthSigned24(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"lengthSigned24\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"lengthSigned24\"", value));
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_SIGNED24;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      dynamicOffsetLengthSigned24 = limit();
      limit(newLimit);
      return this;
    }

    public Builder signed24Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_SIGNED16_ARRAY;
      assert lastFieldSet <= INDEX_SIGNED24_ARRAY;
      if (dynamicOffsetLengthSigned24 == -1) {
        lengthSigned24(DEFAULT_LENGTH_SIGNED24);
      }
      if (values == null) {
        throw new IllegalArgumentException("signed24Array" + " does not default to null so cannot be set to null");
      }
      if (!values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthSigned24);
        lengthSigned24(0);
        limit(limit);
        assert lastFieldSet == INDEX_SIGNED24_ARRAY - 1;
        lastFieldSet = INDEX_SIGNED24_ARRAY;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendSigned24Array(value);
        }
      }
      return this;
    }

    public Builder appendSigned24Array(int value) {
      assert lastFieldSet >= INDEX_SIGNED16_ARRAY;
      assert lastFieldSet <= INDEX_SIGNED24_ARRAY;
      if (lastFieldSet < INDEX_SIGNED24_ARRAY) {
        if (dynamicOffsetLengthSigned24 == -1) {
          lengthSigned24(DEFAULT_LENGTH_SIGNED24);
        }
        assert lastFieldSet == INDEX_SIGNED24_ARRAY - 1;
        dynamicOffsetSigned24Array = limit();
        lastFieldSet = INDEX_SIGNED24_ARRAY;
      }
      int newLimit = limit() + FIELD_SIZE_SIGNED24_ARRAY;
      checkLimit(newLimit, maxLimit());
      if (BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN) {
        buffer().putByte(limit(), (byte) (value >> 16));
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) value);
      } else {
        buffer().putByte(limit(), (byte) value);
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) (value >> 16));
      }
      lastFieldSet = INDEX_SIGNED24_ARRAY;
      limit(dynamicOffsetLengthSigned24);
      int newSize = (newLimit - dynamicOffsetSigned24Array) / FIELD_SIZE_SIGNED24_ARRAY;
      lengthSigned24(newSize);
      limit(newLimit);
      return this;
    }

    public Builder varint64Array(
        Consumer<Array32FW.Builder<Varint64FW.Builder, Varint64FW>> mutator) {
      assert lastFieldSet == INDEX_VARINT64_ARRAY - 1;
      Array32FW.Builder<Varint64FW.Builder, Varint64FW> varint64ArrayRW = this.varint64ArrayRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(varint64ArrayRW);
      limit(varint64ArrayRW.build().limit());
      lastFieldSet = INDEX_VARINT64_ARRAY;
      return this;
    }

    public Builder varint64Array(Array32FW<Varint64FW> field) {
      assert lastFieldSet == INDEX_VARINT64_ARRAY - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARINT64_ARRAY;
      return this;
    }

    public Builder varint64ArrayItem(Consumer<Varint64FW.Builder> mutator) {
      assert lastFieldSet >= INDEX_VARINT64_ARRAY - 1;
      if (lastFieldSet < INDEX_VARINT64_ARRAY) {
        varint64ArrayRW.wrap(buffer(), limit(), maxLimit());
      }
      varint64ArrayRW.item(mutator);
      limit(varint64ArrayRW.build().limit());
      lastFieldSet = INDEX_VARINT64_ARRAY;
      return this;
    }

    private Builder lengthInt8(byte value) {
      if (lastFieldSet < INDEX_VARINT64_ARRAY) {
        varint64Array(b -> { });
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_INT8;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      dynamicOffsetLengthInt8 = limit();
      limit(newLimit);
      return this;
    }

    public Builder arrayWithInt8Size(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT8_SIZE;
      if (dynamicOffsetLengthInt8 == -1) {
        lengthInt8(DEFAULT_LENGTH_INT8);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthInt8);
        lengthInt8(values == null ? (byte) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY_WITH_INT8_SIZE - 1;
        lastFieldSet = INDEX_ARRAY_WITH_INT8_SIZE;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArrayWithInt8Size(value);
        }
      }
      return this;
    }

    public Builder appendArrayWithInt8Size(int value) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT8_SIZE;
      if (lastFieldSet < INDEX_ARRAY_WITH_INT8_SIZE) {
        if (dynamicOffsetLengthInt8 == -1) {
          lengthInt8(DEFAULT_LENGTH_INT8);
        }
        assert lastFieldSet == INDEX_ARRAY_WITH_INT8_SIZE - 1;
        dynamicOffsetArrayWithInt8Size = limit();
        lastFieldSet = INDEX_ARRAY_WITH_INT8_SIZE;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY_WITH_INT8_SIZE;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_ARRAY_WITH_INT8_SIZE;
      limit(dynamicOffsetLengthInt8);
      int newSize = (newLimit - dynamicOffsetArrayWithInt8Size) / FIELD_SIZE_ARRAY_WITH_INT8_SIZE;
      lengthInt8((byte) newSize);
      limit(newLimit);
      return this;
    }

    private Builder lengthInt16(short value) {
      if (lastFieldSet < INDEX_ARRAY_WITH_INT8_SIZE) {
        arrayWithInt8Size(DEFAULT_ARRAY_WITH_INT8_SIZE);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_INT16;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      dynamicOffsetLengthInt16 = limit();
      limit(newLimit);
      return this;
    }

    public Builder arrayWithInt16Size(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT16_SIZE;
      if (dynamicOffsetLengthInt16 == -1) {
        lengthInt16(DEFAULT_LENGTH_INT16);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthInt16);
        lengthInt16(values == null ? (short) -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY_WITH_INT16_SIZE - 1;
        lastFieldSet = INDEX_ARRAY_WITH_INT16_SIZE;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArrayWithInt16Size(value);
        }
      }
      return this;
    }

    public Builder appendArrayWithInt16Size(int value) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT16_SIZE;
      if (lastFieldSet < INDEX_ARRAY_WITH_INT16_SIZE) {
        if (dynamicOffsetLengthInt16 == -1) {
          lengthInt16(DEFAULT_LENGTH_INT16);
        }
        assert lastFieldSet == INDEX_ARRAY_WITH_INT16_SIZE - 1;
        dynamicOffsetArrayWithInt16Size = limit();
        lastFieldSet = INDEX_ARRAY_WITH_INT16_SIZE;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY_WITH_INT16_SIZE;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_ARRAY_WITH_INT16_SIZE;
      limit(dynamicOffsetLengthInt16);
      int newSize = (newLimit - dynamicOffsetArrayWithInt16Size) / FIELD_SIZE_ARRAY_WITH_INT16_SIZE;
      lengthInt16((short) newSize);
      limit(newLimit);
      return this;
    }

    private Builder lengthInt24(int value) {
      if (lastFieldSet < INDEX_ARRAY_WITH_INT16_SIZE) {
        arrayWithInt16Size(DEFAULT_ARRAY_WITH_INT16_SIZE);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_INT24;
      checkLimit(newLimit, maxLimit());
      if (BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN) {
        buffer().putByte(limit(), (byte) (value >> 16));
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) value);
      } else {
        buffer().putByte(limit(), (byte) value);
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) (value >> 16));
      }
      dynamicOffsetLengthInt24 = limit();
      limit(newLimit);
      return this;
    }

    public Builder arrayWithInt24Size(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT24_SIZE;
      if (dynamicOffsetLengthInt24 == -1) {
        lengthInt24(DEFAULT_LENGTH_INT24);
      }
      if (values == null || !values.hasNext()) {
        int limit = limit();
        limit(dynamicOffsetLengthInt24);
        lengthInt24(values == null ? -1 : 0);
        limit(limit);
        assert lastFieldSet == INDEX_ARRAY_WITH_INT24_SIZE - 1;
        lastFieldSet = INDEX_ARRAY_WITH_INT24_SIZE;
      } else {
        while (values.hasNext()) {
          int value = values.nextInt();
          appendArrayWithInt24Size(value);
        }
      }
      return this;
    }

    public Builder appendArrayWithInt24Size(int value) {
      assert lastFieldSet >= INDEX_SIGNED24_ARRAY;
      assert lastFieldSet <= INDEX_ARRAY_WITH_INT24_SIZE;
      if (lastFieldSet < INDEX_ARRAY_WITH_INT24_SIZE) {
        if (dynamicOffsetLengthInt24 == -1) {
          lengthInt24(DEFAULT_LENGTH_INT24);
        }
        assert lastFieldSet == INDEX_ARRAY_WITH_INT24_SIZE - 1;
        dynamicOffsetArrayWithInt24Size = limit();
        lastFieldSet = INDEX_ARRAY_WITH_INT24_SIZE;
      }
      int newLimit = limit() + FIELD_SIZE_ARRAY_WITH_INT24_SIZE;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_ARRAY_WITH_INT24_SIZE;
      limit(dynamicOffsetLengthInt24);
      int newSize = (newLimit - dynamicOffsetArrayWithInt24Size) / FIELD_SIZE_ARRAY_WITH_INT24_SIZE;
      lengthInt24(newSize);
      limit(newLimit);
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      dynamicOffsetLengthUnsigned64 = -1;
      dynamicOffsetUnsigned64Array = -1;
      dynamicOffsetLengthSigned16 = -1;
      dynamicOffsetSigned16Array = -1;
      dynamicOffsetLengthSigned24 = -1;
      dynamicOffsetSigned24Array = -1;
      dynamicOffsetLengthInt8 = -1;
      dynamicOffsetArrayWithInt8Size = -1;
      dynamicOffsetLengthInt16 = -1;
      dynamicOffsetArrayWithInt16Size = -1;
      dynamicOffsetLengthInt24 = -1;
      dynamicOffsetArrayWithInt24Size = -1;
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      dynamicOffsetLengthUnsigned64 = -1;
      dynamicOffsetUnsigned64Array = -1;
      dynamicOffsetLengthSigned16 = -1;
      dynamicOffsetSigned16Array = -1;
      dynamicOffsetLengthSigned24 = -1;
      dynamicOffsetSigned24Array = -1;
      dynamicOffsetLengthInt8 = -1;
      dynamicOffsetArrayWithInt8Size = -1;
      dynamicOffsetLengthInt16 = -1;
      dynamicOffsetArrayWithInt16Size = -1;
      dynamicOffsetLengthInt24 = -1;
      dynamicOffsetArrayWithInt24Size = -1;
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(IntegerVariableArraysFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public IntegerVariableArraysFW build() {
      if (lastFieldSet < INDEX_ARRAY_WITH_INT24_SIZE) {
        arrayWithInt24Size(DEFAULT_ARRAY_WITH_INT24_SIZE);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
