// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.networkOrder;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String16FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String32FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String8FW;
import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.StringFW;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class UnionStringFW extends Flyweight {
  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = 0;

  public static final int KIND_STRING1 = 1;

  public static final int FIELD_OFFSET_STRING1 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_STRING2 = 2;

  public static final int FIELD_OFFSET_STRING2 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_STRING3 = 3;

  public static final int FIELD_OFFSET_STRING3 = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private String8FW string1RO;

  private String16FW string2RO;

  private String32FW string3RO;

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public String8FW string1() {
    if (string1RO == null) {
      string1RO = new String8FW();
    }
    return string1RO;
  }

  public String16FW string2() {
    if (string2RO == null) {
      string2RO = new String16FW(ByteOrder.BIG_ENDIAN);
    }
    return string2RO;
  }

  public String32FW string3() {
    if (string3RO == null) {
      string3RO = new String32FW(ByteOrder.BIG_ENDIAN);
    }
    return string3RO;
  }

  @Override
  public UnionStringFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_STRING1: {
        if (string1().tryWrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_STRING2: {
        if (string2().tryWrap(buffer, offset + FIELD_OFFSET_STRING2, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_STRING3: {
        if (string3().tryWrap(buffer, offset + FIELD_OFFSET_STRING3, maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        break;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public UnionStringFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_STRING1: {
        string1().wrap(buffer, offset + FIELD_OFFSET_STRING1, maxLimit);
        break;
      }
      case KIND_STRING2: {
        string2().wrap(buffer, offset + FIELD_OFFSET_STRING2, maxLimit);
        break;
      }
      case KIND_STRING3: {
        string3().wrap(buffer, offset + FIELD_OFFSET_STRING3, maxLimit);
        break;
      }
      default: {
        break;
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public int limit() {
    switch (kind()) {
      case KIND_STRING1: {
        return string1().limit();
      }
      case KIND_STRING2: {
        return string2().limit();
      }
      case KIND_STRING3: {
        return string3().limit();
      }
      default: {
        return offset();
      }
    }
  }

  @Override
  public String toString() {
    switch (kind()) {
      case KIND_STRING1: {
        return String.format("UNION_STRING [string1=%s]", string1());
      }
      case KIND_STRING2: {
        return String.format("UNION_STRING [string2=%s]", string2().asString());
      }
      case KIND_STRING3: {
        return String.format("UNION_STRING [string3=%s]", string3().asString());
      }
      default: {
        return String.format("UNION_STRING [unknown]");
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<UnionStringFW> {
    private String8FW.Builder string1RW;

    private String16FW.Builder string2RW;

    private String32FW.Builder string3RW;

    public Builder() {
      super(new UnionStringFW());
    }

    public Builder kind(int value) {
      buffer().putByte(offset() + FIELD_OFFSET_KIND, (byte)(value & 0xFF));
      return this;
    }

    private String8FW.Builder string1() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (string1RW == null) {
        string1RW = new String8FW.Builder();
      }
      return string1RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING1, newLimit);
    }

    public Builder string1(String value) {
      kind(KIND_STRING1);
      String8FW.Builder string1 = string1();
      string1.set(value, StandardCharsets.UTF_8);
      limit(string1.build().limit());
      return this;
    }

    public Builder string1(StringFW value) {
      kind(KIND_STRING1);
      String8FW.Builder string1 = string1();
      string1.set(value);
      limit(string1.build().limit());
      return this;
    }

    public Builder string1(Consumer<String8FW.Builder> mutator) {
      kind(KIND_STRING1);
      String8FW.Builder string1RW = string1();
      mutator.accept(string1RW);
      limit(string1RW.build().limit());
      return this;
    }

    private String16FW.Builder string2() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (string2RW == null) {
        string2RW = new String16FW.Builder(ByteOrder.BIG_ENDIAN);
      }
      return string2RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING2, newLimit);
    }

    public Builder string2(String value) {
      kind(KIND_STRING2);
      String16FW.Builder string2 = string2();
      string2.set(value, StandardCharsets.UTF_8);
      limit(string2.build().limit());
      return this;
    }

    public Builder string2(StringFW value) {
      kind(KIND_STRING2);
      String16FW.Builder string2 = string2();
      string2.set(value);
      limit(string2.build().limit());
      return this;
    }

    public Builder string2(Consumer<String16FW.Builder> mutator) {
      kind(KIND_STRING2);
      String16FW.Builder string2RW = string2();
      mutator.accept(string2RW);
      limit(string2RW.build().limit());
      return this;
    }

    private String32FW.Builder string3() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (string3RW == null) {
        string3RW = new String32FW.Builder(ByteOrder.BIG_ENDIAN);
      }
      return string3RW.wrap(buffer(), offset() + FIELD_OFFSET_STRING3, newLimit);
    }

    public Builder string3(String value) {
      kind(KIND_STRING3);
      String32FW.Builder string3 = string3();
      string3.set(value, StandardCharsets.UTF_8);
      limit(string3.build().limit());
      return this;
    }

    public Builder string3(StringFW value) {
      kind(KIND_STRING3);
      String32FW.Builder string3 = string3();
      string3.set(value);
      limit(string3.build().limit());
      return this;
    }

    public Builder string3(Consumer<String32FW.Builder> mutator) {
      kind(KIND_STRING3);
      String32FW.Builder string3RW = string3();
      mutator.accept(string3RW);
      limit(string3RW.build().limit());
      return this;
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }
  }
}
