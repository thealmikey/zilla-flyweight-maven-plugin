// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.ArrayFW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.VarStringFW;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.BufferUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class TypedefStructFW extends Flyweight {
  public static final int FIELD_OFFSET_FIXED1 = 0;

  private static final int FIELD_SIZE_FIXED1 = 8;

  public static final int FIELD_OFFSET_FIXED2 = FIELD_OFFSET_FIXED1 + FIELD_SIZE_FIXED1;

  private static final int FIELD_SIZE_FIXED2 = 2;

  public static final int FIELD_OFFSET_STRING1 = FIELD_OFFSET_FIXED2 + FIELD_SIZE_FIXED2;

  public static final int FIELD_OFFSET_FIXED3 = 0;

  private static final int FIELD_SIZE_FIXED3 = 3;

  public static final int FIELD_OFFSET_STRING2 = FIELD_OFFSET_FIXED3 + FIELD_SIZE_FIXED3;

  public static final int FIELD_OFFSET_FIXED4 = 0;

  private static final int FIELD_SIZE_FIXED4 = 4;

  public static final int FIELD_OFFSET_STRING3 = FIELD_OFFSET_FIXED4 + FIELD_SIZE_FIXED4;

  public static final int FIELD_OFFSET_FIXED5 = 0;

  private static final int FIELD_SIZE_FIXED5 = 1;

  public static final int FIELD_OFFSET_STRING4 = FIELD_OFFSET_FIXED5 + FIELD_SIZE_FIXED5;

  public static final int TYPE_ID = 0x10000001;

  private final String8FW string1RO = new String8FW();

  private final String8FW string2RO = new String8FW();

  private final String8FW string3RO = new String8FW();

  private final VarStringFW string4RO = new VarStringFW();

  public long fixed1() {
    return buffer().getLong(offset() + FIELD_OFFSET_FIXED1);
  }

  public int fixed2() {
    return (int)(buffer().getShort(offset() + FIELD_OFFSET_FIXED2) & 0xFFFF);
  }

  public String8FW string1() {
    return string1RO;
  }

  public int fixed3() {
    int offset = string1RO.limit() + FIELD_OFFSET_FIXED3;
    int bits = (buffer().getByte(offset) & 0xff) << 16 | (buffer().getByte(offset + 1) & 0xff) << 8 | (buffer().getByte(offset + 2) & 0xff);
    if (BufferUtil.NATIVE_BYTE_ORDER != ByteOrder.BIG_ENDIAN) {
      bits = Integer.reverseBytes(bits) >> 8;
    }
    return bits;
  }

  public String8FW string2() {
    return string2RO;
  }

  public int fixed4() {
    return buffer().getInt(string2RO.limit() + FIELD_OFFSET_FIXED4);
  }

  public String8FW string3() {
    return string3RO;
  }

  public byte fixed5() {
    return buffer().getByte(string3RO.limit() + FIELD_OFFSET_FIXED5);
  }

  public VarStringFW string4() {
    return string4RO;
  }

  public int typeId() {
    return TYPE_ID;
  }

  @Override
  public TypedefStructFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    string1RO.wrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit);
    string2RO.wrap(buffer, string1RO.limit() + FIELD_OFFSET_STRING2, maxLimit);
    string3RO.wrap(buffer, string2RO.limit() + FIELD_OFFSET_STRING3, maxLimit);
    string4RO.wrap(buffer, string3RO.limit() + FIELD_OFFSET_STRING4, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public TypedefStructFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == string1RO.tryWrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit)) {
      return null;
    }
    if (null == string2RO.tryWrap(buffer, string1RO.limit() + FIELD_OFFSET_STRING2, maxLimit)) {
      return null;
    }
    if (null == string3RO.tryWrap(buffer, string2RO.limit() + FIELD_OFFSET_STRING3, maxLimit)) {
      return null;
    }
    if (null == string4RO.tryWrap(buffer, string3RO.limit() + FIELD_OFFSET_STRING4, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return string4RO.limit();
  }

  @Override
  public String toString() {
    return String.format("TYPEDEF_STRUCT [fixed1=%d, fixed2=%d, string1=%s, fixed3=%d, string2=%s, fixed4=%d, string3=%s, fixed5=%d, string4=%s]", fixed1(), fixed2(), string1RO.asString(), fixed3(), string2RO.asString(), fixed4(), string3RO.asString(), fixed5(), string4RO.asString());
  }

  public static final class Builder extends Flyweight.Builder<TypedefStructFW> {
    private static final int INDEX_FIXED1 = 0;

    private static final int INDEX_FIXED2 = 1;

    public static final int DEFAULT_FIXED2 = 222;

    private static final int INDEX_STRING1 = 2;

    private static final int INDEX_FIXED3 = 3;

    public static final int DEFAULT_FIXED3 = 333;

    private static final int INDEX_STRING2 = 4;

    private static final int INDEX_FIXED4 = 5;

    public static final int DEFAULT_FIXED4 = 444;

    private static final int INDEX_STRING3 = 6;

    private static final int INDEX_FIXED5 = 7;

    public static final byte DEFAULT_FIXED5 = 55;

    private static final int INDEX_STRING4 = 8;

    private static final int FIELD_COUNT = 9;

    private final String8FW.Builder string1RW = new String8FW.Builder();

    private final String8FW.Builder string2RW = new String8FW.Builder();

    private final String8FW.Builder string3RW = new String8FW.Builder();

    private final VarStringFW.Builder string4RW = new VarStringFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new TypedefStructFW());
    }

    public Builder fixed1(long value) {
      if (value < 0L) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed1\"", value));
      }
      assert lastFieldSet == INDEX_FIXED1 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED1;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_FIXED1;
      limit(newLimit);
      return this;
    }

    public Builder fixed2(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed2\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"fixed2\"", value));
      }
      assert lastFieldSet == INDEX_FIXED2 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED2;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short)(value & 0xFFFF));
      lastFieldSet = INDEX_FIXED2;
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string1() {
      if (lastFieldSet < INDEX_FIXED2) {
        fixed2(DEFAULT_FIXED2);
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

    public Builder fixed3(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"fixed3\"", value));
      }
      if (value > 0xFFFFFFFFL) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"fixed3\"", value));
      }
      assert lastFieldSet == INDEX_FIXED3 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED3;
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
      lastFieldSet = INDEX_FIXED3;
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string2() {
      if (lastFieldSet < INDEX_FIXED3) {
        fixed3(DEFAULT_FIXED3);
      }
      assert lastFieldSet == INDEX_STRING2 - 1;
      return string2RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder string2(String value) {
      String8FW.Builder string2RW = string2();
      string2RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_STRING2;
      limit(string2RW.build().limit());
      return this;
    }

    public Builder string2(String8FW value) {
      String8FW.Builder string2RW = string2();
      string2RW.set(value);
      lastFieldSet = INDEX_STRING2;
      limit(string2RW.build().limit());
      return this;
    }

    public Builder string2(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder string2RW = string2();
      string2RW.set(buffer, offset, length);
      lastFieldSet = INDEX_STRING2;
      limit(string2RW.build().limit());
      return this;
    }

    public Builder string2(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder string2RW = string2();
      mutator.accept(string2RW);
      limit(string2RW.build().limit());
      lastFieldSet = INDEX_STRING2;
      return this;
    }

    public Builder fixed4(int value) {
      assert lastFieldSet == INDEX_FIXED4 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED4;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_FIXED4;
      limit(newLimit);
      return this;
    }

    private String8FW.Builder string3() {
      if (lastFieldSet < INDEX_FIXED4) {
        fixed4(DEFAULT_FIXED4);
      }
      assert lastFieldSet == INDEX_STRING3 - 1;
      return string3RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder string3(String value) {
      String8FW.Builder string3RW = string3();
      string3RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_STRING3;
      limit(string3RW.build().limit());
      return this;
    }

    public Builder string3(String8FW value) {
      String8FW.Builder string3RW = string3();
      string3RW.set(value);
      lastFieldSet = INDEX_STRING3;
      limit(string3RW.build().limit());
      return this;
    }

    public Builder string3(DirectBuffer buffer, int offset, int length) {
      String8FW.Builder string3RW = string3();
      string3RW.set(buffer, offset, length);
      lastFieldSet = INDEX_STRING3;
      limit(string3RW.build().limit());
      return this;
    }

    public Builder string3(Consumer<String8FW.Builder> mutator) {
      String8FW.Builder string3RW = string3();
      mutator.accept(string3RW);
      limit(string3RW.build().limit());
      lastFieldSet = INDEX_STRING3;
      return this;
    }

    public Builder fixed5(byte value) {
      assert lastFieldSet == INDEX_FIXED5 - 1;
      int newLimit = limit() + FIELD_SIZE_FIXED5;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), value);
      lastFieldSet = INDEX_FIXED5;
      limit(newLimit);
      return this;
    }

    private VarStringFW.Builder string4() {
      if (lastFieldSet < INDEX_FIXED5) {
        fixed5(DEFAULT_FIXED5);
      }
      assert lastFieldSet == INDEX_STRING4 - 1;
      return string4RW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder string4(String value) {
      VarStringFW.Builder string4RW = string4();
      string4RW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_STRING4;
      limit(string4RW.build().limit());
      return this;
    }

    public Builder string4(VarStringFW value) {
      VarStringFW.Builder string4RW = string4();
      string4RW.set(value);
      lastFieldSet = INDEX_STRING4;
      limit(string4RW.build().limit());
      return this;
    }

    public Builder string4(DirectBuffer buffer, int offset, int length) {
      VarStringFW.Builder string4RW = string4();
      string4RW.set(buffer, offset, length);
      lastFieldSet = INDEX_STRING4;
      limit(string4RW.build().limit());
      return this;
    }

    public Builder string4(Consumer<VarStringFW.Builder> mutator) {
      VarStringFW.Builder string4RW = string4();
      mutator.accept(string4RW);
      limit(string4RW.build().limit());
      lastFieldSet = INDEX_STRING4;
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
    public Builder set(TypedefStructFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public TypedefStructFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
