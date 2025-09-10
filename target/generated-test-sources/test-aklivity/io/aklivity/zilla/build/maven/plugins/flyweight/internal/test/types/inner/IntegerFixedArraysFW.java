// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class IntegerFixedArraysFW extends Flyweight {
  public static final int FIELD_OFFSET_UINT8_ARRAY = 0;

  private static final int FIELD_SIZE_UINT8_ARRAY = 1;

  private static final int ARRAY_SIZE_UINT8_ARRAY = 1;

  public static final int FIELD_OFFSET_UINT16_ARRAY = FIELD_OFFSET_UINT8_ARRAY + (FIELD_SIZE_UINT8_ARRAY * ARRAY_SIZE_UINT8_ARRAY);

  private static final int FIELD_SIZE_UINT16_ARRAY = 2;

  private static final int ARRAY_SIZE_UINT16_ARRAY = 2;

  public static final int FIELD_OFFSET_UINT24_ARRAY = FIELD_OFFSET_UINT16_ARRAY + (FIELD_SIZE_UINT16_ARRAY * ARRAY_SIZE_UINT16_ARRAY);

  private static final int FIELD_SIZE_UINT24_ARRAY = 3;

  private static final int ARRAY_SIZE_UINT24_ARRAY = 3;

  public static final int FIELD_OFFSET_UINT32_ARRAY = FIELD_OFFSET_UINT24_ARRAY + (FIELD_SIZE_UINT24_ARRAY * ARRAY_SIZE_UINT24_ARRAY);

  private static final int FIELD_SIZE_UINT32_ARRAY = 4;

  private static final int ARRAY_SIZE_UINT32_ARRAY = 4;

  public static final int FIELD_OFFSET_UINT64_ARRAY = FIELD_OFFSET_UINT32_ARRAY + (FIELD_SIZE_UINT32_ARRAY * ARRAY_SIZE_UINT32_ARRAY);

  private static final int FIELD_SIZE_UINT64_ARRAY = 8;

  private static final int ARRAY_SIZE_UINT64_ARRAY = 8;

  public static final int FIELD_OFFSET_ANCHOR = FIELD_OFFSET_UINT64_ARRAY + (FIELD_SIZE_UINT64_ARRAY * ARRAY_SIZE_UINT64_ARRAY);

  public static final int FIELD_OFFSET_INT8_ARRAY = 0;

  private static final int FIELD_SIZE_INT8_ARRAY = 1;

  private static final int ARRAY_SIZE_INT8_ARRAY = 1;

  public static final int FIELD_OFFSET_INT16_ARRAY = FIELD_OFFSET_INT8_ARRAY + (FIELD_SIZE_INT8_ARRAY * ARRAY_SIZE_INT8_ARRAY);

  private static final int FIELD_SIZE_INT16_ARRAY = 2;

  private static final int ARRAY_SIZE_INT16_ARRAY = 2;

  public static final int FIELD_OFFSET_INT24_ARRAY = FIELD_OFFSET_INT16_ARRAY + (FIELD_SIZE_INT16_ARRAY * ARRAY_SIZE_INT16_ARRAY);

  private static final int FIELD_SIZE_INT24_ARRAY = 3;

  private static final int ARRAY_SIZE_INT24_ARRAY = 3;

  public static final int FIELD_OFFSET_INT32_ARRAY = FIELD_OFFSET_INT24_ARRAY + (FIELD_SIZE_INT24_ARRAY * ARRAY_SIZE_INT24_ARRAY);

  private static final int FIELD_SIZE_INT32_ARRAY = 4;

  private static final int ARRAY_SIZE_INT32_ARRAY = 4;

  public static final int FIELD_OFFSET_INT64_ARRAY = FIELD_OFFSET_INT32_ARRAY + (FIELD_SIZE_INT32_ARRAY * ARRAY_SIZE_INT32_ARRAY);

  private static final int FIELD_SIZE_INT64_ARRAY = 8;

  private static final int ARRAY_SIZE_INT64_ARRAY = 8;

  private IntPrimitiveIterator iteratorUint8Array;

  private IntPrimitiveIterator iteratorUint16Array;

  private IntPrimitiveIterator iteratorUint24Array;

  private LongPrimitiveIterator iteratorUint32Array;

  private LongPrimitiveIterator iteratorUint64Array;

  private final String8FW anchorRO = new String8FW();

  private IntPrimitiveIterator iteratorInt8Array;

  private IntPrimitiveIterator iteratorInt16Array;

  private IntPrimitiveIterator iteratorInt24Array;

  private IntPrimitiveIterator iteratorInt32Array;

  private LongPrimitiveIterator iteratorInt64Array;

  public PrimitiveIterator.OfInt uint8Array() {
    if (iteratorUint8Array != null) {
      iteratorUint8Array.index = 0;
    }
    return iteratorUint8Array;
  }

  public PrimitiveIterator.OfInt uint16Array() {
    if (iteratorUint16Array != null) {
      iteratorUint16Array.index = 0;
    }
    return iteratorUint16Array;
  }

  public PrimitiveIterator.OfInt uint24Array() {
    if (iteratorUint24Array != null) {
      iteratorUint24Array.index = 0;
    }
    return iteratorUint24Array;
  }

  public PrimitiveIterator.OfLong uint32Array() {
    if (iteratorUint32Array != null) {
      iteratorUint32Array.index = 0;
    }
    return iteratorUint32Array;
  }

  public PrimitiveIterator.OfLong uint64Array() {
    if (iteratorUint64Array != null) {
      iteratorUint64Array.index = 0;
    }
    return iteratorUint64Array;
  }

  public String8FW anchor() {
    return anchorRO;
  }

  public PrimitiveIterator.OfInt int8Array() {
    if (iteratorInt8Array != null) {
      iteratorInt8Array.index = 0;
    }
    return iteratorInt8Array;
  }

  public PrimitiveIterator.OfInt int16Array() {
    if (iteratorInt16Array != null) {
      iteratorInt16Array.index = 0;
    }
    return iteratorInt16Array;
  }

  public PrimitiveIterator.OfInt int24Array() {
    if (iteratorInt24Array != null) {
      iteratorInt24Array.index = 0;
    }
    return iteratorInt24Array;
  }

  public PrimitiveIterator.OfInt int32Array() {
    if (iteratorInt32Array != null) {
      iteratorInt32Array.index = 0;
    }
    return iteratorInt32Array;
  }

  public PrimitiveIterator.OfLong int64Array() {
    if (iteratorInt64Array != null) {
      iteratorInt64Array.index = 0;
    }
    return iteratorInt64Array;
  }

  @Override
  public IntegerFixedArraysFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    iteratorUint8Array = new IntPrimitiveIterator("uint8Array", offset + FIELD_OFFSET_UINT8_ARRAY, FIELD_SIZE_UINT8_ARRAY, ARRAY_SIZE_UINT8_ARRAY, o -> (int)(buffer().getByte(o) & 0xFF));
    iteratorUint16Array = new IntPrimitiveIterator("uint16Array", offset + FIELD_OFFSET_UINT16_ARRAY, FIELD_SIZE_UINT16_ARRAY, ARRAY_SIZE_UINT16_ARRAY, o -> (int)(buffer().getShort(o) & 0xFFFF));
    iteratorUint24Array = new IntPrimitiveIterator("uint24Array", offset + FIELD_OFFSET_UINT24_ARRAY, FIELD_SIZE_UINT24_ARRAY, ARRAY_SIZE_UINT24_ARRAY, o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? (buffer().getByte(o) & 0xff) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : (buffer().getByte(o + 2) & 0xff) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    iteratorUint32Array = new LongPrimitiveIterator("uint32Array", offset + FIELD_OFFSET_UINT32_ARRAY, FIELD_SIZE_UINT32_ARRAY, ARRAY_SIZE_UINT32_ARRAY, o -> (long)(buffer().getInt(o) & 0xFFFF_FFFFL));
    iteratorUint64Array = new LongPrimitiveIterator("uint64Array", offset + FIELD_OFFSET_UINT64_ARRAY, FIELD_SIZE_UINT64_ARRAY, ARRAY_SIZE_UINT64_ARRAY, o -> buffer().getLong(o));
    anchorRO.wrap(buffer, offset + FIELD_OFFSET_ANCHOR, maxLimit);
    final int offsetInt8Array = anchorRO.limit() + FIELD_OFFSET_INT8_ARRAY;
    iteratorInt8Array = new IntPrimitiveIterator("int8Array", offsetInt8Array, FIELD_SIZE_INT8_ARRAY, ARRAY_SIZE_INT8_ARRAY, o -> (int)(buffer().getByte(o)));
    final int offsetInt16Array = anchorRO.limit() + FIELD_OFFSET_INT16_ARRAY;
    iteratorInt16Array = new IntPrimitiveIterator("int16Array", offsetInt16Array, FIELD_SIZE_INT16_ARRAY, ARRAY_SIZE_INT16_ARRAY, o -> (int)(buffer().getShort(o)));
    final int offsetInt24Array = anchorRO.limit() + FIELD_OFFSET_INT24_ARRAY;
    iteratorInt24Array = new IntPrimitiveIterator("int24Array", offsetInt24Array, FIELD_SIZE_INT24_ARRAY, ARRAY_SIZE_INT24_ARRAY, o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? buffer().getByte(o) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : buffer().getByte(o + 2) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    final int offsetInt32Array = anchorRO.limit() + FIELD_OFFSET_INT32_ARRAY;
    iteratorInt32Array = new IntPrimitiveIterator("int32Array", offsetInt32Array, FIELD_SIZE_INT32_ARRAY, ARRAY_SIZE_INT32_ARRAY, o -> buffer().getInt(o));
    final int offsetInt64Array = anchorRO.limit() + FIELD_OFFSET_INT64_ARRAY;
    iteratorInt64Array = new LongPrimitiveIterator("int64Array", offsetInt64Array, FIELD_SIZE_INT64_ARRAY, ARRAY_SIZE_INT64_ARRAY, o -> buffer().getLong(o));
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public IntegerFixedArraysFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    iteratorUint8Array = new IntPrimitiveIterator("uint8Array", offset + FIELD_OFFSET_UINT8_ARRAY, FIELD_SIZE_UINT8_ARRAY, ARRAY_SIZE_UINT8_ARRAY, o -> (int)(buffer().getByte(o) & 0xFF));
    iteratorUint16Array = new IntPrimitiveIterator("uint16Array", offset + FIELD_OFFSET_UINT16_ARRAY, FIELD_SIZE_UINT16_ARRAY, ARRAY_SIZE_UINT16_ARRAY, o -> (int)(buffer().getShort(o) & 0xFFFF));
    iteratorUint24Array = new IntPrimitiveIterator("uint24Array", offset + FIELD_OFFSET_UINT24_ARRAY, FIELD_SIZE_UINT24_ARRAY, ARRAY_SIZE_UINT24_ARRAY, o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? (buffer().getByte(o) & 0xff) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : (buffer().getByte(o + 2) & 0xff) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    iteratorUint32Array = new LongPrimitiveIterator("uint32Array", offset + FIELD_OFFSET_UINT32_ARRAY, FIELD_SIZE_UINT32_ARRAY, ARRAY_SIZE_UINT32_ARRAY, o -> (long)(buffer().getInt(o) & 0xFFFF_FFFFL));
    iteratorUint64Array = new LongPrimitiveIterator("uint64Array", offset + FIELD_OFFSET_UINT64_ARRAY, FIELD_SIZE_UINT64_ARRAY, ARRAY_SIZE_UINT64_ARRAY, o -> buffer().getLong(o));
    if (null == anchorRO.tryWrap(buffer, offset + FIELD_OFFSET_ANCHOR, maxLimit)) {
      return null;
    }
    final int offsetInt8Array = anchorRO.limit() + FIELD_OFFSET_INT8_ARRAY;
    iteratorInt8Array = new IntPrimitiveIterator("int8Array", offsetInt8Array, FIELD_SIZE_INT8_ARRAY, ARRAY_SIZE_INT8_ARRAY, o -> (int)(buffer().getByte(o)));
    final int offsetInt16Array = anchorRO.limit() + FIELD_OFFSET_INT16_ARRAY;
    iteratorInt16Array = new IntPrimitiveIterator("int16Array", offsetInt16Array, FIELD_SIZE_INT16_ARRAY, ARRAY_SIZE_INT16_ARRAY, o -> (int)(buffer().getShort(o)));
    final int offsetInt24Array = anchorRO.limit() + FIELD_OFFSET_INT24_ARRAY;
    iteratorInt24Array = new IntPrimitiveIterator("int24Array", offsetInt24Array, FIELD_SIZE_INT24_ARRAY, ARRAY_SIZE_INT24_ARRAY, o -> BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? buffer().getByte(o) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o + 2) & 0xff) : buffer().getByte(o + 2) << 16 | (buffer().getByte(o + 1) & 0xff) << 8 | (buffer().getByte(o) & 0xff));
    final int offsetInt32Array = anchorRO.limit() + FIELD_OFFSET_INT32_ARRAY;
    iteratorInt32Array = new IntPrimitiveIterator("int32Array", offsetInt32Array, FIELD_SIZE_INT32_ARRAY, ARRAY_SIZE_INT32_ARRAY, o -> buffer().getInt(o));
    final int offsetInt64Array = anchorRO.limit() + FIELD_OFFSET_INT64_ARRAY;
    iteratorInt64Array = new LongPrimitiveIterator("int64Array", offsetInt64Array, FIELD_SIZE_INT64_ARRAY, ARRAY_SIZE_INT64_ARRAY, o -> buffer().getLong(o));
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return anchorRO.limit() + FIELD_OFFSET_INT64_ARRAY + (FIELD_SIZE_INT64_ARRAY * ARRAY_SIZE_INT64_ARRAY);
  }

  @Override
  public String toString() {
    return String.format("INTEGER_FIXED_ARRAYS [uint8Array=%s, uint16Array=%s, uint24Array=%s, uint32Array=%s, uint64Array=%s, anchor=%s, int8Array=%s, int16Array=%s, int24Array=%s, int32Array=%s, int64Array=%s]", uint8Array(), uint16Array(), uint24Array(), uint32Array(), uint64Array(), anchorRO.asString(), int8Array(), int16Array(), int24Array(), int32Array(), int64Array());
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

  public static final class Builder extends Flyweight.Builder<IntegerFixedArraysFW> {
    private static final int INDEX_UINT8_ARRAY = 0;

    private static final int INDEX_UINT16_ARRAY = 1;

    private static final int INDEX_UINT24_ARRAY = 2;

    private static final int INDEX_UINT32_ARRAY = 3;

    private static final int INDEX_UINT64_ARRAY = 4;

    private static final int INDEX_ANCHOR = 5;

    private static final int INDEX_INT8_ARRAY = 6;

    private static final int INDEX_INT16_ARRAY = 7;

    private static final int INDEX_INT24_ARRAY = 8;

    private static final int INDEX_INT32_ARRAY = 9;

    private static final int INDEX_INT64_ARRAY = 10;

    private static final int FIELD_COUNT = 11;

    private int dynamicOffsetUint8Array;

    private int dynamicOffsetUint16Array;

    private int dynamicOffsetUint24Array;

    private int dynamicOffsetUint32Array;

    private int dynamicOffsetUint64Array;

    private final String8FW.Builder anchorRW = new String8FW.Builder();

    private int dynamicOffsetInt8Array;

    private int dynamicOffsetInt16Array;

    private int dynamicOffsetInt24Array;

    private int dynamicOffsetInt32Array;

    private int dynamicOffsetInt64Array;

    private int lastFieldSet = -1;

    public Builder() {
      super(new IntegerFixedArraysFW());
    }

    public Builder uint8Array(PrimitiveIterator.OfInt values) {
      if (values == null) {
        throw new IllegalArgumentException("fixed size array uint8Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendUint8Array((int)(value & 0xFF));
        count++;
      }
      if (count < ARRAY_SIZE_UINT8_ARRAY) {
        throw new IllegalArgumentException("Not enough values for uint8Array");
      }
      return this;
    }

    public Builder appendUint8Array(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"uint8Array\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"uint8Array\"", value));
      }
      if (dynamicOffsetUint8Array == -1) {
        assert lastFieldSet == INDEX_UINT8_ARRAY - 1;
        dynamicOffsetUint8Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_UINT8_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetUint8Array) / FIELD_SIZE_UINT8_ARRAY;
      if (newSize == ARRAY_SIZE_UINT8_ARRAY) {
        lastFieldSet = INDEX_UINT8_ARRAY;
      }
      buffer().putByte(limit(), (byte)(value & 0xFF));
      limit(newLimit);
      return this;
    }

    public Builder uint16Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_UINT8_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array uint16Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendUint16Array((int)(value & 0xFFFF));
        count++;
      }
      if (count < ARRAY_SIZE_UINT16_ARRAY) {
        throw new IllegalArgumentException("Not enough values for uint16Array");
      }
      return this;
    }

    public Builder appendUint16Array(int value) {
      assert lastFieldSet >= INDEX_UINT8_ARRAY;
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"uint16Array\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"uint16Array\"", value));
      }
      if (dynamicOffsetUint16Array == -1) {
        assert lastFieldSet == INDEX_UINT16_ARRAY - 1;
        dynamicOffsetUint16Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_UINT16_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetUint16Array) / FIELD_SIZE_UINT16_ARRAY;
      if (newSize == ARRAY_SIZE_UINT16_ARRAY) {
        lastFieldSet = INDEX_UINT16_ARRAY;
      }
      buffer().putShort(limit(), (short)(value & 0xFFFF));
      limit(newLimit);
      return this;
    }

    public Builder uint24Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_UINT16_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array uint24Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendUint24Array(value);
        count++;
      }
      if (count < ARRAY_SIZE_UINT24_ARRAY) {
        throw new IllegalArgumentException("Not enough values for uint24Array");
      }
      return this;
    }

    public Builder appendUint24Array(int value) {
      assert lastFieldSet >= INDEX_UINT16_ARRAY;
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"uint24Array\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"uint24Array\"", value));
      }
      if (dynamicOffsetUint24Array == -1) {
        assert lastFieldSet == INDEX_UINT24_ARRAY - 1;
        dynamicOffsetUint24Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_UINT24_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetUint24Array) / FIELD_SIZE_UINT24_ARRAY;
      if (newSize == ARRAY_SIZE_UINT24_ARRAY) {
        lastFieldSet = INDEX_UINT24_ARRAY;
      }
      if (BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN) {
        buffer().putByte(limit(), (byte) (value >> 16));
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) value);
      } else {
        buffer().putByte(limit(), (byte) value);
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) (value >> 16));
      }
      limit(newLimit);
      return this;
    }

    public Builder uint32Array(PrimitiveIterator.OfLong values) {
      assert lastFieldSet >= INDEX_UINT24_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array uint32Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        long value = values.nextLong();
        appendUint32Array((long)(value & 0xFFFF_FFFFL));
        count++;
      }
      if (count < ARRAY_SIZE_UINT32_ARRAY) {
        throw new IllegalArgumentException("Not enough values for uint32Array");
      }
      return this;
    }

    public Builder appendUint32Array(long value) {
      assert lastFieldSet >= INDEX_UINT24_ARRAY;
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"uint32Array\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"uint32Array\"", value));
      }
      if (dynamicOffsetUint32Array == -1) {
        assert lastFieldSet == INDEX_UINT32_ARRAY - 1;
        dynamicOffsetUint32Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_UINT32_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetUint32Array) / FIELD_SIZE_UINT32_ARRAY;
      if (newSize == ARRAY_SIZE_UINT32_ARRAY) {
        lastFieldSet = INDEX_UINT32_ARRAY;
      }
      buffer().putInt(limit(), (int)(value & 0xFFFF_FFFFL));
      limit(newLimit);
      return this;
    }

    public Builder uint64Array(PrimitiveIterator.OfLong values) {
      assert lastFieldSet >= INDEX_UINT32_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array uint64Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        long value = values.nextLong();
        appendUint64Array(value);
        count++;
      }
      if (count < ARRAY_SIZE_UINT64_ARRAY) {
        throw new IllegalArgumentException("Not enough values for uint64Array");
      }
      return this;
    }

    public Builder appendUint64Array(long value) {
      assert lastFieldSet >= INDEX_UINT32_ARRAY;
      if (value < 0L) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"uint64Array\"", value));
      }
      if (dynamicOffsetUint64Array == -1) {
        assert lastFieldSet == INDEX_UINT64_ARRAY - 1;
        dynamicOffsetUint64Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_UINT64_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetUint64Array) / FIELD_SIZE_UINT64_ARRAY;
      if (newSize == ARRAY_SIZE_UINT64_ARRAY) {
        lastFieldSet = INDEX_UINT64_ARRAY;
      }
      buffer().putLong(limit(), value);
      limit(newLimit);
      return this;
    }

    private String8FW.Builder anchor() {
      assert lastFieldSet == INDEX_ANCHOR - 1;
      return anchorRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder anchor(String value) {
      String8FW.Builder anchorRW = anchor();
      anchorRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_ANCHOR;
      limit(anchorRW.build().limit());
      return this;
    }

    public Builder anchor(String8FW value) {
      String8FW.Builder anchorRW = anchor();
      anchorRW.set(value);
      lastFieldSet = INDEX_ANCHOR;
      limit(anchorRW.build().limit());
      return this;
    }

    public Builder anchor(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder anchorRW = anchor();
      anchorRW.set(buffer, offset, length);
      lastFieldSet = INDEX_ANCHOR;
      limit(anchorRW.build().limit());
      return this;
    }

    public Builder anchor(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder anchorRW = anchor();
      mutator.accept(anchorRW);
      limit(anchorRW.build().limit());
      lastFieldSet = INDEX_ANCHOR;
      return this;
    }

    public Builder int8Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_ANCHOR;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array int8Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendInt8Array((byte)value);
        count++;
      }
      if (count < ARRAY_SIZE_INT8_ARRAY) {
        throw new IllegalArgumentException("Not enough values for int8Array");
      }
      return this;
    }

    public Builder appendInt8Array(byte value) {
      assert lastFieldSet >= INDEX_ANCHOR;
      if (dynamicOffsetInt8Array == -1) {
        assert lastFieldSet == INDEX_INT8_ARRAY - 1;
        dynamicOffsetInt8Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_INT8_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetInt8Array) / FIELD_SIZE_INT8_ARRAY;
      if (newSize == ARRAY_SIZE_INT8_ARRAY) {
        lastFieldSet = INDEX_INT8_ARRAY;
      }
      buffer().putByte(limit(), value);
      limit(newLimit);
      return this;
    }

    public Builder int16Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_INT8_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array int16Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendInt16Array((short)value);
        count++;
      }
      if (count < ARRAY_SIZE_INT16_ARRAY) {
        throw new IllegalArgumentException("Not enough values for int16Array");
      }
      return this;
    }

    public Builder appendInt16Array(short value) {
      assert lastFieldSet >= INDEX_INT8_ARRAY;
      if (dynamicOffsetInt16Array == -1) {
        assert lastFieldSet == INDEX_INT16_ARRAY - 1;
        dynamicOffsetInt16Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_INT16_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetInt16Array) / FIELD_SIZE_INT16_ARRAY;
      if (newSize == ARRAY_SIZE_INT16_ARRAY) {
        lastFieldSet = INDEX_INT16_ARRAY;
      }
      buffer().putShort(limit(), value);
      limit(newLimit);
      return this;
    }

    public Builder int24Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_INT16_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array int24Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendInt24Array(value);
        count++;
      }
      if (count < ARRAY_SIZE_INT24_ARRAY) {
        throw new IllegalArgumentException("Not enough values for int24Array");
      }
      return this;
    }

    public Builder appendInt24Array(int value) {
      assert lastFieldSet >= INDEX_INT16_ARRAY;
      if (dynamicOffsetInt24Array == -1) {
        assert lastFieldSet == INDEX_INT24_ARRAY - 1;
        dynamicOffsetInt24Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_INT24_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetInt24Array) / FIELD_SIZE_INT24_ARRAY;
      if (newSize == ARRAY_SIZE_INT24_ARRAY) {
        lastFieldSet = INDEX_INT24_ARRAY;
      }
      if (BufferUtil.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN) {
        buffer().putByte(limit(), (byte) (value >> 16));
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) value);
      } else {
        buffer().putByte(limit(), (byte) value);
        buffer().putByte(limit() + 1, (byte) (value >> 8));
        buffer().putByte(limit() + 2, (byte) (value >> 16));
      }
      limit(newLimit);
      return this;
    }

    public Builder int32Array(PrimitiveIterator.OfInt values) {
      assert lastFieldSet >= INDEX_INT24_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array int32Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        int value = values.nextInt();
        appendInt32Array(value);
        count++;
      }
      if (count < ARRAY_SIZE_INT32_ARRAY) {
        throw new IllegalArgumentException("Not enough values for int32Array");
      }
      return this;
    }

    public Builder appendInt32Array(int value) {
      assert lastFieldSet >= INDEX_INT24_ARRAY;
      if (dynamicOffsetInt32Array == -1) {
        assert lastFieldSet == INDEX_INT32_ARRAY - 1;
        dynamicOffsetInt32Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_INT32_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetInt32Array) / FIELD_SIZE_INT32_ARRAY;
      if (newSize == ARRAY_SIZE_INT32_ARRAY) {
        lastFieldSet = INDEX_INT32_ARRAY;
      }
      buffer().putInt(limit(), value);
      limit(newLimit);
      return this;
    }

    public Builder int64Array(PrimitiveIterator.OfLong values) {
      assert lastFieldSet >= INDEX_INT32_ARRAY;
      if (values == null) {
        throw new IllegalArgumentException("fixed size array int64Array cannot be set to null");
      }
      int count = 0;
      while (values.hasNext()) {
        long value = values.nextLong();
        appendInt64Array(value);
        count++;
      }
      if (count < ARRAY_SIZE_INT64_ARRAY) {
        throw new IllegalArgumentException("Not enough values for int64Array");
      }
      return this;
    }

    public Builder appendInt64Array(long value) {
      assert lastFieldSet >= INDEX_INT32_ARRAY;
      if (dynamicOffsetInt64Array == -1) {
        assert lastFieldSet == INDEX_INT64_ARRAY - 1;
        dynamicOffsetInt64Array = limit();
      }
      int newLimit = limit() + FIELD_SIZE_INT64_ARRAY;
      checkLimit(newLimit, maxLimit());
      int newSize = (newLimit - dynamicOffsetInt64Array) / FIELD_SIZE_INT64_ARRAY;
      if (newSize == ARRAY_SIZE_INT64_ARRAY) {
        lastFieldSet = INDEX_INT64_ARRAY;
      }
      buffer().putLong(limit(), value);
      limit(newLimit);
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      dynamicOffsetUint8Array = -1;
      dynamicOffsetUint16Array = -1;
      dynamicOffsetUint24Array = -1;
      dynamicOffsetUint32Array = -1;
      dynamicOffsetUint64Array = -1;
      dynamicOffsetInt8Array = -1;
      dynamicOffsetInt16Array = -1;
      dynamicOffsetInt24Array = -1;
      dynamicOffsetInt32Array = -1;
      dynamicOffsetInt64Array = -1;
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      dynamicOffsetUint8Array = -1;
      dynamicOffsetUint16Array = -1;
      dynamicOffsetUint24Array = -1;
      dynamicOffsetUint32Array = -1;
      dynamicOffsetUint64Array = -1;
      dynamicOffsetInt8Array = -1;
      dynamicOffsetInt16Array = -1;
      dynamicOffsetInt24Array = -1;
      dynamicOffsetInt32Array = -1;
      dynamicOffsetInt64Array = -1;
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(IntegerFixedArraysFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public IntegerFixedArraysFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
