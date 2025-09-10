// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.OctetsFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Varint32FW;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class FlatWithOctetsFW extends Flyweight {
  public static final int FIELD_OFFSET_FIXED1 = 0;

  private static final int FIELD_SIZE_FIXED1 = 4;

  public static final int FIELD_OFFSET_OCTETS1 = FIELD_OFFSET_FIXED1 + FIELD_SIZE_FIXED1;

  public static final int FIELD_OFFSET_LENGTH_OCTETS2 = 0;

  private static final int FIELD_SIZE_LENGTH_OCTETS2 = 2;

  public static final int FIELD_OFFSET_STRING1 = FIELD_OFFSET_LENGTH_OCTETS2 + FIELD_SIZE_LENGTH_OCTETS2;

  public static final int FIELD_OFFSET_OCTETS2 = 0;

  public static final int FIELD_OFFSET_LENGTH_OCTETS3 = 0;

  public static final int FIELD_OFFSET_OCTETS3 = 0;

  public static final int FIELD_OFFSET_LENGTH_OCTETS4 = 0;

  private static final int FIELD_SIZE_LENGTH_OCTETS4 = 4;

  public static final int FIELD_OFFSET_OCTETS4 = FIELD_OFFSET_LENGTH_OCTETS4 + FIELD_SIZE_LENGTH_OCTETS4;

  public static final int FIELD_OFFSET_LENGTH_OCTETS5 = 0;

  private static final int FIELD_SIZE_LENGTH_OCTETS5 = 3;

  public static final int FIELD_OFFSET_OCTETS5 = FIELD_OFFSET_LENGTH_OCTETS5 + FIELD_SIZE_LENGTH_OCTETS5;

  public static final int FIELD_OFFSET_EXTENSION = 0;

  private final OctetsFW octets1RO = new OctetsFW();

  private final String8FW string1RO = new String8FW();

  private final OctetsFW octets2RO = new OctetsFW();

  private final Varint32FW lengthOctets3RO = new Varint32FW();

  private OctetsFW octets3RO = new OctetsFW();

  private OctetsFW octets4RO = new OctetsFW();

  private OctetsFW octets5RO = new OctetsFW();

  private final OctetsFW extensionRO = new OctetsFW();

  public long fixed1() {
    return (long)(buffer().getInt(offset() + FIELD_OFFSET_FIXED1) & 0xFFFF_FFFFL);
  }

  public OctetsFW octets1() {
    return octets1RO;
  }

  public int lengthOctets2() {
    return (int)(buffer().getShort(octets1RO.limit() + FIELD_OFFSET_LENGTH_OCTETS2) & 0xFFFF);
  }

  public String8FW string1() {
    return string1RO;
  }

  public OctetsFW octets2() {
    return octets2RO;
  }

  public int lengthOctets3() {
    return lengthOctets3RO.value();
  }

  public OctetsFW octets3() {
    return lengthOctets3() == -1 ? null : octets3RO;
  }

  public int lengthOctets4() {
    return buffer().getInt(octets3RO.limit() + FIELD_OFFSET_LENGTH_OCTETS4);
  }

  public OctetsFW octets4() {
    return lengthOctets4() == -1 ? null : octets4RO;
  }

  public int lengthOctets5() {
    int offset = octets4RO.limit() + FIELD_OFFSET_LENGTH_OCTETS5;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = Integer.reverseBytes(bits) >> 8;
    }
    return bits;
  }

  public OctetsFW octets5() {
    return lengthOctets5() == -1 ? null : octets5RO;
  }

  public OctetsFW extension() {
    return extensionRO;
  }

  @Override
  public FlatWithOctetsFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    octets1RO.wrap(buffer, offset + FIELD_OFFSET_OCTETS1, offset + FIELD_OFFSET_OCTETS1 + 10);
    string1RO.wrap(buffer, octets1RO.limit() + FIELD_OFFSET_STRING1, maxLimit);
    octets2RO.wrap(buffer, string1RO.limit() + FIELD_OFFSET_OCTETS2, string1RO.limit() + FIELD_OFFSET_OCTETS2 + (int) lengthOctets2());
    lengthOctets3RO.wrap(buffer, octets2RO.limit() + FIELD_OFFSET_LENGTH_OCTETS3, maxLimit);
    octets3RO.wrap(buffer, lengthOctets3RO.limit() + FIELD_OFFSET_OCTETS3, lengthOctets3RO.limit() + FIELD_OFFSET_OCTETS3 + ((int) lengthOctets3() == -1 ? 0 : (int) lengthOctets3()));
    octets4RO.wrap(buffer, octets3RO.limit() + FIELD_OFFSET_OCTETS4, octets3RO.limit() + FIELD_OFFSET_OCTETS4 + ((int) lengthOctets4() == -1 ? 0 : (int) lengthOctets4()));
    octets5RO.wrap(buffer, octets4RO.limit() + FIELD_OFFSET_OCTETS5, octets4RO.limit() + FIELD_OFFSET_OCTETS5 + ((int) lengthOctets5() == -1 ? 0 : (int) lengthOctets5()));
    extensionRO.wrap(buffer, octets5RO.limit() + FIELD_OFFSET_EXTENSION, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public FlatWithOctetsFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    int limit;
    limit = offset + FIELD_OFFSET_OCTETS1 + 10;
    if (limit > maxLimit || null == octets1RO.tryWrap(buffer, offset + FIELD_OFFSET_OCTETS1, limit)) {
      return null;
    }
    if (null == string1RO.tryWrap(buffer, octets1RO.limit() + FIELD_OFFSET_STRING1, maxLimit)) {
      return null;
    }
    limit = string1RO.limit() + FIELD_OFFSET_OCTETS2 + (int) lengthOctets2();
    if (limit > maxLimit || null == octets2RO.tryWrap(buffer, string1RO.limit() + FIELD_OFFSET_OCTETS2, limit)) {
      return null;
    }
    if (null == lengthOctets3RO.tryWrap(buffer, octets2RO.limit() + FIELD_OFFSET_LENGTH_OCTETS3, maxLimit)) {
      return null;
    }
    limit = lengthOctets3RO.limit() + FIELD_OFFSET_OCTETS3 + ((int) lengthOctets3() == -1 ? 0 : (int) lengthOctets3()) ;
    if (limit > maxLimit || null == octets3RO.tryWrap(buffer, lengthOctets3RO.limit() + FIELD_OFFSET_OCTETS3, limit)) {
      return null;
    }
    limit = octets3RO.limit() + FIELD_OFFSET_OCTETS4 + ((int) lengthOctets4() == -1 ? 0 : (int) lengthOctets4()) ;
    if (limit > maxLimit || null == octets4RO.tryWrap(buffer, octets3RO.limit() + FIELD_OFFSET_OCTETS4, limit)) {
      return null;
    }
    limit = octets4RO.limit() + FIELD_OFFSET_OCTETS5 + ((int) lengthOctets5() == -1 ? 0 : (int) lengthOctets5()) ;
    if (limit > maxLimit || null == octets5RO.tryWrap(buffer, octets4RO.limit() + FIELD_OFFSET_OCTETS5, limit)) {
      return null;
    }
    if (null == extensionRO.tryWrap(buffer, octets5RO.limit() + FIELD_OFFSET_EXTENSION, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return extensionRO.limit();
  }

  @Override
  public String toString() {
    return String.format("FLAT_WITH_OCTETS [fixed1=%d, octets1=%s, lengthOctets2=%d, string1=%s, octets2=%s, lengthOctets3=%s, octets3=%s, lengthOctets4=%d, octets4=%s, lengthOctets5=%d, octets5=%s, extension=%s]", fixed1(), octets1(), lengthOctets2(), string1RO.asString(), octets2(), lengthOctets3(), octets3(), lengthOctets4(), octets4(), lengthOctets5(), octets5(), extension());
  }

  public static final class Builder extends Flyweight.Builder<FlatWithOctetsFW> {
    private static final int INDEX_FIXED1 = 0;

    public static final long DEFAULT_FIXED1 = 11;

    private static final int INDEX_OCTETS1 = 1;

    public static final int DEFAULT_LENGTH_OCTETS2 = 0;

    private static final int INDEX_STRING1 = 2;

    private static final int INDEX_OCTETS2 = 3;

    private static final int INDEX_LENGTH_OCTETS3 = 4;

    public static final int DEFAULT_LENGTH_OCTETS3 = 0;

    private static final int INDEX_OCTETS3 = 5;

    public static final int DEFAULT_LENGTH_OCTETS4 = 0;

    private static final int INDEX_OCTETS4 = 6;

    public static final int DEFAULT_LENGTH_OCTETS5 = 0;

    private static final int INDEX_OCTETS5 = 7;

    private static final int INDEX_EXTENSION = 8;

    private static final int FIELD_COUNT = 9;

    private final OctetsFW.Builder octets1RW = new OctetsFW.Builder();

    private int dynamicOffsetLengthOctets2;

    private final String8FW.Builder string1RW = new String8FW.Builder();

    private final OctetsFW.Builder octets2RW = new OctetsFW.Builder();

    private int dynamicValueLengthOctets3;

    private final Varint32FW.Builder lengthOctets3RW = new Varint32FW.Builder();

    private final OctetsFW.Builder octets3RW = new OctetsFW.Builder();

    private int dynamicOffsetLengthOctets4;

    private final OctetsFW.Builder octets4RW = new OctetsFW.Builder();

    private int dynamicOffsetLengthOctets5;

    private final OctetsFW.Builder octets5RW = new OctetsFW.Builder();

    private final OctetsFW.Builder extensionRW = new OctetsFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new FlatWithOctetsFW());
    }

    public Builder fixed1(long value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed1\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"fixed1\"", value));
      }
      assert lastFieldSet == INDEX_FIXED1 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED1;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), (int)(value & 0xFFFF_FFFFL));
      lastFieldSet = INDEX_FIXED1;
      limit(newLimit);
      return this;
    }

    private OctetsFW.Builder octets1() {
      if (lastFieldSet < INDEX_FIXED1) {
        fixed1(DEFAULT_FIXED1);
      }
      assert lastFieldSet == INDEX_OCTETS1 - 1;
      int newLimit = limit() + 10;
      checkLimit(newLimit, maxLimit());
      return octets1RW.wrap(buffer(), limit(), newLimit);
    }

    public Builder octets1(OctetsFW value) {
      OctetsFW.Builder octets1RW = octets1();
      octets1RW.set(value);
      int expectedLimit = octets1RW.maxLimit();
      int actualLimit = octets1RW.build().limit();
      if (actualLimit != expectedLimit) {
        throw new IllegalStateException(String.format("%d instead of %d bytes have been set for field \"octets1\"", actualLimit - limit(), expectedLimit - limit()));
      }
      limit(octets1RW.maxLimit());
      lastFieldSet = INDEX_OCTETS1;
      return this;
    }

    public Builder octets1(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder octets1RW = octets1();
      mutator.accept(octets1RW);
      int expectedLimit = octets1RW.maxLimit();
      int actualLimit = octets1RW.build().limit();
      if (actualLimit != expectedLimit) {
        throw new IllegalStateException(String.format("%d instead of %d bytes have been set for field \"octets1\"", actualLimit - limit(), expectedLimit - limit()));
      }
      limit(octets1RW.maxLimit());
      lastFieldSet = INDEX_OCTETS1;
      return this;
    }

    public Builder octets1(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder octets1RW = octets1();
      int fieldSize = octets1RW.maxLimit() - limit();
      if (length != fieldSize) {
        throw new IllegalArgumentException(String.format("Invalid length %d for field \"octets1\", expected %d", length, fieldSize));
      }
      octets1RW.set(buffer, offset, length);
      limit(octets1RW.build().limit());
      lastFieldSet = INDEX_OCTETS1;
      return this;
    }

    private Builder lengthOctets2(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"lengthOctets2\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"lengthOctets2\"", value));
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_OCTETS2;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short)(value & 0xFFFF));
      dynamicOffsetLengthOctets2 = limit();
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string1() {
      lengthOctets2(DEFAULT_LENGTH_OCTETS2);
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

    private OctetsFW.Builder octets2() {
      assert lastFieldSet == INDEX_OCTETS2 - 1;
      return octets2RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder octets2(OctetsFW value) {
      int size$;
      int newLimit;
      OctetsFW.Builder octets2RW = octets2();
      if (value == null) {
        throw new IllegalArgumentException("value cannot be null for field \"octets2\" that does not default to null");
      }
      octets2RW.set(value);
      newLimit = octets2RW.build().limit();
      size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets2);
      lengthOctets2(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS2;
      return this;
    }

    public Builder octets2(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder octets2RW = octets2();
      mutator.accept(octets2RW);
      int newLimit = octets2RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets2);
      lengthOctets2(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS2;
      return this;
    }

    public Builder octets2(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder octets2RW = octets2();
      octets2RW.set(buffer, offset, length);
      int newLimit = octets2RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets2);
      lengthOctets2(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS2;
      return this;
    }

    public Builder lengthOctets3(int value) {
      assert lastFieldSet == INDEX_LENGTH_OCTETS3 - 1;
      Varint32FW.Builder lengthOctets3RW = this.lengthOctets3RW.wrap(buffer(), limit(), maxLimit());
      lengthOctets3RW.set(value);
      dynamicValueLengthOctets3 = value;
      limit(lengthOctets3RW.build().limit());
      lastFieldSet = INDEX_LENGTH_OCTETS3;
      return this;
    }

    public Builder lengthOctets3(Varint32FW field) {
      assert lastFieldSet == INDEX_LENGTH_OCTETS3 - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_LENGTH_OCTETS3;
      return this;
    }

    private OctetsFW.Builder octets3() {
      if (lastFieldSet < INDEX_LENGTH_OCTETS3) {
        lengthOctets3(DEFAULT_LENGTH_OCTETS3);
      }
      assert lastFieldSet == INDEX_OCTETS3 - 1;
      return octets3RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder octets3(OctetsFW value) {
      int size$;
      int newLimit;
      OctetsFW.Builder octets3RW = octets3();
      if (value == null) {
        size$ = -1;
        newLimit = limit();
      } else {
        octets3RW.set(value);
        newLimit = octets3RW.build().limit();
        size$ = newLimit - limit();
      }
      if (size$ != dynamicValueLengthOctets3) {
        throw new IllegalStateException(String.format("%d bytes have been set for field \"octets3\", does not match value %d set in %s", size$, dynamicValueLengthOctets3, "lengthOctets3"));
      }
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS3;
      return this;
    }

    public Builder octets3(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder octets3RW = octets3();
      mutator.accept(octets3RW);
      int newLimit = octets3RW.build().limit();
      int size$ = newLimit - limit();
      if (size$ != dynamicValueLengthOctets3) {
        throw new IllegalStateException(String.format("%d bytes have been set for field \"octets3\", does not match value %d set in %s", size$, dynamicValueLengthOctets3, "lengthOctets3"));
      }
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS3;
      return this;
    }

    public Builder octets3(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder octets3RW = octets3();
      octets3RW.set(buffer, offset, length);
      int newLimit = octets3RW.build().limit();
      int size$ = newLimit - limit();
      if (size$ != dynamicValueLengthOctets3) {
        throw new IllegalStateException(String.format("%d bytes have been set for field \"octets3\", does not match value %d set in %s", size$, dynamicValueLengthOctets3, "lengthOctets3"));
      }
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS3;
      return this;
    }

    private Builder lengthOctets4(int value) {
      if (lastFieldSet < INDEX_OCTETS3) {
        lengthOctets3(-1);
        lastFieldSet = INDEX_OCTETS3;
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_OCTETS4;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      dynamicOffsetLengthOctets4 = limit();
      limit(newLimit);
      return this;
    }

    private OctetsFW.Builder octets4() {
      lengthOctets4(DEFAULT_LENGTH_OCTETS4);
      assert lastFieldSet == INDEX_OCTETS4 - 1;
      return octets4RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder octets4(OctetsFW value) {
      int size$;
      int newLimit;
      OctetsFW.Builder octets4RW = octets4();
      if (value == null) {
        size$ = -1;
        newLimit = limit();
      } else {
        octets4RW.set(value);
        newLimit = octets4RW.build().limit();
        size$ = newLimit - limit();
      }
      limit(dynamicOffsetLengthOctets4);
      lengthOctets4(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS4;
      return this;
    }

    public Builder octets4(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder octets4RW = octets4();
      mutator.accept(octets4RW);
      int newLimit = octets4RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets4);
      lengthOctets4(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS4;
      return this;
    }

    public Builder octets4(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder octets4RW = octets4();
      octets4RW.set(buffer, offset, length);
      int newLimit = octets4RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets4);
      lengthOctets4(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS4;
      return this;
    }

    private Builder lengthOctets5(int value) {
      if (lastFieldSet < INDEX_OCTETS4) {
        octets4(b -> { });
        int limit = limit();
        limit(dynamicOffsetLengthOctets4);
        lengthOctets4(-1);
        limit(limit);
      }
      int newLimit = limit() + FIELD_SIZE_LENGTH_OCTETS5;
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
      dynamicOffsetLengthOctets5 = limit();
      limit(newLimit);
      return this;
    }

    private OctetsFW.Builder octets5() {
      lengthOctets5(DEFAULT_LENGTH_OCTETS5);
      assert lastFieldSet == INDEX_OCTETS5 - 1;
      return octets5RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder octets5(OctetsFW value) {
      int size$;
      int newLimit;
      OctetsFW.Builder octets5RW = octets5();
      if (value == null) {
        size$ = -1;
        newLimit = limit();
      } else {
        octets5RW.set(value);
        newLimit = octets5RW.build().limit();
        size$ = newLimit - limit();
      }
      limit(dynamicOffsetLengthOctets5);
      lengthOctets5(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS5;
      return this;
    }

    public Builder octets5(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder octets5RW = octets5();
      mutator.accept(octets5RW);
      int newLimit = octets5RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets5);
      lengthOctets5(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS5;
      return this;
    }

    public Builder octets5(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder octets5RW = octets5();
      octets5RW.set(buffer, offset, length);
      int newLimit = octets5RW.build().limit();
      int size$ = newLimit - limit();
      limit(dynamicOffsetLengthOctets5);
      lengthOctets5(size$);
      limit(newLimit);
      lastFieldSet = INDEX_OCTETS5;
      return this;
    }

    private OctetsFW.Builder extension() {
      if (lastFieldSet < INDEX_OCTETS5) {
        octets5(b -> { });
        int limit = limit();
        limit(dynamicOffsetLengthOctets5);
        lengthOctets5(-1);
        limit(limit);
      }
      assert lastFieldSet == INDEX_EXTENSION - 1;
      return extensionRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder extension(OctetsFW value) {
      OctetsFW.Builder extensionRW = extension();
      extensionRW.set(value);
      limit(extensionRW.build().limit());
      lastFieldSet = INDEX_EXTENSION;
      return this;
    }

    public Builder extension(Consumer<OctetsFW.Builder> mutator) {
      OctetsFW.Builder extensionRW = extension();
      mutator.accept(extensionRW);
      limit(extensionRW.build().limit());
      lastFieldSet = INDEX_EXTENSION;
      return this;
    }

    public Builder extension(DirectBuffer buffer, int offset, int length) {
      OctetsFW.Builder extensionRW = extension();
      extensionRW.set(buffer, offset, length);
      limit(extensionRW.build().limit());
      lastFieldSet = INDEX_EXTENSION;
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      dynamicOffsetLengthOctets2 = -1;
      dynamicOffsetLengthOctets4 = -1;
      dynamicOffsetLengthOctets5 = -1;
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      dynamicOffsetLengthOctets2 = -1;
      dynamicOffsetLengthOctets4 = -1;
      dynamicOffsetLengthOctets5 = -1;
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(FlatWithOctetsFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public FlatWithOctetsFW build() {
      if (lastFieldSet < INDEX_EXTENSION) {
        extension(b -> { });
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
