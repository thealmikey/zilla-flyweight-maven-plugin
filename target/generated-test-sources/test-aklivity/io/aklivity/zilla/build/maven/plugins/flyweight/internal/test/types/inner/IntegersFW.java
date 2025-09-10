// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varint32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varint64FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varuint32FW;
import java.nio.ByteOrder;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class IntegersFW extends Flyweight {
  public static final int FIELD_OFFSET_UNSIGNED8 = 0;

  private static final int FIELD_SIZE_UNSIGNED8 = 1;

  public static final int FIELD_OFFSET_UNSIGNED16 = FIELD_OFFSET_UNSIGNED8 + FIELD_SIZE_UNSIGNED8;

  private static final int FIELD_SIZE_UNSIGNED16 = 2;

  public static final int FIELD_OFFSET_UNSIGNED24 = FIELD_OFFSET_UNSIGNED16 + FIELD_SIZE_UNSIGNED16;

  private static final int FIELD_SIZE_UNSIGNED24 = 3;

  public static final int FIELD_OFFSET_UNSIGNED32 = FIELD_OFFSET_UNSIGNED24 + FIELD_SIZE_UNSIGNED24;

  private static final int FIELD_SIZE_UNSIGNED32 = 4;

  public static final int FIELD_OFFSET_UNSIGNED64 = FIELD_OFFSET_UNSIGNED32 + FIELD_SIZE_UNSIGNED32;

  private static final int FIELD_SIZE_UNSIGNED64 = 8;

  public static final int FIELD_OFFSET_VARIABLEUNSIGNED32 = FIELD_OFFSET_UNSIGNED64 + FIELD_SIZE_UNSIGNED64;

  public static final int FIELD_OFFSET_VARIABLE32 = 0;

  public static final int FIELD_OFFSET_SIGNED8 = 0;

  private static final int FIELD_SIZE_SIGNED8 = 1;

  public static final int FIELD_OFFSET_SIGNED16 = FIELD_OFFSET_SIGNED8 + FIELD_SIZE_SIGNED8;

  private static final int FIELD_SIZE_SIGNED16 = 2;

  public static final int FIELD_OFFSET_SIGNED24 = FIELD_OFFSET_SIGNED16 + FIELD_SIZE_SIGNED16;

  private static final int FIELD_SIZE_SIGNED24 = 3;

  public static final int FIELD_OFFSET_SIGNED32 = FIELD_OFFSET_SIGNED24 + FIELD_SIZE_SIGNED24;

  private static final int FIELD_SIZE_SIGNED32 = 4;

  public static final int FIELD_OFFSET_SIGNED64 = FIELD_OFFSET_SIGNED32 + FIELD_SIZE_SIGNED32;

  private static final int FIELD_SIZE_SIGNED64 = 8;

  public static final int FIELD_OFFSET_VARIABLE64 = FIELD_OFFSET_SIGNED64 + FIELD_SIZE_SIGNED64;

  private Varuint32FW variableunsigned32RO = new Varuint32FW();

  private Varint32FW variable32RO = new Varint32FW();

  private Varint64FW variable64RO = new Varint64FW();

  public int unsigned8() {
    return (int)(buffer().getByte(offset() + FIELD_OFFSET_UNSIGNED8) & 0xFF);
  }

  public int unsigned16() {
    return (int)(buffer().getShort(offset() + FIELD_OFFSET_UNSIGNED16) & 0xFFFF);
  }

  public int unsigned24() {
    int offset = offset() + FIELD_OFFSET_UNSIGNED24;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = Integer.reverseBytes(bits) >> 8;
    }
    return bits;
  }

  public long unsigned32() {
    return (long)(buffer().getInt(offset() + FIELD_OFFSET_UNSIGNED32) & 0xFFFF_FFFFL);
  }

  public long unsigned64() {
    return buffer().getLong(offset() + FIELD_OFFSET_UNSIGNED64);
  }

  public int variableunsigned32() {
    return variableunsigned32RO.value();
  }

  public int variable32() {
    return variable32RO.value();
  }

  public byte signed8() {
    return buffer().getByte(variable32RO.limit() + FIELD_OFFSET_SIGNED8);
  }

  public short signed16() {
    return buffer().getShort(variable32RO.limit() + FIELD_OFFSET_SIGNED16);
  }

  public int signed24() {
    int offset = variable32RO.limit() + FIELD_OFFSET_SIGNED24;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = Integer.reverseBytes(bits) >> 8;
    }
    return bits;
  }

  public int signed32() {
    return buffer().getInt(variable32RO.limit() + FIELD_OFFSET_SIGNED32);
  }

  public long signed64() {
    return buffer().getLong(variable32RO.limit() + FIELD_OFFSET_SIGNED64);
  }

  public long variable64() {
    return variable64RO.value();
  }

  @Override
  public IntegersFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    variableunsigned32RO.wrap(buffer, offset + FIELD_OFFSET_VARIABLEUNSIGNED32, maxLimit);
    variable32RO.wrap(buffer, variableunsigned32RO.limit() + FIELD_OFFSET_VARIABLE32, maxLimit);
    variable64RO.wrap(buffer, variable32RO.limit() + FIELD_OFFSET_VARIABLE64, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public IntegersFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == variableunsigned32RO.tryWrap(buffer, offset + FIELD_OFFSET_VARIABLEUNSIGNED32, maxLimit)) {
      return null;
    }
    if (null == variable32RO.tryWrap(buffer, variableunsigned32RO.limit() + FIELD_OFFSET_VARIABLE32, maxLimit)) {
      return null;
    }
    if (null == variable64RO.tryWrap(buffer, variable32RO.limit() + FIELD_OFFSET_VARIABLE64, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return variable64RO.limit();
  }

  @Override
  public String toString() {
    return String.format("INTEGERS [unsigned8=%d, unsigned16=%d, unsigned24=%d, unsigned32=%d, unsigned64=%d, variableunsigned32=%s, variable32=%s, signed8=%d, signed16=%d, signed24=%d, signed32=%d, signed64=%d, variable64=%s]", unsigned8(), unsigned16(), unsigned24(), unsigned32(), unsigned64(), variableunsigned32(), variable32(), signed8(), signed16(), signed24(), signed32(), signed64(), variable64());
  }

  public static final class Builder extends Flyweight.Builder<IntegersFW> {
    private static final int INDEX_UNSIGNED8 = 0;

    public static final int DEFAULT_UNSIGNED8 = 255;

    private static final int INDEX_UNSIGNED16 = 1;

    public static final int DEFAULT_UNSIGNED16 = 65535;

    private static final int INDEX_UNSIGNED24 = 2;

    public static final int DEFAULT_UNSIGNED24 = 16777215;

    private static final int INDEX_UNSIGNED32 = 3;

    public static final long DEFAULT_UNSIGNED32 = 2147483647;

    private static final int INDEX_UNSIGNED64 = 4;

    public static final long DEFAULT_UNSIGNED64 = 2147483647;

    private static final int INDEX_VARIABLEUNSIGNED32 = 5;

    public static final int DEFAULT_VARIABLEUNSIGNED32 = 123;

    private static final int INDEX_VARIABLE32 = 6;

    public static final int DEFAULT_VARIABLE32 = 123;

    private static final int INDEX_SIGNED8 = 7;

    public static final byte DEFAULT_SIGNED8 = -8;

    private static final int INDEX_SIGNED16 = 8;

    public static final short DEFAULT_SIGNED16 = -16;

    private static final int INDEX_SIGNED24 = 9;

    public static final int DEFAULT_SIGNED24 = -24;

    private static final int INDEX_SIGNED32 = 10;

    public static final int DEFAULT_SIGNED32 = -32;

    private static final int INDEX_SIGNED64 = 11;

    public static final long DEFAULT_SIGNED64 = -64;

    private static final int INDEX_VARIABLE64 = 12;

    public static final long DEFAULT_VARIABLE64 = -234;

    private static final int FIELD_COUNT = 13;

    private final Varuint32FW.Builder variableunsigned32RW = new Varuint32FW.Builder();

    private final Varint32FW.Builder variable32RW = new Varint32FW.Builder();

    private final Varint64FW.Builder variable64RW = new Varint64FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new IntegersFW());
    }

    public Builder unsigned8(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned8\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"unsigned8\"", value));
      }
      assert lastFieldSet == INDEX_UNSIGNED8 - 1;
      int newLimit = limit() + FIELD_SIZE_UNSIGNED8;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      lastFieldSet = INDEX_UNSIGNED8;
      limit(newLimit);
      return this;
    }

    public Builder unsigned16(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned16\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"unsigned16\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED8) {
        unsigned8(DEFAULT_UNSIGNED8);
      }
      assert lastFieldSet == INDEX_UNSIGNED16 - 1;
      int newLimit = limit() + FIELD_SIZE_UNSIGNED16;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short)(value & 0xFFFF));
      lastFieldSet = INDEX_UNSIGNED16;
      limit(newLimit);
      return this;
    }

    public Builder unsigned24(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned24\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"unsigned24\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED16) {
        unsigned16(DEFAULT_UNSIGNED16);
      }
      assert lastFieldSet == INDEX_UNSIGNED24 - 1;
      int newLimit = limit() + FIELD_SIZE_UNSIGNED24;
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
      lastFieldSet = INDEX_UNSIGNED24;
      limit(newLimit);
      return this;
    }

    public Builder unsigned32(long value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned32\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"unsigned32\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED24) {
        unsigned24(DEFAULT_UNSIGNED24);
      }
      assert lastFieldSet == INDEX_UNSIGNED32 - 1;
      int newLimit = limit() + FIELD_SIZE_UNSIGNED32;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), (int)(value & 0xFFFF_FFFFL));
      lastFieldSet = INDEX_UNSIGNED32;
      limit(newLimit);
      return this;
    }

    public Builder unsigned64(long value) {
      if (value < 0L) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"unsigned64\"", value));
      }
      if (lastFieldSet < INDEX_UNSIGNED32) {
        unsigned32(DEFAULT_UNSIGNED32);
      }
      assert lastFieldSet == INDEX_UNSIGNED64 - 1;
      int newLimit = limit() + FIELD_SIZE_UNSIGNED64;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_UNSIGNED64;
      limit(newLimit);
      return this;
    }

    public Builder variableunsigned32(int value) {
      if (lastFieldSet < INDEX_UNSIGNED64) {
        unsigned64(DEFAULT_UNSIGNED64);
      }
      assert lastFieldSet == INDEX_VARIABLEUNSIGNED32 - 1;
      Varuint32FW.Builder variableunsigned32RW = this.variableunsigned32RW.wrap(buffer(), limit(), maxLimit());
      variableunsigned32RW.set(value);
      limit(variableunsigned32RW.build().limit());
      lastFieldSet = INDEX_VARIABLEUNSIGNED32;
      return this;
    }

    public Builder variableunsigned32(int value, int padding) {
      if (lastFieldSet < INDEX_UNSIGNED64) {
        unsigned64(DEFAULT_UNSIGNED64);
      }
      assert lastFieldSet == INDEX_VARIABLEUNSIGNED32 - 1;
      Varuint32FW.Builder variableunsigned32RW = this.variableunsigned32RW.wrap(buffer(), limit(), maxLimit());
      variableunsigned32RW.set(value, padding);
      limit(variableunsigned32RW.build().limit());
      lastFieldSet = INDEX_VARIABLEUNSIGNED32;
      return this;
    }

    public Builder variableunsigned32(Varuint32FW field) {
      if (lastFieldSet < INDEX_UNSIGNED64) {
        unsigned64(DEFAULT_UNSIGNED64);
      }
      assert lastFieldSet == INDEX_VARIABLEUNSIGNED32 - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARIABLEUNSIGNED32;
      return this;
    }

    public Builder variable32(int value) {
      if (lastFieldSet < INDEX_VARIABLEUNSIGNED32) {
        variableunsigned32(DEFAULT_VARIABLEUNSIGNED32);
      }
      assert lastFieldSet == INDEX_VARIABLE32 - 1;
      Varint32FW.Builder variable32RW = this.variable32RW.wrap(buffer(), limit(), maxLimit());
      variable32RW.set(value);
      limit(variable32RW.build().limit());
      lastFieldSet = INDEX_VARIABLE32;
      return this;
    }

    public Builder variable32(Varint32FW field) {
      if (lastFieldSet < INDEX_VARIABLEUNSIGNED32) {
        variableunsigned32(DEFAULT_VARIABLEUNSIGNED32);
      }
      assert lastFieldSet == INDEX_VARIABLE32 - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARIABLE32;
      return this;
    }

    public Builder signed8(byte value) {
      if (lastFieldSet < INDEX_VARIABLE32) {
        variable32(DEFAULT_VARIABLE32);
      }
      assert lastFieldSet == INDEX_SIGNED8 - 1;
      int newLimit = limit() + FIELD_SIZE_SIGNED8;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_SIGNED8;
      limit(newLimit);
      return this;
    }

    public Builder signed16(short value) {
      if (lastFieldSet < INDEX_SIGNED8) {
        signed8(DEFAULT_SIGNED8);
      }
      assert lastFieldSet == INDEX_SIGNED16 - 1;
      int newLimit = limit() + FIELD_SIZE_SIGNED16;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      lastFieldSet = INDEX_SIGNED16;
      limit(newLimit);
      return this;
    }

    public Builder signed24(int value) {
      if (lastFieldSet < INDEX_SIGNED16) {
        signed16(DEFAULT_SIGNED16);
      }
      assert lastFieldSet == INDEX_SIGNED24 - 1;
      int newLimit = limit() + FIELD_SIZE_SIGNED24;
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
      lastFieldSet = INDEX_SIGNED24;
      limit(newLimit);
      return this;
    }

    public Builder signed32(int value) {
      if (lastFieldSet < INDEX_SIGNED24) {
        signed24(DEFAULT_SIGNED24);
      }
      assert lastFieldSet == INDEX_SIGNED32 - 1;
      int newLimit = limit() + FIELD_SIZE_SIGNED32;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_SIGNED32;
      limit(newLimit);
      return this;
    }

    public Builder signed64(long value) {
      if (lastFieldSet < INDEX_SIGNED32) {
        signed32(DEFAULT_SIGNED32);
      }
      assert lastFieldSet == INDEX_SIGNED64 - 1;
      int newLimit = limit() + FIELD_SIZE_SIGNED64;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_SIGNED64;
      limit(newLimit);
      return this;
    }

    public Builder variable64(long value) {
      if (lastFieldSet < INDEX_SIGNED64) {
        signed64(DEFAULT_SIGNED64);
      }
      assert lastFieldSet == INDEX_VARIABLE64 - 1;
      Varint64FW.Builder variable64RW = this.variable64RW.wrap(buffer(), limit(), maxLimit());
      variable64RW.set(value);
      limit(variable64RW.build().limit());
      lastFieldSet = INDEX_VARIABLE64;
      return this;
    }

    public Builder variable64(Varint64FW field) {
      if (lastFieldSet < INDEX_SIGNED64) {
        signed64(DEFAULT_SIGNED64);
      }
      assert lastFieldSet == INDEX_VARIABLE64 - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_VARIABLE64;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(IntegersFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public IntegersFW build() {
      if (lastFieldSet < INDEX_VARIABLE64) {
        variable64(DEFAULT_VARIABLE64);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
